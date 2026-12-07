package com.divinedogs.mod.item;

import com.divinedogs.mod.ModEntities;
import com.divinedogs.mod.entity.DivineDogEntity;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class DivineDogsTalismanItem extends Item {
    public static final int COOLDOWN_TICKS = 20 * 60; // 60 segundos de cooldown
    public static final int LIFETIME_TICKS = 20 * 30; // os caes ficam 30 segundos

    public DivineDogsTalismanItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level.isClientSide) {
            return InteractionResultHolder.success(stack);
        }
        ServerLevel server = (ServerLevel) level;

        Vec3 look = player.getLookAngle();
        Vec3 forward = new Vec3(look.x, 0, look.z);
        forward = forward.lengthSqr() < 1.0E-4 ? new Vec3(0, 0, 1) : forward.normalize();
        Vec3 right = new Vec3(-forward.z, 0, forward.x);
        Vec3 base = player.position().add(forward.scale(1.5));

        spawnDog(server, player, ModEntities.WHITE_DOG.get(), base.add(right.scale(1.5)));
        spawnDog(server, player, ModEntities.BLACK_DOG.get(), base.add(right.scale(-1.5)));

        server.playSound(null, player.blockPosition(), SoundEvents.WOLF_GROWL, SoundSource.PLAYERS, 1.0F, 1.2F);
        server.playSound(null, player.blockPosition(), SoundEvents.EVOKER_CAST_SPELL, SoundSource.PLAYERS, 0.8F, 1.0F);
        player.getCooldowns().addCooldown(this, COOLDOWN_TICKS);
        return InteractionResultHolder.consume(stack);
    }

    private void spawnDog(ServerLevel level, Player player, EntityType<DivineDogEntity> type, Vec3 pos) {
        DivineDogEntity dog = type.create(level);
        if (dog == null) return;
        dog.moveTo(pos.x, pos.y, pos.z, player.getYRot(), 0.0F);
        if (!level.noCollision(dog)) {
            dog.moveTo(player.getX(), player.getY(), player.getZ(), player.getYRot(), 0.0F);
        }
        dog.tame(player);
        dog.setLifeTicks(LIFETIME_TICKS);
        level.addFreshEntity(dog);
        level.sendParticles(ParticleTypes.POOF, dog.getX(), dog.getY() + 0.5, dog.getZ(), 15, 0.3, 0.3, 0.3, 0.02);
    }
}
