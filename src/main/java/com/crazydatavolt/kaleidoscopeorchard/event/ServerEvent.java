package com.crazydatavolt.kaleidoscopeorchard.event;


import com.crazydatavolt.kaleidoscopeorchard.KaleidoscopeOrchard;
import com.crazydatavolt.kaleidoscopeorchard.block.FruitTreeSaplingBlock;
import com.crazydatavolt.kaleidoscopeorchard.init.OrchardTag;
import com.crazydatavolt.kaleidoscopeorchard.register.BlockRegister;
import com.crazydatavolt.kaleidoscopeorchard.register.ItemRegister;
import com.github.ysbbbbbb.kaleidoscopetavern.init.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FireBlock;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.fluids.capability.wrappers.FluidBucketWrapper;

@SuppressWarnings("all")
@EventBusSubscriber(modid = KaleidoscopeOrchard.MODID)
public class ServerEvent {

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        Player player = event.getEntity();
        InteractionHand hand = event.getHand();
        ItemStack stack = player.getItemInHand(hand);

        if(level.getBlockState(pos).is(Blocks.MELON) && (stack.is(ItemTags.SWORDS) || stack.is(ItemTags.AXES) || stack.is(OrchardTag.CommonItems.KNIFE))){
            level.setBlock(pos, BlockRegister.OPEN_MELON_BLOCK.get().defaultBlockState(), Block.UPDATE_ALL_IMMEDIATE);
            level.playSound(null, pos, SoundEvents.BAMBOO_WOOD_BREAK, SoundSource.BLOCKS, 1.0F, 1.0F);
            event.setCancellationResult(InteractionResult.SUCCESS);
            event.setCanceled(true);
        }
    }



    @SubscribeEvent
    public static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            //注册可燃烧的方块
            FireBlock fire = (FireBlock) Blocks.FIRE;
            //树干
            fire.setFlammable(BlockRegister.ROSACEAE_LOG_BLOCK.get(), 5, 5);
            //树叶
            fire.setFlammable(BlockRegister.ROSACEAE_LEAVES_BLOCK.get(), 30, 60);
            fire.setFlammable(BlockRegister.APPLE_LEAVES_BLOCK.get(), 30, 60);
            fire.setFlammable(BlockRegister.ORANGE_LEAVES_BLOCK.get(), 30, 60);

            //树苗嫁接
            FruitTreeSaplingBlock.registerTransformation(OrchardTag.CommonItems.PEAR,
                    () -> BlockRegister.PEAR_SAPLING_BLOCK.get().defaultBlockState());
            FruitTreeSaplingBlock.registerTransformation(OrchardTag.CommonItems.ORANGE,
                    () -> BlockRegister.ORANGE_SAPLING_BLOCK.get().defaultBlockState());
            FruitTreeSaplingBlock.registerTransformation(OrchardTag.CommonItems.LEMON,
                    () -> BlockRegister.LEMON_SAPLING_BLOCK.get().defaultBlockState());
            FruitTreeSaplingBlock.registerTransformation(OrchardTag.CommonItems.PEACH,
                    () -> BlockRegister.PEACH_SAPLING_BLOCK.get().defaultBlockState());
        });
    }

    @SubscribeEvent
    public static void onBlockEntityAddBlocks(BlockEntityTypeAddBlocksEvent event) {
        event.modify(
                com.github.ysbbbbbb.kaleidoscopecookery.init.ModBlocks.CHAIR_BE.get(),
                BlockRegister.ROSACEAE_CHAIR_BLOCK.get()
        );
        event.modify(
                com.github.ysbbbbbb.kaleidoscopecookery.init.ModBlocks.TABLE_BE.get(),
                BlockRegister.ROSACEAE_TABLE_BLOCK.get()
        );
        event.modify(
                com.github.ysbbbbbb.kaleidoscopecookery.init.ModBlocks.CHAIR_BE.get(),
                BlockRegister.ROSACEAE_CHAIR_BLOCK.get()
        );
        event.modify(
                com.github.ysbbbbbb.kaleidoscopecookery.init.ModBlocks.TABLE_BE.get(),
                BlockRegister.ROSACEAE_TABLE_BLOCK.get()
        );
        event.modify(
                ModBlocks.DRINK_BE.get(),
                BlockRegister.APPLE_DISTILLED_SPIRIT_BLOCK.get(),
                BlockRegister.NANGUO_PEAR_BAIJIU_BLOCK.get(),
                BlockRegister.SPARKLING_SWEET_ORANGE_BLOCK.get(),
                BlockRegister.LEMON_LIQUEUR_BLOCK.get(),
                BlockRegister.PEACH_BLOSSOM_WINE_BLOCK.get(),
                BlockRegister.TRACY_BLOCK.get(),
                BlockRegister.BLUE_STAR_MORNING_MIST_BLOCK.get(),
                BlockRegister.BERRY_FREE_BLOCK.get(),
                BlockRegister.VIOLET_BLOCK.get()
        );
    }

    @SubscribeEvent
    public static void onRegisterCapabilities(RegisterCapabilitiesEvent event) {
        registerBucketFluidHandler(event, ItemRegister.STRAWBERRY_BUCKET.get());
        registerBucketFluidHandler(event, ItemRegister.ORANGE_BUCKET.get());
        registerBucketFluidHandler(event, ItemRegister.KIWI_BUCKET.get());
        registerBucketFluidHandler(event, ItemRegister.BLUEBERRY_BUCKET.get());
        registerBucketFluidHandler(event, ItemRegister.LEMON_BUCKET.get());
        registerBucketFluidHandler(event, ItemRegister.MELON_BUCKET.get());
    }

    private static void registerBucketFluidHandler(RegisterCapabilitiesEvent event, Item targetItem) {
        event.registerItem(
                Capabilities.FluidHandler.ITEM,
                (stack, context) -> new FluidBucketWrapper(stack),
                targetItem
        );
    }
}
