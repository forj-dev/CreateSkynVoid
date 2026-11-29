package forj.createskynvoid.recipe;

import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;

import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class VoidProcessingRecipe extends DimStandardProcessingRecipe<SingleRecipeInput> {
    public static final Factory<VoidProcessingRecipe> FACTORY = VoidProcessingRecipe::new;

    public VoidProcessingRecipe(DimProcessingRecipeParams params) {
        super(ModRecipeTypes.VOID_PROCESSING, params);
    }

    @Override
    protected boolean ingredientMatches(SingleRecipeInput inv, Level level) {
        if (inv.isEmpty())
            return false;
        return ingredients.get(0)
                .test(inv.getItem(0));
    }


    @Override
    protected int getMaxInputCount() {
        return 1;
    }

    @Override
    protected int getMaxOutputCount() {
        return 12;
    }
}
