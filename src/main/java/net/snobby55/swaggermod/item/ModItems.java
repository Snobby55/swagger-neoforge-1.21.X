package net.snobby55.swaggermod.item;

import net.minecraft.world.food.Foods;
import net.minecraft.world.item.Rarity;
import net.snobby55.swaggermod.SwaggerMod;
import net.snobby55.swaggermod.item.custom.WandItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.snobby55.swaggermod.SwaggerMod;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SwaggerMod.MODID);

    public static final DeferredItem<Item> RADIUM = ITEMS.register("radium",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> GLOGNUT = ITEMS.register("glognut",
            () -> new Item(new Item.Properties().food(ModFoodProperties.GLOGNUT)));

    public static final DeferredItem<Item> WAND = ITEMS.register("stellar_wand",
            () -> new WandItem(new Item.Properties()
                    .durability(32)
                    .rarity(Rarity.EPIC)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
