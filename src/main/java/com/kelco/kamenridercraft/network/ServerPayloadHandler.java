package com.kelco.kamenridercraft.network;

import com.kelco.kamenridercraft.abilities.AbilityUtil;
import com.kelco.kamenridercraft.entity.mobs.summons.CompleteSummonEntity;
import com.kelco.kamenridercraft.entity.mobs.summons.LegendarySummonEntity;
import com.kelco.kamenridercraft.entity.vehicles.baseBikeEntity;
import com.kelco.kamenridercraft.item.base_items.NewBaseBlasterItem;
import com.kelco.kamenridercraft.item.base_items.RiderDriverItem;
import com.kelco.kamenridercraft.network.payload.*;
import com.kelco.kamenridercraft.world.attribute.KRCAttributes;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.Objects;
import java.util.UUID;

import static com.kelco.kamenridercraft.attachments.AttachmentTypes.*;
import static com.kelco.kamenridercraft.util.AnimationUtil.canPose;
import static com.kelco.kamenridercraft.util.AnimationUtil.stopPosing;

public class ServerPayloadHandler {
    public static void handlePoseKeyPress(final PoseKeyPayload data, final IPayloadContext context) {
        Player rider = context.player();
        if (rider.getData(IS_POSING)) {
            rider.setData(IS_POSING, false);
            stopPosing(rider);
        } else {
            if (canPose(rider) && !(rider.walkAnimation.isMoving()) && !(Math.abs(rider.getX() - rider.xOld) > 0.05 || Math.abs(rider.getZ() - rider.zOld) > 0.05)) {
                rider.setData(IS_POSING, true);
                if (Objects.requireNonNull(rider.getAttribute(KRCAttributes.POSE_MODEL_MODIFIER)).getValue() < 1) {
                    Objects.requireNonNull(rider.getAttribute(KRCAttributes.POSE_MODEL_MODIFIER)).setBaseValue(1);
                } else {
                    Objects.requireNonNull(rider.getAttribute(KRCAttributes.POSE_MODEL_MODIFIER)).setBaseValue(0);
                }
                PacketDistributor.sendToAllPlayers(new StartPosePayload("", rider.getStringUUID()));
            }
        }
    }

    public static void handleReload(final ReloadPayload data, final IPayloadContext context) {
        if (context.player().getItemInHand(InteractionHand.MAIN_HAND).getItem() instanceof NewBaseBlasterItem baseBlasterItem && !baseBlasterItem.getReloading(context.player().getItemInHand(InteractionHand.MAIN_HAND))
                && baseBlasterItem.getAmmo(false, context.player().getItemInHand(InteractionHand.MAIN_HAND)) < baseBlasterItem.getAmmo(true, context.player().getItemInHand(InteractionHand.MAIN_HAND))) {
            baseBlasterItem.setReloading(true, context.player().getItemInHand(InteractionHand.MAIN_HAND));
        }
        if (context.player().getItemInHand(InteractionHand.OFF_HAND).getItem() instanceof NewBaseBlasterItem baseBlasterItem && !baseBlasterItem.getReloading(context.player().getItemInHand(InteractionHand.OFF_HAND))
                && baseBlasterItem.getAmmo(false, context.player().getItemInHand(InteractionHand.OFF_HAND)) < baseBlasterItem.getAmmo(true, context.player().getItemInHand(InteractionHand.OFF_HAND))) {
            baseBlasterItem.setReloading(true, context.player().getItemInHand(InteractionHand.OFF_HAND));
        }
    }

