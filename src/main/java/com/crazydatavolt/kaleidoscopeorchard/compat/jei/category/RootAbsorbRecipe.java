package com.crazydatavolt.kaleidoscopeorchard.compat.jei.category;

import net.minecraft.world.item.ItemStack;

import java.util.List;

public record RootAbsorbRecipe(
        List<ItemStack> inputs,
        List<ItemStack> outputs
) {}
