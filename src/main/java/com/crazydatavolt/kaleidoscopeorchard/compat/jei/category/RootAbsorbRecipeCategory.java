package com.crazydatavolt.kaleidoscopeorchard.compat.jei.category;

import com.crazydatavolt.kaleidoscopeorchard.KaleidoscopeOrchard;
import com.crazydatavolt.kaleidoscopeorchard.register.ItemRegister;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.widgets.IRecipeExtrasBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public class RootAbsorbRecipeCategory implements IRecipeCategory<RootAbsorbRecipe> {

    public static final RecipeType<RootAbsorbRecipe> TYPE =
            RecipeType.create(KaleidoscopeOrchard.MODID, "root_absorb", RootAbsorbRecipe.class);

    private final IDrawable icon;

    public RootAbsorbRecipeCategory(IGuiHelper guiHelper) {
        this.icon = guiHelper.createDrawableItemStack(
                new ItemStack(ItemRegister.FRUIT_TREE_ROOT.get()));
    }

    @Override
    public RecipeType<RootAbsorbRecipe> getRecipeType() {
        return TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable(KaleidoscopeOrchard.MODID + ".jei.root_absorb");
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public int getWidth() {
        return 62;
    }

    @Override
    public int getHeight() {
        return 31;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RootAbsorbRecipe recipe, IFocusGroup focuses) {
        builder.addInputSlot(1, 15).addItemStacks(recipe.inputs());
        builder.addInvisibleIngredients(RecipeIngredientRole.OUTPUT).addItemStacks(recipe.inputs());
        builder.addOutputSlot(45, 15).addItemStacks(recipe.outputs());
        builder.addSlot(RecipeIngredientRole.OUTPUT, 23, 0)
                .addItemStack(new ItemStack(ItemRegister.FRUIT_TREE_ROOT.get()));
    }

    @Override
    public void createRecipeExtras(IRecipeExtrasBuilder builder, RootAbsorbRecipe recipe, IFocusGroup focuses) {
        builder.addRecipeArrow().setPosition(20, 14);
    }
}
