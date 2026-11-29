package forj.createskynvoid.compat.jei.category;

import forj.createskynvoid.CreateSkynVoid;
import forj.createskynvoid.recipe.VoidProcessingRecipe;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.RecipeType;
import net.minecraft.network.chat.Component;

public class VoidProcessingCategory extends SkyVoidProcessingCategory<VoidProcessingRecipe> {

    public static final RecipeType<VoidProcessingRecipe> TYPE = RecipeType.create(
            CreateSkynVoid.MODID, "void_processing", VoidProcessingRecipe.class);

    public VoidProcessingCategory(IGuiHelper guiHelper) {
        super(guiHelper, Component.translatable("createskynvoid.jei.void_processing"));
    }

    @Override public RecipeType<VoidProcessingRecipe> getRecipeType() { return TYPE; }
    @Override protected boolean isSky() { return false; }
}