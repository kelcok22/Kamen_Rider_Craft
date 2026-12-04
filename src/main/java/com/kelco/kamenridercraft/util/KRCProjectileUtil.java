package com.kelco.kamenridercraft.util;

import com.kelco.kamenridercraft.effects.EffectCore;
import com.kelco.kamenridercraft.entity.base_entities.BaseProjectileEntity;
import com.kelco.kamenridercraft.item.base_items.SuperNeoBaseBlasterItem;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.*;
import net.minecraft.world.entity.projectile.windcharge.WindCharge;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

public class KRCProjectileUtil {
    public static void fireArrow(LivingEntity user, Vec3 vec3, Item blaster, float projDamage, float drawTime, int drawTick) {
        ItemStack arrow = new ItemStack(Items.ARROW, 1);
        SpectralArrow arrowEntity = new SpectralArrow(user.level(), user, arrow, blaster.getDefaultInstance());
        arrowEntity.pickup = AbstractArrow.Pickup.DISALLOWED;
        arrowEntity.setPos(arrowEntity.getX(), user.getY(0.6) + 0.5, arrowEntity.getZ());
        arrowEntity.setBaseDamage(projDamage / 2);

        if (drawTime != 0) {
            arrowEntity.addDeltaMovement(user.getLookAngle().scale(((double) 3 / drawTime) * drawTick));
        } else {
            arrowEntity.addDeltaMovement(user.getLookAngle().scale(3));
        }
        if (user.hasEffect(EffectCore.SHOT_BOOST)) {
            arrowEntity.addDeltaMovement(user.getLookAngle().scale(1));
        }
        user.level().addFreshEntity(arrowEntity);
    }

    public static void fireSpectralArrow(LivingEntity user, Vec3 vec3, Item blaster, float projDamage, float drawTime, int drawTick) {
        ItemStack arrow = new ItemStack(Items.SPECTRAL_ARROW, 1);
        SpectralArrow arrowEntity = new SpectralArrow(user.level(), user, arrow, blaster.getDefaultInstance());
        arrowEntity.pickup = AbstractArrow.Pickup.DISALLOWED;
        arrowEntity.setPos(arrowEntity.getX(), user.getY(0.6) + 0.5, arrowEntity.getZ());
        arrowEntity.setBaseDamage(projDamage / 2);

        if (drawTime != 0) {
            arrowEntity.addDeltaMovement(user.getLookAngle().scale(((double) 3 / drawTime) * drawTick));
        } else {
            arrowEntity.addDeltaMovement(user.getLookAngle().scale(3));
        }
        if (user.hasEffect(EffectCore.SHOT_BOOST)) {
            arrowEntity.addDeltaMovement(user.getLookAngle().scale(1));
        }
        user.level().addFreshEntity(arrowEntity);
    }

    public static void fireArrowGeneric(LivingEntity user, Vec3 vec3, float projDamage, float drawTime, int drawTick) {
        fireArrow(user, vec3, Items.BOW, projDamage, drawTime, drawTick);
    }

    public static void fireSpectralArrowGeneric(LivingEntity user, Vec3 vec3, float projDamage, float drawTime, int drawTick) {
        fireSpectralArrow(user, vec3, Items.BOW, projDamage, drawTime, drawTick);
    }

    public static void fireBaseProjectile(LivingEntity user, Vec3 vec3, String projectile, String model, String texture,
                                          float projDamage, int explosionPower, float accuracyMod, String[] effects) {
        float modifiedDamage = projDamage;
        if (user.hasEffect(EffectCore.SHOT_BOOST)) {
            modifiedDamage = modifiedDamage + user.getEffect(EffectCore.SHOT_BOOST).getAmplifier() + 1;
        }
        BaseProjectileEntity baseProjectile = new BaseProjectileEntity(user.level(), user, projectile, modifiedDamage, explosionPower, effects);
        if (projectile.equalsIgnoreCase("cell_medal")) {
            baseProjectile.setModel("cell_medal");
            baseProjectile.setTexture("cell_medal");
        } else {
            baseProjectile.setTexture(texture.toLowerCase());
            baseProjectile.setModel(model.toLowerCase());
        }

        baseProjectile.setGlowing(true);
        baseProjectile.shootFromRotation(user, user.getXRot(), user.getYRot(), 0.0F, 2f, 1F + accuracyMod);
        user.level().addFreshEntity(baseProjectile);
    }

    public static void fireSmallFireball(LivingEntity user, Vec3 vec3) {
        SmallFireball smallfireball = new SmallFireball(user.level(), user, vec3.normalize());
        smallfireball.setPos(smallfireball.getX(), user.getY(0.5) + 0.5, smallfireball.getZ());
        smallfireball.shootFromRotation(user, user.getXRot(), user.getYRot(), 0, 3, 2);
        user.level().addFreshEntity(smallfireball);
    }

    public static void fireLargeFireball(LivingEntity user, Vec3 vec3, int explosionPower) {
        LargeFireball largefireball = new LargeFireball(user.level(), user, vec3.normalize(), explosionPower);
        largefireball.setPos(largefireball.getX(), user.getY(0.5) + 0.5, largefireball.getZ());
        largefireball.shootFromRotation(user, user.getXRot(), user.getYRot(), 0, 3, 2);
        user.level().addFreshEntity(largefireball);
    }

    public static void fireDragonFireball(LivingEntity user, Vec3 vec3) {
        DragonFireball dragonfireball = new DragonFireball(user.level(), user, vec3.normalize());
        dragonfireball.setPos(dragonfireball.getX(), user.getY(0.5D) + 0.5D, dragonfireball.getZ());
        user.level().addFreshEntity(dragonfireball);
    }

    public static void fireEgg(LivingEntity user, Vec3 vec3) {
        ThrownEgg egg = new ThrownEgg(user.level(), user);
        egg.setPos(egg.getX(), user.getY(0.5D) + 0.5D, egg.getZ());
        egg.addDeltaMovement(vec3.scale(3));
        user.level().addFreshEntity(egg);
    }

    public static void fireEnderpearl(LivingEntity user, Vec3 vec3) {
        ThrownEnderpearl pearl = new ThrownEnderpearl(user.level(), user);
        pearl.setPos(pearl.getX(), user.getY(0.5D) + 0.5D, pearl.getZ());
        pearl.addDeltaMovement(vec3.scale(3));
        user.level().addFreshEntity(pearl);
    }

    public static void fireWindCharge(LivingEntity user, Vec3 vec3) {
        WindCharge windcharge = new WindCharge(user.level(), user.getX(), user.getY(0.5D) + 0.5D, user.getZ(), user.getLookAngle());
        user.level().addFreshEntity(windcharge);
    }

    public static void fireWitherSkull(LivingEntity user, Vec3 vec3) {
        WitherSkull witherSkull = new WitherSkull(user.level(), user, vec3.normalize());
        witherSkull.setPos(witherSkull.getX(), user.getY(0.5D) + 0.5D, witherSkull.getZ());
        user.level().addFreshEntity(witherSkull);
    }

    public static void fireFireworkCharge(LivingEntity user, Vec3 vec3) {
        ItemStack rocket = new ItemStack(Items.FIREWORK_ROCKET);
        FireworkRocketEntity firework = new FireworkRocketEntity(user.level(), rocket, user);
        firework.setPos(firework.getX(), user.getY(0.5D) + 0.5D, firework.getZ());
        user.level().addFreshEntity(firework);
    }
}