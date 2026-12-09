package fr.silenthill99.christmas_time.init.custom.entities;

import fr.silenthill99.christmas_time.Main;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;

public class ModModelLayer {
    public static final ModelLayerLocation SANTA_CLAUS_LAYER = new ModelLayerLocation(
            new ResourceLocation(Main.MODID, "santa_claus_layer"), "main"
    );
}
