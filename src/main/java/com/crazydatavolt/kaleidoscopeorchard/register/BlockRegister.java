package com.crazydatavolt.kaleidoscopeorchard.register;

import com.crazydatavolt.kaleidoscopeorchard.KaleidoscopeOrchard;
import com.crazydatavolt.kaleidoscopeorchard.block.*;
import com.crazydatavolt.kaleidoscopeorchard.init.OrchardTreeGrower;
import com.crazydatavolt.kaleidoscopeorchard.init.OrchardWoodType;
import com.github.ysbbbbbb.kaleidoscopecookery.block.decoration.ChairBlock;
import com.github.ysbbbbbb.kaleidoscopecookery.block.decoration.CookStoolBlock;
import com.github.ysbbbbbb.kaleidoscopecookery.block.decoration.TableBlock;
import com.github.ysbbbbbb.kaleidoscopetavern.block.brew.DrinkBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import static com.crazydatavolt.kaleidoscopeorchard.register.ItemRegister.*;

public class BlockRegister {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(KaleidoscopeOrchard.MODID);
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, KaleidoscopeOrchard.MODID);



    //============ 树苗 ============//
    public static final DeferredBlock<Block> FRUIT_TREE_SAPLING_BLOCK = BLOCKS.registerBlock(
            "fruit_tree_sapling",
            properties -> new FruitTreeSaplingBlock(OrchardTreeGrower.APPLE_TREE_GROWER)
    );
    public static final DeferredBlock<Block> PEAR_SAPLING_BLOCK = BLOCKS.registerBlock(
            "pear_sapling",
            properties -> new FruitSaplingBlock(OrchardTreeGrower.ORANGE_TREE_GROWER)
    );
    public static final DeferredBlock<Block> ORANGE_SAPLING_BLOCK = BLOCKS.registerBlock(
            "orange_sapling",
            properties -> new FruitSaplingBlock(OrchardTreeGrower.ORANGE_TREE_GROWER)
    );
    public static final DeferredBlock<Block> LEMON_SAPLING_BLOCK = BLOCKS.registerBlock(
            "lemon_sapling",
            properties -> new FruitSaplingBlock(OrchardTreeGrower.LEMON_TREE_GROWER)
    );
    public static final DeferredBlock<Block> PEACH_SAPLING_BLOCK = BLOCKS.registerBlock(
            "peach_sapling",
            properties -> new FruitSaplingBlock(OrchardTreeGrower.ORANGE_TREE_GROWER)
    );



    //============ 树叶 ============//
    public static final DeferredBlock<Block> ROSACEAE_LEAVES_BLOCK = BLOCKS.registerBlock(
            "rosaceae_leaves", properties -> new FruitTreeLeavesBlock()
    );
    public static final DeferredBlock<Block> RUTACEAE_LEAVES_BLOCK = BLOCKS.registerBlock(
            "rutaceae_leaves", properties -> new FruitTreeLeavesBlock()
    );
    public static final DeferredBlock<Block> PEACH_LEAVES_BLOCK = BLOCKS.registerBlock(
            "peach_normal_leaves", properties -> new FruitTreeLeavesBlock()
    );
    public static final DeferredBlock<Block> APPLE_LEAVES_BLOCK = BLOCKS.registerBlock(
            "apple_leaves", properties -> new FruitLeavesBlock(() -> Items.APPLE)
    );
    public static final DeferredBlock<Block> PEAR_LEAVES_BLOCK = BLOCKS.registerBlock(
            "pear_leaves", properties -> new FruitLeavesBlock(PEAR)
    );
    public static final DeferredBlock<Block> ORANGE_LEAVES_BLOCK = BLOCKS.registerBlock(
            "orange_leaves", properties -> new FruitLeavesBlock(ORANGE)
    );
    public static final DeferredBlock<Block> LEMON_LEAVES_BLOCK = BLOCKS.registerBlock(
            "lemon_leaves", properties -> new FruitLeavesBlock(LEMON)
    );
    public static final DeferredBlock<Block> PEACH_FRUIT_LEAVES_BLOCK = BLOCKS.registerBlock(
            "peach_fruit_leaves", properties -> new FruitLeavesBlock(PEACH)
    );



    //============ 树根 ============//
    public static final DeferredBlock<Block> FRUIT_TREE_ROOT_BLOCK = BLOCKS.registerBlock(
            "fruit_tree_root",
            properties -> new FruitTreeRootBlock()
    );



    //============ 蔷薇木及其相关木制品 ============//
    public static final DeferredBlock<FruitTreeLogBlock> ROSACEAE_LOG_BLOCK = BLOCKS.register(
            "rosaceae_log",
            () -> new FruitTreeLogBlock(MapColor.COLOR_RED)
    );
    public static final DeferredBlock<FruitTreeLogBlock> ROSACEAE_WOOD_BLOCK = BLOCKS.register(
            "rosaceae_wood",
            () -> new FruitTreeLogBlock(MapColor.COLOR_RED)
    );
    public static final DeferredBlock<FruitTreeLogBlock> STRIPPED_ROSACEAE_LOG_BLOCK = BLOCKS.register(
            "stripped_rosaceae_log",
            () -> new FruitTreeLogBlock(MapColor.COLOR_RED)
    );
    public static final DeferredBlock<FruitTreeLogBlock> STRIPPED_ROSACEAE_WOOD_BLOCK = BLOCKS.register(
            "stripped_rosaceae_wood",
            () -> new FruitTreeLogBlock(MapColor.COLOR_RED)
    );
    public static final DeferredBlock<Block> ROSACEAE_PLANKS_BLOCK = BLOCKS.register(
            "rosaceae_planks",
            () -> new Block(planksProperties(MapColor.COLOR_RED))
    );
    public static final DeferredBlock<SlabBlock> ROSACEAE_SLAB_BLOCK = BLOCKS.register(
            "rosaceae_slab",
            () -> new SlabBlock(slabProperties(MapColor.COLOR_RED))
    );
    public static final DeferredBlock<StairBlock> ROSACEAE_STAIRS_BLOCK = BLOCKS.register(
            "rosaceae_stairs",
            () -> new StairBlock(
                    ROSACEAE_PLANKS_BLOCK.get().defaultBlockState(),
                    planksProperties(MapColor.COLOR_RED)
            )
    );
    public static final DeferredBlock<FenceBlock> ROSACEAE_FENCE_BLOCK = BLOCKS.register(
            "rosaceae_fence",
            () -> new FenceBlock(planksProperties(MapColor.COLOR_RED))
    );
    public static final DeferredBlock<FenceGateBlock> ROSACEAE_FENCE_GATE_BLOCK = BLOCKS.register(
            "rosaceae_fence_gate",
            () -> new FenceGateBlock(OrchardWoodType.ROSACEAE, planksProperties(MapColor.COLOR_RED))
    );
    public static final DeferredBlock<DoorBlock> ROSACEAE_DOOR_BLOCK = BLOCKS.register(
            "rosaceae_door",
            () -> new DoorBlock(OrchardWoodType.ROSACEAE_SET, planksProperties(MapColor.COLOR_RED).noOcclusion())
    );
    public static final DeferredBlock<TrapDoorBlock> ROSACEAE_TRAPDOOR_BLOCK = BLOCKS.register(
            "rosaceae_trapdoor",
            () -> new TrapDoorBlock(OrchardWoodType.ROSACEAE_SET, planksProperties(MapColor.COLOR_RED).noOcclusion())
    );
    public static final DeferredBlock<ButtonBlock> ROSACEAE_BUTTON_BLOCK = BLOCKS.register(
            "rosaceae_button",
            () -> new ButtonBlock(OrchardWoodType.ROSACEAE_SET, 30, planksProperties(MapColor.COLOR_RED).noCollission())
    );
    public static final DeferredBlock<PressurePlateBlock> ROSACEAE_PRESSURE_PLATE_BLOCK = BLOCKS.register(
            "rosaceae_pressure_plate",
            () -> new PressurePlateBlock(OrchardWoodType.ROSACEAE_SET, planksProperties(MapColor.COLOR_RED))
    );
    public static final DeferredBlock<ChairBlock> ROSACEAE_CHAIR_BLOCK = BLOCKS.register("rosaceae_chair", ChairBlock::new);
    public static final DeferredBlock<TableBlock> ROSACEAE_TABLE_BLOCK = BLOCKS.register("rosaceae_table", TableBlock::new);
    public static final DeferredBlock<CookStoolBlock> ROSACEAE_COOK_STOOL_BLOCK = BLOCKS.register("rosaceae_cook_stool", CookStoolBlock::new);



    //============ 芸香木及其相关木制品 ============//
    public static final DeferredBlock<FruitTreeLogBlock> RUTACEAE_LOG_BLOCK = BLOCKS.register(
            "rutaceae_log",
            () -> new FruitTreeLogBlock(MapColor.COLOR_YELLOW)
    );
    public static final DeferredBlock<FruitTreeLogBlock> RUTACEAE_WOOD_BLOCK = BLOCKS.register(
            "rutaceae_wood",
            () -> new FruitTreeLogBlock(MapColor.COLOR_YELLOW)
    );
    public static final DeferredBlock<FruitTreeLogBlock> STRIPPED_RUTACEAE_LOG_BLOCK = BLOCKS.register(
            "stripped_rutaceae_log",
            () -> new FruitTreeLogBlock(MapColor.COLOR_YELLOW)
    );
    public static final DeferredBlock<FruitTreeLogBlock> STRIPPED_RUTACEAE_WOOD_BLOCK = BLOCKS.register(
            "stripped_rutaceae_wood",
            () -> new FruitTreeLogBlock(MapColor.COLOR_YELLOW)
    );
    public static final DeferredBlock<Block> RUTACEAE_PLANKS_BLOCK = BLOCKS.register(
            "rutaceae_planks",
            () -> new Block(planksProperties(MapColor.COLOR_YELLOW))
    );
    public static final DeferredBlock<SlabBlock> RUTACEAE_SLAB_BLOCK = BLOCKS.register(
            "rutaceae_slab",
            () -> new SlabBlock(slabProperties(MapColor.COLOR_YELLOW))
    );
    public static final DeferredBlock<StairBlock> RUTACEAE_STAIRS_BLOCK = BLOCKS.register(
            "rutaceae_stairs",
            () -> new StairBlock(
                    RUTACEAE_PLANKS_BLOCK.get().defaultBlockState(),
                    planksProperties(MapColor.COLOR_YELLOW)
            )
    );
    public static final DeferredBlock<FenceBlock> RUTACEAE_FENCE_BLOCK = BLOCKS.register(
            "rutaceae_fence",
            () -> new FenceBlock(planksProperties(MapColor.COLOR_YELLOW))
    );
    public static final DeferredBlock<FenceGateBlock> RUTACEAE_FENCE_GATE_BLOCK = BLOCKS.register(
            "rutaceae_fence_gate",
            () -> new FenceGateBlock(OrchardWoodType.RUTACEAE, planksProperties(MapColor.COLOR_YELLOW))
    );
    public static final DeferredBlock<DoorBlock> RUTACEAE_DOOR_BLOCK = BLOCKS.register(
            "rutaceae_door",
            () -> new DoorBlock(OrchardWoodType.RUTACEAE_SET, planksProperties(MapColor.COLOR_YELLOW).noOcclusion())
    );
    public static final DeferredBlock<TrapDoorBlock> RUTACEAE_TRAPDOOR_BLOCK = BLOCKS.register(
            "rutaceae_trapdoor",
            () -> new TrapDoorBlock(OrchardWoodType.RUTACEAE_SET, planksProperties(MapColor.COLOR_YELLOW).noOcclusion())
    );
    public static final DeferredBlock<ButtonBlock> RUTACEAE_BUTTON_BLOCK = BLOCKS.register(
            "rutaceae_button",
            () -> new ButtonBlock(OrchardWoodType.RUTACEAE_SET, 30, planksProperties(MapColor.COLOR_YELLOW).noCollission())
    );
    public static final DeferredBlock<PressurePlateBlock> RUTACEAE_PRESSURE_PLATE_BLOCK = BLOCKS.register(
            "rutaceae_pressure_plate",
            () -> new PressurePlateBlock(OrchardWoodType.RUTACEAE_SET, planksProperties(MapColor.COLOR_YELLOW))
    );



    //============ 桃树及其相关木制品 ============//
    public static final DeferredBlock<FruitTreeLogBlock> PEACH_LOG_BLOCK = BLOCKS.register(
            "peach_log",
            () -> new FruitTreeLogBlock(MapColor.COLOR_PINK)
    );
    public static final DeferredBlock<FruitTreeLogBlock> PEACH_WOOD_BLOCK = BLOCKS.register(
            "peach_wood",
            () -> new FruitTreeLogBlock(MapColor.COLOR_PINK)
    );
    public static final DeferredBlock<FruitTreeLogBlock> STRIPPED_PEACH_LOG_BLOCK = BLOCKS.register(
            "stripped_peach_log",
            () -> new FruitTreeLogBlock(MapColor.COLOR_PINK)
    );
    public static final DeferredBlock<FruitTreeLogBlock> STRIPPED_PEACH_WOOD_BLOCK = BLOCKS.register(
            "stripped_peach_wood",
            () -> new FruitTreeLogBlock(MapColor.COLOR_PINK)
    );
    public static final DeferredBlock<Block> PEACH_PLANKS_BLOCK = BLOCKS.register(
            "peach_planks",
            () -> new Block(planksProperties(MapColor.COLOR_ORANGE))
    );
    public static final DeferredBlock<SlabBlock> PEACH_SLAB_BLOCK = BLOCKS.register(
            "peach_slab",
            () -> new SlabBlock(slabProperties(MapColor.COLOR_ORANGE))
    );
    public static final DeferredBlock<StairBlock> PEACH_STAIRS_BLOCK = BLOCKS.register(
            "peach_stairs",
            () -> new StairBlock(
                    PEACH_PLANKS_BLOCK.get().defaultBlockState(),
                    planksProperties(MapColor.COLOR_ORANGE)
            )
    );
    public static final DeferredBlock<FenceBlock> PEACH_FENCE_BLOCK = BLOCKS.register(
            "peach_fence",
            () -> new FenceBlock(planksProperties(MapColor.COLOR_ORANGE))
    );
    public static final DeferredBlock<FenceGateBlock> PEACH_FENCE_GATE_BLOCK = BLOCKS.register(
            "peach_fence_gate",
            () -> new FenceGateBlock(OrchardWoodType.PEACH, planksProperties(MapColor.COLOR_ORANGE))
    );
    public static final DeferredBlock<DoorBlock> PEACH_DOOR_BLOCK = BLOCKS.register(
            "peach_door",
            () -> new DoorBlock(OrchardWoodType.PEACH_SET, planksProperties(MapColor.COLOR_ORANGE).noOcclusion())
    );
    public static final DeferredBlock<TrapDoorBlock> PEACH_TRAPDOOR_BLOCK = BLOCKS.register(
            "peach_trapdoor",
            () -> new TrapDoorBlock(OrchardWoodType.PEACH_SET, planksProperties(MapColor.COLOR_ORANGE).noOcclusion())
    );
    public static final DeferredBlock<ButtonBlock> PEACH_BUTTON_BLOCK = BLOCKS.register(
            "peach_button",
            () -> new ButtonBlock(OrchardWoodType.PEACH_SET, 30, planksProperties(MapColor.COLOR_ORANGE).noCollission())
    );
    public static final DeferredBlock<PressurePlateBlock> PEACH_PRESSURE_PLATE_BLOCK = BLOCKS.register(
            "peach_pressure_plate",
            () -> new PressurePlateBlock(OrchardWoodType.PEACH_SET, planksProperties(MapColor.COLOR_ORANGE))
    );



    //============ 沃土 ============//
    public static final DeferredBlock<Block> RICH_SOIL_BLOCK = BLOCKS.registerBlock(
            "rich_soil", properties -> new RichSoilBlock()
    );
    public static final DeferredBlock<Block> RICH_SOIL_FARMLAND_BLOCK = BLOCKS.registerBlock(
            "rich_soil_farmland", properties -> new RichSoilFarmBlock()
    );
    public static final DeferredBlock<DirtComposterBlock> DIRT_COMPOSTER_BLOCK =
            BLOCKS.register("dirt_composter", DirtComposterBlock::new);



    //============ 植株 ============//
    public static final DeferredBlock<Block> STRAWBERRY_PLANT_BLOCK = BLOCKS.registerBlock(
            "strawberry_plant", properties -> new StrawberryPlantBlock()
    );

    public static final DeferredBlock<Block> BLUEBERRY_BUSH_BLOCK = BLOCKS.registerBlock(
            "blueberry_bush", properties -> new BlueBerryBushBlock()
    );
    public static final DeferredBlock<Block> GLOW_BERRIES_CROP = BLOCKS.register("glow_berries_crop", GlowBerriesCropBlock::new);
    public static final DeferredBlock<Block> CAVE_VINE_TRELLIS = BLOCKS.register("cave_vine_trellis", CaveVineTrellisBlock::new);
    public static final DeferredBlock<Block> KIWI_CROP = BLOCKS.register("kiwi_crop", KiwiCropBlock::new);
    public static final DeferredBlock<Block> KIWI_TRELLIS = BLOCKS.register("kiwi_trellis", KiwiTrellisBlock::new);




    //============ 蛋糕 ============//
    public static final DeferredBlock<Block> APPLE_CAKE_BLOCK = BLOCKS.registerBlock(
            "apple_cake",
            properties -> new RoundCakeBlock(ItemRegister.APPLE_CAKE_SLICE)
    );
    public static final DeferredBlock<Block> PEAR_CAKE_BLOCK = BLOCKS.registerBlock(
            "pear_cake",
            properties -> new RoundCakeBlock(ItemRegister.ICE_GRAPE_CAKE_SLICE)
    );
    public static final DeferredBlock<Block> ORANGE_CAKE_BLOCK = BLOCKS.registerBlock(
            "orange_cake",
            properties -> new RoundCakeBlock(ORANGE_CAKE_SLICE)
    );
    public static final DeferredBlock<Block> LEMON_CAKE_BLOCK = BLOCKS.registerBlock(
            "lemon_cake",
            properties -> new RoundCakeBlock(LEMON_CAKE_SLICE)
    );
    public static final DeferredBlock<Block> PEACH_CAKE_BLOCK = BLOCKS.registerBlock(
            "peach_cake",
            properties -> new RoundCakeBlock(ItemRegister.ICE_GRAPE_CAKE_SLICE)
    );
    public static final DeferredBlock<Block> KIWI_CAKE_BLOCK = BLOCKS.registerBlock(
            "kiwi_cake",
            properties -> new RoundCakeBlock(KIWI_CAKE_SLICE)
    );

    public static final DeferredBlock<Block> BLUEBERRY_CAKE_BLOCK = BLOCKS.registerBlock(
            "blueberry_cake",
            properties -> new RoundCakeBlock(BLUEBERRY_CAKE_SLICE)
    );
    public static final DeferredBlock<Block> STRAWBERRY_CAKE_BLOCK = BLOCKS.registerBlock(
            "strawberry_cake",
            properties -> new RoundCakeBlock(STRAWBERRY_CAKE_SLICE)
    );
    public static final DeferredBlock<Block> SWEET_BERRY_CAKE_BLOCK = BLOCKS.registerBlock(
            "sweet_berry_cake",
            properties -> new RoundCakeBlock(SWEET_BERRY_CAKE_SLICE)
    );
    public static final DeferredBlock<Block> GLOW_BERRY_CAKE_BLOCK = BLOCKS.registerBlock(
            "glow_berry_cake",
            properties -> new RoundCakeBlock(GLOW_BERRY_CAKE_SLICE) {
                @Override public int getLightEmission(BlockState state, BlockGetter level, BlockPos pos) { return 14; }
            }
    );
    public static final DeferredBlock<Block> WATERMELON_CAKE_BLOCK = BLOCKS.registerBlock(
            "watermelon_cake",
            properties -> new RoundCakeBlock(WATERMELON_CAKE_SLICE)
    );
    public static final DeferredBlock<Block> GRAPE_CAKE_BLOCK = BLOCKS.registerBlock(
            "grape_cake",
            properties -> new RoundCakeBlock(GRAPE_CAKE_SLICE)
    );
    public static final DeferredBlock<Block> GOLD_GRAPE_CAKE_BLOCK = BLOCKS.registerBlock(
            "gold_grape_cake",
            properties -> new RoundCakeBlock(ItemRegister.GOLD_GRAPE_CAKE_SLICE)
    );
    public static final DeferredBlock<Block> GREEN_GRAPE_CAKE_BLOCK = BLOCKS.registerBlock(
            "green_grape_cake",
            properties -> new RoundCakeBlock(ItemRegister.GREEN_GRAPE_CAKE_SLICE)
    );
    public static final DeferredBlock<Block> ICE_GRAPE_CAKE_BLOCK = BLOCKS.registerBlock(
            "ice_grape_cake",
            properties -> new RoundCakeBlock(ItemRegister.ICE_GRAPE_CAKE_SLICE)
    );
    public static final DeferredBlock<Block> CHOCOLATE_CAKE_BLOCK = BLOCKS.registerBlock(
            "chocolate_cake",
            properties -> new RoundCakeBlock(CHOCOLATE_CAKE_SLICE)
    );
    public static final DeferredBlock<Block> CHORUS_CAKE_BLOCK = BLOCKS.registerBlock(
            "chorus_cake",
            properties -> new RoundCakeBlock(CHORUS_CAKE_SLICE)
    );



    //============ 巧克力 ============//
    public static final DeferredBlock<Block> CHOCOLATE_BLOCK = BLOCKS.registerSimpleBlock("chocolate_block", BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_WOOD).sound(SoundType.STONE));



    //============ 酒 ============//
    public static final DeferredBlock<Block> APPLE_DISTILLED_SPIRIT_BLOCK = BLOCKS.register("apple_distilled_spirit",
            DrinkBlock.create().maxCount(4).shapes(normalWineShapes(15, 15, 11)).build());
    public static final DeferredBlock<Block> NANGUO_PEAR_BAIJIU_BLOCK = BLOCKS.register("nanguo_pear_baijiu",
            DrinkBlock.create().maxCount(3).shapes(wideWineShapes(14, 14, 10)).build());
    public static final DeferredBlock<Block> SPARKLING_SWEET_ORANGE_BLOCK = BLOCKS.register("sparkling_sweet_orange",
            DrinkBlock.create().maxCount(4).shapes(normalWineShapes(15, 12, 15)).build());
    public static final DeferredBlock<Block> LEMON_LIQUEUR_BLOCK = BLOCKS.register("lemon_liqueur",
            DrinkBlock.create().maxCount(4).shapes(normalWineShapes(12, 12, 16)).build());
    public static final DeferredBlock<Block> PEACH_BLOSSOM_WINE_BLOCK = BLOCKS.register("peach_blossom_wine",
            DrinkBlock.create().maxCount(3).shapes(wideWineShapes(15, 12, 10)).build());
    public static final DeferredBlock<Block> TRACY_BLOCK = BLOCKS.register("tracy",
            DrinkBlock.create().maxCount(4).shapes(normalWineShapes(12, 12, 16)).build());
    public static final DeferredBlock<Block> BLUE_STAR_MORNING_MIST_BLOCK = BLOCKS.register("blue_star_morning_mist",
            DrinkBlock.create().maxCount(4).shapes(normalWineShapes(12, 12, 16)).build());
    public static final DeferredBlock<Block> BERRY_FREE_BLOCK = BLOCKS.register("berry_free",
            DrinkBlock.create().maxCount(4).shapes(normalWineShapes(14, 14, 12)).build());
    public static final DeferredBlock<Block> VIOLET_BLOCK = BLOCKS.register("violet",
            DrinkBlock.create().maxCount(3).shapes(wideWineShapes(15, 12, 10)).build());



    //============ 瓜 ============//
    public static final DeferredBlock<Block> OPEN_MELON_BLOCK = BLOCKS.registerBlock(
            "open_melon", OpenMelonBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.MELON).noOcclusion()
    );

    public static final DeferredBlock<Block> EMPTY_MELON_BLOCK = BLOCKS.register(
            "empty_melon", () -> new EmptyMelonBlock(
                    FluidRegister.MELON_JUICE.get(),
                    BlockRegister.JUICE_MELON_BLOCK
            )
    );

    public static final DeferredBlock<Block> JUICE_MELON_BLOCK = BLOCKS.register(
            "juice_melon", () -> new JuiceMelonBlock(
                    MELON_BUCKET,
                    BlockRegister.EMPTY_MELON_BLOCK
            )
    );







    private static VoxelShape[] normalWineShapes(double widthX, double widthZ, double height) {
        double halfWX = widthX / 2.0;
        double minWX = 8.0 - halfWX;
        double maxWX = 8.0 + halfWX;

        double halfWZ = widthZ / 2.0;
        double minWZ = 8.0 - halfWZ;
        double maxWZ = 8.0 + halfWZ;

        double centerWidthX = widthX - 8.0;
        double minCX = 8.0 - centerWidthX / 2.0;
        double maxCX = 8.0 + centerWidthX / 2.0;

        double centerWidthZ = widthZ - 8.0;
        double minCZ = 8.0 - centerWidthZ / 2.0;
        double maxCZ = 8.0 + centerWidthZ / 2.0;

        double offsetZ = maxWZ - maxCZ;

        return new VoxelShape[]{
                Block.box(minCX, 0.0, minCZ, maxCX, height, maxCZ),
                Block.box(minWX, 0.0, minCZ, maxWX, height, maxCZ),
                Shapes.or(
                        Block.box(minWX, 0.0, minCZ + offsetZ, maxWX, height, maxWZ),
                        Block.box(minCX, 0.0, minWZ, maxCX, height, maxWZ)
                ),
                Block.box(minWX, 0.0, minWZ, maxWX, height, maxWZ)
        };
    }

    private static VoxelShape[] wideWineShapes(double widthX, double widthZ, double height) {
        // 外框
        double minWX = 8.0 - widthX / 2.0;
        double maxWX = 8.0 + widthX / 2.0;
        double minWZ = 8.0 - widthZ / 2.0;
        double maxWZ = 8.0 + widthZ / 2.0;

        // 中心柱：X 宽 = widthX * 10/15，Z 深 = widthZ * 4/12，高 = height + 1
        double c1WX = widthX * 10.0 / 15.0;
        double c1WZ = widthZ * 4.0 / 12.0;
        double c1MinX = 8.0 - c1WX / 2.0;
        double c1MaxX = 8.0 + c1WX / 2.0;
        double c1MinZ = 8.0 - c1WZ / 2.0;
        double c1MaxZ = 8.0 + c1WZ / 2.0;

        // 中间层：X 宽 = widthX * 14/15，Z 深 = widthZ * 9/12，高 = height
        double c2WX = widthX * 14.0 / 15.0;
        double c2WZ = widthZ * 9.0 / 12.0;
        double c2MinX = 8.0 - c2WX / 2.0;
        double c2MaxX = 8.0 + c2WX / 2.0;
        double c2MinZ = 8.0 - c2WZ / 2.0;
        double c2MaxZ = 8.0 + c2WZ / 2.0;

        return new VoxelShape[]{
                // 1. 中心柱
                Block.box(c1MinX, 0.0, c1MinZ, c1MaxX, height + 1.0, c1MaxZ),
                // 2. 中间层
                Block.box(c2MinX, 0.0, c2MinZ, c2MaxX, height, c2MaxZ),
                // 3. 外框
                Block.box(minWX, 0.0, minWZ, maxWX, height, maxWZ)
        };
    }

    private static BlockBehaviour.Properties planksProperties(MapColor color) {
        return BlockBehaviour.Properties.of()
                .mapColor(color)
                .strength(2.0F, 3.0F)
                .sound(SoundType.WOOD)
                .ignitedByLava();
    }

    private static BlockBehaviour.Properties slabProperties(MapColor color) {
        return planksProperties(color).requiresCorrectToolForDrops();
    }

}
