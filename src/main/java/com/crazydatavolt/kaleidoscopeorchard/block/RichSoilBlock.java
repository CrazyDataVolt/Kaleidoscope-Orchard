package com.crazydatavolt.kaleidoscopeorchard.block;

import com.crazydatavolt.kaleidoscopeorchard.KaleidoscopeOrchard;
import com.crazydatavolt.kaleidoscopeorchard.compat.ponder.init.PonderCompat;
import com.crazydatavolt.kaleidoscopeorchard.config.ServerConfig;
import com.crazydatavolt.kaleidoscopeorchard.mixin.StemBlockAccessorMixin;
import com.crazydatavolt.kaleidoscopeorchard.register.BlockRegister;
import com.github.ysbbbbbb.kaleidoscopetavern.block.plant.GrapeCropBlock;
import com.github.ysbbbbbb.kaleidoscopetavern.block.plant.GrapevineTrellisBlock;
import com.github.ysbbbbbb.kaleidoscopetavern.block.plant.TrellisBlock;
import com.github.ysbbbbbb.kaleidoscopetavern.block.properties.TrellisType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.CommonHooks;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.ItemAbility;
import net.neoforged.neoforge.common.util.TriState;
import org.jetbrains.annotations.Nullable;

import java.util.*;

public class RichSoilBlock extends Block {

