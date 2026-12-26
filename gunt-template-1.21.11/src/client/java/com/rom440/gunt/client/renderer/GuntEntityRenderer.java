package com.rom440.gunt.client.renderer;

import com.rom440.gunt.Gunt;
import com.rom440.gunt.client.model.GuntEntityModel;
import com.rom440.gunt.client.model.GuntModelLayers;
import com.rom440.gunt.client.state.GuntEntityRenderState;
import com.rom440.gunt.entity.GuntEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class GuntEntityRenderer extends MobRenderer<GuntEntity, GuntEntityRenderState, GuntEntityModel> {
    private static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath(Gunt.MOD_ID, "textures/entity/gunt.png");

    public GuntEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new GuntEntityModel(context.bakeLayer(GuntModelLayers.GUNT)), 0.9F);
    }

    @Override
    public GuntEntityRenderState createRenderState() {
        return new GuntEntityRenderState();
    }

    @Override
    public Identifier getTextureLocation(GuntEntityRenderState state) {
        return TEXTURE;
    }
}
