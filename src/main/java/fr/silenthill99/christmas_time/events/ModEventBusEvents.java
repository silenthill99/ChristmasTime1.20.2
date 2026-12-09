package fr.silenthill99.christmas_time.events;

import fr.silenthill99.christmas_time.Main;
import fr.silenthill99.christmas_time.init.ModEntityType;
import fr.silenthill99.christmas_time.init.custom.entities.SantaClaus;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, modid = Main.MODID)
public class ModEventBusEvents {
    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntityType.SANTA_CLAUS.get(), SantaClaus.createAttributes());
    }
}
