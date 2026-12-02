package com.prehistoricsurvival.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.prehistoricsurvival.PrehistoricSurvival;
import com.prehistoricsurvival.entity.EntityAction;
import com.prehistoricsurvival.entity.GrowthStage;
import com.prehistoricsurvival.entity.TriceratopsEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Triceratops de estilo voxel detallado: cuerpo de barril, hombros elevados,
 * gola posterior, pico, tres cuernos y patas columnares. Las etapas tienen
 * siluetas propias y comparten un atlas UV 128x128.
 */
public class TriceratopsModel extends EntityModel<TriceratopsEntity> {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(new ResourceLocation(PrehistoricSurvival.MOD_ID, "triceratops"), "main");

    private final ModelPart root;
    private final ModelPart adult, teen, baby;
    private final ModelPart aHead, aTail, aFrill;
    private final ModelPart tHead, tTail, tFrill;
    private final ModelPart bHead, bTail, bFrill;
    private final ModelPart[] aLegs, tLegs, bLegs;

    public TriceratopsModel(ModelPart root) {
        this.root = root;
        adult = root.getChild("adult");
        teen = root.getChild("teen");
        baby = root.getChild("baby");
        aHead = adult.getChild("head"); aTail = adult.getChild("tail"); aFrill = aHead.getChild("frill");
        tHead = teen.getChild("head"); tTail = teen.getChild("tail"); tFrill = tHead.getChild("frill");
        bHead = baby.getChild("head"); bTail = baby.getChild("tail"); bFrill = bHead.getChild("frill");
        aLegs = legs(adult); tLegs = legs(teen); bLegs = legs(baby);
    }

    private static ModelPart[] legs(ModelPart parent) {
        return new ModelPart[]{parent.getChild("front_left"), parent.getChild("front_right"),
                parent.getChild("back_left"), parent.getChild("back_right")};
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        addAdult(root);
        addTeen(root);
        addBaby(root);
        return LayerDefinition.create(mesh, 128, 128);
    }

