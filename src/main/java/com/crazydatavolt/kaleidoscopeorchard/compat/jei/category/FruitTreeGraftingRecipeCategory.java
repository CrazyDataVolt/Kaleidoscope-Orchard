package com.crazydatavolt.kaleidoscopeorchard.compat.jei.category;

import com.crazydatavolt.kaleidoscopeorchard.KaleidoscopeOrchard;
import com.crazydatavolt.kaleidoscopeorchard.register.ItemRegister;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.gui.widgets.IRecipeExtrasBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.model.data.ModelData;

public class FruitTreeGraftingRecipeCategory implements IRecipeCategory<FruitTreeGraftingRecipe> {

    public static final RecipeType<FruitTreeGraftingRecipe> TYPE =
            RecipeType.create(KaleidoscopeOrchard.MODID, "fruit_tree_grafting", FruitTreeGraftingRecipe.class);

    private final IDrawable icon;

    public FruitTreeGraftingRecipeCategory(IGuiHelper guiHelper) {
        this.icon = guiHelper.createDrawableItemStack(
                new ItemStack(ItemRegister.FRUIT_TREE_SAPLING.get()));
    }

    @Override
    public RecipeType<FruitTreeGraftingRecipe> getRecipeType() {
        return TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable(KaleidoscopeOrchard.MODID + ".jei.fruit_tree_grafting");
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public int getWidth() {
        return 64;
    }

    @Override
    public int getHeight() {
        return 32;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, FruitTreeGraftingRecipe recipe, IFocusGroup focuses) {
        builder.addInputSlot(1, 0)
                .addItemStacks(recipe.inputs())
                .setStandardSlotBackground();
        builder.addInvisibleIngredients(RecipeIngredientRole.OUTPUT)
                .addItemStacks(recipe.inputs());
        builder.addSlot(RecipeIngredientRole.OUTPUT, 1, 18)
                .addItemStack(new ItemStack(ItemRegister.FRUIT_TREE_SAPLING.get()));
    }

    @Override
    public void createRecipeExtras(IRecipeExtrasBuilder builder, FruitTreeGraftingRecipe recipe, IFocusGroup focuses) {
        builder.addRecipeArrow().setPosition(20, 9);
    }

    @Override
    public void draw(FruitTreeGraftingRecipe recipe, IRecipeSlotsView slotsView, GuiGraphics guiGraphics, double mouseX, double mouseY) {
        renderBlock(guiGraphics, recipe.output(), 57, 17, 16);
    }

    private static void renderBlock(GuiGraphics gui, BlockState state, int x, int y, int size) {
        PoseStack pose = gui.pose();
        pose.pushPose();
        pose.translate(x + size / 2.0, y + size / 2.0, 150);
        pose.scale((float) size, (float) -size, (float) size);
        pose.mulPose(Axis.XP.rotationDegrees(30));
        pose.mulPose(Axis.YP.rotationDegrees(225));


        Minecraft.getInstance().getBlockRenderer().renderSingleBlock(
                state,
                pose,
                gui.bufferSource(),
                LightTexture.FULL_BRIGHT,
                OverlayTexture.NO_OVERLAY,
                ModelData.EMPTY,
                RenderType.cutout());

        gui.flush();
        pose.popPose();
    }
}