    public static void handleBikeMove(final BikeMovePayload data, final IPayloadContext context) {
        if (context.player().level().getEntity(data.id()) != null) {
            if (context.player().level().getEntity(data.id()) instanceof baseBikeEntity bike) {
                bike.yRotO = bike.getYRot();
                bike.xRotO = bike.getXRot();
                bike.yBodyRot = data.yBody();
                bike.yHeadRot = data.yHead();
                if (data.speed() != 0) {
                    context.player().level().playSound(bike, bike.blockPosition(), SoundEvents.BOAT_PADDLE_LAND, SoundSource.PLAYERS, 0.25F, (bike.getRandom().nextFloat() - bike.getRandom().nextFloat()) * 0.1F + 1.0F);
                    if (context.player().level() instanceof ServerLevel sl) {
                        if (data.speed() < 0.2) {
                            sl.sendParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE,
                                    bike.getX(), bike.getY(),
                                    bike.getZ(), 10, 0, 0, 0, 0);
                        }
                        //this.playSound(SoundEvents.ALLAY_THROW, this.getSoundVolume(), (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
                        else if (data.speed() > 0.6) {
                            context.player().level().playSound(bike, bike.blockPosition(), SoundEvents.BOAT_PADDLE_LAND, SoundSource.PLAYERS, 0.25F, (bike.getRandom().nextFloat() - bike.getRandom().nextFloat()) * 0.2F + 1.0F);
                            sl.sendParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE, bike.getX(), bike.getY(), bike.getZ(), 10, 0, 0, 0, 0);
                        }
                    }
                }
            }
        }
    }

    public static void handleAttributeChange(final AttributeChangePayload data, final IPayloadContext context) {
        if (context.player().level().getPlayerByUUID(UUID.fromString(data.id())) != null) {
            if (context.player().getStringUUID().equals(data.id())) {
                Objects.requireNonNull(Objects.requireNonNull(context.player().level().getPlayerByUUID(UUID.fromString(data.id()))).getAttribute(KRCAttributes.WINGS_OUT)).setBaseValue(data.valueChange());

                Player rider = context.player().level().getPlayerByUUID(UUID.fromString(data.id()));
                float Z = data.z();
                float X = data.x();

                if (rider.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof RiderDriverItem belt) {

                    if (belt.hasCape(rider.getItemBySlot(EquipmentSlot.FEET))) {
                        double cape = Objects.requireNonNull(rider.getAttribute(KRCAttributes.CAPE_ROT_NEXT)).getBaseValue();
                        double ball = 0;
                        if (Z > 0 & cape > -0.7 & !rider.isSwimming()) {
                            cape = cape - 0.01f - (rider.getSpeed() / 10);
                        } else if (Z > 0 & cape > -0.7 & !rider.isSwimming()) {
                            cape = 0;
                        } else if (X == 0 & Z < 0 & cape < 0) {
                            cape = cape + 0.2f;
                        } else if (X == 0 & Z == 0 & cape < 0 & X == 0 || X == 0 & cape < 0 & rider.isSwimming()) {
                            cape = cape + 0.02f;
                        }
                        if (X > 0) {
                            ball = 0.2f;
                            if (Z == 0 & cape > -0.7) {
                                cape = cape - 0.02f - (rider.getSpeed() / 10);
                            }
                        }
                        if (X < 0) {
                            ball = -0.2f;
                            if (Z == 0 & cape > -0.7) {
                                cape = cape - 0.02f - (rider.getSpeed() / 10);
                            }
                        }
                        if (rider.fallDistance > 0 & !rider.isSwimming() & cape > -2) {
                            cape = cape - 0.05f;
                        }

                        Objects.requireNonNull(rider.getAttribute(KRCAttributes.BALL_ROT_NEXT)).setBaseValue(ball);
                        Objects.requireNonNull(rider.getAttribute(KRCAttributes.CAPE_ROT_NEXT)).setBaseValue(cape);

                    }
                    if (belt.hasBikeForm(rider.getItemBySlot(EquipmentSlot.FEET))) {
                        float wheel = 0;
                        if (Z > 0) {
                            wheel = -0.1f;
                        }
                        if (Z < 0) {
                            wheel = 0.1f;
                        }
                        Objects.requireNonNull(rider.getAttribute(KRCAttributes.WHEEL_ROT_NEXT)).setBaseValue(Objects.requireNonNull(rider.getAttribute(KRCAttributes.WHEEL_ROT_NEXT)).getBaseValue() + wheel);
                        float ball = 0;
                        if (X > 0) {
                            ball = 0.5f;
                            if (Z == 0) {
                                wheel = -0.1f;
                            }
                        }
                        if (X < 0) {
                            ball = -0.5f;
                            if (Z == 0) {
                                wheel = -0.1f;
                            }
                        }
                        Objects.requireNonNull(rider.getAttribute(KRCAttributes.BALL_ROT_NEXT)).setBaseValue(ball);
                        Objects.requireNonNull(rider.getAttribute(KRCAttributes.WHEEL_ROT_NEXT)).setBaseValue(Objects.requireNonNull(rider.getAttribute(KRCAttributes.WHEEL_ROT_NEXT)).getBaseValue() + wheel);

                    }
                    PacketDistributor.sendToAllPlayers(new AttributeChangeClientPayload(data.id(), Objects.requireNonNull(rider.getAttribute(KRCAttributes.BALL_ROT_NEXT)).getBaseValue(), Objects.requireNonNull(rider.getAttribute(KRCAttributes.WHEEL_ROT_NEXT)).getBaseValue(), Objects.requireNonNull(rider.getAttribute(KRCAttributes.CAPE_ROT_NEXT)).getBaseValue()));
                }
            }
        }
    }

    public static void handleBeltKeyPress(final BeltKeyPayload data, final IPayloadContext context) {
        Player player = context.player();
        if (player.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof RiderDriverItem belt) {
            if (belt.hasInventory && player.getItemBySlot(EquipmentSlot.FEET).getDamageValue() != player.getItemBySlot(EquipmentSlot.FEET).getMaxDamage() - 1) {
                belt.openInventory((ServerPlayer) player, player.getUsedItemHand(), player.getItemBySlot(EquipmentSlot.FEET));
            }
        }
    }

    public static void handleAbilityKeyPress(final AbilityKeyPayload data, final IPayloadContext context) {
        Player player = context.player();

        if (player.isSpectator()) {
            return;
        }

        switch (data.key()) {
            case 1:
                Objects.requireNonNull(player.getAttribute(KRCAttributes.HELD_ABILITY_KEY_ONE)).setBaseValue(1);
                break;
            case 2:
                Objects.requireNonNull(player.getAttribute(KRCAttributes.HELD_ABILITY_KEY_TWO)).setBaseValue(1);
                break;
            case 3:
                Objects.requireNonNull(player.getAttribute(KRCAttributes.HELD_ABILITY_KEY_ONE)).setBaseValue(0);
                return;
            case 4:
                Objects.requireNonNull(player.getAttribute(KRCAttributes.HELD_ABILITY_KEY_TWO)).setBaseValue(0);
                return;
        }

        boolean costMeter = (!player.isCreative())
                && (!(player.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof RiderDriverItem driverItem)
                || !driverItem.isTransformed(player) || !driverItem.riderName.toLowerCase().contains("ohma"));

        if (!player.level().isClientSide() && player.getData(USED_ABILITY).isEmpty() && player.getData(ABILITY_COOLDOWN) < 1
                && (player.getAttribute(KRCAttributes.ABILITY_METER).getValue() > 0) || !costMeter) {
            var abilityList = AbilityUtil.getAbility(player, data.key());
            if (!abilityList.isEmpty()) {
                String ability = abilityList.getFirst().toLowerCase().substring(1);
                AbilityUtil.calculateAbility(player, ability);
            }
        }
    }

    public static void handleClimbing(final ClimbCollisionPayload data, final IPayloadContext context) {
        if (context.player().level().getPlayerByUUID(UUID.fromString(data.id())) instanceof LivingEntity entity) {
            Vec3 initialVec = entity.getDeltaMovement();
            Vec3 climbVec = new Vec3(initialVec.x, 0.1D * (entity.getAttribute(KRCAttributes.CLIMBING).getValue()), initialVec.z);
            entity.setDeltaMovement(climbVec.scale(0.97D));
            entity.hurtMarked = true;
        }
    }

    // Decade Complete summon swing mimicry
    public static void handleCompleteSwing(final CompleteSwingPayload data, final IPayloadContext context) {
        Player player = context.player();
        int hand = data.hand();
        for (CompleteSummonEntity complete : player.level().getEntitiesOfClass(CompleteSummonEntity.class, player.getBoundingBox().inflate(10), entity -> (entity.getOwner() == player))) {
            complete.mimicSwing(player, hand == 0 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND);
        }
        for (LegendarySummonEntity legend : player.level().getEntitiesOfClass(LegendarySummonEntity.class, player.getBoundingBox().inflate(10), entity -> (entity.getOwner() == player && entity.getTarget() == null))) {
            legend.mimicSwing(player, hand == 0 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND);
        }
    }
}