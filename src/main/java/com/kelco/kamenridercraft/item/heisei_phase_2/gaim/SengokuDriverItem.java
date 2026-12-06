package com.kelco.kamenridercraft.item.heisei_phase_2.gaim;

import com.kelco.kamenridercraft.KamenRiderCraftCore;
import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;
import com.kelco.kamenridercraft.item.ModdedItemCore;
import com.kelco.kamenridercraft.item.base_items.RiderArmorItem;
import com.kelco.kamenridercraft.item.base_items.RiderDriverItem;
import com.kelco.kamenridercraft.item.base_items.RiderFormChangeItem;
import com.kelco.kamenridercraft.item.extra_riders.CrossSeriesRiderItems;
import com.kelco.kamenridercraft.item.heisei_phase_2.GaimRiderItems;
import com.kelco.kamenridercraft.world.attribute.KRCAttributes;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredItem;
import software.bernie.geckolib.animation.AnimationProcessor;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.constant.DataTickets;

import java.util.List;
import java.util.Objects;

public class SengokuDriverItem extends RiderDriverItem {
    public SengokuDriverItem(Holder<ArmorMaterial> material, String rider, DeferredItem<Item> baseFormItem, DeferredItem<Item> head, DeferredItem<Item> torso, DeferredItem<Item> legs, Properties properties) {
        super(material, rider, baseFormItem, head, torso, legs, properties);
    }

    @Override
    public String getText(ItemStack itemstack, EquipmentSlot equipmentSlot, LivingEntity rider, String riderName) {
        double henshin_tick = getHenshinTick(itemstack, rider);
        boolean fly = Objects.requireNonNull(rider.getAttribute(KRCAttributes.WINGS_OUT)).getBaseValue() == 1;
        if (equipmentSlot == EquipmentSlot.FEET) {
            if (getFormItem(itemstack, 1,henshin_tick )==ModdedItemCore.BLANK_FORM.asItem()&henshin_tick>10)return "belts/"+extraBaseFormItem.getFirst().getBeltTex();
            return "belts/" + getFormItem(itemstack, 2,henshin_tick).getBeltTex();
        } else if (isTransformingFromBlank(itemstack, rider) &henshin_tick > 8) {
            return "blank";
        } else if (equipmentSlot == EquipmentSlot.HEAD) {
            if (getFormItem(itemstack, 2,henshin_tick) == GaimRiderItems.SUIKA_CORE.get()||getFormItem(itemstack, 2,henshin_tick) == CrossSeriesRiderItems.SIC_KUROKAGE_TOOPERS_SUIKA_CORE.get()) {
                return "blank";
            }
           return riderName + getFormItem(itemstack, 2,henshin_tick).getFormName(fly);
        } else if (equipmentSlot == EquipmentSlot.CHEST)
            if (isTransforming(rider) && !isTransformingFromBlank(itemstack, rider)& henshin_tick> 10&&wasSlotChanged(itemstack,1)) return "blank_arms";
            else if (getFormItem(itemstack, 2) == GaimRiderItems.JIMBER_GAIM_CORE.get()) {
                return "jimbar_arms_" + riderName;
            } else return "blank";

        if (isTransforming(rider)&henshin_tick> 10&&wasSlotChanged(itemstack,1)) return "blank_arms";
        else return getFormItem(itemstack, 1).getFormName(fly);
    }

    public double getRenderType(ItemStack stack, double num, LivingEntity rider) {
        double tf = getHenshinTick(stack, rider);
        if (isTransformingFromBlank(stack,rider)){
        if (tf < 9) {
            return 1;
        }else return 0;
        }
        return super.getRenderType(stack, num, rider);
    }

    public double getBaseHenshinTick(ItemStack stack, LivingEntity rider) {
        if (getFormItem(stack, 1, 60) == ModdedItemCore.BLANK_FORM.asItem()) return 60;
        return 30;
    }


