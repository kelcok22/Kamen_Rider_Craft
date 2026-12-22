package com.kelco.kamenridercraft.abilities;

import com.kelco.kamenridercraft.abilities.kicks.*;
import com.kelco.kamenridercraft.abilities.misc_abilities.MiscAbilities;
import com.kelco.kamenridercraft.abilities.punches.GenericRiderPunches;
import com.kelco.kamenridercraft.item.base_items.RiderDriverItem;
import com.kelco.kamenridercraft.item.base_items.RiderFormChangeItem;
import com.kelco.kamenridercraft.item.heisei_phase_2.WRiderItems;
import com.kelco.kamenridercraft.network.payload.AnimPayload;
import com.kelco.kamenridercraft.network.payload.EndAnimationPayload;
import com.kelco.kamenridercraft.world.attribute.KRCAttributes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Objects;

import static com.kelco.kamenridercraft.attachments.AttachmentTypes.*;
import static com.kelco.kamenridercraft.item.base_items.RiderDriverItem.getFormItem;
import static com.kelco.kamenridercraft.world.attribute.KRCAttributes.CHANGE_KICK_MODEL;

public class AbilityUtil {
    public static void calculateAbility(LivingEntity user, String ability) {
        if (!user.level().isClientSide() && user.getData(ABILITY_TICK) == 0 && user.getData(ABILITY_COOLDOWN) == 0 && !user.isSleeping()) {
            AttributeInstance abilityMeter = user.getAttribute(KRCAttributes.ABILITY_METER);
            assert abilityMeter != null;
            boolean costMeter = (!(user instanceof Player player) || !player.isCreative()) && (!(user.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof RiderDriverItem driverItem) || !driverItem.isTransformed(user) || !driverItem.riderName.toLowerCase().contains("ohma"));
            switch (ability) {
                case "rider_punch", "ground_rider_punch":
                    if (!user.isFallFlying()) {
                        if (costMeter && abilityMeter.getValue() >= 100) {
                            abilityMeter.setBaseValue(abilityMeter.getValue() - 100);
                            user.setData(USED_ABILITY, ability);
                        } else if (!costMeter) {
                            user.setData(USED_ABILITY, ability);
                        }
                    }
                    break;
                case "rider_kick", "kiva_kick", "kabuto_kick", "wizard_kick_flame", "flipped_rider_kick",
                     "special_turbo", "joker_memory_kick", "fourze_kick", "meteor_kick":
                    if (!user.isFallFlying() && user.onGround() && !user.isInWater()) {
                        if (costMeter && abilityMeter.getValue() >= 150) {
                            abilityMeter.setBaseValue(abilityMeter.getValue() - 150);
                            if (ability.equalsIgnoreCase("joker_memory_kick") && getFormItem(user.getItemBySlot(EquipmentSlot.FEET), 1).asItem() == WRiderItems.CYCLONE_MEMORY.get()) {
                                user.setData(USED_ABILITY, ability);
                            } else if (!ability.equalsIgnoreCase("joker_memory_kick")) {
                                user.setData(USED_ABILITY, ability);
                            }
                        } else if (!costMeter) {
                            if (ability.equalsIgnoreCase("joker_memory_kick") && getFormItem(user.getItemBySlot(EquipmentSlot.FEET), 1).asItem() == WRiderItems.CYCLONE_MEMORY.get()) {
                                user.setData(USED_ABILITY, ability);
                            } else if (!ability.equalsIgnoreCase("joker_memory_kick")) {
                                user.setData(USED_ABILITY, ability);
                            }
                        }
                    }
                    break;
                case "clock_up", "grow", "shrink", "gatling", "cannon":
                    if (costMeter && abilityMeter.getValue() >= 100) {
                        abilityMeter.setBaseValue(abilityMeter.getValue() - 100);
                        user.setData(USED_ABILITY, ability);
                    } else if (!costMeter) {
                        user.setData(USED_ABILITY, ability);
                    }
                    break;
                case "suika_arms_yoroi_mode","suika_arms_gyro_mode","suika_arms_oodama_mode":
                    if (costMeter && abilityMeter.getValue() >= 20) {
                        abilityMeter.setBaseValue(abilityMeter.getValue() - 20);
                        user.setData(USED_ABILITY, ability);
                    } else if (!costMeter) {
                        user.setData(USED_ABILITY, ability);
                    }
                    break;
                case "wonder_grow", "wonder_shrink", "fish", "warp", "flight_boost":
                    if (costMeter && abilityMeter.getValue() >= 15) {
                        abilityMeter.setBaseValue(abilityMeter.getValue() - 15);
                        user.setData(USED_ABILITY, ability);
                    } else if (!costMeter) {
                        user.setData(USED_ABILITY, ability);
                    }
                    break;
            }
        }
    }


