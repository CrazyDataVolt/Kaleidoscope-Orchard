package com.crazydatavolt.kaleidoscopeorchard.register;

import com.crazydatavolt.kaleidoscopeorchard.KaleidoscopeOrchard;
import com.crazydatavolt.kaleidoscopeorchard.block.*;
import com.crazydatavolt.kaleidoscopeorchard.init.OrchardTreeGrower;
import com.crazydatavolt.kaleidoscopeorchard.init.OrchardWoodType;
import com.github.ysbbbbbb.kaleidoscopecookery.block.drink.TeacupBlock;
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

import java.util.function.Supplier;

import static com.crazydatavolt.kaleidoscopeorchard.register.ItemRegister.*;

public class BlockRegister {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(KaleidoscopeOrchard.MODID);
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, KaleidoscopeOrchard.MODID);



    //============ 果树基础部分 ============//
    public static final DeferredBlock<Block> FRUIT_TREE_SAPLING_BLOCK = BLOCKS.registerBlock(
            "fruit_tree_sapling",
            properties -> new FruitTreeSaplingBlock(OrchardTreeGrower.FRUIT_TREE_GROWER)
    );
    public static final DeferredBlock<Block> ORANGE_SAPLING_BLOCK = BLOCKS.registerBlock(
            "orange_sapling",
            properties -> new FruitSaplingBlock(OrchardTreeGrower.ORANGE_TREE_GROWER)
    );
    public static final DeferredBlock<Block> KIWI_SAPLING_BLOCK = BLOCKS.registerBlock(
            "kiwi_sapling",
            properties -> new FruitSaplingBlock(OrchardTreeGrower.KIWI_TREE_GROWER)
    );
    public static final DeferredBlock<Block> LEMON_SAPLING_BLOCK = BLOCKS.registerBlock(
            "lemon_sapling",
            properties -> new FruitSaplingBlock(OrchardTreeGrower.LEMON_TREE_GROWER)
    );

    public static final DeferredBlock<Block> FRUIT_TREE_ROOT_BLOCK = BLOCKS.registerBlock(
            "fruit_tree_root",
            properties -> new FruitTreeRootBlock()
    );



    public static final DeferredBlock<Block> FRUIT_TREE_LEAVES_BLOCK = BLOCKS.registerBlock(
            "fruit_tree_leaves", properties -> new FruitTreeLeavesBlock()
    );

    public static final DeferredBlock<Block> APPLE_LEAVES_BLOCK = BLOCKS.registerBlock(
            "apple_leaves", properties -> new FruitLeavesBlock(() -> Items.APPLE)
    );

    public static final DeferredBlock<Block> ORANGE_LEAVES_BLOCK = BLOCKS.registerBlock(
            "orange_leaves", properties -> new FruitLeavesBlock(ORANGE)
    );

    public static final DeferredBlock<Block> KIWI_LEAVES_BLOCK = BLOCKS.registerBlock(
            "kiwi_leaves", properties -> new FruitLeavesBlock(KIWI)
    );

    public static final DeferredBlock<Block> LEMON_LEAVES_BLOCK = BLOCKS.registerBlock(
            "lemon_leaves", properties -> new FruitLeavesBlock(LEMON)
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
    public static final DeferredBlock<StandingSignBlock> PEACH_SIGN_BLOCK = BLOCKS.register(
            "peach_sign",
            () -> new StandingSignBlock(OrchardWoodType.PEACH, planksProperties(MapColor.COLOR_ORANGE))
    );
    public static final DeferredBlock<WallSignBlock> PEACH_WALL_SIGN_BLOCK = BLOCKS.register(
            "peach_wall_sign",
            () -> new WallSignBlock(OrchardWoodType.PEACH, planksProperties(MapColor.COLOR_ORANGE))
    );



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
    public static final DeferredBlock<StandingSignBlock> RUTACEAE_SIGN_BLOCK = BLOCKS.register(
            "rutaceae_sign",
            () -> new StandingSignBlock(OrchardWoodType.RUTACEAE, planksProperties(MapColor.COLOR_YELLOW))
    );
    public static final DeferredBlock<WallSignBlock> RUTACEAE_WALL_SIGN_BLOCK = BLOCKS.register(
            "rutaceae_wall_sign",
            () -> new WallSignBlock(OrchardWoodType.RUTACEAE, planksProperties(MapColor.COLOR_YELLOW))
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
    public static final DeferredBlock<StandingSignBlock> ROSACEAE_SIGN_BLOCK = BLOCKS.register(
            "rosaceae_sign",
            () -> new StandingSignBlock(OrchardWoodType.ROSACEAE, planksProperties(MapColor.COLOR_RED))
    );
    public static final DeferredBlock<WallSignBlock> ROSACEAE_WALL_SIGN_BLOCK = BLOCKS.register(
            "rosaceae_wall_sign",
            () -> new WallSignBlock(OrchardWoodType.ROSACEAE, planksProperties(MapColor.COLOR_RED))
    );




    //============ 沃土 ============//
    public static final DeferredBlock<Block> RICH_SOIL_BLOCK = BLOCKS.registerBlock(
            "rich_soil", properties -> new RichSoilBlock()
    );
    public static final DeferredBlock<Block> RICH_SOIL_FARMLAND_BLOCK = BLOCKS.registerBlock(
            "rich_soil_farmland", properties -> new RichSoilFarmBlock()
    );
    public static final DeferredBlock<Block> SOIL_COVERED_COMPOSTER_BLOCK = BLOCKS.registerBlock(
            "soil_covered_composter", properties -> new ComposterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.COMPOSTER))
    );


    //============ 植株 ============//
    public static final DeferredBlock<Block> STRAWBERRY_PLANT_BLOCK = BLOCKS.registerBlock(
            "strawberry_plant", properties -> new StrawberryPlantBlock()
    );

    public static final DeferredBlock<Block> BLUEBERRY_BUSH_BLOCK = BLOCKS.registerBlock(
            "blueberry_bush", properties -> new BlueBerryBushBlock()
    );



    //============ 蛋糕 ============//
    public static final DeferredBlock<Block> STRAWBERRY_CAKE_BLOCK = BLOCKS.registerBlock(
            "strawberry_cake",
            properties -> new RoundCakeBlock(STRAWBERRY_CAKE_SLICE)
    );

    public static final DeferredBlock<Block> ORANGE_CAKE_BLOCK = BLOCKS.registerBlock(
            "orange_cake",
            properties -> new RoundCakeBlock(ORANGE_CAKE_SLICE)
    );

    public static final DeferredBlock<Block> KIWI_CAKE_BLOCK = BLOCKS.registerBlock(
            "kiwi_cake",
            properties -> new RoundCakeBlock(KIWI_CAKE_SLICE)
    );

    public static final DeferredBlock<Block> BLUEBERRY_CAKE_BLOCK = BLOCKS.registerBlock(
            "blueberry_cake",
            properties -> new RoundCakeBlock(BLUEBERRY_CAKE_SLICE)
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

    public static final DeferredBlock<Block> GRAPE_CAKE_BLOCK = BLOCKS.registerBlock(
            "grape_cake",
            properties -> new RoundCakeBlock(GRAPE_CAKE_SLICE)
    );

    public static final DeferredBlock<Block> LEMON_CAKE_BLOCK = BLOCKS.registerBlock(
            "lemon_cake",
            properties -> new RoundCakeBlock(LEMON_CAKE_SLICE)
    );

    public static final DeferredBlock<Block> WATERMELON_CAKE_BLOCK = BLOCKS.registerBlock(
            "watermelon_cake",
            properties -> new RoundCakeBlock(WATERMELON_CAKE_SLICE)
    );

    public static final DeferredBlock<Block> CHORUS_CAKE_BLOCK = BLOCKS.registerBlock(
            "chorus_cake",
            properties -> new RoundCakeBlock(CHORUS_CAKE_SLICE)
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
    public static final DeferredBlock<Block> HONEY_CAKE_BLOCK = BLOCKS.registerBlock(
            "honey_cake",
            properties -> new RoundCakeBlock(ItemRegister.ICE_GRAPE_CAKE_SLICE)
    );
    public static final DeferredBlock<Block> MATCHA_CAKE_BLOCK = BLOCKS.registerBlock(
            "matcha_cake",
            properties -> new RoundCakeBlock(ItemRegister.ICE_GRAPE_CAKE_SLICE)
    );
    public static final DeferredBlock<Block> APPLE_CAKE_BLOCK = BLOCKS.registerBlock(
            "apple_cake",
            properties -> new RoundCakeBlock(ItemRegister.ICE_GRAPE_CAKE_SLICE)
    );



    //============ 巧克力&热可可 ============//
    public static final DeferredBlock<Block> CHOCOLATE_BLOCK = BLOCKS.registerSimpleBlock("chocolate_block", BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_WOOD).sound(SoundType.STONE));



    //============ 酒 ============//
    public static final DeferredBlock<Block> STRAWBERRY_WINE_BLOCK = BLOCKS.register("strawberry_wine", DrinkBlock.create().maxCount(4).shapes(new VoxelShape[]{Block.box(6.0, 0.0, 6.0, 10.0, 16.0, 10.0), Block.box(2.0, 0.0, 6.0, 14.0, 16.0, 10.0), Shapes.or(Block.box(2.0, 0.0, 10.0, 14.0, 16.0, 14.0), Block.box(6.0, 0.0, 2.0, 10.0, 16.0, 14.0)), Block.box(2.0, 0.0, 2.0, 14.0, 16.0, 14.0)}).build());
    public static final DeferredBlock<Block> ORANGE_WINE_BLOCK = BLOCKS.register("orange_wine", DrinkBlock.create().maxCount(4).shapes(new VoxelShape[]{Block.box(6.0, 0.0, 6.0, 10.0, 16.0, 10.0), Block.box(2.0, 0.0, 6.0, 14.0, 16.0, 10.0), Shapes.or(Block.box(2.0, 0.0, 10.0, 14.0, 16.0, 14.0), Block.box(6.0, 0.0, 2.0, 10.0, 16.0, 14.0)), Block.box(2.0, 0.0, 2.0, 14.0, 16.0, 14.0)}).build());
    public static final DeferredBlock<Block> KIWI_WINE_BLOCK = BLOCKS.register("kiwi_wine", DrinkBlock.create().maxCount(4).shapes(new VoxelShape[]{Block.box(6.0, 0.0, 6.0, 10.0, 16.0, 10.0), Block.box(2.0, 0.0, 6.0, 14.0, 16.0, 10.0), Shapes.or(Block.box(2.0, 0.0, 10.0, 14.0, 16.0, 14.0), Block.box(6.0, 0.0, 2.0, 10.0, 16.0, 14.0)), Block.box(2.0, 0.0, 2.0, 14.0, 16.0, 14.0)}).build());
    public static final DeferredBlock<Block> BLUEBERRY_WINE_BLOCK = BLOCKS.register("blueberry_wine", DrinkBlock.create().maxCount(4).shapes(new VoxelShape[]{Block.box(6.0, 0.0, 6.0, 10.0, 16.0, 10.0), Block.box(2.0, 0.0, 6.0, 14.0, 16.0, 10.0), Shapes.or(Block.box(2.0, 0.0, 10.0, 14.0, 16.0, 14.0), Block.box(6.0, 0.0, 2.0, 10.0, 16.0, 14.0)), Block.box(2.0, 0.0, 2.0, 14.0, 16.0, 14.0)}).build());
    public static final DeferredBlock<Block> GLOW_HONEY_WINE_BLOCK = BLOCKS.register("glow_honey_wine", DrinkBlock.create().maxCount(4).shapes(new VoxelShape[]{Block.box(6.0, 0.0, 6.0, 10.0, 16.0, 10.0), Block.box(2.0, 0.0, 6.0, 14.0, 16.0, 10.0), Shapes.or(Block.box(2.0, 0.0, 10.0, 14.0, 16.0, 14.0), Block.box(6.0, 0.0, 2.0, 10.0, 16.0, 14.0)), Block.box(2.0, 0.0, 2.0, 14.0, 16.0, 14.0)}).build());



    //============ 瓜 ============//
    public static final DeferredBlock<Block> EMPTY_MELON_BLOCK = BLOCKS.registerBlock(
            "empty_melon", EmptyMelonBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.MELON).noOcclusion()
    );

    public static final DeferredBlock<Block> OPEN_MELON_BLOCK = BLOCKS.registerBlock(
            "open_melon", OpenMelonBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.MELON).noOcclusion()
    );

    public static final DeferredBlock<Block> FRUIT_MELON_BLOCK = BLOCKS.registerBlock(
            "fruit_melon", FruitMelonBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.MELON).noOcclusion()
    );




//木板辅助方法
    private static BlockBehaviour.Properties planksProperties(MapColor color) {
        return BlockBehaviour.Properties.of()
                .mapColor(color)
                .strength(2.0F, 3.0F)
                .sound(SoundType.WOOD)
                .ignitedByLava(); // 1.21+ 用 ignitedByLava 替代旧版 flammable
    }

    private static BlockBehaviour.Properties slabProperties(MapColor color) {
        return planksProperties(color).requiresCorrectToolForDrops();
    }

}
