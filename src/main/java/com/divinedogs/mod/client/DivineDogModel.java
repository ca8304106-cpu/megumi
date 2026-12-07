package com.divinedogs.mod.client;

import com.divinedogs.mod.DivineDogsMod;
import com.divinedogs.mod.entity.DivineDogEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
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
 * GERADO AUTOMATICAMENTE (gen_divine.py). Modelo detalhado em escala 2x (1 unidade = 1/32 bloco),
 * textura 128x128. O renderer aplica scale(0.5).
 */
public class DivineDogModel<T extends DivineDogEntity> extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(new ResourceLocation(DivineDogsMod.MODID, "divine_dog"), "main");

    private final ModelPart root, head, jaw, earL, earR;
    private final ModelPart tail1, tail2, tail3;
    private final ModelPart flU, flL, frU, frL, hlU, hlL, hrU, hrL;

    public DivineDogModel(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.jaw = head.getChild("jaw");
        this.earL = head.getChild("ear_l");
        this.earR = head.getChild("ear_r");
        this.tail1 = root.getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
        this.tail3 = tail2.getChild("tail3");
        this.flU = root.getChild("fl_u"); this.flL = flU.getChild("fl_l");
        this.frU = root.getChild("fr_u"); this.frL = frU.getChild("fr_l");
        this.hlU = root.getChild("hl_u"); this.hlL = hlU.getChild("hl_l");
        this.hrU = root.getChild("hr_u"); this.hrL = hrU.getChild("hr_l");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition p_chest = root.addOrReplaceChild("chest",
                CubeListBuilder.create().texOffs(0, 0).addBox(-5.5F, 0F, 0F, 11F, 11F, 14F),
                PartPose.offsetAndRotation(0F, -6F, -14F, 0F, 0F, 0F));
        PartDefinition p_ruff = p_chest.addOrReplaceChild("ruff",
                CubeListBuilder.create().texOffs(0, 25).addBox(-6F, -1.5F, -1.5F, 12F, 13F, 8F),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition p_tuft_c1 = p_chest.addOrReplaceChild("tuft_c1",
                CubeListBuilder.create().texOffs(50, 60).addBox(-1F, -3F, -1F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(0F, 0F, 3F, -0.4F, 0F, 0F));
        PartDefinition p_tuft_c2 = p_chest.addOrReplaceChild("tuft_c2",
                CubeListBuilder.create().texOffs(50, 60).addBox(-1F, -3F, -1F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(0F, 0F, 9F, -0.4F, 0F, 0F));
        PartDefinition p_abdomen = root.addOrReplaceChild("abdomen",
                CubeListBuilder.create().texOffs(50, 0).addBox(-5F, 0F, 0F, 10F, 9F, 14F),
                PartPose.offsetAndRotation(0F, -5F, 0F, 0F, 0F, 0F));
        PartDefinition p_tuft_a1 = p_abdomen.addOrReplaceChild("tuft_a1",
                CubeListBuilder.create().texOffs(50, 60).addBox(-1F, -3F, -1F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(0F, 0F, 3F, -0.4F, 0F, 0F));
        PartDefinition p_tuft_a2 = p_abdomen.addOrReplaceChild("tuft_a2",
                CubeListBuilder.create().texOffs(50, 60).addBox(-1F, -3F, -1F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(0F, 0F, 9F, -0.4F, 0F, 0F));
        PartDefinition p_head = root.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(62, 25).addBox(-4.5F, -4F, -8F, 9F, 8F, 8F),
                PartPose.offsetAndRotation(0F, -4F, -14F, 0F, 0F, 0F));
        PartDefinition p_snout = p_head.addOrReplaceChild("snout",
                CubeListBuilder.create().texOffs(24, 46).addBox(-2.5F, -0.5F, -16F, 5F, 4F, 8F),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition p_nose = p_head.addOrReplaceChild("nose",
                CubeListBuilder.create().texOffs(66, 60).addBox(-2.5F, -1F, -17F, 5F, 3F, 1F),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition p_jaw = p_head.addOrReplaceChild("jaw",
                CubeListBuilder.create().texOffs(0, 60).addBox(-2F, 0F, -7F, 4F, 2F, 7F),
                PartPose.offsetAndRotation(0F, 3F, -9F, 0F, 0F, 0F));
        PartDefinition p_fang_l = p_jaw.addOrReplaceChild("fang_l",
                CubeListBuilder.create().texOffs(78, 60).addBox(1F, -2F, -7F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition p_fang_r = p_jaw.addOrReplaceChild("fang_r",
                CubeListBuilder.create().texOffs(78, 60).addBox(-2F, -2F, -7F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition p_cheek_l = p_head.addOrReplaceChild("cheek_l",
                CubeListBuilder.create().texOffs(98, 46).addBox(4.5F, -1F, -6F, 2F, 5F, 5F),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition p_cheek_r = p_head.addOrReplaceChild("cheek_r",
                CubeListBuilder.create().texOffs(98, 46).addBox(-6.5F, -1F, -6F, 2F, 5F, 5F),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition p_ear_l = p_head.addOrReplaceChild("ear_l",
                CubeListBuilder.create().texOffs(22, 60).addBox(-1.5F, -6F, -1F, 3F, 6F, 2F),
                PartPose.offsetAndRotation(3F, -4F, -2F, 0F, 0F, -0.15F));
        PartDefinition p_eartip_l = p_ear_l.addOrReplaceChild("eartip_l",
                CubeListBuilder.create().texOffs(58, 60).addBox(-1F, -3F, -1F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(0F, -6F, 0F, 0F, 0F, 0F));
        PartDefinition p_ear_r = p_head.addOrReplaceChild("ear_r",
                CubeListBuilder.create().texOffs(22, 60).addBox(-1.5F, -6F, -1F, 3F, 6F, 2F),
                PartPose.offsetAndRotation(-3F, -4F, -2F, 0F, 0F, 0.15F));
        PartDefinition p_eartip_r = p_ear_r.addOrReplaceChild("eartip_r",
                CubeListBuilder.create().texOffs(58, 60).addBox(-1F, -3F, -1F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(0F, -6F, 0F, 0F, 0F, 0F));
        PartDefinition p_fl_u = root.addOrReplaceChild("fl_u",
                CubeListBuilder.create().texOffs(96, 25).addBox(-2F, 0F, -2F, 4F, 11F, 4F),
                PartPose.offsetAndRotation(3.5F, 2F, -10F, 0F, 0F, 0F));
        PartDefinition p_fl_l = p_fl_u.addOrReplaceChild("fl_l",
                CubeListBuilder.create().texOffs(50, 46).addBox(-1.5F, 0F, -1.5F, 3F, 9F, 3F),
                PartPose.offsetAndRotation(0F, 11F, 0F, 0F, 0F, 0F));
        PartDefinition p_fl_p = p_fl_l.addOrReplaceChild("fl_p",
                CubeListBuilder.create().texOffs(32, 60).addBox(-2F, 0F, -3F, 4F, 2F, 5F),
                PartPose.offsetAndRotation(0F, 9F, 0F, 0F, 0F, 0F));
        PartDefinition p_fr_u = root.addOrReplaceChild("fr_u",
                CubeListBuilder.create().texOffs(96, 25).addBox(-2F, 0F, -2F, 4F, 11F, 4F),
                PartPose.offsetAndRotation(-3.5F, 2F, -10F, 0F, 0F, 0F));
        PartDefinition p_fr_l = p_fr_u.addOrReplaceChild("fr_l",
                CubeListBuilder.create().texOffs(50, 46).addBox(-1.5F, 0F, -1.5F, 3F, 9F, 3F),
                PartPose.offsetAndRotation(0F, 11F, 0F, 0F, 0F, 0F));
        PartDefinition p_fr_p = p_fr_l.addOrReplaceChild("fr_p",
                CubeListBuilder.create().texOffs(32, 60).addBox(-2F, 0F, -3F, 4F, 2F, 5F),
                PartPose.offsetAndRotation(0F, 9F, 0F, 0F, 0F, 0F));
        PartDefinition p_hl_u = root.addOrReplaceChild("hl_u",
                CubeListBuilder.create().texOffs(40, 25).addBox(-2.5F, 0F, -3F, 5F, 12F, 6F),
                PartPose.offsetAndRotation(3.5F, 1F, 11F, 0F, 0F, 0F));
        PartDefinition p_hl_l = p_hl_u.addOrReplaceChild("hl_l",
                CubeListBuilder.create().texOffs(50, 46).addBox(-1.5F, 0F, -1.5F, 3F, 9F, 3F),
                PartPose.offsetAndRotation(0F, 12F, 1F, 0F, 0F, 0F));
        PartDefinition p_hl_p = p_hl_l.addOrReplaceChild("hl_p",
                CubeListBuilder.create().texOffs(32, 60).addBox(-2F, 0F, -3F, 4F, 2F, 5F),
                PartPose.offsetAndRotation(0F, 9F, 0F, 0F, 0F, 0F));
        PartDefinition p_hr_u = root.addOrReplaceChild("hr_u",
                CubeListBuilder.create().texOffs(40, 25).addBox(-2.5F, 0F, -3F, 5F, 12F, 6F),
                PartPose.offsetAndRotation(-3.5F, 1F, 11F, 0F, 0F, 0F));
        PartDefinition p_hr_l = p_hr_u.addOrReplaceChild("hr_l",
                CubeListBuilder.create().texOffs(50, 46).addBox(-1.5F, 0F, -1.5F, 3F, 9F, 3F),
                PartPose.offsetAndRotation(0F, 12F, 1F, 0F, 0F, 0F));
        PartDefinition p_hr_p = p_hr_l.addOrReplaceChild("hr_p",
                CubeListBuilder.create().texOffs(32, 60).addBox(-2F, 0F, -3F, 4F, 2F, 5F),
                PartPose.offsetAndRotation(0F, 9F, 0F, 0F, 0F, 0F));
        PartDefinition p_tail1 = root.addOrReplaceChild("tail1",
                CubeListBuilder.create().texOffs(62, 46).addBox(-2F, 0F, -2F, 4F, 8F, 4F),
                PartPose.offsetAndRotation(0F, -4F, 14F, 1F, 0F, 0F));
        PartDefinition p_tail2 = p_tail1.addOrReplaceChild("tail2",
                CubeListBuilder.create().texOffs(0, 46).addBox(-3F, 0F, -3F, 6F, 8F, 6F),
                PartPose.offsetAndRotation(0F, 8F, 0F, -0.3F, 0F, 0F));
        PartDefinition p_tail3 = p_tail2.addOrReplaceChild("tail3",
                CubeListBuilder.create().texOffs(78, 46).addBox(-2.5F, 0F, -2.5F, 5F, 6F, 5F),
                PartPose.offsetAndRotation(0F, 8F, 0F, -0.4F, 0F, 0F));

        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks,
                          float netHeadYaw, float headPitch) {
        boolean angry = entity.isAggressive();
        this.head.yRot = netHeadYaw * ((float) Math.PI / 180F);
        this.head.xRot = headPitch * ((float) Math.PI / 180F) + (angry ? 0.15F : 0F);

        // mandibula abre quando ataca; orelhas pra tras
        this.jaw.xRot = angry ? 0.45F : 0.0F;
        this.earL.xRot = angry ? -0.5F : 0F;
        this.earR.xRot = angry ? -0.5F : 0F;

        // patas: coxa balanca, canela dobra
        float swing = limbSwing * 0.6662F;
        float amp = 1.1F * limbSwingAmount;
        this.flU.xRot = Mth.cos(swing) * amp;
        this.frU.xRot = Mth.cos(swing + (float) Math.PI) * amp;
        this.hlU.xRot = Mth.cos(swing + (float) Math.PI) * amp;
        this.hrU.xRot = Mth.cos(swing) * amp;
        float bend = 0.9F * limbSwingAmount;
        this.flL.xRot = (Mth.cos(swing + 1.2F) * 0.5F + 0.5F) * bend;
        this.frL.xRot = (Mth.cos(swing + 1.2F + (float) Math.PI) * 0.5F + 0.5F) * bend;
        this.hlL.xRot = -(Mth.cos(swing + 1.2F + (float) Math.PI) * 0.5F + 0.5F) * bend * 0.7F;
        this.hrL.xRot = -(Mth.cos(swing + 1.2F) * 0.5F + 0.5F) * bend * 0.7F;

        // rabo felpudo: sobe quando ataca, balanca em onda
        this.tail1.xRot = angry ? 1.9F : 1.0F;
        this.tail1.yRot = Mth.cos(ageInTicks * 0.3F) * 0.2F;
        this.tail2.xRot = -0.3F;
        this.tail2.yRot = Mth.cos(ageInTicks * 0.3F - 0.6F) * 0.25F;
        this.tail3.xRot = -0.4F;
        this.tail3.yRot = Mth.cos(ageInTicks * 0.3F - 1.2F) * 0.3F;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight,
                               int packedOverlay, float r, float g, float b, float a) {
        this.root.render(poseStack, buffer, packedLight, packedOverlay, r, g, b, a);
    }
}
