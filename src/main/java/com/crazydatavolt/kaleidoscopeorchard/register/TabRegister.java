package com.crazydatavolt.kaleidoscopeorchard.register;

import com.crazydatavolt.kaleidoscopeorchard.KaleidoscopeOrchard;
import com.github.ysbbbbbb.kaleidoscopetavern.KaleidoscopeTavern;
import com.github.ysbbbbbb.kaleidoscopetavern.init.ModDataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

import static com.crazydatavolt.kaleidoscopeorchard.register.ItemRegister.*;

public class TabRegister {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, KaleidoscopeOrchard.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN_TAB = CREATIVE_MODE_TABS.register("main_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.kaleidoscope_orchard"))
            .withTabsBefore(ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "tavern_deco"))
            .icon(() -> STRAWBERRY_CAKE.get().getDefaultInstance())
            .displayItems((parameters, output) -> {

                output.accept(APPLE_SLICE);
                output.accept(PEAR);
                output.accept(PEAR_SLICE);
                output.accept(ORANGE);
                output.accept(ORANGE_SLICE);
                output.accept(LEMON);
                output.accept(LEMON_SLICE);
                output.accept(PEACH);
                output.accept(PEACH_SLICE);
                output.accept(KIWI);
                output.accept(KIWI_SLICE);
                output.accept(BLUEBERRY);
                output.accept(STRAWBERRY);
                output.accept(CHORUS_SLICE);

                output.accept(APPLE_BUCKET);
                output.accept(CHORUS_BUCKET);
                output.accept(MELON_BUCKET);
                output.accept(ORANGE_BUCKET);
                output.accept(LEMON_BUCKET);
                output.accept(KIWI_BUCKET);
                output.accept(BLUEBERRY_BUCKET);
                output.accept(STRAWBERRY_BUCKET);

                output.accept(CHOCOLATE);

                output.accept(CAKE_BASE);
                output.accept(CAKE_SLICE);

                output.accept(SWEET_BERRY_CAKE);
                output.accept(SWEET_BERRY_CAKE_SLICE);
                output.accept(GLOW_BERRY_CAKE);
                output.accept(GLOW_BERRY_CAKE_SLICE);
                output.accept(BLUEBERRY_CAKE);
                output.accept(BLUEBERRY_CAKE_SLICE);

                output.accept(STRAWBERRY_CAKE);
                output.accept(STRAWBERRY_CAKE_SLICE);

                output.accept(ORANGE_CAKE);
                output.accept(ORANGE_CAKE_SLICE);
                output.accept(LEMON_CAKE);
                output.accept(LEMON_CAKE_SLICE);
                output.accept(KIWI_CAKE);
                output.accept(KIWI_CAKE_SLICE);

                output.accept(APPLE_CAKE);
                output.accept(APPLE_CAKE_SLICE);
                output.accept(WATERMELON_CAKE);
                output.accept(WATERMELON_CAKE_SLICE);

                output.accept(GRAPE_CAKE);
                output.accept(GRAPE_CAKE_SLICE);
                output.accept(ICE_GRAPE_CAKE);
                output.accept(ICE_GRAPE_CAKE_SLICE);
                output.accept(GOLD_GRAPE_CAKE);
                output.accept(GOLD_GRAPE_CAKE_SLICE);
                output.accept(GREEN_GRAPE_CAKE);
                output.accept(GREEN_GRAPE_CAKE_SLICE);

                output.accept(CHOCOLATE_CAKE);
                output.accept(CHOCOLATE_CAKE_SLICE);

                output.accept(CHORUS_CAKE);
                output.accept(CHORUS_CAKE_SLICE);

                output.accept(SWEET_BERRY_COOKIE);
                output.accept(GLOW_BERRY_COOKIE);
                output.accept(BLUEBERRY_COOKIE);
                output.accept(CHOCOLATE_COOKIE);

                output.accept(wineWithLevel(APPLE_DISTILLED_SPIRIT, 6));
                output.accept(wineWithLevel(NANGUO_PEAR_BAIJIU, 6));
                output.accept(wineWithLevel(SPARKLING_SWEET_ORANGE, 6));
                output.accept(wineWithLevel(LEMON_LIQUEUR, 6));
                output.accept(wineWithLevel(PEACH_BLOSSOM_WINE, 6));
                output.accept(wineWithLevel(TRACY, 6));
                output.accept(wineWithLevel(BLUE_STAR_MORNING_MIST, 6));
                output.accept(wineWithLevel(BERRY_FREE, 6));
                output.accept(wineWithLevel(VIOLET, 6));

                output.accept(EMPTY_MELON);
                output.accept(OPEN_MELON);
                output.accept(FRUIT_MELON);
/*
                output.accept(INCOMPLETE_STRAWBERRY_CAKE);
                output.accept(INCOMPLETE_ORANGE_CAKE);
                output.accept(INCOMPLETE_KIWI_CAKE);
                output.accept(INCOMPLETE_BLUEBERRY_CAKE);
                output.accept(INCOMPLETE_SWEET_BERRY_CAKE);
                output.accept(INCOMPLETE_GLOW_BERRY_CAKE);
                output.accept(INCOMPLETE_GRAPE_CAKE);
                output.accept(INCOMPLETE_LEMON_CAKE);
                output.accept(INCOMPLETE_WATERMELON_CAKE);
                output.accept(INCOMPLETE_CHORUS_CAKE);
                output.accept(INCOMPLETE_GOLD_GRAPE_CAKE);
                output.accept(INCOMPLETE_GREEN_GRAPE_CAKE);
                output.accept(INCOMPLETE_ICE_GRAPE_CAKE);
                output.accept(INCOMPLETE_MATCHA_CAKE);
                output.accept(INCOMPLETE_APPLE_CAKE);
*/
            }).build());


    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> BLOCK_TAB = CREATIVE_MODE_TABS.register("block_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.kaleidoscope_orchard.block"))
            .withTabsBefore(MAIN_TAB.getKey())
            .icon(() -> FRUIT_TREE_SAPLING.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(FRUIT_TREE_SAPLING);
                output.accept(FRUIT_TREE_ROOT);

                output.accept(RICH_SOIL);
                output.accept(RICH_SOIL_FARMLAND);

                output.accept(CHOCOLATE_BLOCK_ITEM);

                output.accept(ROSACEAE_LEAVES);
                output.accept(APPLE_LEAVES);
                output.accept(PEAR_LEAVES);
                output.accept(ROSACEAE_LOG);
                output.accept(ROSACEAE_WOOD);
                output.accept(STRIPPED_ROSACEAE_LOG);
                output.accept(STRIPPED_ROSACEAE_WOOD);
                output.accept(ROSACEAE_PLANKS);
                output.accept(ROSACEAE_STAIRS);
                output.accept(ROSACEAE_SLAB);
                output.accept(ROSACEAE_FENCE);
                output.accept(ROSACEAE_FENCE_GATE);
                output.accept(ROSACEAE_DOOR);
                output.accept(ROSACEAE_TRAPDOOR);
                output.accept(ROSACEAE_PRESSURE_PLATE);
                output.accept(ROSACEAE_BUTTON);
                //output.accept(ROSACEAE_CHAIR);
                //output.accept(ROSACEAE_TABLE);
                //output.accept(ROSACEAE_COOK_STOOL);

                output.accept(RUTACEAE_LEAVES);
                output.accept(ORANGE_LEAVES);
                output.accept(LEMON_LEAVES);
                output.accept(RUTACEAE_LOG);
                output.accept(RUTACEAE_WOOD);
                output.accept(STRIPPED_RUTACEAE_LOG);
                output.accept(STRIPPED_RUTACEAE_WOOD);
                output.accept(RUTACEAE_PLANKS);
                output.accept(RUTACEAE_STAIRS);
                output.accept(RUTACEAE_SLAB);
                output.accept(RUTACEAE_FENCE);
                output.accept(RUTACEAE_FENCE_GATE);
                output.accept(RUTACEAE_DOOR);
                output.accept(RUTACEAE_TRAPDOOR);
                output.accept(RUTACEAE_PRESSURE_PLATE);
                output.accept(RUTACEAE_BUTTON);

                output.accept(PEACH_LEAVES);
                output.accept(PEACH_FRUIT_LEAVES);
                output.accept(PEACH_LOG);
                output.accept(PEACH_WOOD);
                output.accept(STRIPPED_PEACH_LOG);
                output.accept(STRIPPED_PEACH_WOOD);
                output.accept(PEACH_PLANKS);
                output.accept(PEACH_STAIRS);
                output.accept(PEACH_SLAB);
                output.accept(PEACH_FENCE);
                output.accept(PEACH_FENCE_GATE);
                output.accept(PEACH_DOOR);
                output.accept(PEACH_TRAPDOOR);
                output.accept(PEACH_PRESSURE_PLATE);
                output.accept(PEACH_BUTTON);

            }).build());


    private static ItemStack wineWithLevel(Supplier<? extends Item> wineItem, int brewLevel) {
        ItemStack stack = new ItemStack(wineItem.get());
        stack.set(ModDataComponents.BREW_LEVEL.get(), brewLevel);
        return stack;
    }
}
