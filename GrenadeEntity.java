package com.example.grenademod;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;

public class GrenadeEntity extends ThrowableItemProjectile {
    // Сила взрыва: у ТНТ 4.0
    private static final float POWER = 3.0F;

    public GrenadeEntity(EntityType<? extends GrenadeEntity> type, Level level) {
        super(type, level);
    }

    public GrenadeEntity(LivingEntity owner, Level level) {
        super(GrenadeMod.GRENADE_ENTITY.get(), owner, level);
    }

    @Override
    protected Item getDefaultItem() {
        return GrenadeMod.GRENADE.get();
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (!level().isClientSide) {
            level().explode(this, getX(), getY(), getZ(), POWER, Level.ExplosionInteraction.TNT);
            discard();
        }
    }
}
