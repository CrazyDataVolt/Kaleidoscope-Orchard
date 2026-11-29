package com.crazydatavolt.kaleidoscopeorchard.block;

import com.crazydatavolt.kaleidoscopeorchard.init.OrchardTag;
import com.crazydatavolt.kaleidoscopeorchard.register.BlockRegister;
import com.crazydatavolt.kaleidoscopeorchard.register.ItemRegister;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import javax.annotation.Nullable;

public class DirtComposterBlock extends ComposterBlock {
    VoxelShape SHAPE = Shapes.join(
            Shapes.block(),
            Block.box(2, 15, 2, 14, 16, 14),
            BooleanOp.ONLY_FIRST
    );

    public DirtComposterBlock() {
        super(BlockBehaviour.Properties.ofFullCopy(Blocks.COMPOSTER));
    }


    public static BlockState addItemWithReducedChance(BlockState state, LevelAccessor level, BlockPos pos, ItemStack stack) {
        int currentLevel = state.getValue(LEVEL);
        float baseChance = ComposterBlock.getValue(stack);
        if (baseChance <= 0) return state;

        float reducedChance = baseChance / 5.0F;
        if ((currentLevel != 0 || reducedChance > 0.0F) && level.getRandom().nextDouble() < reducedChance) {
            int newLevel = currentLevel + 1;
            BlockState newState = state.setValue(LEVEL, newLevel);
            level.setBlock(pos, newState, 3);
            level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(null, newState));
            if (newLevel == 7) {
                level.scheduleTick(pos, state.getBlock(), 20);
            }
            return newState;
        }
        return state;
    }



    //==========容器==========//
    @Override
    public WorldlyContainer getContainer(BlockState state, LevelAccessor level, BlockPos pos) {
        int i = state.getValue(LEVEL);
        if (i == 8) {
            return new DirtOutputContainer(state, level, pos, new ItemStack(ItemRegister.RICH_SOIL.get()));
        } else if (i < 7) {
            return new DirtInputContainer(state, level, pos);
        } else {
            return new DirtEmptyContainer();
        }
    }


    static class DirtInputContainer extends SimpleContainer implements WorldlyContainer {
        private final BlockState state;
        private final LevelAccessor level;
        private final BlockPos pos;
        private boolean changed;

        public DirtInputContainer(BlockState state, LevelAccessor level, BlockPos pos) {
            super(1);
            this.state = state;
            this.level = level;
            this.pos = pos;
        }

        @Override
        public int getMaxStackSize() { return 1; }

        @Override
        public int[] getSlotsForFace(Direction side) {return side == Direction.UP ? new int[]{0} : new int[0];}

        @Override
        public boolean canPlaceItemThroughFace(int index, ItemStack stack, @Nullable Direction direction) {return !this.changed && direction == Direction.UP && ComposterBlock.getValue(stack) > 0.0F;}

        @Override
        public boolean canTakeItemThroughFace(int index, ItemStack stack, Direction direction) { return false; }

        @Override
        public void setChanged() {
            ItemStack stack = this.getItem(0);
            if (!stack.isEmpty()) {
                this.changed = true;
                // 调用自定义的添加逻辑，应用1/5概率
                BlockState newState = addItemWithReducedChance(this.state, this.level, this.pos, stack);
                this.level.levelEvent(1500, this.pos, newState != this.state ? 1 : 0);
                this.removeItemNoUpdate(0);
            }
        }
    }

    // 自定义输出容器
    static class DirtOutputContainer extends SimpleContainer implements WorldlyContainer {
        private final BlockState state;
        private final LevelAccessor level;
        private final BlockPos pos;
        private boolean changed;

        public DirtOutputContainer(BlockState state, LevelAccessor level, BlockPos pos, ItemStack stack) {
            super(stack);
            this.state = state;
            this.level = level;
            this.pos = pos;
        }

        @Override
        public int getMaxStackSize() { return 1; }

        @Override
        public int[] getSlotsForFace(Direction side) {return side == Direction.DOWN ? new int[]{0} : new int[0];}

        @Override
        public boolean canPlaceItemThroughFace(int index, ItemStack stack, @Nullable Direction direction) { return false; }

        @Override
        public boolean canTakeItemThroughFace(int index, ItemStack stack, Direction direction) {return !this.changed && direction == Direction.DOWN && stack.is(ItemRegister.RICH_SOIL.get().asItem());}

        @Override
        public void setChanged() {
            this.level.setBlock(this.pos, Blocks.COMPOSTER.defaultBlockState(), Block.UPDATE_ALL);
            this.changed = true;
        }
    }

    public static class DirtEmptyContainer extends SimpleContainer implements WorldlyContainer {
        public DirtEmptyContainer() { super(0); }

        @Override
        public int[] getSlotsForFace(Direction side) { return new int[0]; }

        @Override
        public boolean canPlaceItemThroughFace(int index, ItemStack stack, @Nullable Direction direction) {return false;}

        @Override
        public boolean canTakeItemThroughFace(int index, ItemStack stack, Direction direction) {return false;}
    }



    //==========其他==========//
    @Override
    public ItemStack getCloneItemStack(BlockState state, HitResult target, LevelReader level, BlockPos pos, Player player) {
        return new ItemStack(Items.COMPOSTER);
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        return new ItemStack(Items.COMPOSTER);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }
}
