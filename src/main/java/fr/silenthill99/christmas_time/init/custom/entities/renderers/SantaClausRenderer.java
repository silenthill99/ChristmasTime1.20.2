package fr.silenthill99.christmas_time.init.custom.entities.renderers;

import fr.silenthill99.christmas_time.Main;
import fr.silenthill99.christmas_time.init.custom.entities.ModModelLayer;
import fr.silenthill99.christmas_time.init.custom.entities.SantaClaus;
import fr.silenthill99.christmas_time.init.custom.entities.models.SantaClausModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class SantaClausRenderer extends MobRenderer<SantaClaus, SantaClausModel<SantaClaus>> {
    public SantaClausRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new SantaClausModel<>(pContext.bakeLayer(ModModelLayer.SANTA_CLAUS_LAYER)), 0.7f);
    }

    @Override
    public ResourceLocation getTextureLocation(SantaClaus pEntity) {
        return new ResourceLocation(Main.MODID, "/textures/entities/santa_claus.png");
    }
}
