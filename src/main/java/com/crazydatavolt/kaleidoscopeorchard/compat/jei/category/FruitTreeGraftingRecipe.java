package com.crazydatavolt.kaleidoscopeorchard.compat.jei.category;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public record FruitTreeGraftingRecipe(
        List<ItemStack> inputs,
        BlockState output
) {}
