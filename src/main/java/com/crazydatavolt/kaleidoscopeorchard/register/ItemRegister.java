package com.crazydatavolt.kaleidoscopeorchard.register;

import com.crazydatavolt.kaleidoscopeorchard.KaleidoscopeOrchard;
import com.crazydatavolt.kaleidoscopeorchard.item.*;
import com.github.ysbbbbbb.kaleidoscopetavern.item.DrinkBlockItem;
import com.github.ysbbbbbb.kaleidoscopetavern.item.JuiceBucketItem;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

import static com.crazydatavolt.kaleidoscopeorchard.register.BlockRegister.*;
import static com.crazydatavolt.kaleidoscopeorchard.register.EffectsRegister.*;

public class ItemRegister {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(KaleidoscopeOrchard.MODID);

    //============ 普通水果 ============//
    public static final DeferredItem<Item> PEAR = ITEMS.registerSimpleItem("pear", new Item.Properties().food(
            buildFoodValue(4,2.4F).alwaysEdible().build()));
    public static final DeferredItem<Item> ORANGE = ITEMS.registerSimpleItem("orange", new Item.Properties().food(
            buildFoodValue(4,2.4F).alwaysEdible().build()));
    public static final DeferredItem<Item> LEMON = ITEMS.registerSimpleItem("lemon", new Item.Properties().food(
            buildFoodValue(4,2.4F).alwaysEdible().build()));
    public static final DeferredItem<Item> PEACH = ITEMS.registerSimpleItem("peach", new Item.Properties().food(
            buildFoodValue(4,2.4F).alwaysEdible().build()));
    public static final DeferredItem<Item> KIWI = ITEMS.registerSimpleItem("kiwi", new Item.Properties().food(
            buildFoodValue(4,2.4F).alwaysEdible().build()));
    public static final DeferredItem<Item> BLUEBERRY = ITEMS.register("blueberry", () -> new ItemNameBlockItem(BLUEBERRY_BUSH_BLOCK.get(),new Item.Properties().food(
            buildFoodValue(2,0.4F).alwaysEdible().build())));
    public static final DeferredItem<Item> STRAWBERRY = ITEMS.register("strawberry", () -> new ItemNameBlockItem(STRAWBERRY_PLANT_BLOCK.get(),new Item.Properties().food(
            buildFoodValue(2,1.2F).alwaysEdible().build())));



