package com.kelco.kamenridercraft.item.heisei_phase_2.w;

import com.kelco.kamenridercraft.KamenRiderCraftCore;

import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;

import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.custom.heisei_phase_2.w.WHenshinRingRenderLayerInfo;
import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.custom.heisei_phase_2.w.WXtremeHenshinRingRenderLayerInfo;
import com.kelco.kamenridercraft.effects.EffectCore;
import com.kelco.kamenridercraft.item.ModdedItemCore;
import com.kelco.kamenridercraft.item.base_items.RiderArmorItem;
import com.kelco.kamenridercraft.item.base_items.RiderDriverItem;
import com.kelco.kamenridercraft.item.base_items.RiderFormChangeItem;
import com.kelco.kamenridercraft.item.heisei_phase_2.WRiderItems;
import com.kelco.kamenridercraft.world.attribute.KRCAttributes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.registries.DeferredItem;
import software.bernie.geckolib.cache.texture.AutoGlowingTexture;
import software.bernie.geckolib.util.Color;

import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

public class WDriverItem extends RiderDriverItem {


    public WDriverItem(Holder<ArmorMaterial> material, String rider, DeferredItem<Item> baseFormItem, DeferredItem<Item> head, DeferredItem<Item> torso, DeferredItem<Item> legs, Properties properties) {
        super(material, rider, baseFormItem, head, torso, legs, properties);
        hasBasicBeltInfo = false;
    }



    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        tooltipComponents.add(Component.translatable("kamenridercraft.name." + riderName));
        Item formItem = getFormItem(stack, 1);
        Item formItem2 = getFormItem(stack, 2);
        if (formItem == WRiderItems.XTREME_MEMORY.get() || formItem == WRiderItems.XTREME_GOLD_MEMORY.get() || formItem == WRiderItems.XTREME_ACCEL_MEMORY.get()) {
            tooltipComponents.add(Component.translatable(formItem + ".form"));
        } else {
            tooltipComponents.add(Component.literal(Component.translatable("kamenridercraft.name.form").getString() + " " + Component.translatable(formItem.toString() + ".form").getString() + Component.translatable(formItem2.toString() + ".form").getString()));
        }
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }


    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        super.inventoryTick(stack, level, entity, slotId, isSelected);
        if (entity instanceof Player player) {
            if (RiderDriverItem.getFormItem(stack, 1) == WRiderItems.XTREME_MEMORY.get() & player.fallDistance > 10) {
                RiderFormChangeItem alternativeItem_form_change = (RiderFormChangeItem) WRiderItems.XTREME_GOLD_MEMORY.get();
                player.addEffect(new MobEffectInstance(EffectCore.SAFE_LANDING,1000,0));
                alternativeItem_form_change.use(level, player, InteractionHand.MAIN_HAND);
            }
        }
    }

    public ResourceLocation getBeltModelResource(ItemStack itemstack, RiderArmorItem animatable, EquipmentSlot slot, LivingEntity rider) {
        return ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID, "geo/belts/w_riderbelt.geo.json");
    }
    @Override
    public void setExtraFormItem(ItemStack belt, Item ITEM, int SLOT, CompoundTag tag) {
        if (getFormItem(belt, 1) == WRiderItems.XTREME_MEMORY.get() || getFormItem(belt, 1) == WRiderItems.XTREME_GOLD_MEMORY.get() || getFormItem(belt, 1) == WRiderItems.XTREME_ACCEL_MEMORY.get()) {
            if (getFormItem(belt, 2) != WRiderItems.JOKER_MEMORY.get()) {
                Consumer<CompoundTag> data = form -> form.putString("slot_tex1", (WRiderItems.CYCLONE_MEMORY.get()).toString());

                CustomData.update(DataComponents.CUSTOM_DATA, belt, data);
            }
        }
        if (getFormItem(belt, 2) == WRiderItems.CYCLONE_SKULL_MEMORY.get() && getFormItem(belt, 1) != WRiderItems.CYCLONE_MEMORY.get()) {
            Consumer<CompoundTag> data = form -> {
                form.putString("slot_tex2", (WRiderItems.JOKER_MEMORY.get()).toString());
                form.putBoolean("Update_form", true);
            };

            CustomData.update(DataComponents.CUSTOM_DATA, belt, data);
        }
    }

    @Override
    public String getText(ItemStack itemstack, EquipmentSlot equipmentSlot, LivingEntity rider, String riderName) {
        boolean fly = rider.getAttribute(KRCAttributes.WINGS_OUT).getBaseValue() == 1;
        double henshinTick = getHenshinTick(itemstack,rider);
        if (equipmentSlot == EquipmentSlot.FEET) {

            return "belts/" + getFormItem(itemstack, 1).getBeltTex();
        }
        if (getFormItem(itemstack, 1, henshinTick) == ModdedItemCore.BLANK_FORM.asItem()) {
            return "blank";
        } else if (equipmentSlot == EquipmentSlot.HEAD) {
            if (Objects.equals(getFormItem(itemstack, 2, henshinTick).getFormName(fly), "_skull")) {
                return riderName + getFormItem(itemstack, 1, henshinTick).getFormName(fly) + "_skull";
            } else {
                return riderName + getFormItem(itemstack, 1, henshinTick).getFormName(fly);
            }
        } else {
            if (Objects.equals(getFormItem(itemstack, 1, henshinTick).getFormName(fly), "_fang")) {
                return riderName + "_fang" + getFormItem(itemstack, 2, henshinTick).getFormName(fly);
            } else if (Objects.equals(getFormItem(itemstack, 1, henshinTick).getFormName(fly), "_cyclone_xtreme")) {
                return riderName + getFormItem(itemstack, 2, henshinTick).getFormName(fly) + "_xtreme";
            } else if (Objects.equals(getFormItem(itemstack, 1, henshinTick).getFormName(fly), "_cyclone_xtreme_gold")) {
                return riderName + getFormItem(itemstack, 2, henshinTick).getFormName(fly) + "_xtreme_gold";
            } else if (Objects.equals(getFormItem(itemstack, 1, henshinTick).getFormName(fly), "_cyclone_xtreme_accel")) {
                return riderName + "_accel_xtreme";
            } else {
                return riderName + getFormItem(itemstack, 2, henshinTick).getFormName(fly);
            }
        }
    }

    public ResourceLocation getModelResource(ItemStack itemstack, RiderArmorItem animatable, EquipmentSlot slot, LivingEntity rider) {
        double henshinTick = getHenshinTick(itemstack,rider);
        Item formItem = getFormItem(itemstack, 1, henshinTick);
        if (slot != EquipmentSlot.HEAD) {
            if (formItem == WRiderItems.XTREME_MEMORY.get() || formItem == WRiderItems.XTREME_GOLD_MEMORY.get() || formItem == WRiderItems.XTREME_ACCEL_MEMORY.get()) {
                return ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID, "geo/armor/w_joker_xtreme.geo.json");
            }
            return ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID, "geo/armor/w_joker.geo.json");
        } else {
            return super.getModelResource(itemstack, animatable, slot, rider);
        }
    }

    public boolean getGlowForSlot(ItemStack itemStack, EquipmentSlot currentSlot, LivingEntity rider) {
        double transformingTick = getHenshinTick(itemStack,rider);
        if (currentSlot == EquipmentSlot.FEET)
            return  true;
        else if (isTransformed(rider))
            return getFormItem(itemStack, 1, transformingTick).getIsGlowing();
        return false;
    }

    public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
        super.SetUnlimitedModels(layerInfo,itemStack,rider,slot);
        Item formItem = getFormItem(itemStack, 1);
        if (slot == EquipmentSlot.HEAD) {

            double henshin_tick = getHenshinTick(itemStack, rider);
            if (formItem != WRiderItems.XTREME_MEMORY.get() && formItem != WRiderItems.XTREME_GOLD_MEMORY.get() && formItem != WRiderItems.XTREME_ACCEL_MEMORY.get()) {
                if (RiderDriverItem.isTransformingFromBlank(itemStack, rider) && henshin_tick < 31 && henshin_tick > 11) {
                    layerInfo.add(new WHenshinRingRenderLayerInfo(getRingColor(getFormItem(itemStack, 1)), getRingColor(getFormItem(itemStack, 2))));
                }
            }else {
                if (henshin_tick < 20 && henshin_tick > 1) {
                    if (formItem == WRiderItems.XTREME_MEMORY.get())layerInfo.add(new WXtremeHenshinRingRenderLayerInfo(getRingColor(WRiderItems.CYCLONE_MEMORY.get()), getRingColor(WRiderItems.JOKER_MEMORY.get())));
                    if (formItem == WRiderItems.XTREME_ACCEL_MEMORY.get())layerInfo.add(new WXtremeHenshinRingRenderLayerInfo(getRingColor(WRiderItems.CYCLONE_MEMORY.get()), getRingColor(WRiderItems.HEAT_MEMORY.get())));
                    if (formItem == WRiderItems.XTREME_GOLD_MEMORY.get())layerInfo.add(new WXtremeHenshinRingRenderLayerInfo(Color.YELLOW.getColor(), Color.ORANGE.getColor()));

                }
            }
        }
        if(slot==EquipmentSlot.FEET){
            String texture;

            if (formItem == WRiderItems.XTREME_MEMORY.get() || formItem == WRiderItems.XTREME_GOLD_MEMORY.get() || formItem == WRiderItems.XTREME_ACCEL_MEMORY.get()) {
                texture="belts/wdriver_belt_xtreme";
            } else {
                texture= "belts/wdriver_belt" + getFormItem(itemStack, 2).getFormName(false);
            }
            ResourceLocation location =ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID, "textures/armor/"+texture+ ".png");
            if (ModList.get().isLoaded("iris")){
                layerInfo.add(new RenderLayerInfo(RenderType.entityTranslucent(location),null));
                layerInfo.add(new RenderLayerInfo(AutoGlowingTexture.getRenderType(location),null));
            }
            else layerInfo.add(new RenderLayerInfo(texture,null,texture+ "_glowmask"));
        }
    }

    public int getRingColor(Item item){

        if (item==WRiderItems.CYCLONE_MEMORY.get()||item==WRiderItems.CYCLONE_CYCLONE_MEMORY.get())return Color.GREEN.getColor();
        if (item==WRiderItems.JOKER_MEMORY.get()||item==WRiderItems.JOKER_JOKER_MEMORY.get()||item==WRiderItems.CYCLONE_SKULL_MEMORY.get())return 0x669200FF;
        if (item==WRiderItems.HEAT_MEMORY.get())return Color.RED.getColor();
        if (item==WRiderItems.LUNA_MEMORY.get())return Color.YELLOW.getColor();
        if (item==WRiderItems.METAL_MEMORY.get())return Color.GRAY.getColor();
        if (item==WRiderItems.TRIGGER_MEMORY.get())return Color.BLUE.getColor();

        return Color.WHITE.getColor();
    }

    public double getBaseHenshinTick(ItemStack stack, LivingEntity rider){
        return 50;
    }

    @Override
    public boolean getPartsForSlot(ItemStack itemstack, EquipmentSlot currentSlot, String part) {

        switch (currentSlot) {
            case HEAD -> {
                if (Objects.equals(part, "head")) {
                    return true;
                }
                if (Objects.equals(part, "body")) {
                    return true;
                }
                if (Objects.equals(part, "rightArm")) {
                    return true;
                }
                if (Objects.equals(part, "rightLeg")) {
                    return true;
                }

            }
            case CHEST -> {
                if (Objects.equals(part, "body")) {
                    return true;
                }

            }
            case LEGS -> {
                if (Objects.equals(part, "head")) {
                    return true;
                }
                if (Objects.equals(part, "leftLeg")) {
                    return true;
                }
                if (Objects.equals(part, "leftArm")) {
                    return true;
                }

            }
            default -> {
            }
        }
        return false;
    }


}