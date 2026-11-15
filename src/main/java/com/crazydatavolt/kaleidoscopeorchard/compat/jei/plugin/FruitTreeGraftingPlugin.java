package com.crazydatavolt.kaleidoscopeorchard.compat.jei.plugin;

import com.crazydatavolt.kaleidoscopeorchard.KaleidoscopeOrchard;
import com.crazydatavolt.kaleidoscopeorchard.block.FruitTreeSaplingBlock;
import com.crazydatavolt.kaleidoscopeorchard.compat.jei.category.FruitTreeGraftingRecipe;
import com.crazydatavolt.kaleidoscopeorchard.compat.jei.category.FruitTreeGraftingRecipeCategory;
import com.crazydatavolt.kaleidoscopeorchard.compat.jei.category.RootAbsorbRecipe;
import com.crazydatavolt.kaleidoscopeorchard.compat.jei.category.FruitTreeGraftingRecipe;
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
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

import java.util.ArrayList;
import java.util.List;

@JeiPlugin
public class FruitTreeGraftingPlugin implements IModPlugin {

    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(KaleidoscopeOrchard.MODID, "fruit_tree_grafting");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(
                new FruitTreeGraftingRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        List<FruitTreeGraftingRecipe> recipes = new ArrayList<>();

        RegistryAccess access = null;
        var server = ServerLifecycleHooks.getCurrentServer();
        if (server != null) {
            access = server.registryAccess();
        } else {
            var conn = Minecraft.getInstance().getConnection();
            if (conn != null) access = conn.registryAccess();
        }
        if (access == null) {
            registration.addRecipes(FruitTreeGraftingRecipeCategory.TYPE, recipes);
            return;
        }

        var itemRegistry = access.registryOrThrow(Registries.ITEM);
        FruitTreeSaplingBlock.getTransformations().forEach((tag, stateSupplier) -> {
            BlockState state = stateSupplier.get();
            if (state == null) return;

            List<ItemStack> inputs = new ArrayList<>();
            itemRegistry.getTag(tag).ifPresent(holders -> {
                for (var holder : holders) {
                    inputs.add(new ItemStack(holder.value()));
                }
            });

            if (!inputs.isEmpty()) {
                recipes.add(new FruitTreeGraftingRecipe(inputs, state));
            }
        });

        registration.addRecipes(FruitTreeGraftingRecipeCategory.TYPE, recipes);
    }



    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(
                new ItemStack(ItemRegister.FRUIT_TREE_SAPLING.get()),
                FruitTreeGraftingRecipeCategory.TYPE);
    }
}