    //============ 水果切片 ============//
    public static final DeferredItem<EatTimeItem> APPLE_SLICE = ITEMS.register("apple_slice", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(2,1.2F).alwaysEdible().build()),24));
    public static final DeferredItem<EatTimeItem> PEAR_SLICE = ITEMS.register("pear_slice", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(2,1.2F).alwaysEdible().build()),24));
    public static final DeferredItem<EatTimeItem> ORANGE_SLICE = ITEMS.register("orange_slice", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(2,1.2F).alwaysEdible().build()),24));
    public static final DeferredItem<EatTimeItem> LEMON_SLICE = ITEMS.register("lemon_slice", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(2,1.2F).alwaysEdible().build()),24));
    public static final DeferredItem<EatTimeItem> PEACH_SLICE = ITEMS.register("peach_slice", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(2,1.2F).alwaysEdible().build()),24));
    public static final DeferredItem<EatTimeItem> KIWI_SLICE = ITEMS.register("kiwi_slice", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(2,1.2F).alwaysEdible().build()),24));
    public static final DeferredItem<EatTimeItem> CHORUS_SLICE = ITEMS.register("chorus_slice", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(2,1.2F).alwaysEdible().build()),24));



    //============ 哈密瓜 ============//



    //============ 树苗/树根 ============//
    public static final DeferredItem<BlockItem> FRUIT_TREE_SAPLING = ITEMS.registerSimpleBlockItem("fruit_tree_sapling", FRUIT_TREE_SAPLING_BLOCK);
    public static final DeferredItem<BlockItem> FRUIT_TREE_ROOT = ITEMS.registerSimpleBlockItem("fruit_tree_root", FRUIT_TREE_ROOT_BLOCK);



    //============ 树叶 ============//
    public static final DeferredItem<BlockItem> ROSACEAE_LEAVES = ITEMS.registerSimpleBlockItem(ROSACEAE_LEAVES_BLOCK);
    public static final DeferredItem<BlockItem> RUTACEAE_LEAVES = ITEMS.registerSimpleBlockItem(RUTACEAE_LEAVES_BLOCK);
    public static final DeferredItem<BlockItem> PEACH_LEAVES = ITEMS.registerSimpleBlockItem(PEACH_LEAVES_BLOCK);
    public static final DeferredItem<BlockItem> APPLE_LEAVES = ITEMS.registerSimpleBlockItem(APPLE_LEAVES_BLOCK);
    public static final DeferredItem<BlockItem> PEAR_LEAVES = ITEMS.registerSimpleBlockItem(PEAR_LEAVES_BLOCK);
    public static final DeferredItem<BlockItem> ORANGE_LEAVES = ITEMS.registerSimpleBlockItem(ORANGE_LEAVES_BLOCK);
    public static final DeferredItem<BlockItem> LEMON_LEAVES = ITEMS.registerSimpleBlockItem(LEMON_LEAVES_BLOCK);
    public static final DeferredItem<BlockItem> PEACH_FRUIT_LEAVES = ITEMS.registerSimpleBlockItem(PEACH_FRUIT_LEAVES_BLOCK);




    //============ 蔷薇木及相关制品 ============//
    public static final DeferredItem<BlockItem> ROSACEAE_LOG = ITEMS.registerSimpleBlockItem(ROSACEAE_LOG_BLOCK);
    public static final DeferredItem<BlockItem> ROSACEAE_WOOD = ITEMS.registerSimpleBlockItem(ROSACEAE_WOOD_BLOCK);
    public static final DeferredItem<BlockItem> STRIPPED_ROSACEAE_LOG = ITEMS.registerSimpleBlockItem(STRIPPED_ROSACEAE_LOG_BLOCK);
    public static final DeferredItem<BlockItem> STRIPPED_ROSACEAE_WOOD = ITEMS.registerSimpleBlockItem(STRIPPED_ROSACEAE_WOOD_BLOCK);
    public static final DeferredItem<BlockItem> ROSACEAE_PLANKS = ITEMS.registerSimpleBlockItem(ROSACEAE_PLANKS_BLOCK);
    public static final DeferredItem<BlockItem> ROSACEAE_SLAB = ITEMS.registerSimpleBlockItem(ROSACEAE_SLAB_BLOCK);
    public static final DeferredItem<BlockItem> ROSACEAE_STAIRS = ITEMS.registerSimpleBlockItem(ROSACEAE_STAIRS_BLOCK);
    public static final DeferredItem<BlockItem> ROSACEAE_FENCE = ITEMS.registerSimpleBlockItem(ROSACEAE_FENCE_BLOCK);
    public static final DeferredItem<BlockItem> ROSACEAE_FENCE_GATE = ITEMS.registerSimpleBlockItem(ROSACEAE_FENCE_GATE_BLOCK);
    public static final DeferredItem<BlockItem> ROSACEAE_DOOR = ITEMS.registerSimpleBlockItem(ROSACEAE_DOOR_BLOCK);
    public static final DeferredItem<BlockItem> ROSACEAE_TRAPDOOR = ITEMS.registerSimpleBlockItem(ROSACEAE_TRAPDOOR_BLOCK);
    public static final DeferredItem<BlockItem> ROSACEAE_BUTTON = ITEMS.registerSimpleBlockItem(ROSACEAE_BUTTON_BLOCK);
    public static final DeferredItem<BlockItem> ROSACEAE_PRESSURE_PLATE = ITEMS.registerSimpleBlockItem(ROSACEAE_PRESSURE_PLATE_BLOCK);
    public static final DeferredItem<BlockItem> ROSACEAE_CHAIR = ITEMS.registerSimpleBlockItem(ROSACEAE_CHAIR_BLOCK);
    public static final DeferredItem<BlockItem> ROSACEAE_TABLE = ITEMS.registerSimpleBlockItem(ROSACEAE_TABLE_BLOCK);
    public static final DeferredItem<BlockItem> ROSACEAE_COOK_STOOL = ITEMS.registerSimpleBlockItem(ROSACEAE_COOK_STOOL_BLOCK);




    //============ 芸香树 ============//
    public static final DeferredItem<BlockItem> RUTACEAE_LOG = ITEMS.registerSimpleBlockItem(RUTACEAE_LOG_BLOCK);
    public static final DeferredItem<BlockItem> RUTACEAE_WOOD = ITEMS.registerSimpleBlockItem(RUTACEAE_WOOD_BLOCK);
    public static final DeferredItem<BlockItem> STRIPPED_RUTACEAE_LOG = ITEMS.registerSimpleBlockItem(STRIPPED_RUTACEAE_LOG_BLOCK);
    public static final DeferredItem<BlockItem> STRIPPED_RUTACEAE_WOOD = ITEMS.registerSimpleBlockItem(STRIPPED_RUTACEAE_WOOD_BLOCK);
    public static final DeferredItem<BlockItem> RUTACEAE_PLANKS = ITEMS.registerSimpleBlockItem(RUTACEAE_PLANKS_BLOCK);
    public static final DeferredItem<BlockItem> RUTACEAE_SLAB = ITEMS.registerSimpleBlockItem(RUTACEAE_SLAB_BLOCK);
    public static final DeferredItem<BlockItem> RUTACEAE_STAIRS = ITEMS.registerSimpleBlockItem(RUTACEAE_STAIRS_BLOCK);
    public static final DeferredItem<BlockItem> RUTACEAE_FENCE = ITEMS.registerSimpleBlockItem(RUTACEAE_FENCE_BLOCK);
    public static final DeferredItem<BlockItem> RUTACEAE_FENCE_GATE = ITEMS.registerSimpleBlockItem(RUTACEAE_FENCE_GATE_BLOCK);
    public static final DeferredItem<BlockItem> RUTACEAE_DOOR = ITEMS.registerSimpleBlockItem(RUTACEAE_DOOR_BLOCK);
    public static final DeferredItem<BlockItem> RUTACEAE_TRAPDOOR = ITEMS.registerSimpleBlockItem(RUTACEAE_TRAPDOOR_BLOCK);
    public static final DeferredItem<BlockItem> RUTACEAE_BUTTON = ITEMS.registerSimpleBlockItem(RUTACEAE_BUTTON_BLOCK);
    public static final DeferredItem<BlockItem> RUTACEAE_PRESSURE_PLATE = ITEMS.registerSimpleBlockItem(RUTACEAE_PRESSURE_PLATE_BLOCK);



    //============ 桃树 ============//
    public static final DeferredItem<BlockItem> PEACH_LOG = ITEMS.registerSimpleBlockItem(PEACH_LOG_BLOCK);
    public static final DeferredItem<BlockItem> PEACH_WOOD = ITEMS.registerSimpleBlockItem(PEACH_WOOD_BLOCK);
    public static final DeferredItem<BlockItem> STRIPPED_PEACH_LOG = ITEMS.registerSimpleBlockItem(STRIPPED_PEACH_LOG_BLOCK);
    public static final DeferredItem<BlockItem> STRIPPED_PEACH_WOOD = ITEMS.registerSimpleBlockItem(STRIPPED_PEACH_WOOD_BLOCK);
    public static final DeferredItem<BlockItem> PEACH_PLANKS = ITEMS.registerSimpleBlockItem(PEACH_PLANKS_BLOCK);
    public static final DeferredItem<BlockItem> PEACH_SLAB = ITEMS.registerSimpleBlockItem(PEACH_SLAB_BLOCK);
    public static final DeferredItem<BlockItem> PEACH_STAIRS = ITEMS.registerSimpleBlockItem(PEACH_STAIRS_BLOCK);
    public static final DeferredItem<BlockItem> PEACH_FENCE = ITEMS.registerSimpleBlockItem(PEACH_FENCE_BLOCK);
    public static final DeferredItem<BlockItem> PEACH_FENCE_GATE = ITEMS.registerSimpleBlockItem(PEACH_FENCE_GATE_BLOCK);
    public static final DeferredItem<BlockItem> PEACH_DOOR = ITEMS.registerSimpleBlockItem(PEACH_DOOR_BLOCK);
    public static final DeferredItem<BlockItem> PEACH_TRAPDOOR = ITEMS.registerSimpleBlockItem(PEACH_TRAPDOOR_BLOCK);
    public static final DeferredItem<BlockItem> PEACH_BUTTON = ITEMS.registerSimpleBlockItem(PEACH_BUTTON_BLOCK);
    public static final DeferredItem<BlockItem> PEACH_PRESSURE_PLATE = ITEMS.registerSimpleBlockItem(PEACH_PRESSURE_PLATE_BLOCK);



    //============ 沃土 ============//
    public static final DeferredItem<BlockItem> RICH_SOIL = ITEMS.registerSimpleBlockItem(RICH_SOIL_BLOCK);
    public static final DeferredItem<BlockItem> RICH_SOIL_FARMLAND = ITEMS.registerSimpleBlockItem(RICH_SOIL_FARMLAND_BLOCK);



    //============ 桶 ============//
    public static final DeferredItem<JuiceBucketItem> APPLE_BUCKET = ITEMS.register("apple_bucket",
            () -> new JuiceBucketItem(FluidRegister.APPLE_JUICE));
    public static final DeferredItem<JuiceBucketItem> CHORUS_BUCKET = ITEMS.register("chorus_bucket",
            () -> new JuiceBucketItem(FluidRegister.CHORUS_JUICE));
    public static final DeferredItem<JuiceBucketItem> STRAWBERRY_BUCKET = ITEMS.register("strawberry_bucket",
            () -> new JuiceBucketItem(FluidRegister.STRAWBERRY_JUICE));
    public static final DeferredItem<JuiceBucketItem> ORANGE_BUCKET = ITEMS.register("orange_bucket",
            () -> new JuiceBucketItem(FluidRegister.ORANGE_JUICE));
    public static final DeferredItem<JuiceBucketItem> KIWI_BUCKET = ITEMS.register("kiwi_bucket",
            () -> new JuiceBucketItem(FluidRegister.KIWI_JUICE));
    public static final DeferredItem<JuiceBucketItem> BLUEBERRY_BUCKET = ITEMS.register("blueberry_bucket",
            () -> new JuiceBucketItem(FluidRegister.BLUEBERRY_JUICE));
    public static final DeferredItem<JuiceBucketItem> LEMON_BUCKET = ITEMS.register("lemon_bucket",
            () -> new JuiceBucketItem(FluidRegister.LEMON_JUICE));
    public static final DeferredItem<JuiceBucketItem> MELON_BUCKET = ITEMS.register("melon_bucket",
            () -> new JuiceBucketItem(FluidRegister.MELON_JUICE));



    //============ 巧克力 ============//
    public static final DeferredItem<Item> CHOCOLATE = ITEMS.registerSimpleItem("chocolate", new Item.Properties().food(
            buildFoodValue(6,6).alwaysEdible().build()));
    public static final DeferredItem<BlockItem> CHOCOLATE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem(CHOCOLATE_BLOCK);



    //============ 蛋糕 ============//
    public static final DeferredItem<Item> CAKE_BASE = ITEMS.register("cake_base", () -> new CakeBaseItem(new Item.Properties()));
    public static final DeferredItem<BlockItem> STRAWBERRY_CAKE = ITEMS.registerSimpleBlockItem("strawberry_cake", STRAWBERRY_CAKE_BLOCK);
    public static final DeferredItem<BlockItem> ORANGE_CAKE = ITEMS.registerSimpleBlockItem("orange_cake", ORANGE_CAKE_BLOCK);
    public static final DeferredItem<BlockItem> KIWI_CAKE = ITEMS.registerSimpleBlockItem("kiwi_cake", KIWI_CAKE_BLOCK);
    public static final DeferredItem<BlockItem> BLUEBERRY_CAKE = ITEMS.registerSimpleBlockItem("blueberry_cake", BLUEBERRY_CAKE_BLOCK);
    public static final DeferredItem<BlockItem> SWEET_BERRY_CAKE = ITEMS.registerSimpleBlockItem("sweet_berry_cake", SWEET_BERRY_CAKE_BLOCK);
    public static final DeferredItem<BlockItem> GLOW_BERRY_CAKE = ITEMS.registerSimpleBlockItem("glow_berry_cake", GLOW_BERRY_CAKE_BLOCK);
    public static final DeferredItem<BlockItem> GRAPE_CAKE = ITEMS.registerSimpleBlockItem("grape_cake", GRAPE_CAKE_BLOCK);
    public static final DeferredItem<BlockItem> CHOCOLATE_CAKE = ITEMS.registerSimpleBlockItem("chocolate_cake", CHOCOLATE_CAKE_BLOCK);
    public static final DeferredItem<BlockItem> LEMON_CAKE = ITEMS.registerSimpleBlockItem("lemon_cake", LEMON_CAKE_BLOCK);
    public static final DeferredItem<BlockItem> WATERMELON_CAKE = ITEMS.registerSimpleBlockItem("watermelon_cake", WATERMELON_CAKE_BLOCK);
    public static final DeferredItem<BlockItem> CHORUS_CAKE = ITEMS.registerSimpleBlockItem("chorus_cake", CHORUS_CAKE_BLOCK);
    public static final DeferredItem<BlockItem> GOLD_GRAPE_CAKE = ITEMS.registerSimpleBlockItem("gold_grape_cake", GOLD_GRAPE_CAKE_BLOCK);
    public static final DeferredItem<BlockItem> GREEN_GRAPE_CAKE = ITEMS.registerSimpleBlockItem("green_grape_cake", GREEN_GRAPE_CAKE_BLOCK);
    public static final DeferredItem<BlockItem> ICE_GRAPE_CAKE = ITEMS.registerSimpleBlockItem("ice_grape_cake", ICE_GRAPE_CAKE_BLOCK);
    public static final DeferredItem<BlockItem> APPLE_CAKE = ITEMS.registerSimpleBlockItem("apple_cake", APPLE_CAKE_BLOCK);




    //============ 蛋糕切片 ============//
    public static final DeferredItem<EatTimeItem> CAKE_SLICE = ITEMS.register("cake_slice", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(2,0.4f).build()),24));
    public static final DeferredItem<EatTimeItem> STRAWBERRY_CAKE_SLICE = ITEMS.register("strawberry_cake_slice", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(4,3f).effect(buildEffect(HIT_RECOVER_EFFECT,120,1),1).build()),24));
    public static final DeferredItem<EatTimeItem> ORANGE_CAKE_SLICE = ITEMS.register("orange_cake_slice", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(4,3f).effect(buildEffect(HIT_RECOVER_EFFECT,120,1),1).build()),24));
    public static final DeferredItem<EatTimeItem> KIWI_CAKE_SLICE = ITEMS.register("kiwi_cake_slice", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(4,3f).effect(buildEffect(HIT_RECOVER_EFFECT,120,1),1).build()),24));
    public static final DeferredItem<EatTimeItem> BLUEBERRY_CAKE_SLICE = ITEMS.register("blueberry_cake_slice", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(4,3f).effect(buildEffect(HIT_RECOVER_EFFECT,120,1),1).build()),24));
    public static final DeferredItem<EatTimeItem> SWEET_BERRY_CAKE_SLICE = ITEMS.register("sweet_berry_cake_slice", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(4,3f).effect(buildEffect(HIT_RECOVER_EFFECT,120,1),1).build()),24));
    public static final DeferredItem<EatTimeItem> GLOW_BERRY_CAKE_SLICE = ITEMS.register("glow_berry_cake_slice", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(4,3f).effect(buildEffect(HIT_RECOVER_EFFECT,120,1),1).build()),24));
    public static final DeferredItem<EatTimeItem> GRAPE_CAKE_SLICE = ITEMS.register("grape_cake_slice", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(4,3f).effect(buildEffect(HIT_RECOVER_EFFECT,120,1),1).build()),24));
    public static final DeferredItem<EatTimeItem> CHOCOLATE_CAKE_SLICE = ITEMS.register("chocolate_cake_slice", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(4,3f).effect(buildEffect(HIT_RECOVER_EFFECT,120,1),1).build()),24));
    public static final DeferredItem<EatTimeItem> LEMON_CAKE_SLICE = ITEMS.register("lemon_cake_slice", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(4,3f).effect(buildEffect(HIT_RECOVER_EFFECT,120,1),1).build()),24));
    public static final DeferredItem<EatTimeItem> WATERMELON_CAKE_SLICE = ITEMS.register("watermelon_cake_slice", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(4,3f).effect(buildEffect(HIT_RECOVER_EFFECT,120,1),1).build()),24));
    public static final DeferredItem<EatTimeItem> CHORUS_CAKE_SLICE = ITEMS.register("chorus_cake_slice", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(4,3f).effect(buildEffect(HIT_RECOVER_EFFECT,120,1),1).build()),24));
    public static final DeferredItem<EatTimeItem> GOLD_GRAPE_CAKE_SLICE = ITEMS.register("gold_grape_cake_slice", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(4,3f).effect(buildEffect(HIT_RECOVER_EFFECT,120,1),1).build()),24));
    public static final DeferredItem<EatTimeItem> GREEN_GRAPE_CAKE_SLICE = ITEMS.register("green_grape_cake_slice", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(4,3f).effect(buildEffect(HIT_RECOVER_EFFECT,120,1),1).build()),24));
    public static final DeferredItem<EatTimeItem> ICE_GRAPE_CAKE_SLICE = ITEMS.register("ice_grape_cake_slice", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(4,3f).effect(buildEffect(HIT_RECOVER_EFFECT,120,1),1).build()),24));
    public static final DeferredItem<EatTimeItem> APPLE_CAKE_SLICE = ITEMS.register("apple_cake_slice", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(4,3f).effect(buildEffect(HIT_RECOVER_EFFECT,120,1),1).build()),24));



    //============ 饼干 ============//
    public static final DeferredItem<EatTimeItem> SWEET_BERRY_COOKIE = ITEMS.register("sweet_berry_cookie", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(4,3f).effect(buildEffect(HIT_RECOVER_EFFECT,120,1),1).build()),16));

    public static final DeferredItem<EatTimeItem> GLOW_BERRY_COOKIE = ITEMS.register("glow_berry_cookie", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(4,3f).effect(buildEffect(HIT_RECOVER_EFFECT,120,1),1).build()),16));

    public static final DeferredItem<EatTimeItem> BLUEBERRY_COOKIE = ITEMS.register("blueberry_cookie", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(4,3f).effect(buildEffect(HIT_RECOVER_EFFECT,120,1),1).build()),16));

    public static final DeferredItem<EatTimeItem> CHOCOLATE_COOKIE = ITEMS.register("chocolate_cookie", () -> new EatTimeItem(new Item.Properties().food(
            buildFoodValue(4,3f).effect(buildEffect(HIT_RECOVER_EFFECT,120,1),1).build()),16));




    //============ 酒 ============//
    public static final DeferredItem<Item> APPLE_DISTILLED_SPIRIT = ITEMS.register("apple_distilled_spirit",
            () -> new DrinkBlockItem(APPLE_DISTILLED_SPIRIT_BLOCK.get()));
    public static final DeferredItem<Item> NANGUO_PEAR_BAIJIU = ITEMS.register("nanguo_pear_baijiu",
            () -> new DrinkBlockItem(NANGUO_PEAR_BAIJIU_BLOCK.get()));
    public static final DeferredItem<Item> SPARKLING_SWEET_ORANGE = ITEMS.register("sparkling_sweet_orange",
            () -> new DrinkBlockItem(SPARKLING_SWEET_ORANGE_BLOCK.get()));
    public static final DeferredItem<Item> LEMON_LIQUEUR = ITEMS.register("lemon_liqueur",
            () -> new DrinkBlockItem(LEMON_LIQUEUR_BLOCK.get()));
    public static final DeferredItem<Item> PEACH_BLOSSOM_WINE = ITEMS.register("peach_blossom_wine",
            () -> new DrinkBlockItem(PEACH_BLOSSOM_WINE_BLOCK.get()));
    public static final DeferredItem<Item> TRACY = ITEMS.register("tracy",
            () -> new DrinkBlockItem(TRACY_BLOCK.get()));
    public static final DeferredItem<Item> BLUE_STAR_MORNING_MIST = ITEMS.register("blue_star_morning_mist",
            () -> new DrinkBlockItem(BLUE_STAR_MORNING_MIST_BLOCK.get()));
    public static final DeferredItem<Item> BERRY_FREE = ITEMS.register("berry_free",
            () -> new DrinkBlockItem(BERRY_FREE_BLOCK.get()));
    public static final DeferredItem<Item> VIOLET = ITEMS.register("violet",
            () -> new DrinkBlockItem(VIOLET_BLOCK.get()));



    //============ 瓜 ============//
    public static final DeferredItem<BlockItem> EMPTY_MELON = ITEMS.register("empty_melon", () -> new EmptyMelonItem(EMPTY_MELON_BLOCK.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OPEN_MELON = ITEMS.registerSimpleBlockItem("open_melon", OPEN_MELON_BLOCK);
    public static final DeferredItem<BlockItem> FRUIT_MELON = ITEMS.registerSimpleBlockItem("juice_melon", JUICE_MELON_BLOCK);



    //============ 未完成的蛋糕（机械动力联动） ============//
    public static final DeferredItem<Item> INCOMPLETE_APPLE_CAKE = ITEMS.register("incomplete_apple_cake", () -> new CakeBaseItem(new Item.Properties().stacksTo(1)));

    public static final DeferredItem<Item> INCOMPLETE_STRAWBERRY_CAKE = ITEMS.register("incomplete_strawberry_cake", () -> new CakeBaseItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> INCOMPLETE_ORANGE_CAKE = ITEMS.register("incomplete_orange_cake", () -> new CakeBaseItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> INCOMPLETE_KIWI_CAKE = ITEMS.register("incomplete_kiwi_cake", () -> new CakeBaseItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> INCOMPLETE_BLUEBERRY_CAKE = ITEMS.register("incomplete_blueberry_cake", () -> new CakeBaseItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> INCOMPLETE_SWEET_BERRY_CAKE = ITEMS.register("incomplete_sweet_berry_cake", () -> new CakeBaseItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> INCOMPLETE_GLOW_BERRY_CAKE = ITEMS.register("incomplete_glow_berry_cake", () -> new CakeBaseItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> INCOMPLETE_GRAPE_CAKE = ITEMS.register("incomplete_grape_cake", () -> new CakeBaseItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> INCOMPLETE_LEMON_CAKE = ITEMS.register("incomplete_lemon_cake", () -> new CakeBaseItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> INCOMPLETE_WATERMELON_CAKE = ITEMS.register("incomplete_watermelon_cake", () -> new CakeBaseItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> INCOMPLETE_CHORUS_CAKE = ITEMS.register("incomplete_chorus_cake", () -> new CakeBaseItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> INCOMPLETE_GOLD_GRAPE_CAKE = ITEMS.register("incomplete_gold_grape_cake", () -> new CakeBaseItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> INCOMPLETE_GREEN_GRAPE_CAKE = ITEMS.register("incomplete_green_grape_cake", () -> new CakeBaseItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> INCOMPLETE_ICE_GRAPE_CAKE = ITEMS.register("incomplete_ice_grape_cake", () -> new CakeBaseItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> INCOMPLETE_MATCHA_CAKE = ITEMS.register("incomplete_matcha_cake", () -> new CakeBaseItem(new Item.Properties().stacksTo(1)));



    //============ 其他 ============//




    //============ 食物效果构建 ============//
    public static FoodProperties.Builder buildFoodValue(int nutrition, float saturation) {
        return new FoodProperties.Builder()
                .nutrition(nutrition)
                .saturationModifier(saturation / 2 / (float) nutrition);
    }

    public static Supplier<MobEffectInstance> buildEffect(Holder<MobEffect> effect, int time, int level) {
        return () -> new MobEffectInstance(effect, time * 20, level - 1);
    }
}
