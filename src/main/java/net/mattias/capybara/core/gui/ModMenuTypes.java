package net.mattias.capybara.core.gui;

import net.mattias.capybara.Capybara;
import net.mattias.capybara.core.entity.custom.CapybaraEntity;
import net.mattias.capybara.core.gui.inventory.CapybaraInventoryMenu;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.network.IContainerFactory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;


public class ModMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(BuiltInRegistries.MENU, Capybara.MOD_ID);

    public static final DeferredHolder<MenuType<?>, MenuType<CapybaraInventoryMenu>> CAPYBARA_INVENTORY =
            registerMenuType("capybara_inventory", CapybaraInventoryMenu::create);


    private static <T extends AbstractContainerMenu> DeferredHolder<MenuType<?>, MenuType<T>> registerMenuType(String name,
                                                                                                               IContainerFactory<T> factory) {
        return MENUS.register(name, () -> IMenuTypeExtension.create(factory));
    }

    public static void register(IEventBus eventBus) {
        MENUS.register(eventBus);
    }
}