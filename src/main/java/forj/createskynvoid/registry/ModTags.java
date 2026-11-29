package forj.createskynvoid.registry;

import forj.createskynvoid.CreateSkynVoid;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static final TagKey<Block> BEDROCK_BREAKABLE = TagKey.create(Registries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(CreateSkynVoid.MODID, "bedrock_breakable"));
}