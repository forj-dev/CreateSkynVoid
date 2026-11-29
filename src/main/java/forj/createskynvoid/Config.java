package forj.createskynvoid;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.IntValue SKY_EXCESS = BUILDER
            .comment("Sky Air will exist at Y>=maxBuildHeight+skyProcessExcessDistance")
            .defineInRange("skyProcessExcessDistance", 0, 0, 64);


    public static final ModConfigSpec.IntValue VOID_EXCESS = BUILDER
            .comment("Void Air will exist at Y<minBuildHeight-skyProcessExcessDistance")
            .defineInRange("voidProcessExcessDistance", 0, 0, 64);

    public static final ModConfigSpec.IntValue BREAKER_MIN_SPEED = BUILDER
            .comment("Minimum RPM for the Bedrock Breaker to make progress")
            .defineInRange("bedrockBreakerMinSpeed", 128, 1, 256);

    public static final ModConfigSpec.IntValue BREAKER_BASE_TICKS = BUILDER
            .comment("Ticks to break one bedrock at 256 RPM. progress/tick = (rpm/256)/this")
            .defineInRange("bedrockBreakerBaseTicks", 900, 20, 24000);


    public static final ModConfigSpec.DoubleValue DROP_FRAGMENT_CHANCE_1 = BUILDER
            .comment("Chance to drop a bedrock fragment when bedrock breaker breaks a bedrock")
            .defineInRange("fragmentDropChance1", 0.6, 0, 1);

    public static final ModConfigSpec.DoubleValue DROP_FRAGMENT_CHANCE_2 = BUILDER
            .comment("Chance to drop another bedrock fragment when bedrock breaker breaks a bedrock")
            .defineInRange("fragmentDropChance2", 0.15, 0, 1);


    static final ModConfigSpec SPEC = BUILDER.build();

}
