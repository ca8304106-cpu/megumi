package com.divinedogs.mod;

import com.divinedogs.mod.entity.DivineDogEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, DivineDogsMod.MODID);

    public static final RegistryObject<EntityType<DivineDogEntity>> WHITE_DOG = ENTITIES.register("divine_dog_white",
            () -> EntityType.Builder.of(DivineDogEntity::new, MobCategory.CREATURE)
                    .sized(0.7F, 1.0F).clientTrackingRange(10).build("divine_dog_white"));

    public static final RegistryObject<EntityType<DivineDogEntity>> BLACK_DOG = ENTITIES.register("divine_dog_black",
            () -> EntityType.Builder.of(DivineDogEntity::new, MobCategory.CREATURE)
                    .sized(0.7F, 1.0F).clientTrackingRange(10).build("divine_dog_black"));
}
