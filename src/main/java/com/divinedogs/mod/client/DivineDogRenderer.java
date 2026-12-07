package com.divinedogs.mod.client;

import com.divinedogs.mod.DivineDogsMod;
import com.divinedogs.mod.entity.DivineDogEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class DivineDogRenderer extends MobRenderer<DivineDogEntity, DivineDogModel<DivineDogEntity>> {
    private final ResourceLocation texture;

    public DivineDogRenderer(EntityRendererProvider.Context context, String texturePath) {
        super(context, new DivineDogModel<>(context.bakeLayer(DivineDogModel.LAYER_LOCATION)), 0.5F);
        this.texture = new ResourceLocation(DivineDogsMod.MODID, texturePath);
    }

    // o modelo e desenhado em escala 2x (mais detalhe); aqui volta ao tamanho certo
    @Override
    protected void scale(DivineDogEntity entity, PoseStack poseStack, float partialTick) {
        poseStack.scale(0.5F, 0.5F, 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(DivineDogEntity entity) {
        return texture;
    }
}
