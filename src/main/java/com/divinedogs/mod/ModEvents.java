package com.divinedogs.mod;

import com.divinedogs.mod.entity.DivineDogEntity;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DivineDogsMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEvents {
    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.WHITE_DOG.get(), DivineDogEntity.createAttributes().build());
        event.put(ModEntities.BLACK_DOG.get(), DivineDogEntity.createAttributes().build());
    }
}
