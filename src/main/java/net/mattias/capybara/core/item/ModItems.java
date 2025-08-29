package net.mattias.capybara.core.item;


import net.mattias.capybara.Capybara;
import net.mattias.capybara.core.entity.ModEntities;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;


public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Capybara.MOD_ID);

    public static final Supplier<Item> CAPYBARA_SPAWN_EGG = ITEMS.register("capybara_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.CAPYBARA, 0x6e4c27, 0x9e7242, new Item.Properties()));

    public static final Supplier<Item> CAPYBARA_IRON_ARMOR = ITEMS.register("capybara_iron_armor",
            () -> new Item(new Item.Properties().stacksTo(1)));

    public static final Supplier<Item> CAPYBARA_GOLD_ARMOR = ITEMS.register("capybara_gold_armor",
            () -> new Item(new Item.Properties().stacksTo(1)));

    public static final Supplier<Item> CAPYBARA_DIAMOND_ARMOR = ITEMS.register("capybara_diamond_armor",
            () -> new Item(new Item.Properties().stacksTo(1)));

    public static final Supplier<Item> CAPYBARA_TOP_HAT = ITEMS.register("capybara_top_hat",
            () -> new Item(new Item.Properties()));



//    public static final RegistryObject<Item> CAPYBARA_SUPERMAN_CAPE = ITEMS.register("capybara_superman_cape",
//            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}