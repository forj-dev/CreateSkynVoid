package forj.createskynvoid.registry;

import forj.createskynvoid.CreateSkynVoid;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

@SuppressWarnings("unused")
public class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(CreateSkynVoid.MODID);

    public static final DeferredItem<Item> BEDROCK_FRAGMENT =
            ITEMS.registerSimpleItem("bedrock_fragment", new Item.Properties().fireResistant().rarity(Rarity.UNCOMMON));

    public static final DeferredItem<Item> VOID_SEED =
            ITEMS.registerSimpleItem("void_seed", new Item.Properties().fireResistant().rarity(Rarity.RARE));

    public static final DeferredItem<BlockItem> BEDROCK_BREAKER =
            ITEMS.register("bedrock_breaker", () -> new BlockItem(
                    ModBlocks.BEDROCK_BREAKER.get(), new Item.Properties()));

    public static void register(IEventBus bus) { ITEMS.register(bus); }
}