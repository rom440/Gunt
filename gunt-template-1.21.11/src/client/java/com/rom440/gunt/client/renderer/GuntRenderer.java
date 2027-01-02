package com.rom440.gunt.client.renderer;

import com.rom440.gunt.Gunt;
import com.rom440.gunt.entity.GuntEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.renderer.base.GeoRenderState;
import software.bernie.geckolib.renderer.layer.builtin.AutoGlowingGeoLayer;

/** Draws Gunt with GeckoLib (files with id "gunt_geo"). */
public class GuntRenderer<R extends LivingEntityRenderState & GeoRenderState> extends GeoEntityRenderer<GuntEntity, R> {
    public GuntRenderer(EntityRendererProvider.Context context) {
        super(context, new DefaultedEntityGeoModel<>(Gunt.id("gunt_geo")));
        withRenderLayer(new AutoGlowingGeoLayer<>(this));
    }
}
