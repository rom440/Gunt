package com.rom440.gunt.client.model;

import com.rom440.gunt.Gunt;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;

public final class GuntModelLayers {
    public static final ModelLayerLocation GUNT =
            new ModelLayerLocation(Gunt.id("gunt"), "main");

    private GuntModelLayers() {
    }

    public static void registerModelLayers() {
        EntityModelLayerRegistry.registerModelLayer(GUNT, GuntEntityModel::createBodyLayer);
    }
}
