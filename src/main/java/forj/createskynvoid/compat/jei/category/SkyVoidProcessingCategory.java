package forj.createskynvoid.compat.jei.category;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.AllPartialModels;
import com.simibubi.create.compat.jei.category.CreateRecipeCategory;
import com.simibubi.create.compat.jei.category.animations.AnimatedKinetics;
import com.simibubi.create.content.processing.recipe.ProcessingOutput;
import com.simibubi.create.foundation.gui.AllGuiTextures;
import com.simibubi.create.foundation.utility.CreateLang;
import forj.createskynvoid.CreateSkynVoid;
import forj.createskynvoid.compat.jei.DimensionInfo;
import forj.createskynvoid.recipe.DimStandardProcessingRecipe;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.createmod.catnip.gui.element.GuiGameElement;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.List;

/**
 * Shared layout for the sky/void fan processing JEI pages.
 *
 * <p>The page is a vertically mirrored pair:
 * <ul>
 *     <li>sky: banner on top, fan in the middle, input &rarr; outputs along the bottom;</li>
 *     <li>void: input &rarr; outputs along the top, fan in the middle, banner on the bottom.</li>
 * </ul>
 * Dimension icons sit in the left middle area, all text lives in tooltips.
 */
@ParametersAreNonnullByDefault
public abstract class SkyVoidProcessingCategory<T extends DimStandardProcessingRecipe<SingleRecipeInput>>
        implements IRecipeCategory<T> {

    public static final int WIDTH = 190;
    public static final int HEIGHT = 104;

    private static final int BANNER_WIDTH = 172;
    private static final int BANNER_HEIGHT = 22;
    private static final int BANNER_X = (WIDTH - BANNER_WIDTH) / 2;
    private static final int BANNER_Y = 8;

    private static final int DIM_X = 10;
    private static final int DIM_SIZE = 16;
    private static final int DIM_STEP = 18;
    private static final int DIM_CENTER_Y = 52;

    private static final int SLOT_SIZE = 18;
    private static final int INPUT_X = 20;
    private static final int FLOW_Y = 78;

    private static final int ARROW_X = 54;
    private static final int ARROW_Y = 82;
    private static final int ARROW_HEIGHT = 10;

    private static final int OUT_X = 136;
    private static final int OUT_STEP = 19;
    private static final int OUT_COLS = 3;

    private static final int FAN_SCALE = 30;
    private static final int FAN_X = 73;
    private static final int FAN_Y = 70;
    private static final int FAN_HEIGHT = 30;
    private static final int SHADOW_DX = -8;
    private static final int SHADOW_DY = -2;

    private final Component title;
    private final IDrawable icon;
    private final IDrawable banner;

    protected SkyVoidProcessingCategory(IGuiHelper guiHelper, Component title) {
        this.title = title;
        this.icon = new CatalystIcon(guiHelper, isSky());
        this.banner = guiHelper.drawableBuilder(
                        texture((isSky() ? "sky" : "void") + "_banner"),
                        0, 0, BANNER_WIDTH, BANNER_HEIGHT)
                .setTextureSize(BANNER_WIDTH, BANNER_HEIGHT)
                .build();
    }

    private static ResourceLocation texture(String name) {
        return ResourceLocation.fromNamespaceAndPath(CreateSkynVoid.MODID, "textures/gui/jei/" + name + ".png");
    }

    protected abstract boolean isSky();

    @Override
    public @NotNull Component getTitle() {
        return title;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public int getWidth() {
        return WIDTH;
    }

    @Override
    public int getHeight() {
        return HEIGHT;
    }

    // ------------------------------------------------------------------
    // layout
    // ------------------------------------------------------------------

    private int mirrorY(int y, int height) {
        return isSky() ? y : HEIGHT - y - height;
    }

    private int bannerY() {
        return mirrorY(BANNER_Y, BANNER_HEIGHT);
    }

    private int inputY() {
        return mirrorY(FLOW_Y, SLOT_SIZE);
    }

    private int arrowY() {
        return mirrorY(ARROW_Y, ARROW_HEIGHT);
    }

    private int fanY() {
        return isSky() ? FAN_Y : HEIGHT - (FAN_Y - FAN_HEIGHT);
    }

    private int outputY(int row) {
        return isSky() ? FLOW_Y - row * OUT_STEP : inputY() + row * OUT_STEP;
    }

    private static int outputColumns(int count) {
        return count > OUT_COLS * OUT_COLS ? OUT_COLS + 1 : OUT_COLS;
    }

    private static int outputX0(int count) {
        return OUT_X - (outputColumns(count) - OUT_COLS) * OUT_STEP;
    }

    /**
     * Top coordinate of the vertical dimension icon column. The column is centred in the free
     * left area and clamped, so it never runs into the banner or the flow row.
     */
    private int dimTop(int count) {
        if (count <= 0) return DIM_CENTER_Y;
        int span = DIM_SIZE + (count - 1) * DIM_STEP;
        int centered = DIM_CENTER_Y - span / 2;
        int minTop = isSky() ? BANNER_Y + BANNER_HEIGHT + 2 : 22;
        int maxTop = (isSky() ? HEIGHT : bannerY()) - 2 - span;
        return Math.max(minTop, Math.min(centered, maxTop));
    }

    // ------------------------------------------------------------------
    // recipe layout
    // ------------------------------------------------------------------

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, T recipe, IFocusGroup focuses) {
        List<ResourceKey<Level>> dims = DimensionInfo.sorted(recipe.getAllowedDimensions());
        int top = dimTop(dims.size());
        for (int i = 0; i < dims.size(); i++) {
            ResourceKey<Level> dim = dims.get(i);
            builder.addSlot(RecipeIngredientRole.RENDER_ONLY, DIM_X, top + i * DIM_STEP)
                    .addItemStack(DimensionInfo.icon(dim))
                    .addRichTooltipCallback((view, tooltip) -> {
                        tooltip.add(DimensionInfo.shortName(dim).copy().withStyle(ChatFormatting.GOLD));
                        tooltip.add(DimensionInfo.thresholdText(dim, isSky()).withStyle(ChatFormatting.GRAY));
                    });
        }

        builder.addSlot(RecipeIngredientRole.INPUT, INPUT_X, inputY())
                .setBackground(CreateRecipeCategory.getRenderedSlot(), -1, -1)
                .addIngredients(recipe.getItemIngredients().get(0));

        List<ProcessingOutput> outputs = recipe.getOutputs();
        int columns = outputColumns(outputs.size());
        int x0 = outputX0(outputs.size());
        for (int i = 0; i < outputs.size(); i++) {
            ProcessingOutput output = outputs.get(i);
            builder.addSlot(RecipeIngredientRole.OUTPUT,
                            x0 + (i % columns) * OUT_STEP, outputY(i / columns))
                    .setBackground(CreateRecipeCategory.getRenderedSlot(output), -1, -1)
                    .addItemStack(output.getStack())
                    .addRichTooltipCallback((view, tooltip) -> {
                        float chance = output.getChance();
                        if (chance != 1)
                            tooltip.add(CreateLang.translateDirect("recipe.processing.chance",
                                            chance < 0.01 ? "<1" : (int) (chance * 100))
                                    .withStyle(ChatFormatting.GOLD));
                    });
        }
    }

    // ------------------------------------------------------------------
    // rendering
    // ------------------------------------------------------------------

    @Override
    public void draw(T recipe, IRecipeSlotsView view, GuiGraphics g, double mouseX, double mouseY) {
        AllGuiTextures.JEI_SHADOW.render(g, FAN_X + SHADOW_DX, fanY() + SHADOW_DY);
        AllGuiTextures.JEI_LONG_ARROW.render(g, ARROW_X, arrowY());

        banner.draw(g, BANNER_X, bannerY());

        PoseStack matrixStack = g.pose();
        matrixStack.pushPose();
        matrixStack.translate(FAN_X, fanY(), 0);
        matrixStack.mulPose(Axis.XP.rotationDegrees(-15f));
        matrixStack.mulPose(Axis.YP.rotationDegrees(22.5f));

        if (isSky()) {
            AnimatedKinetics.defaultBlockElement(AllPartialModels.ENCASED_FAN_INNER)
                    .rotateBlock(AnimatedKinetics.getCurrentAngle() * 16, 90, -90)
                    .scale(FAN_SCALE)
                    .render(g);

            AnimatedKinetics.defaultBlockElement(AllBlocks.ENCASED_FAN.getDefaultState())
                    .rotateBlock(-90, 180, 0)
                    .atLocal(0, 0, 0)
                    .scale(FAN_SCALE)
                    .render(g);
        } else {
            AnimatedKinetics.defaultBlockElement(AllPartialModels.SHAFT)
                    .rotateBlock(0, AnimatedKinetics.getCurrentAngle() * 16, 0)
                    .scale(FAN_SCALE)
                    .render(g);

            AnimatedKinetics.defaultBlockElement(AllBlocks.ENCASED_FAN.getDefaultState())
                    .rotateBlock(90, 180, 0)
                    .atLocal(0, 0, 0)
                    .scale(FAN_SCALE)
                    .render(g);
        }

        matrixStack.popPose();
    }

    @Override
    public void getTooltip(ITooltipBuilder tooltip, T recipe, IRecipeSlotsView view,
                           double mouseX, double mouseY) {
        boolean onBanner = mouseX >= BANNER_X && mouseX <= BANNER_X + BANNER_WIDTH
                && mouseY >= bannerY() && mouseY <= bannerY() + BANNER_HEIGHT;
        int fanTop = Math.min(fanY(), fanY() - FAN_HEIGHT);
        boolean onFan = mouseX >= FAN_X - 22 && mouseX <= FAN_X + 32
                && mouseY >= fanTop - 2 && mouseY <= fanTop + FAN_HEIGHT + 12;
        if (!onBanner && !onFan) return;

        tooltip.add(Component.translatable(isSky()
                ? "createskynvoid.jei.sky_hint"
                : "createskynvoid.jei.void_hint").withStyle(ChatFormatting.GRAY));

        List<ResourceKey<Level>> dims = DimensionInfo.sorted(recipe.getAllowedDimensions());
        if (dims.isEmpty()) {
            tooltip.add(Component.translatable("createskynvoid.jei.any_dim").withStyle(ChatFormatting.GOLD));
            tooltip.add(airCurrentText(currentDim()));
        } else {
            for (ResourceKey<Level> dim : dims) {
                MutableComponent line = DimensionInfo.shortName(dim).copy()
                        .append("  ")
                        .append(DimensionInfo.thresholdText(dim, isSky()));
                tooltip.add(line.withStyle(ChatFormatting.GRAY));
            }
        }
    }

    private MutableComponent airCurrentText(ResourceKey<Level> dim) {
        return Component.translatable("createskynvoid.jei.air_current")
                .append(DimensionInfo.thresholdText(dim, isSky()))
                .withStyle(ChatFormatting.GRAY);
    }

    private static ResourceKey<Level> currentDim() {
        var level = Minecraft.getInstance().level;
        return level != null ? level.dimension() : Level.OVERWORLD;
    }

    // ------------------------------------------------------------------
    // category icon: fan blade with the catalyst glyph in the bottom right corner
    // ------------------------------------------------------------------

    private static final class CatalystIcon implements IDrawable {
        private static final int SIZE = 18;

        private final ItemStack blade;
        private final IDrawable catalyst;

        private CatalystIcon(IGuiHelper guiHelper, boolean sky) {
            this.blade = AllItems.PROPELLER.asStack();
            this.catalyst = guiHelper.drawableBuilder(
                            texture((sky ? "sky" : "void") + "_catalyst"),
                            0, 0, 8, 8)
                    .setTextureSize(8, 8)
                    .build();
        }

        @Override
        public int getWidth() {
            return SIZE;
        }

        @Override
        public int getHeight() {
            return SIZE;
        }

        @Override
        public void draw(GuiGraphics g, int x, int y) {
            RenderSystem.enableDepthTest();
            PoseStack matrixStack = g.pose();
            matrixStack.pushPose();
            matrixStack.translate(x + 1, y + 1, 0);
            GuiGameElement.of(blade).render(g);
            matrixStack.popPose();

            catalyst.draw(g, x + 10, y + 10);
        }
    }
}
