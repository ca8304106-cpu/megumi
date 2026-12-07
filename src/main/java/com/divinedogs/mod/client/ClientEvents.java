package com.divinedogs.mod.client;

import com.divinedogs.mod.DivineDogsMod;
import com.divinedogs.mod.ModEntities;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DivineDogsMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEvents {
    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(DivineDogModel.LAYER_LOCATION, DivineDogModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.WHITE_DOG.get(),
                ctx -> new DivineDogRenderer(ctx, "textures/entity/divine_dog_white.png"));
        event.registerEntityRenderer(ModEntities.BLACK_DOG.get(),
                ctx -> new DivineDogRenderer(ctx, "textures/entity/divine_dog_black.png"));
    }
}
