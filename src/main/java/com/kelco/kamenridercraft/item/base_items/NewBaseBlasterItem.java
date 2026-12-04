package com.kelco.kamenridercraft.item.base_items;

import com.kelco.kamenridercraft.item.ModdedItemCore;
import com.kelco.kamenridercraft.util.KRCProjectileUtil;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class NewBaseBlasterItem extends BaseItem {
    CompoundTag tag = new CompoundTag();
    boolean isReloading;
    private int reloadTimePerShot = 5;
    private UseAnim useAnimation = UseAnim.BOW;
    private Item repairItem = ModdedItemCore.RIDER_CIRCUIT.get();
    private boolean singleFire = false;

    private float projDamage = 6;
    private int explosionPower = 0;
    private int accuracyMod = 0;
    private int firingRate = 12;
    private int drawTime = 0;
    private int meterCost = 0;
    private boolean requireFullDraw = false;
    private int tickCount = 0;
    private int drawTick = 0;

    private String projectile = "arrow";
    private String model = "laser";
    private String texture = "red_laser";
    private String[] effects;

    private String chargingEffect = "";
    private String firingParticle = "";
    private String holdAnimation = "";

    public NewBaseBlasterItem(Properties prop) {
        super(prop.durability(1024));
        tag.putInt("max_ammo", 6);
        tag.putInt("ammo", 6);
    }

    public enum BlasterPreset {
        BLASTER,
        AUTO_BLASTER,
        BURST_BLASTER,
        ROCKET,
        LIGHTNING_BALL,
        FIREBALL,
        VANILLA_FIREBALL,
        LARGE_VANILLA_FIREBALL,
        BOW_PRESET,
        SPECTRAL_BOW_PRESET
    }

    public NewBaseBlasterItem setPreset(BlasterPreset preset) {
        switch (preset) {
            case BLASTER, AUTO_BLASTER, BURST_BLASTER:
                projectile = "laser";
                if (preset.equals(BlasterPreset.AUTO_BLASTER)) {
                    projDamage = 4;
                    firingRate = 3;
                    reloadTimePerShot = 80;
                    tag.putInt("max_ammo", 30);
                    model = "short_laser";
                    accuracyMod = 2;
                } else if (preset.equals(BlasterPreset.BURST_BLASTER)) {
                    projDamage = 4;
                    firingRate = 3;
                    reloadTimePerShot = 20;
                    tag.putInt("max_ammo", 3);
                    model = "laser";
                    accuracyMod = 2;
                } else {
                    model = "laser";
                }
                singleFire = false;
                firingParticle = "yellow_sparks";
                texture = "yellow_laser";
                break;
            case ROCKET:
                projectile = "rocket";
                texture = "rocket";
                model = "rocket";
                explosionPower = 5;
                tag.putInt("max_ammo", 1);
                reloadTimePerShot = 100;
                firingRate = 1;
                singleFire = true;
                firingParticle = "smoke";
                break;
            case LIGHTNING_BALL:
                projectile = "effect_ball";
                texture = "lightning_ball";
                model = "effect_ball";
                projDamage = 6;
                tag.putInt("max_ammo", 1);
                reloadTimePerShot = 100;
                firingRate = 1;
                singleFire = true;
                break;
            case FIREBALL:
                projectile = "effect_ball";
                texture = "fire_ball";
                model = "effect_ball";
                projDamage = 6;
                tag.putInt("max_ammo", 1);
                reloadTimePerShot = 100;
                firingRate = 1;
                singleFire = true;
                break;
            case VANILLA_FIREBALL:
                projectile = "small_fireball";
                explosionPower = 0;
                break;
            case LARGE_VANILLA_FIREBALL:
                projectile = "small_fireball";
                explosionPower = 3;
                break;
            case BOW_PRESET:
                projectile = "arrow";
                break;
            case SPECTRAL_BOW_PRESET:
                projectile = "spectral_arrow";
                break;
        }
        tag.putInt("ammo", tag.getInt("max_ammo"));
        return this;
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ItemStack itemStack = player.getItemInHand(usedHand);
        if (!isReloading && usedHand == InteractionHand.MAIN_HAND && tag.getInt("ammo") > 0 && !player.getCooldowns().isOnCooldown(this)) {
            player.startUsingItem(usedHand);
            return InteractionResultHolder.consume(itemStack);
        }
        return super.use(level, player, usedHand);
    }

    public void fire(LivingEntity user, Vec3 vec3) {
        if (user.level() instanceof ServerLevel serverLevel) {
            switch (firingParticle) {
                case "smoke":
                    serverLevel.sendParticles(ParticleTypes.WHITE_SMOKE, user.getX() + user.getLookAngle().x * 0.5,
                            user.getEyeY(), user.getZ() + user.getLookAngle().z * 0.5, 10, 0, 0, 0, 0.05);
                    break;
                case "yellow_sparks":
                    serverLevel.sendParticles(ParticleTypes.WHITE_ASH, user.getX() + user.getLookAngle().x * 0.5,
                            user.getEyeY(), user.getZ() + user.getLookAngle().z * 0.5, 10, 0, 0, 0, 0.05);
                    break;
            }
            switch (projectile) {
                case "arrow":
                    KRCProjectileUtil.fireArrow(user, vec3, this, projDamage, drawTime, drawTick);
                    break;
                case "spectral_arrow":
                    KRCProjectileUtil.fireSpectralArrow(user, vec3, this, projDamage, drawTime, drawTick);
                    break;
                case "small_fireball":
                    KRCProjectileUtil.fireSmallFireball(user, vec3);
                    break;
                case "large_fireball":
                    KRCProjectileUtil.fireLargeFireball(user, vec3, explosionPower);
                    break;
                case "dragon_fireball":
                    KRCProjectileUtil.fireDragonFireball(user, vec3);
                    break;
                case "egg":
                    KRCProjectileUtil.fireEgg(user, vec3);
                    break;
                case "ender_pearl":
                    KRCProjectileUtil.fireEnderpearl(user, vec3);
                    break;
                case "rocket", "cell_medal", "laser", "effect_ball", "laser_beam":
                    KRCProjectileUtil.fireBaseProjectile(user, vec3, projectile, model, texture, projDamage, explosionPower, accuracyMod, effects);
                    break;
                case "wind_charge":
                    KRCProjectileUtil.fireWindCharge(user, vec3);
                    break;
                case "wither_skull":
                    KRCProjectileUtil.fireWitherSkull(user, vec3);
                    break;
                case "firework":
                    KRCProjectileUtil.fireFireworkCharge(user, vec3);
                    break;
            }
            serverLevel.playSound(null, user.getX(), user.getY(), user.getZ(), SoundEvents.BLAZE_SHOOT, SoundSource.PLAYERS,
                    1.0F, 1.0F / (user.level().getRandom().nextFloat() * 0.4F + 1.2F) + 1 * 0.5F);

            if (user instanceof Player player) {
                ItemStack stack = player.getItemInHand(InteractionHand.MAIN_HAND);
                stack.hurtAndBreak(1, player, LivingEntity.getSlotForHand(player.getUsedItemHand()));
                player.awardStat(Stats.ITEM_USED.get(this));
                tickCount = 0;
                tag.putInt("ammo", tag.getInt("ammo") - 1);
                tickCount = 0;
            }
        }
    }


    public void releaseUsing(@NotNull ItemStack stack, @NotNull Level level, @NotNull LivingEntity livingEntity, int timeLeft) {
        if (livingEntity instanceof Player player && level instanceof ServerLevel serverlevel) {
            if (requireFullDraw && drawTick < drawTime) {
                drawTick = 0;
                return;
            }
            if (!requireFullDraw && tag.getInt("ammo") > 0 || drawTick >= drawTime && tag.getInt("ammo") > 0) {
                fire(livingEntity, livingEntity.getDeltaMovement());
                if (tag.getInt("ammo") == 0) {
                    player.getCooldowns().addCooldown(this, reloadTimePerShot);
                    if (!singleFire) {
                        serverlevel.playSound(null, livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), SoundEvents.CHAIN_BREAK, SoundSource.PLAYERS, 3.0F, 1.0F / (level.getRandom().nextFloat() * 0.4F + 1.2F) + 1 * 0.5F);
                    }
                } else {
                    player.getCooldowns().addCooldown(this, firingRate);
                }
                drawTick = 0;
            }
        }
    }

    @Override
    public void onUseTick(@NotNull Level level, @NotNull LivingEntity livingEntity, @NotNull ItemStack stack, int remainingUseDuration) {
        super.onUseTick(level, livingEntity, stack, remainingUseDuration);
        if (livingEntity.level() instanceof ServerLevel serverLevel) {
            if (drawTick < drawTime) {
                drawTick += 1;
                level.playSound(null, livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), SoundEvents.BREEZE_INHALE, SoundSource.PLAYERS, 0.5F, 0.9F + ((drawTime - (float) drawTick / 20)));
                if (drawTick == drawTime && livingEntity instanceof Player player) {
                    player.displayClientMessage(Component.translatable("message.kamenridercraft.weapon"), true);
                    player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.TRIDENT_RETURN, SoundSource.PLAYERS, 1.0F, 1F);
                }
            }
            switch (chargingEffect) {
                case "warped":
                    serverLevel.sendParticles(ParticleTypes.WARPED_SPORE,
                            livingEntity.getX() + livingEntity.getLookAngle().x * 0.5,
                            livingEntity.getEyeY() + livingEntity.getLookAngle().y * 0.5,
                            livingEntity.getZ() + livingEntity.getLookAngle().z * 0.5,
                            1, 0, 0, 0, 0.05);
            }
            if (!requireFullDraw || drawTick >= drawTime) {
                if (!singleFire) {
                    if (tag.getInt("ammo") > 0) {
                        if (tickCount >= firingRate && tag.getInt("ammo") > 1) {
                            fire(livingEntity, livingEntity.getDeltaMovement());
                        } else if (tickCount >= firingRate) {
                            livingEntity.releaseUsingItem();
                        }
                        tickCount += 1;
                    }
                }
            }
        }
    }

    @Override
    public @NotNull UseAnim getUseAnimation(ItemStack stack) {
        if (holdAnimation.isEmpty()) {
            return useAnimation;
        } else {
            return UseAnim.NONE;
        }
    }

    public int getUseDuration(@NotNull ItemStack stack, @NotNull LivingEntity entity) {
        return 72000;
    }

    @Override
    public void inventoryTick(@NotNull ItemStack stack, @NotNull Level level, @NotNull Entity entity, int slotId, boolean isSelected) {
        if (!level.isClientSide()) {
            if (getAmmo(false) < getAmmo(true)) {
                if (!isReloading && entity instanceof LivingEntity livingEntity && livingEntity.isCrouching()) {
                    isReloading = true;
                } else if (getAmmo(false) == 0 && !(entity instanceof ServerPlayer)){
                    isReloading = true;
                }
            }
            if (isReloading) {
                if (entity instanceof ServerPlayer serverPlayer && !serverPlayer.getCooldowns().isOnCooldown(this)) {
                    reload(entity);
                } else if (!(entity instanceof ServerPlayer)) {
                    tag.putInt("ammo", tag.getInt("max_ammo"));
                    isReloading = false;
                }
            }
        }
        super.inventoryTick(stack, level, entity, slotId, isSelected);
    }

    public int getAmmo(boolean maxAmmo) {
        if (maxAmmo) {
            return tag.getInt("max_ammo");
        } else {
            return tag.getInt("ammo");
        }
    }

    public void reload(Entity entity) {
        if (tag.getInt("ammo") < tag.getInt("max_ammo")) {
            tag.putInt("ammo", tag.getInt("ammo") + 1);
            entity.level().playSound(null, entity.getX(), entity.getY(), entity.getZ(), SoundEvents.TRIDENT_HIT, SoundSource.PLAYERS, 1.0F, 1F);
            if (entity instanceof ServerPlayer serverPlayer) {
                serverPlayer.getCooldowns().addCooldown(this, reloadTimePerShot);
            }
        } else {
            entity.level().playSound(null, entity.getX(), entity.getY(), entity.getZ(), SoundEvents.TRIDENT_RETURN, SoundSource.PLAYERS, 1.0F, 1F);
            isReloading = false;
        }
    }

    public void setMaxAmmo(int maxAmmo) {
        tag.putInt("max_ammo", maxAmmo);
    }

    public void configureBlaster(int maxAmmo) {
        tag.putInt("max_ammo", maxAmmo);
    }

    public NewBaseBlasterItem setProjectile(String projectileName) {
        projectile = projectileName.toLowerCase();
        return this;
    }

    public NewBaseBlasterItem setModelAndTexture(String textureName, String modelName) {
        texture = textureName.toLowerCase();
        model = modelName.toLowerCase();
        return this;
    }

    public NewBaseBlasterItem setExplosivePower(int power) {
        explosionPower = power;
        return this;
    }

    public NewBaseBlasterItem setEffects(String[] effects) {
        this.effects = effects;
        return this;
    }

    public NewBaseBlasterItem setMeterCost(int cost) {
        meterCost = cost;
        return this;
    }

    public NewBaseBlasterItem setAbility(String abilityName) {
        tag.putString("ability_name", abilityName.toLowerCase());
        return this;
    }

    public NewBaseBlasterItem setRequiredRider(String requiredRider) {
        tag.putString("required_form", requiredRider.toLowerCase());
        return this;
    }

    public NewBaseBlasterItem setRequiredForm(String requiredForm) {
        tag.putString("required_rider", requiredForm.toLowerCase());
        return this;
    }

    public NewBaseBlasterItem setRequiresDraw(int drawingTime, boolean needFullDraw) {
        requireFullDraw = needFullDraw;
        drawTime = drawingTime;
        return this;
    }

    public NewBaseBlasterItem setFireRate(int firingRate) {
        this.firingRate = firingRate;
        return this;
    }

    public NewBaseBlasterItem setReloadTimePerShot(int reloadTime) {
        this.reloadTimePerShot = reloadTime;
        return this;
    }

    public NewBaseBlasterItem setProjDamage(int projDamage) {
        this.projDamage = projDamage;
        return this;
    }

    public NewBaseBlasterItem singleFire(boolean singleFire) {
        this.singleFire = singleFire;
        return this;
    }

    public NewBaseBlasterItem setHoldAnimation(String anim) {
        holdAnimation = anim.toLowerCase();
        return this;
    }

    public NewBaseBlasterItem setParticles(String chargeEffect, String firingParticle) {
        chargingEffect = chargeEffect.toLowerCase();
        this.firingParticle = firingParticle.toLowerCase();
        return this;
    }

    public NewBaseBlasterItem setRequiresActionMeter(int actionCost) {
        meterCost = actionCost;
        return this;
    }

    public NewBaseBlasterItem setRepairItem(Item item) {
        repairItem = item;
        return this;
    }

    public NewBaseBlasterItem changeRepairItem(Item item) {
        repairItem = item;
        return this;
    }

    public boolean isValidRepairItem(@NotNull ItemStack toRepair, ItemStack repair) {
        return repair.getItem() == repairItem;
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext tooltipContext, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        tooltipComponents.add(Component.literal("Damage: " + projDamage));
        super.appendHoverText(itemStack, tooltipContext, tooltipComponents, tooltipFlag);
    }
}