package forj.createskynvoid.compat.jei;

import forj.createskynvoid.Config;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

import java.util.Comparator;
import java.util.List;

public final class DimensionInfo {

    public static List<ResourceKey<Level>> sorted(java.util.Set<ResourceKey<Level>> dims) {
        return dims.stream().sorted(Comparator
                .comparingInt(DimensionInfo::order)
                .thenComparing(k -> k.location().toString())).toList();
    }

    private static int order(ResourceKey<Level> key) {
        if (key == Level.OVERWORLD) return 0;
        if (key == Level.NETHER) return 1;
        if (key == Level.END) return 2;
        return 3;
    }

    public static ItemStack icon(ResourceKey<Level> key) {
        if (key == Level.OVERWORLD) return new ItemStack(Items.GRASS_BLOCK);
        if (key == Level.NETHER) return new ItemStack(Items.NETHERRACK);
        if (key == Level.END) return new ItemStack(Items.END_STONE);
        return new ItemStack(Items.COMPASS);
    }

    public static Component shortName(ResourceKey<Level> key) {
        String id = "createskynvoid.dim." + key.location().getPath();
        return Component.translatable(id);
    }

    public static int threshold(ResourceKey<Level> key, boolean sky) {
        Integer min = null, max = null;
        if (key == Level.OVERWORLD) {
            min = -64;
            max = 320;
        } else if (key == Level.NETHER || key == Level.END) {
            min = 0;
            max = 256;
        } else {
            ClientLevel level = Minecraft.getInstance().level;
            if (level != null && level.dimension() == key) {
                min = level.getMinBuildHeight();
                max = level.getMaxBuildHeight();
            }
        }
        if (min == null) return Integer.MIN_VALUE;
        return sky ? max + Config.SKY_EXCESS.get() : min - Config.VOID_EXCESS.get();
    }

    public static MutableComponent thresholdText(ResourceKey<Level> key, boolean sky) {
        int t = threshold(key, sky);
        if (t == Integer.MIN_VALUE)
            return Component.translatable(sky
                    ? "createskynvoid.jei.y_ge_height"
                    : "createskynvoid.jei.y_lt_height");
        return Component.translatable(sky
                ? "createskynvoid.jei.y_ge"
                : "createskynvoid.jei.y_lt")
                .append(String.valueOf(t));
    }
}