    public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
        super.SetUnlimitedModels(layerInfo, itemStack, rider, slot);
        double henshin_tick = getHenshinTick(itemStack, rider);
        if (slot == EquipmentSlot.FEET&&henshin_tick<39) {
            RiderFormChangeItem formItem = getFormItem(itemStack, 1);
            if (getFormItem(itemStack, 2) == GaimRiderItems.JIMBER_GAIM_CORE.get() && itemStack.getItem() instanceof RiderDriverItem belt)
                layerInfo.add(new RenderLayerInfo("belts/parts/sengoku_driver_" + belt.baseFormItem.getFormName(false), null));
           if (getFormItem(itemStack, 2,henshin_tick) != GaimRiderItems.SUIKA_CORE.get()||getFormItem(itemStack, 2,henshin_tick) == CrossSeriesRiderItems.SIC_KUROKAGE_TOOPERS_SUIKA_CORE.get()){
               if (formItem==GaimRiderItems.SHOWA_RIDER_LOCKSEED.asItem())layerInfo.add(new RenderLayerInfo("belts/parts/sengoku_driver_showa", null));
               else if (formItem.toString().contains("heisei_"))layerInfo.add(new RenderLayerInfo("belts/parts/sengoku_driver_heisei", null));
                else layerInfo.add(new RenderLayerInfo("belts/parts/sengoku_driver_" + formItem.getFormName(false), null));
           }
        }
    }

    public boolean getGlowForSlot(ItemStack itemstack, EquipmentSlot currentSlot, LivingEntity livingEntity) {

        if (currentSlot == EquipmentSlot.FEET) {
            return getFormItem(itemstack, 1).getIsBeltGlowing();
        }
        if (isTransformed(livingEntity)) {
            switch (currentSlot) {
                case HEAD -> {
                    return false;
                }
                case LEGS, CHEST -> {
                    return true;
                }
                default -> {
                }
            }
            return false;
        }
        return false;
    }


    public ResourceLocation getModelResource(ItemStack itemstack, RiderArmorItem animatable, EquipmentSlot slot, LivingEntity rider) {
        double transformingTick = getHenshinTick(itemstack, rider);
        if (slot == EquipmentSlot.LEGS) {
            return ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID, "geo/armor/" + getFormItem(itemstack, 1).getModel(""));
        } else if (slot == EquipmentSlot.CHEST && getFormItem(itemstack, 2) == GaimRiderItems.JIMBER_GAIM_CORE.get() && itemstack.getItem() instanceof RiderDriverItem belt) {
            return ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID, "geo/armor/" + belt.baseFormItem.getModel(""));
        }
        return ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID, "geo/armor/" + getFormItem(itemstack, 2, transformingTick).getModel(this.riderName));
    }

    public void setCustomAnimations(RiderArmorItem an, long instanceId, AnimationState<RiderArmorItem> state, AnimationProcessor<RiderArmorItem> animationProcessor) {
        GeoBone head = animationProcessor.getBone("fifteen");
        if (head!=null)head.setHidden(Objects.equals(riderName, "fifteen"));
        Entity entity = state.getData(DataTickets.ENTITY);
        if (entity instanceof LivingEntity RIDER) {
            GeoBone body = animationProcessor.getBone("body");
            if (body != null) {

                if (getFormItem(RIDER.getItemBySlot(EquipmentSlot.FEET),2,getBaseHenshinTick(RIDER.getItemBySlot(EquipmentSlot.FEET),RIDER))==GaimRiderItems.SUIKA_CORE_OODAMA_MODE.asItem()) {
                    double GetBallOld = RIDER.getAttribute(KRCAttributes.BALL_ROT_OLD).getBaseValue();
                    double GetBall = RIDER.getAttribute(KRCAttributes.BALL_ROT).getBaseValue();
                    double GetWheelOld = RIDER.getAttribute(KRCAttributes.WHEEL_ROT_OLD).getBaseValue();
                    double GetWheel = RIDER.getAttribute(KRCAttributes.WHEEL_ROT).getBaseValue();
                    float wheel = (float) Mth.lerp(state.getPartialTick(), GetWheelOld, GetWheel);
                    float ball = (float) Mth.lerp(state.getPartialTick(), GetBallOld, GetBall);
                        body.setRotY(wheel);
                        body.setRotZ(ball-1.5f);
                } else{
                    body.setRotZ(0);
                    body.setRotY(0);
                }
            }
        }
    }

    @Override
    public boolean getPartsForSlot(ItemStack itemstack, EquipmentSlot currentSlot, String part) {

        switch (currentSlot) {
            case LEGS-> {
                if (itemstack.getItem() instanceof RiderDriverItem belt) {
                    if (getFormItem(itemstack, 1, getFormItem(itemstack, 1).getHenshinTick() + 1) != getFormItem(itemstack, 1)) {
                        if (itemstack.has(DataComponents.CUSTOM_DATA)) {
                            CompoundTag tag = Objects.requireNonNull(itemstack.get(DataComponents.CUSTOM_DATA)).getUnsafe();
                            if (!tag.getBoolean("Update_form")) return Objects.equals(part, "head");
                        }
                    }
                    return true;
                }
            }
            case HEAD-> {
                if (getFormItem(itemstack, 2, getFormItem(itemstack, 2).getHenshinTick() + 1) == getFormItem(itemstack, 2)) {
                    if (itemstack.has(DataComponents.CUSTOM_DATA)) {
                        CompoundTag tag = Objects.requireNonNull(itemstack.get(DataComponents.CUSTOM_DATA)).getUnsafe();
                        if ((!tag.getBoolean("Update_form"))&&getFormItem(itemstack, 2)==GaimRiderItems.RENGEZA_BUJIN_GAIM_CORE.asItem()) return !Objects.equals(part, "rightLeg")&&!Objects.equals(part, "leftLeg");
                    }
                }
                    return true;
            }
            case CHEST -> {
                if (Objects.equals(part, "head")) return true;
                if (Objects.equals(part, "body")) return true;
            }
        }
        return false;
    }
}