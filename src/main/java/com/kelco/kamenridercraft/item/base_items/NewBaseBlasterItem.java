package com.kelco.kamenridercraft.item.base_items;

import com.kelco.kamenridercraft.attachments.AttachmentTypes;
import com.kelco.kamenridercraft.item.ModdedItemCore;
import com.kelco.kamenridercraft.util.KRCProjectileUtil;
import com.kelco.kamenridercraft.world.attribute.KRCAttributes;
import net.minecraft.core.component.DataComponents;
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
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.function.Consumer;

public class NewBaseBlasterItem extends BaseItem {
    private int reloadTimePerShot = 5;
    private final UseAnim useAnimation = UseAnim.BOW;
    private Item repairItem = ModdedItemCore.RIDER_CIRCUIT.get();
    private boolean singleFire = false;
    private int maxAmmo = 6;

    private float projDamage = 6;
    private int explosionPower = 0;
    private int accuracyMod = 0;
    private int firingRate = 12;
    private int drawTime = 0;
    private int meterCost = 0;
    public String abilityName;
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
                    maxAmmo = 30;
                    model = "short_laser";
                    accuracyMod = 2;
                } else if (preset.equals(BlasterPreset.BURST_BLASTER)) {
                    firingRate = 3;
                    reloadTimePerShot = 20;
                    maxAmmo = 4;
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
                maxAmmo = 1;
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
                maxAmmo = 1;
                reloadTimePerShot = 100;
                firingRate = 1;
                singleFire = true;
                break;
            case FIREBALL:
                projectile = "effect_ball";
                texture = "fire_ball";
                model = "effect_ball";
                projDamage = 6;
                maxAmmo = 1;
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
        return this;
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ItemStack itemStack = player.getItemInHand(usedHand);
        boolean costMeter = (!player.isCreative()) &&
                (!(player.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof RiderDriverItem driverItem)
                        || !driverItem.isTransformed(player) || !driverItem.riderName.toLowerCase().contains("ohma"));
        if (!getReloading(player.getItemInHand(usedHand)) && getAmmo(false, itemStack) > 0
                && !player.getCooldowns().isOnCooldown(this) && (meterCost == 0 || !costMeter || meterCost <= player.getAttribute(KRCAttributes.ABILITY_METER).getValue())) {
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

            if (user instanceof ServerPlayer serverPlayer) {
                if (meterCost != 0) {
                    serverPlayer.getAttribute(KRCAttributes.ABILITY_METER).setBaseValue(serverPlayer.getAttribute(KRCAttributes.ABILITY_METER).getValue() - meterCost);
                }
                serverPlayer.getUseItem().hurtAndBreak(1, serverPlayer, LivingEntity.getSlotForHand(serverPlayer.getUsedItemHand()));
                serverPlayer.awardStat(Stats.ITEM_USED.get(this));
                tickCount = 0;
                boolean costMeter = (!serverPlayer.isCreative()) &&
                        (!(serverPlayer.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof RiderDriverItem driverItem)
                                || !driverItem.isTransformed(serverPlayer) || !driverItem.riderName.toLowerCase().contains("ohma"));
                if (costMeter) {
                    setAmmo(getAmmo(false, serverPlayer.getUseItem()) - 1, serverPlayer.getUseItem());
                }
                serverPlayer.getCooldowns().addCooldown(this, firingRate);
                if (getAmmo(false, serverPlayer.getUseItem()) == 0) {
                    setReloading(true, serverPlayer.getUseItem());
                }
                tickCount = 0;
            }
        }
    }


    public void releaseUsing(@NotNull ItemStack stack, @NotNull Level level, @NotNull LivingEntity livingEntity, int timeLeft) {
        if (livingEntity instanceof ServerPlayer serverPlayer && level instanceof ServerLevel serverlevel
                && !serverPlayer.getCooldowns().isOnCooldown(this)) {
            if (requireFullDraw && drawTick < drawTime) {
                drawTick = 0;
                return;
            }
            if (!requireFullDraw && getAmmo(false, stack) > 0 || drawTick >= drawTime && getAmmo(false, stack) > 0) {
                boolean costMeter = (!serverPlayer.isCreative()) &&
                        (!(livingEntity.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof RiderDriverItem driverItem)
                                || !driverItem.isTransformed(livingEntity) || !driverItem.riderName.toLowerCase().contains("ohma"));
                if (meterCost == 0 || !costMeter || meterCost <= serverPlayer.getAttribute(KRCAttributes.ABILITY_METER).getValue()) {
                    fire(livingEntity, livingEntity.getDeltaMovement());
                } else {
                    serverPlayer.displayClientMessage(Component.translatable("message.kamenridercraft.weapon_meter"), true);
                }
                if (getAmmo(false, stack) == 0) {
                    serverPlayer.getCooldowns().addCooldown(this, reloadTimePerShot);
                    if (!singleFire) {
                        serverlevel.playSound(null, livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), SoundEvents.CHAIN_BREAK, SoundSource.PLAYERS, 3.0F, 1.0F / (level.getRandom().nextFloat() * 0.4F + 1.2F) + 1 * 0.5F);
                    }
                } else {
                    serverPlayer.getCooldowns().addCooldown(this, firingRate);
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
                    if (getAmmo(false, stack) > 0) {
                        if (tickCount >= firingRate && getAmmo(false, stack) > 1) {
                            boolean costMeter = (!(livingEntity instanceof Player player) || !player.isCreative()) &&
                                    (!(livingEntity.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof RiderDriverItem driverItem)
                                            || !driverItem.isTransformed(livingEntity) || !driverItem.riderName.toLowerCase().contains("ohma"));
                            if (meterCost == 0 || !costMeter || meterCost <= livingEntity.getAttribute(KRCAttributes.ABILITY_METER).getValue()) {
                                fire(livingEntity, livingEntity.getDeltaMovement());
                            } else if (livingEntity instanceof Player player) {
                                player.displayClientMessage(Component.translatable("message.kamenridercraft.weapon_meter"), true);
                            }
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
    public void inventoryTick(@NotNull ItemStack itemStack, @NotNull Level level, @NotNull Entity entity, int slotId, boolean isSelected) {
        if (!itemStack.has(DataComponents.CUSTOM_DATA)) {
            itemStack.set(DataComponents.CUSTOM_DATA, CustomData.EMPTY);
            Consumer<CompoundTag> data = change -> {
                change.putInt("ammo", maxAmmo);
                change.putInt("max_ammo", maxAmmo);
            };
            CustomData.update(DataComponents.CUSTOM_DATA, itemStack, data);
        } else {
            if (itemStack.get(DataComponents.CUSTOM_DATA).getUnsafe().get("ammo") == null) {
                Consumer<CompoundTag> data = change -> {
                    change.putInt("ammo", maxAmmo);
                    change.putInt("max_ammo", maxAmmo);
                };
                CustomData.update(DataComponents.CUSTOM_DATA, itemStack, data);
            }
        }
        if (getReloading(itemStack)) {
            if (entity instanceof ServerPlayer serverPlayer && !serverPlayer.getCooldowns().isOnCooldown(this)) {
                reload(entity, itemStack);
            }
        }
        super.inventoryTick(itemStack, level, entity, slotId, isSelected);
    }

    public int getAmmo(boolean maxAmmo, ItemStack itemStack) {
        if (maxAmmo) {
            if (itemStack.has(DataComponents.CUSTOM_DATA)) {
                return itemStack.get(DataComponents.CUSTOM_DATA).getUnsafe().getInt("max_ammo");
            }
        } else {
            if (itemStack.has(DataComponents.CUSTOM_DATA)) {
                return itemStack.get(DataComponents.CUSTOM_DATA).getUnsafe().getInt("ammo");
            }
        }
        return 0;
    }

    public void setAmmo(int amount, ItemStack itemStack) {
        if (amount > getAmmo(true, itemStack)) {
            Consumer<CompoundTag> data = change -> {
                change.putInt("ammo", getAmmo(true, itemStack));
            };
            CustomData.update(DataComponents.CUSTOM_DATA, itemStack, data);
        } else {
            Consumer<CompoundTag> data = change -> {
                change.putInt("ammo", Math.max(amount, 0));
            };
            CustomData.update(DataComponents.CUSTOM_DATA, itemStack, data);
        }
    }

    public boolean getReloading(ItemStack itemStack) {
        if (itemStack.has(DataComponents.CUSTOM_DATA)) {
            return itemStack.get(DataComponents.CUSTOM_DATA).getUnsafe().getBoolean("reloading");
        }
        return true;
    }

    public void setReloading(boolean reloading, ItemStack itemStack) {
        if (itemStack.has(DataComponents.CUSTOM_DATA)) {
            Consumer<CompoundTag> data = change -> {
                change.putBoolean("reloading", reloading);
            };
            CustomData.update(DataComponents.CUSTOM_DATA, itemStack, data);
        }
    }

    public void reload(Entity entity, ItemStack itemStack) {
        if (getAmmo(false, itemStack) < getAmmo(true, itemStack)) {
            setAmmo(getAmmo(false, itemStack) + 1, itemStack);
            entity.level().playSound(null, entity.getX(), entity.getY(), entity.getZ(), SoundEvents.TRIDENT_HIT, SoundSource.PLAYERS, 1.0F, 1F);
            if (entity instanceof ServerPlayer serverPlayer) {
                serverPlayer.getCooldowns().addCooldown(this, reloadTimePerShot);
            }
        } else {
            entity.level().playSound(null, entity.getX(), entity.getY(), entity.getZ(), SoundEvents.TRIDENT_RETURN, SoundSource.PLAYERS, 1.0F, 1F);
            setReloading(false, itemStack);
        }
    }

    public NewBaseBlasterItem setMaxAmmo(int maxAmmo) {
        this.maxAmmo = maxAmmo;
        return this;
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

    public NewBaseBlasterItem setDrawConfig(int drawingTime, boolean needFullDraw) {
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

    public NewBaseBlasterItem requiresActionMeter(int actionCost) {
        meterCost = actionCost;
        return this;
    }

    public NewBaseBlasterItem setAbilityName(String abilityName) {
        this.abilityName = abilityName;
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

    public NewBaseBlasterItem addToList(List<Item> TabList, int num) {
        for (int i = 0; i < num; ++i) {
            TabList.add(this);
        }
        return this;
    }

    public NewBaseBlasterItem addToList(List<Item> TabList) {
        TabList.add(this);
        return this;
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext tooltipContext, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        tooltipComponents.add(Component.literal("Base Projectile Damage: " + projDamage));
        if (abilityName != null) {
            tooltipComponents.add(Component.literal("Ability: ").append(Component.translatable(abilityName)));
            tooltipComponents.add(Component.literal("Action Meter Cost: " + meterCost));
        }
        if (abilityName == null && meterCost != 0) {
            tooltipComponents.add(Component.literal("Firing Cost: " + meterCost));
        }
        super.appendHoverText(itemStack, tooltipContext, tooltipComponents, tooltipFlag);
    }
}