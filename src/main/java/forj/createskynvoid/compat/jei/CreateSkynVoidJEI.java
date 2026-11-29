package forj.createskynvoid.compat.jei;

import com.simibubi.create.AllBlocks;
import forj.createskynvoid.CreateSkynVoid;
import forj.createskynvoid.compat.jei.category.SkyProcessingCategory;
import forj.createskynvoid.compat.jei.category.VoidProcessingCategory;
import forj.createskynvoid.recipe.ModRecipeTypes;
import forj.createskynvoid.recipe.SkyProcessingRecipe;
import forj.createskynvoid.recipe.VoidProcessingRecipe;
import forj.createskynvoid.registry.ModBlocks;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;

import java.util.List;

@JeiPlugin
public class CreateSkynVoidJEI implements IModPlugin {

    public static final ResourceLocation UID =
            ResourceLocation.fromNamespaceAndPath(CreateSkynVoid.MODID, "jei_plugin");

    @Override
    public ResourceLocation getPluginUid() { return UID; }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        IGuiHelper gui = registration.getJeiHelpers().getGuiHelper();
        registration.addRecipeCategories(
                new SkyProcessingCategory(gui),
                new VoidProcessingCategory(gui));
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        ItemStack fan = new ItemStack(AllBlocks.ENCASED_FAN.get());
        registration.addRecipeCatalyst(fan,
                SkyProcessingCategory.TYPE, VoidProcessingCategory.TYPE);
         registration.addRecipeCatalyst(new ItemStack(ModBlocks.BEDROCK_BREAKER.get()),
                 VoidProcessingCategory.TYPE);
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null) return;
        RecipeManager rm = level.getRecipeManager();

        RecipeType<SkyProcessingRecipe> skyType = ModRecipeTypes.SKY_PROCESSING.getType();
        List<RecipeHolder<SkyProcessingRecipe>> sky = rm.getAllRecipesFor(skyType);
        registration.addRecipes(SkyProcessingCategory.TYPE,
                sky.stream().map(RecipeHolder::value).toList());

        RecipeType<VoidProcessingRecipe> voidType = ModRecipeTypes.VOID_PROCESSING.getType();
        List<RecipeHolder<VoidProcessingRecipe>> voids = rm.getAllRecipesFor(voidType);
        registration.addRecipes(VoidProcessingCategory.TYPE,
                voids.stream().map(RecipeHolder::value).toList());
    }
}