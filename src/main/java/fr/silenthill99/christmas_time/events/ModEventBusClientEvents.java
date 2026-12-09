package fr.silenthill99.christmas_time.events;

import fr.silenthill99.christmas_time.Main;
import fr.silenthill99.christmas_time.init.custom.entities.ModModelLayer;
import fr.silenthill99.christmas_time.init.custom.entities.models.SantaClausModel;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, modid = Main.MODID, value = Dist.CLIENT)
public class ModEventBusClientEvents {
    @SubscribeEvent
    public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ModModelLayer.SANTA_CLAUS_LAYER, SantaClausModel::createBodyLayer);
    }
}
