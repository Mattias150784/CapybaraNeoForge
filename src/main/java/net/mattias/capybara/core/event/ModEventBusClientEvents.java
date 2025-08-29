package net.mattias.capybara.core.event;

import net.mattias.capybara.Capybara;
import net.mattias.capybara.core.entity.client.CapybaraModel;
import net.mattias.capybara.core.entity.client.ModModelLayers;
import net.mattias.capybara.core.entity.cosmetics.TopHatModel;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = Capybara.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModEventBusClientEvents {
    @SubscribeEvent
    public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ModModelLayers.CAPYBARA_LAYER, CapybaraModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.TOP_HAT_LAYER, TopHatModel::createBodyLayer);
    }
}