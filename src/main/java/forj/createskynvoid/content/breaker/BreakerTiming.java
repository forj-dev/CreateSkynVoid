package forj.createskynvoid.content.breaker;

import forj.createskynvoid.Config;
import net.minecraft.util.Mth;

public final class BreakerTiming {
    private BreakerTiming() {}

    public static int stageInterval(float rpm) {
        float total = Config.BREAKER_BASE_TICKS.get() * 256f / Math.max(1f, rpm);
        return Mth.clamp(Math.round(total / 10f), 1, 1200);
    }
}