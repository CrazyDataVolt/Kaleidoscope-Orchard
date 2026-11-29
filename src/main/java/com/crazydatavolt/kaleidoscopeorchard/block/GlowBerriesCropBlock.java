package com.crazydatavolt.kaleidoscopeorchard.block;

import com.github.ysbbbbbb.kaleidoscopetavern.block.plant.GrapeCropBlock;
import com.github.ysbbbbbb.kaleidoscopetavern.init.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.common.ItemAbilities;

public class GlowBerriesCropBlock extends GrapeCropBlock {
    static final int MIN_COUNT = 1;
    static final int MAX_COUNT = 2;

    public GlowBerriesCropBlock() {
        super(
                (state, level, pos, random) -> 0.25F,
                () -> new ItemStack(Items.GLOW_BERRIES, MAX_COUNT)
        );
    }

    @Override
    public ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        ItemStack heldItem = player.getItemInHand(hand);
        if (this.isMaxAge(state)) {
            int count = MAX_COUNT;
            if (heldItem.canPerformAction(ItemAbilities.SHEARS_HARVEST)) {
                player.playSound(SoundEvents.BEEHIVE_SHEAR);
            } else {
                count = level.random.nextInt(MIN_COUNT, MAX_COUNT + 1);
                player.playSound(SoundEvents.CAVE_VINES_PICK_BERRIES);
            }
            level.setBlockAndUpdate(pos, state.setValue(AGE, MAX_AGE - 1));
            Block.popResource(level, pos, new ItemStack(Items.GLOW_BERRIES, count));
            return ItemInteractionResult.SUCCESS;
        }
        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        return Items.GLOW_BERRIES.getDefaultInstance();
    }

    @Override
    public int getLightEmission(BlockState state, BlockGetter level, BlockPos pos) {
        return this.isMaxAge(state) ? 14 : 0;
    }
}