    public static void useAbility(LivingEntity user) {
        if (!user.level().isClientSide()) {
            switch (user.getData(USED_ABILITY).toLowerCase()) {
                case "rider_punch":
                    GenericRiderPunches.genericRiderPunch(user);
                    break;
                case "ground_rider_punch":
                    GenericRiderPunches.groundRiderPunch(user);
                    break;
                case "rider_kick", "flipped_rider_kick":
                    GenericRiderKicks.genericRiderKick(user);
                    break;
                case "kabuto_kick":
                    KabutoRiderKicks.kabutoKick(user);
                    break;
                case "kiva_kick":
                    KivaRiderKicks.kivaRiderKick(user);
                    break;
                case "joker_memory_kick":
                    WRiderKicks.jokerMemoryKick(user);
                    break;
                case "fourze_kick":
                    FourzeRiderKicks.fourzeRiderKick(user);
                    break;
                case "meteor_kick":
                    FourzeRiderKicks.meteorRiderKick(user);
                    break;
                case "wizard_kick_flame":
                    WizardRiderKicks.flameWizardKick(user);
                    break;
                case "flight_boost":
                    MiscAbilities.flightBoost(user);
                    break;
                case "clock_up":
                    MiscAbilities.clockUp(user);
                    break;
                case "grow":
                    MiscAbilities.grow(user);
                    break;
                case "wonder_grow":
                    MiscAbilities.wonderGrow(user);
                    break;
                case "wonder_shrink":
                    MiscAbilities.wonderShrink(user);
                    break;
                case "special_turbo":
                    MiscAbilities.specialTurbo(user);
                    break;
                case "gatling":
                    MiscAbilities.gatling(user);
                    break;
                case "cannon":
                    MiscAbilities.cannon(user);
                    break;
                case "fish":
                    MiscAbilities.fishAbility(user);
                    break;
                case "warp":
                    MiscAbilities.warp(user);
                    break;
                case "suika_arms_yoroi_mode":
                    MiscAbilities.suikaArmsYoroiMode(user);
                    break;
                case "suika_arms_oodama_mode":
                    MiscAbilities.suikaArmsOodamaMode(user);
                    break;
                case "suika_arms_gyro_mode":
                    MiscAbilities.suikaArmsGyroMode(user);
                    break;
            }
        }
    }

    public static ArrayList<String> getAbility(LivingEntity user, int abilitySlot) {
        ArrayList<String> returnedAbility = new ArrayList<String>();
        if (!user.level().isClientSide()) {
            ItemStack belt = null;

            if (user.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof RiderDriverItem && ((RiderDriverItem) user.getItemBySlot(EquipmentSlot.FEET).getItem()).isTransformed(user)) {
                belt = user.getItemBySlot(EquipmentSlot.FEET);
            }
            if (belt != null) {
                var beltCheck = ((RiderDriverItem) user.getItemBySlot(EquipmentSlot.FEET).getItem());
                switch (abilitySlot) {
                    case 1:
                        if (beltCheck.numBaseFormItems != 1) {
                            for (int n = 1; n <= beltCheck.numBaseFormItems; n++) {
                                if (getFormItem(belt, n) != null && getFormItem(belt, n) instanceof RiderFormChangeItem item && !item.getSlotOneAbility().isEmpty()) {

                                    String priority = Integer.toString(RiderDriverItem.getFormItem(belt, 1).getSlotOneAbilityPriotiy());
                                    returnedAbility.add(priority + getFormItem(belt, n).getSlotOneAbility());
                                }
                            }
                        } else {
                            String priority = Integer.toString(RiderDriverItem.getFormItem(belt, 1).getSlotOneAbilityPriotiy());
                            returnedAbility.add(priority + getFormItem(belt, 1).getSlotOneAbility());
                        }
                        break;
                    case 2:
                        if (beltCheck.numBaseFormItems != 1) {
                            for (int n = 1; n <= beltCheck.numBaseFormItems; n++) {
                                if (getFormItem(belt, n) != null && getFormItem(belt, n) instanceof RiderFormChangeItem item && !item.getSlotTwoAbility().isEmpty()) {
                                    String priority = Integer.toString(RiderDriverItem.getFormItem(belt, 1).getSlotTwoAbilityPriority());
                                    returnedAbility.add(priority + getFormItem(belt, n).getSlotTwoAbility());
                                }
                            }
                        } else {
                            String priority = Integer.toString(RiderDriverItem.getFormItem(belt, 1).getSlotTwoAbilityPriority());
                            returnedAbility.add(priority + getFormItem(belt, 1).getSlotTwoAbility());
                        }
                        break;
                }
                if (!returnedAbility.isEmpty()) {
                    returnedAbility.sort(Comparator.naturalOrder());
                }
                return returnedAbility;
            }
        }
        return returnedAbility;
    }

    public static void cancelAbility(LivingEntity user, String afterAnimation, int delayAnimationEndTicks) {
        if (!user.level().isClientSide()) {
            user.getAttribute(KRCAttributes.CHANGE_KICK_MODEL).setBaseValue(1);
            user.setData(USED_ABILITY, "");
            user.setData(ABILITY_TICK, 0);
            user.setInvulnerable(false);
            if (user.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof RiderDriverItem) {
                Objects.requireNonNull(user.getAttribute(CHANGE_KICK_MODEL)).setBaseValue(0);
            }
            if (user instanceof Player) {
                if (!afterAnimation.isEmpty()) {
                    PacketDistributor.sendToAllPlayers(new AnimPayload(afterAnimation, "attack", true, user.getStringUUID()));
                    user.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 20, 2, true, false));
                } else if (delayAnimationEndTicks == 0) {
                    PacketDistributor.sendToAllPlayers(new EndAnimationPayload(user.getStringUUID(), "attack", true));
                } else {
                    user.setData(DELAY_ANIMATION_END, true);
                    user.setData(DELAY_ANIMATION_END_TICKS, delayAnimationEndTicks);
                }
            }
        }
    }
}