    public RichSoilBlock() {
        super(BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT));
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        tryGrowPlant(level, pos, random);
    }

    public static void tryGrowPlant(ServerLevel level, BlockPos pos, RandomSource random) {
        if(random.nextDouble() < getChance()){
            BlockPos abovePos = pos.above();
            BlockState aboveState = level.getBlockState(abovePos);
            growPlant(aboveState, abovePos, level);
        }
    }

    private static float getChance(){
        return ServerConfig.RICH_SOIL_CHANCE.get().floatValue();
    }

    public static void growPlant(BlockState state, BlockPos pos, ServerLevel level) {
        if (!tryBonemeal(state, pos, level)) {
            Block block = state.getBlock();
            if (block instanceof SugarCaneBlock) {
                growSugarCane(level, pos);
            } else if (block instanceof StemBlockAccessorMixin stem) {
                growMelon(stem, level, pos);
            } else if (block instanceof GrapevineTrellisBlock) {
                growGrape(level, pos);
            } else {
                //啊，或许我应该在这里加一个事件，便于其他模组扩展……不过也没有多少人会给附属写附属，所以算了吧
            }
        }
    }

    public static boolean tryBonemeal(BlockState state, BlockPos pos, ServerLevel level){
        Block block = state.getBlock();
        if (block instanceof BonemealableBlock growable && growable.isValidBonemealTarget(level, pos, state)) {
            if (CommonHooks.canCropGrow(level, pos, state, true)) {
                growable.performBonemeal(level, level.random, pos, state);
                BlockState newState = level.getBlockState(pos);
                CommonHooks.fireCropGrowPost(level, pos, newState);
                return true;
            }
        }
        return false;
    }

    public static void growSugarCane(ServerLevel level, BlockPos pos) {
        BlockPos top = pos;
        int height = 1;
        while (height < 5-1 && level.getBlockState(top.above()).getBlock() instanceof SugarCaneBlock) {
            top = top.above();
            height++;
        }
        if (level.isEmptyBlock(top.above())) {
            level.setBlock(top.above(), level.getBlockState(top), Block.UPDATE_ALL);
        }
    }

    public static void growMelon(StemBlockAccessorMixin stem, Level level, BlockPos pos){
        Direction[] directions = {Direction.EAST, Direction.SOUTH, Direction.WEST, Direction.NORTH};

        for (Direction direction : directions) {
            BlockPos targetPos = pos.relative(direction);
            if (level.isEmptyBlock(targetPos)) {
                Registry<Block> registry = level.registryAccess().registryOrThrow(Registries.BLOCK);
                Block fruitBlock = registry.getOrThrow(stem.getFruit());
                Block attachedStemBlock = registry.getOrThrow(stem.getAttachedStem());

                level.setBlock(targetPos, fruitBlock.defaultBlockState(), Block.UPDATE_ALL);
                BlockState attachedState = attachedStemBlock.defaultBlockState();
                if (attachedState.hasProperty(HorizontalDirectionalBlock.FACING)) {
                    attachedState = attachedState.setValue(HorizontalDirectionalBlock.FACING, direction);
                }
                level.setBlockAndUpdate(pos, attachedState);
                return;
            }
        }
    }

    public static void growGrape(ServerLevel level, BlockPos pos) {//此方法借助ai编写
        final int radius = 2;
        final int minX = pos.getX() - radius;
        final int maxX = pos.getX() + radius;
        final int minY = pos.getY();
        final int maxY = pos.getY() + radius * 4;
        final int minZ = pos.getZ() - radius;
        final int maxZ = pos.getZ() + radius;

        Set<BlockPos> visited = new HashSet<>();
        Deque<BlockPos> queue = new ArrayDeque<>();

        visited.add(pos);
        queue.add(pos);

        int foundCount = 0; // 已搜索到的符合方块数量（出队计数）
        int bonemealSuccess = 0; // 成功施加骨粉的次数
        Direction[] allowDirection = {
                Direction.UP,
                Direction.NORTH,
                Direction.EAST,
                Direction.SOUTH,
                Direction.WEST
        }; //允许的方向

        while (!queue.isEmpty()) {
            BlockPos current = queue.poll();
            BlockState state = level.getBlockState(current);

            // 对当前方块或下方的果实施加骨粉（每个方块只会入队一次，因此只会施加一次）
            if (tryBonemeal(state, current, level)) {
                bonemealSuccess++;
            } else if (state.getValue(TrellisBlock.TYPE) != TrellisType.SINGLE) {
                BlockPos cropPos = current.below();
                BlockState cropState = level.getBlockState(cropPos);
                if (cropState.getBlock() instanceof GrapeCropBlock) {
                    if (tryBonemeal(cropState, cropPos, level)) {
                        bonemealSuccess++;
                    }
                }
            }

            foundCount++;

            // 结束条件：成功施加 4 次骨粉，或已搜索到 36 个符合方块
            if (foundCount >= 36 || bonemealSuccess >= 4) break;

            // 遍历允许的方向，寻找相连的方块
            for (Direction dir : allowDirection) {

                BlockPos neighbor = current.relative(dir);
                if (visited.contains(neighbor) || !isInRange(neighbor, minX, maxX, minY, maxY, minZ, maxZ)) continue;

                BlockState neighborState = level.getBlockState(neighbor);
                if (neighborState.getBlock() instanceof GrapevineTrellisBlock) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
    }

    private static boolean isInRange(BlockPos pos, int minX, int maxX, int minY, int maxY, int minZ, int maxZ) {
        return pos.getX() >= minX && pos.getX() <= maxX
                && pos.getY() >= minY && pos.getY() <= maxY
                && pos.getZ() >= minZ && pos.getZ() <= maxZ;
    }

    @Override
    public @Nullable BlockState getToolModifiedState(BlockState state, UseOnContext context, ItemAbility ability, boolean simulate) {
        if (ability.equals(ItemAbilities.HOE_TILL) && context.getLevel().getBlockState(context.getClickedPos().above()).isAir()) {
            return BlockRegister.RICH_SOIL_FARMLAND_BLOCK.get().defaultBlockState();
        }
        return null;
    }

    @Override
    public TriState canSustainPlant(BlockState state, BlockGetter level, BlockPos soilPosition, Direction facing, BlockState plant) {
        if(plant.getBlock() instanceof SugarCaneBlock){
            return TriState.TRUE;
        }
        return TriState.DEFAULT;
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> components, TooltipFlag flag) {
        if (!PonderCompat.PONDER_LOADED) {
            KaleidoscopeOrchard.addTooltip(components, this.getDescriptionId());
        }
    }
}
