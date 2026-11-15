package com.crazydatavolt.kaleidoscopeorchard.block;

import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.ItemAbility;
import org.jetbrains.annotations.Nullable;

public class FruitTreeLogBlock extends RotatedPillarBlock {


    public FruitTreeLogBlock(MapColor color) {
        super(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(color));
    }


}
