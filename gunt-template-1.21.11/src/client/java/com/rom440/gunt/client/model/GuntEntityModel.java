package com.rom440.gunt.client.model;

import com.rom440.gunt.client.state.GuntEntityRenderState;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

/**
 * Temporary hand-built six-block-tall model used to test spawning and rendering.
 * It is not yet the final Blockbench/GeckoLib model.
 */
public class GuntEntityModel extends EntityModel<GuntEntityRenderState> {
    private final ModelPart head;
    private final ModelPart leftArm;
    private final ModelPart rightArm;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;

    public GuntEntityModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.leftArm = root.getChild("left_arm");
        this.rightArm = root.getChild("right_arm");
        this.leftLeg = root.getChild("left_leg");
        this.rightLeg = root.getChild("right_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild(
                "head",
                CubeListBuilder.create().texOffs(0, 0)
                        .addBox(-8.0F, -24.0F, -8.0F, 16.0F, 24.0F, 16.0F),
                PartPose.ZERO
        );

        root.addOrReplaceChild(
                "body",
                CubeListBuilder.create().texOffs(80, 0)
                        .addBox(-8.0F, 0.0F, -5.0F, 16.0F, 40.0F, 10.0F),
                PartPose.ZERO
        );

        root.addOrReplaceChild(
                "left_arm",
                CubeListBuilder.create().texOffs(0, 64)
                        .addBox(-3.0F, 0.0F, -3.0F, 6.0F, 64.0F, 6.0F),
                PartPose.offset(-11.0F, 4.0F, 0.0F)
        );

        root.addOrReplaceChild(
                "right_arm",
                CubeListBuilder.create().texOffs(32, 64)
                        .addBox(-3.0F, 0.0F, -3.0F, 6.0F, 64.0F, 6.0F),
                PartPose.offset(11.0F, 4.0F, 0.0F)
        );

        root.addOrReplaceChild(
                "left_leg",
                CubeListBuilder.create().texOffs(64, 64)
                        .addBox(-4.0F, 0.0F, -4.0F, 8.0F, 32.0F, 8.0F),
                PartPose.offset(-4.0F, 40.0F, 0.0F)
        );

        root.addOrReplaceChild(
                "right_leg",
                CubeListBuilder.create().texOffs(96, 64)
                        .addBox(-4.0F, 0.0F, -4.0F, 8.0F, 32.0F, 8.0F),
                PartPose.offset(4.0F, 40.0F, 0.0F)
        );

        // The existing Gunt skin is 1024x1024, so the model layer must match it.
        return LayerDefinition.create(mesh, 1024, 1024);
    }

    @Override
    public void setupAnim(GuntEntityRenderState state) {
        super.setupAnim(state);

        this.head.xRot = state.xRot * Mth.DEG_TO_RAD;
        this.head.yRot = state.yRot * Mth.DEG_TO_RAD;

        float walkPosition = state.walkAnimationPos;
        float walkSpeed = state.walkAnimationSpeed;
        this.leftArm.xRot = Mth.cos(walkPosition * 0.6662F + Mth.PI) * 0.55F * walkSpeed;
        this.rightArm.xRot = Mth.cos(walkPosition * 0.6662F) * 0.55F * walkSpeed;
        this.leftLeg.xRot = Mth.cos(walkPosition * 0.6662F) * 0.8F * walkSpeed;
        this.rightLeg.xRot = Mth.cos(walkPosition * 0.6662F + Mth.PI) * 0.8F * walkSpeed;
    }
}
