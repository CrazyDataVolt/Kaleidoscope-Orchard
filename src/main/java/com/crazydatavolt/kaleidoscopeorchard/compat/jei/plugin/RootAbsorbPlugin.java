package com.crazydatavolt.kaleidoscopeorchard.compat.jei.plugin;

import com.crazydatavolt.kaleidoscopeorchard.KaleidoscopeOrchard;
import com.crazydatavolt.kaleidoscopeorchard.compat.jei.category.RootAbsorbRecipe;
import com.crazydatavolt.kaleidoscopeorchard.compat.jei.category.RootAbsorbRecipeCategory;
import com.crazydatavolt.kaleidoscopeorchard.init.OrchardTag;
import com.crazydatavolt.kaleidoscopeorchard.register.ItemRegister;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

import java.util.ArrayList;
import java.util.List;

@JeiPlugin
public class RootAbsorbPlugin implements IModPlugin {

    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(KaleidoscopeOrchard.MODID, "root_absorb");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(
                new RootAbsorbRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        List<RootAbsorbRecipe> recipes = new ArrayList<>();
        recipes.add(new RootAbsorbRecipe(
                List.of(new ItemStack(Items.WATER_BUCKET)),
                List.of(new ItemStack(Items.BUCKET))
        ));

        RegistryAccess access = null;
        var server = ServerLifecycleHooks.getCurrentServer();
        if (server != null) {
            access = server.registryAccess();
        } else {
            var conn = Minecraft.getInstance().getConnection();
            if (conn != null) access = conn.registryAccess();
        }

        if (access != null) {
            collectFromTag(access, OrchardTag.Blocks.COMMON_SOIL, new ItemStack(Blocks.COARSE_DIRT), recipes);
            collectFromTag(access, OrchardTag.Blocks.NUTRIENT_SOIL, new ItemStack(Blocks.DIRT), recipes);
            collectFromTag(access, OrchardTag.Blocks.RICH_SOIL, new ItemStack(Blocks.PODZOL), recipes);
            collectFromTagSelf(access, OrchardTag.Blocks.RICH_SOIL, recipes);
        }

        registration.addRecipes(RootAbsorbRecipeCategory.TYPE, recipes);
    }

    private static void collectFromTag(RegistryAccess access, TagKey<Block> tag,
                                       ItemStack output, List<RootAbsorbRecipe> out) {
        access.registryOrThrow(Registries.BLOCK).getTag(tag).ifPresent(holderSet -> {
            List<ItemStack> inputs = new ArrayList<>();
            for (var holder : holderSet) {
                Item item = holder.value().asItem();
                if (item == Items.AIR) continue;
                inputs.add(new ItemStack(item));
            }
            if (!inputs.isEmpty()) {
                out.add(new RootAbsorbRecipe(inputs, List.of(output.copy())));
            }
        });
    }

    private static void collectFromTagSelf(RegistryAccess access, TagKey<Block> tag,
                                           List<RootAbsorbRecipe> out) {
        access.registryOrThrow(Registries.BLOCK).getTag(tag).ifPresent(holderSet -> {
            List<ItemStack> stacks = new ArrayList<>();
            for (var holder : holderSet) {
                Item item = holder.value().asItem();
                if (item == Items.AIR) continue;
                ItemStack s = new ItemStack(item);
                s.setCount(6);
                stacks.add(s);
            }
            if (!stacks.isEmpty()) {
                out.add(new RootAbsorbRecipe(stacks, stacks));
            }
        });
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(
                new ItemStack(ItemRegister.FRUIT_TREE_ROOT.get()),
                RootAbsorbRecipeCategory.TYPE);
    }
}
