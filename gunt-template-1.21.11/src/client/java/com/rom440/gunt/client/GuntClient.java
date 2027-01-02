package com.rom440.gunt.client;

import com.rom440.gunt.client.renderer.GuntRenderer;
import com.rom440.gunt.entity.GuntEntityTypes;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class GuntClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRenderers.register(GuntEntityTypes.GUNT, context -> new GuntRenderer<>(context));
    }
}
