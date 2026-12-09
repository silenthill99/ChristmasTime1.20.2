package fr.silenthill99.christmas_time.init;

import fr.silenthill99.christmas_time.Main;
import fr.silenthill99.christmas_time.init.custom.entities.SantaClaus;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModEntityType {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPE = DeferredRegister.create(Registries.ENTITY_TYPE, Main.MODID);
    public static final RegistryObject<EntityType<SantaClaus>> SANTA_CLAUS = ENTITY_TYPE.register("santa_claus",
            () -> EntityType.Builder.of(SantaClaus::new, MobCategory.AMBIENT).sized(1, 2).build("santa_claus"));
}
