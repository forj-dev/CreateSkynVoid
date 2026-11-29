package forj.createskynvoid.compat.jei.category;

import forj.createskynvoid.CreateSkynVoid;
import forj.createskynvoid.recipe.SkyProcessingRecipe;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.RecipeType;
import net.minecraft.network.chat.Component;

public class SkyProcessingCategory extends SkyVoidProcessingCategory<SkyProcessingRecipe> {

    public static final RecipeType<SkyProcessingRecipe> TYPE = RecipeType.create(
            CreateSkynVoid.MODID, "sky_processing", SkyProcessingRecipe.class);

    public SkyProcessingCategory(IGuiHelper guiHelper) {
        super(guiHelper, Component.translatable("createskynvoid.jei.sky_processing"));
    }

    @Override public RecipeType<SkyProcessingRecipe> getRecipeType() { return TYPE; }
    @Override protected boolean isSky() { return true; }
}