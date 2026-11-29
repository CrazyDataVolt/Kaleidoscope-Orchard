package com.crazydatavolt.kaleidoscopeorchard.mixin;

import com.crazydatavolt.kaleidoscopeorchard.init.OrchardTag;
import com.crazydatavolt.kaleidoscopeorchard.register.BlockRegister;
import com.crazydatavolt.kaleidoscopeorchard.register.ItemRegister;
import com.github.ysbbbbbb.kaleidoscopetavern.block.plant.TrellisBlock;
import com.github.ysbbbbbb.kaleidoscopetavern.block.properties.TrellisType;
import com.github.ysbbbbbb.kaleidoscopetavern.init.ModBlocks;
import com.github.ysbbbbbb.kaleidoscopetavern.init.tag.TagMod;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(TrellisBlock.class)
public abstract class TrellisBlockMixin {

    @WrapOperation(
            method = "useItemOn",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/Block;useItemOn(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/phys/BlockHitResult;)Lnet/minecraft/world/ItemInteractionResult;",
                    ordinal = 0
            )
    )
    private ItemInteractionResult orchard$plantGlowBerries(
            TrellisBlock instance, ItemStack stack, BlockState state,
            Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult,
            Operation<ItemInteractionResult> original) {

        BlockState belowState = level.getBlockState(pos.below());

        if ( state.getValue(TrellisBlock.TYPE) != TrellisType.SINGLE || !belowState.is(TagMod.CAN_GROW_GRAPE)) {
            return original.call(instance, stack, state, level, pos, player, hand, hitResult);
        }

        ItemStack itemInHand = player.getItemInHand(hand);

        if (itemInHand.is(Items.GLOW_BERRIES)) {
            BlockState plantedState = BlockRegister.CAVE_VINE_TRELLIS.get().defaultBlockState().setValue(TrellisBlock.WATERLOGGED, state.getValue(TrellisBlock.WATERLOGGED));
            level.setBlockAndUpdate(pos, plantedState);
            level.playSound(null, pos, SoundEvents.CROP_PLANTED, SoundSource.BLOCKS);
            if (!player.isCreative()) {
                itemInHand.shrink(1);
            }
            return ItemInteractionResult.SUCCESS;
        }

        if (itemInHand.is(OrchardTag.CommonItems.KIWI)) {
            BlockState plantedState = BlockRegister.KIWI_TRELLIS.get().defaultBlockState().setValue(TrellisBlock.WATERLOGGED, state.getValue(TrellisBlock.WATERLOGGED));
            level.setBlockAndUpdate(pos, plantedState);
            level.playSound(null, pos, SoundEvents.CROP_PLANTED, SoundSource.BLOCKS);
            if (!player.isCreative()) {
                itemInHand.shrink(1);
            }
            return ItemInteractionResult.SUCCESS;
        }

        return original.call(instance, stack, state, level, pos, player, hand, hitResult);
    }
}
