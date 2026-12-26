package com.rom440.gunt.client;

import com.rom440.gunt.client.model.GuntModelLayers;
import com.rom440.gunt.client.renderer.GuntEntityRenderer;
import com.rom440.gunt.entity.GuntEntityTypes;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class GuntClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        GuntModelLayers.registerModelLayers();
        EntityRenderers.register(GuntEntityTypes.GUNT, GuntEntityRenderer::new);
    }
}
