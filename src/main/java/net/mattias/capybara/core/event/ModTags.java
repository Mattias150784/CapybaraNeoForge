package net.mattias.capybara.core.event;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.mattias.capybara.Capybara;

public class ModTags {
    public static class Items {
        public static final TagKey<Item> CAPYBARA_COSMETICS = tag("capybara_cosmetics");
        public static final TagKey<Item> CAPYBARA_ARMOR = tag("capybara_armor");

        private static TagKey<Item> tag(String name) {
            return TagKey.create(Registries.ITEM,  ResourceLocation.fromNamespaceAndPath(Capybara.MOD_ID, name));
        }
    }
}