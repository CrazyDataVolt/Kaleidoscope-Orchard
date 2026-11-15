package com.crazydatavolt.kaleidoscopeorchard.block;


import com.crazydatavolt.kaleidoscopeorchard.init.OrchardTag;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class RoundCakeBlock extends Block {
    public static final IntegerProperty BITES = IntegerProperty.create("bites", 0, 7);
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;
    VoxelShape fullShape = Shapes.or(
            Block.box(5.0, 0.0, 1.0, 11.0, 7.0, 15.0),
            Block.box(4.0, 0.0, 2.0, 12.0, 7.0, 14.0),
            Block.box(3.0, 0.0, 3.0, 13.0, 7.0, 13.0),
            Block.box(2.0, 0.0, 4.0, 14.0, 7.0, 12.0),
            Block.box(1.0, 0.0, 5.0, 15.0, 7.0, 11.0)
    );
    private final ItemLike foodItem;

    public RoundCakeBlock(ItemLike item) {
        super(BlockBehaviour.Properties.ofFullCopy(Blocks.CAKE).noOcclusion().isSuffocating((state, level, pos) -> false));
        this.foodItem = item;
        registerDefaultState(this.stateDefinition.any().setValue(BITES, 0).setValue(FACING, Direction.NORTH));
    }


    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (level.isClientSide) {

        } else {

            ItemStack foodStack = new ItemStack(foodItem);

            if(stack.is(ItemTags.SWORDS) || stack.is(OrchardTag.CommonItems.KNIFE)){
                level.playSound(null, player.getX(), player.getY(), player.getZ(), this.soundType.getPlaceSound(), SoundSource.NEUTRAL, 1.0F, 1.0F + (level.random.nextFloat() - level.random.nextFloat()) * 0.4F);
                ItemEntity itemEntity = new ItemEntity(level, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, foodStack);
                itemEntity.setDeltaMovement(0, 0.1, 0);
                level.addFreshEntity(itemEntity);
            }else{
                player.eat(level,foodStack);
            }

            int bites = state.getValue(BITES);
            if (bites < 7) {
                level.setBlock(pos, state.setValue(BITES, bites + 1), Block.UPDATE_ALL);
            } else {
                level.removeBlock(pos, false);
            }
        }
        return ItemInteractionResult.SUCCESS;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        int bites = state.getValue(BITES);
        int removed = bites / 2; // 0..3，每 2 个 bites 少 1/4

        if (removed <= 0) return fullShape;

        Direction facing = state.getValue(FACING);
        boolean facingIsZ = facing.getAxis() == Direction.Axis.Z;

        // 近边 / 远边（沿 facing 轴）
        boolean facingPositive = facing.getStepX() + facing.getStepZ() > 0;
        double nearMin = facingPositive ? 8 : 1;
        double nearMax = facingPositive ? 15 : 8;
        double farMin  = facingPositive ? 1 : 8;
        double farMax  = facingPositive ? 8 : 15;

        // 右边 / 左边（沿垂直轴）
        Direction rightDir = facing.getCounterClockWise();
        boolean rightPositive = rightDir.getStepX() + rightDir.getStepZ() > 0;
        double rightMin = rightPositive ? 8 : 1;
        double rightMax = rightPositive ? 15 : 8;
        double leftMin  = rightPositive ? 1 : 8;
        double leftMax  = rightPositive ? 8 : 15;

        // 四个象限的 x / z 范围
        double nrX1, nrX2, nrZ1, nrZ2;
        double frX1, frX2, frZ1, frZ2;
        double flX1, flX2, flZ1, flZ2;
        // near-left 只会在 removed=3 时作为「剩余部分」存在，不参与 bitten，无需变量

        if (facingIsZ) {
            nrZ1 = nearMin; nrZ2 = nearMax; nrX1 = rightMin; nrX2 = rightMax;
            frZ1 = farMin;  frZ2 = farMax;  frX1 = rightMin; frX2 = rightMax;
            flZ1 = farMin;  flZ2 = farMax;  flX1 = leftMin;  flX2 = leftMax;
        } else {
            nrX1 = nearMin; nrX2 = nearMax; nrZ1 = rightMin; nrZ2 = rightMax;
            frX1 = farMin;  frX2 = farMax;  frZ1 = rightMin; frZ2 = rightMax;
            flX1 = farMin;  flX2 = farMax;  flZ1 = leftMin;  flZ2 = leftMax;
        }

        // 被吃掉的部分：近右总是被吃；removed>=2 吃远右；removed>=3 吃远左
        VoxelShape bitten = Block.box(nrX1, 0, nrZ1, nrX2, 7, nrZ2);
        if (removed >= 2) {
            bitten = Shapes.or(bitten, Block.box(frX1, 0, frZ1, frX2, 7, frZ2));
        }
        if (removed >= 3) {
            bitten = Shapes.or(bitten, Block.box(flX1, 0, flZ1, flX2, 7, flZ2));
        }

        // 完整 - 被吃掉 = 剩余
        return Shapes.join(fullShape, bitten, BooleanOp.ONLY_FIRST);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Direction direction = context.getHorizontalDirection().getOpposite();
        return this.defaultBlockState()
                .setValue(BITES, 0)
                .setValue(FACING, direction);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(BITES, FACING);
    }

    protected boolean isPathfindable(BlockState state, PathComputationType pathComputationType) {
        return false;
    }

    protected float getShadeBrightness(BlockState p_308911_, BlockGetter p_308952_, BlockPos p_308918_) {
        return 1.0F;
    }

    protected boolean propagatesSkylightDown(BlockState p_309084_, BlockGetter p_309133_, BlockPos p_309097_) {
        return true;
    }
}
