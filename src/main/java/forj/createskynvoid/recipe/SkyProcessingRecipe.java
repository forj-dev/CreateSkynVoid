package forj.createskynvoid.recipe;

import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;

import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class SkyProcessingRecipe extends DimStandardProcessingRecipe<SingleRecipeInput> {
    public static final Factory<SkyProcessingRecipe> FACTORY = SkyProcessingRecipe::new;

    public SkyProcessingRecipe(DimProcessingRecipeParams params) {
        super(ModRecipeTypes.SKY_PROCESSING, params);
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