    private static void addAdult(PartDefinition root) {
        PartDefinition p = root.addOrReplaceChild("adult", CubeListBuilder.create(), PartPose.ZERO);
        // Torso profundo y ancho: la mayor masa queda sobre las cuatro patas.
        p.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-9f, -5f, -9f, 18f, 10f, 18f)
                .texOffs(0, 30).addBox(-7f, -7f, -7f, 14f, 5f, 10f)
                .texOffs(0, 50).addBox(-7f, 4f, -7f, 14f, 3f, 14f),
                PartPose.offset(0f, 14f, 1f));
        PartDefinition head = p.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0f, 11f, -7f));
        head.addOrReplaceChild("skull", CubeListBuilder.create()
                .texOffs(0, 69).addBox(-6f, -4f, -8f, 12f, 8f, 9f)
                .texOffs(44, 69).addBox(-5f, -2.5f, -12f, 10f, 5f, 5f)
                .texOffs(44, 69).addBox(-4f, 1.5f, -11f, 8f, 2f, 4f),
                PartPose.ZERO);
        // Cuerno nasal: base ancha y punta afinada.
        head.addOrReplaceChild("nose_horn_base", CubeListBuilder.create().texOffs(106, 0)
                .addBox(-1f, -6f, -10f, 2f, 3f, 2f), PartPose.ZERO);
        head.addOrReplaceChild("nose_horn_tip", CubeListBuilder.create().texOffs(116, 0)
                .addBox(-0.5f, -9f, -11f, 1f, 4f, 1f), PartPose.ZERO);
        // Cuernos supraorbitales, inclinados hacia delante.
        head.addOrReplaceChild("brow_left", CubeListBuilder.create().texOffs(106, 0)
                .addBox(4.5f, -7f, -5f, 2f, 3f, 2f)
                .texOffs(116, 0) .addBox(5f, -11f, -7f, 1f, 5f, 1f), PartPose.ZERO);
        head.addOrReplaceChild("brow_right", CubeListBuilder.create().texOffs(106, 0)
                .addBox(-6.5f, -7f, -5f, 2f, 3f, 2f)
                .texOffs(116, 0) .addBox(-6f, -11f, -7f, 1f, 5f, 1f), PartPose.ZERO);
        // Ojos y narinas oscuras, con un pequeño brillo.
        head.addOrReplaceChild("eye_left", CubeListBuilder.create().texOffs(106, 8)
                .addBox(5.7f, -2.5f, -6.5f, 1f, 1f, 1f), PartPose.ZERO);
        head.addOrReplaceChild("eye_right", CubeListBuilder.create().texOffs(106, 8)
                .addBox(-6.7f, -2.5f, -6.5f, 1f, 1f, 1f), PartPose.ZERO);
        head.addOrReplaceChild("nostrils", CubeListBuilder.create().texOffs(106, 12)
                .addBox(-2f, -0.5f, -12.1f, 1f, 1f, 1f)
                .addBox(1f, -0.5f, -12.1f, 1f, 1f, 1f), PartPose.ZERO);
        // Gola ósea amplia detrás del cráneo, con borde claro y pequeños nódulos.
        PartDefinition frill = head.addOrReplaceChild("frill", CubeListBuilder.create(), PartPose.offset(0f, -1f, -1f));
        frill.addOrReplaceChild("plate", CubeListBuilder.create().texOffs(0, 89)
                .addBox(-10f, -2f, 0f, 20f, 2f, 8f), PartPose.ZERO);
        frill.addOrReplaceChild("rim", CubeListBuilder.create().texOffs(58, 89)
                .addBox(-9f, -2.5f, 1f, 18f, 1f, 7f), PartPose.ZERO);
        frill.addOrReplaceChild("knobs", CubeListBuilder.create().texOffs(106, 20)
                .addBox(-9f, -3f, 1f, 2f, 2f, 2f)
                .addBox(-4f, -3.5f, 1f, 2f, 2f, 2f)
                .addBox(2f, -3.5f, 1f, 2f, 2f, 2f)
                .addBox(7f, -3f, 1f, 2f, 2f, 2f), PartPose.ZERO);
        addLegs(p, 6.5f, 16f, -5f, 6f, 4.5f, 9f, 4.5f, 2f);
        p.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(76, 25).addBox(-1.5f, -1.5f, 0f, 3f, 3f, 9f)
                .texOffs(76, 40).addBox(-1f, -1f, 8f, 2f, 2f, 6f),
                PartPose.offset(0f, 13f, 9f));
    }

    private static void addTeen(PartDefinition root) {
        PartDefinition p = root.addOrReplaceChild("teen", CubeListBuilder.create(), PartPose.ZERO);
        p.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0) .addBox(-7f, -4f, -7f, 14f, 8f, 14f)
                .texOffs(0, 30) .addBox(-6f, -5f, -5f, 12f, 3f, 8f),
                PartPose.offset(0f, 15f, 1f));
        PartDefinition head = p.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0f, 12f, -6f));
        head.addOrReplaceChild("skull", CubeListBuilder.create().texOffs(0, 69)
                .addBox(-5f, -3f, -7f, 10f, 7f, 8f)
                .texOffs(44, 69) .addBox(-4f, -2f, -10f, 8f, 4f, 4f), PartPose.ZERO);
        head.addOrReplaceChild("nose_horn", CubeListBuilder.create().texOffs(106, 0)
                .addBox(-0.75f, -5f, -9f, 1.5f, 3f, 2f), PartPose.ZERO);
        head.addOrReplaceChild("brow_left", CubeListBuilder.create().texOffs(106, 0)
                .addBox(3f, -5f, -4f, 1.5f, 2.5f, 1.5f), PartPose.ZERO);
        head.addOrReplaceChild("brow_right", CubeListBuilder.create().texOffs(106, 0)
                .addBox(-4.5f, -5f, -4f, 1.5f, 2.5f, 1.5f), PartPose.ZERO);
        PartDefinition frill = head.addOrReplaceChild("frill", CubeListBuilder.create(), PartPose.offset(0f, -1f, -1f));
        frill.addOrReplaceChild("plate", CubeListBuilder.create().texOffs(0, 89)
                .addBox(-8f, -1.5f, 0f, 16f, 2f, 6f), PartPose.ZERO);
        frill.addOrReplaceChild("rim", CubeListBuilder.create().texOffs(58, 89)
                .addBox(-7f, -2f, 1f, 14f, 1f, 5f), PartPose.ZERO);
        addLegs(p, 5f, 17f, -4f, 5f, 4f, 7f, 3.5f, 1.5f);
        p.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(76, 25)
                .addBox(-1.2f, -1f, 0f, 2.4f, 2f, 8f), PartPose.offset(0f, 14f, 7f));
    }

    private static void addBaby(PartDefinition root) {
        PartDefinition p = root.addOrReplaceChild("baby", CubeListBuilder.create(), PartPose.ZERO);
        p.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-5f, -3f, -5f, 10f, 6f, 10f), PartPose.offset(0f, 17f, 0f));
        PartDefinition head = p.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0f, 14f, -4f));
        head.addOrReplaceChild("skull", CubeListBuilder.create().texOffs(0, 69)
                .addBox(-4f, -3.5f, -6f, 8f, 7f, 7f)
                .texOffs(44, 69) .addBox(-3f, -2f, -8f, 6f, 4f, 3f), PartPose.ZERO);
        head.addOrReplaceChild("tiny_horns", CubeListBuilder.create().texOffs(106, 0)
                .addBox(-0.5f, -4.5f, -7f, 1f, 2f, 1f)
                .addBox(-3.2f, -4.5f, -3f, 1f, 2f, 1f)
                .addBox(2.2f, -4.5f, -3f, 1f, 2f, 1f), PartPose.ZERO);
        PartDefinition frill = head.addOrReplaceChild("frill", CubeListBuilder.create(), PartPose.offset(0f, -1f, -1f));
        frill.addOrReplaceChild("plate", CubeListBuilder.create().texOffs(0, 89)
                .addBox(-6f, -1f, 0f, 12f, 1.5f, 4f), PartPose.ZERO);
        addLegs(p, 3.5f, 19f, -3f, 4f, 3f, 5f, 2.5f, 1f);
        p.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(76, 25)
                .addBox(-1f, -0.75f, 0f, 2f, 1.5f, 6f), PartPose.offset(0f, 15f, 5f));
    }

    private static void addLegs(PartDefinition parent, float x, float y, float frontZ,
                                float backZ, float width, float height, float depth, float hoofHeight) {
        parent.addOrReplaceChild("front_left", leg(width, height, depth, hoofHeight), PartPose.offset(x, y, frontZ));
        parent.addOrReplaceChild("front_right", leg(width, height, depth, hoofHeight), PartPose.offset(-x, y, frontZ));
        parent.addOrReplaceChild("back_left", leg(width, height, depth, hoofHeight), PartPose.offset(x, y, backZ));
        parent.addOrReplaceChild("back_right", leg(width, height, depth, hoofHeight), PartPose.offset(-x, y, backZ));
    }

    private static CubeListBuilder leg(float width, float height, float depth, float hoofHeight) {
        return CubeListBuilder.create().texOffs(76, 0)
                .addBox(-width / 2f, 0f, -depth / 2f, width, height, depth)
                .texOffs(76, 15).addBox(-width / 2f - 0.25f, height - 1f, -depth / 2f - 0.25f,
                        width + 0.5f, hoofHeight, depth + 0.5f);
    }

    @Override
    public void setupAnim(TriceratopsEntity entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        GrowthStage stage = entity.getStage();
        adult.visible = stage == GrowthStage.ADULT;
        teen.visible = stage == GrowthStage.JUVENILE;
        baby.visible = stage == GrowthStage.BABY;
        ModelPart[] legs = stage == GrowthStage.BABY ? bLegs : stage == GrowthStage.JUVENILE ? tLegs : aLegs;
        ModelPart head = stage == GrowthStage.BABY ? bHead : stage == GrowthStage.JUVENILE ? tHead : aHead;
        ModelPart tail = stage == GrowthStage.BABY ? bTail : stage == GrowthStage.JUVENILE ? tTail : aTail;
        ModelPart frill = stage == GrowthStage.BABY ? bFrill : stage == GrowthStage.JUVENILE ? tFrill : aFrill;
        float move = entity.isInSittingPose() || entity.getAction() == EntityAction.SLEEPING ? 0f : limbSwingAmount;
        float swing = limbSwing * 0.58f;
        legs[0].xRot = Mth.cos(swing) * 0.72f * move;
        legs[1].xRot = Mth.cos(swing + Mth.PI) * 0.72f * move;
        legs[2].xRot = Mth.cos(swing + Mth.PI) * 0.72f * move;
        legs[3].xRot = Mth.cos(swing) * 0.72f * move;
        head.xRot = headPitch * Mth.DEG_TO_RAD + (move > 0.05f ? Mth.sin(ageInTicks * 0.12f) * 0.025f : 0f);
        head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        tail.yRot = Mth.sin(ageInTicks * 0.055f) * 0.07f + Mth.sin(swing) * 0.10f * move;
        frill.xRot = Mth.sin(ageInTicks * 0.08f) * 0.018f;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay,
                               float red, float green, float blue, float alpha) {
        root.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
