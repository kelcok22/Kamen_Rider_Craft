package com.kelco.kamenridercraft.item.heisei_phase_2.Fourze;

import com.kelco.kamenridercraft.KamenRiderCraftCore;
import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;
import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.custom.heisei_phase_2.fourze.FourzeRingRenderLayerInfo;
import com.kelco.kamenridercraft.effects.EffectCore;
import com.kelco.kamenridercraft.item.ModdedItemCore;
import com.kelco.kamenridercraft.item.base_items.RiderArmorItem;
import com.kelco.kamenridercraft.item.base_items.RiderDriverItem;
import com.kelco.kamenridercraft.item.base_items.RiderFormChangeItem;
import com.kelco.kamenridercraft.item.heisei_phase_2.FourzeRiderItems;
import com.kelco.kamenridercraft.util.AnimationUtil;
import com.kelco.kamenridercraft.world.attribute.KRCAttributes;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.List;
import java.util.Objects;

import static com.kelco.kamenridercraft.world.attribute.KRCAttributes.IS_TRANSFORMING;

public class FourzeDriverItem extends RiderDriverItem {
    public FourzeDriverItem(Holder<ArmorMaterial> material, String rider, DeferredItem<Item> baseFormItem, DeferredItem<Item> head, DeferredItem<Item> torso, DeferredItem<Item> legs, Properties properties) {
        super(material, rider, baseFormItem, head, torso, legs, properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {

        tooltipComponents.add(Component.translatable("kamenridercraft.name." + riderName));
        this.hasBasicBeltInfo = false;

        Item formItem = getFormItem(stack, 1);
        Item formItem2 = getFormItem(stack, 2);
        Item formItem3 = getFormItem(stack, 3);
        Item formItem4 = getFormItem(stack, 4);
        Item formItem5 = getFormItem(stack, 5);

        tooltipComponents.add(Component.translatable(formItem5.toString() + ".form"));

        if (formItem5 == FourzeRiderItems.FOURZE_FUSION_STATES.asItem() || formItem5 == FourzeRiderItems.FOURZE_METEOR_NADESHIKO_FUSION_STATES.asItem()
        ) tooltipComponents.add(Component.translatable("kamenridercraft:meteor_switch_fourze.form"));
        else tooltipComponents.add(Component.translatable(formItem.toString() + ".form"));

        if (formItem5 == FourzeRiderItems.FOURZE_METEOR_NADESHIKO_FUSION_STATES.asItem())
            tooltipComponents.add(Component.translatable("kamenridercraft:nadeshiko_switch_fourze.form"));
        else tooltipComponents.add(Component.translatable(formItem2.toString() + ".form"));

        tooltipComponents.add(Component.translatable(formItem3.toString() + ".form"));

        if (formItem5 == FourzeRiderItems.SHIN_CHAN_ASTROSWITCH.asItem())
            tooltipComponents.add(Component.translatable("kamenridercraft:name_shin_chan.form"));
        else tooltipComponents.add(Component.translatable(formItem4.toString() + ".form"));

        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
    public void beltTick(ItemStack itemstack, Level level, LivingEntity player, int slotId) {
        super.beltTick(itemstack,level,player,slotId);
        if (itemstack.has(DataComponents.CUSTOM_DATA)) {
            if (!player.level().isClientSide()) {
                double tick = Objects.requireNonNull(player.getAttribute(IS_TRANSFORMING)).getBaseValue();
                if (RiderDriverItem.isTransformingFromBlank(itemstack,player)) {
                    if (tick == 30d) {
                        AnimationUtil.playPose(player, "fourze.henshin");
                    }
                    if (tick> 15d&tick<25d) {
                       ((ServerLevel) player.level()).sendParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE,
                                player.getX(), player.getY() + 0.5,
                                player.getZ(), 10, 0.5, 0.5, 0.5, 0.01);
                    }
            }}
        } }

    @Override
    public void inventoryTick(ItemStack itemStack, Level level, Entity entity, int slotId, boolean isSelected) {
        super.inventoryTick(itemStack, level, entity, slotId, isSelected);

        if (entity instanceof LivingEntity player) {
            if (isTransformed(player)) {
                for (int n = 0; n < numBaseFormItems; n++) {
                    List<MobEffectInstance> potionEffectList = getFormItem(player.getItemBySlot(EquipmentSlot.FEET), n + 1).getPotionEffectList();
                    for (MobEffectInstance effect : potionEffectList) {
                        player.addEffect(new MobEffectInstance(effect.getEffect(), effect.getDuration(), effect.getAmplifier() + (player.hasEffect(EffectCore.COSMIC_ENERGY) && !effect.is(EffectCore.COSMIC_ENERGY) ? 1 : 0), true, false));
                    }
                }
            }
        }
    }

    @Override
    public void setExtraFormItem(ItemStack belt, Item ITEM, int SLOT, CompoundTag tag) {

            if ((getFormItem(belt, 5) == FourzeRiderItems.FOURZE_ELEK_STATES.get() && getFormItem(belt, 1) != FourzeRiderItems.ELEK_ASTROSWITCH.get())
                    || (getFormItem(belt, 5) == FourzeRiderItems.FOURZE_FIRE_STATES.get() && getFormItem(belt, 1) != FourzeRiderItems.FIRE_ASTROSWITCH.get())
                    || (getFormItem(belt, 5) == FourzeRiderItems.FOURZE_ROCKET_DRILL_STATES.get() && getFormItem(belt, 1) != FourzeRiderItems.CLEAR_DRILL_ASTROSWITCH.get())
                    || (getFormItem(belt, 5) == FourzeRiderItems.FOURZE_MAGNET_STATES.get() && getFormItem(belt, 1) != FourzeRiderItems.MAGNET_ASTROSWITCH_N.get())
                    || (getFormItem(belt, 5) == FourzeRiderItems.FOURZE_MAGNET_STATES.get() && getFormItem(belt, 4) != FourzeRiderItems.MAGNET_ASTROSWITCH_S.get())
                    || (getFormItem(belt, 5) == FourzeRiderItems.FOURZE_COSMIC_STATES.get() && getFormItem(belt, 1) != FourzeRiderItems.COSMIC_ASTROSWITCH.get())) {
                setFormItemNoExtra(belt, FourzeRiderItems.FOURZE_BASE_STATES.asItem(), 5);
            }
            if ( (getFormItem(belt, 5) == FourzeRiderItems.FOURZE_ROCKET_STATES.get() && getFormItem(belt, 1) != FourzeRiderItems.ROCKET_ASTROSWITCH.get())
                || (getFormItem(belt, 5) == FourzeRiderItems.FOURZE_ROCKET_STATES.get() && getFormItem(belt, 4) != FourzeRiderItems.SUPER_ROCKET_ASTROSWITCH.get())){
                if (getFormItem(belt, 1) == FourzeRiderItems.ROCKET_ASTROSWITCH.get())setFormItemNoExtra(belt, FourzeRiderItems.BLANK_CIRCLE_ASTROSWITCH.asItem(), 1);
                if (getFormItem(belt, 4) == FourzeRiderItems.SUPER_ROCKET_ASTROSWITCH.get())setFormItemNoExtra(belt, FourzeRiderItems.BLANK_SQUARE_ASTROSWITCH.asItem(), 4);
                setFormItemNoExtra(belt, FourzeRiderItems.FOURZE_BASE_STATES.asItem(), 5);
            }

        if ( (getFormItem(belt, 5) == FourzeRiderItems.FOURZE_LAUNCHER_STATES.get() && getFormItem(belt, 1) != FourzeRiderItems.BLANK_CIRCLE_ASTROSWITCH.get())
                || (getFormItem(belt, 5) == FourzeRiderItems.FOURZE_LAUNCHER_STATES.get() && getFormItem(belt, 4) != FourzeRiderItems.BLANK_SQUARE_ASTROSWITCH.get()
                ||getFormItem(belt, 5) == FourzeRiderItems.FOURZE_LAUNCHER_STATES.get() && getFormItem(belt, 2) != FourzeRiderItems.LAUNCHER_ASTROSWITCH.get())
                || (getFormItem(belt, 5) == FourzeRiderItems.FOURZE_LAUNCHER_STATES.get() && getFormItem(belt, 3) != FourzeRiderItems.SUPER_LAUNCHER_ASTROSWITCH.get())){
            if (getFormItem(belt, 2) == FourzeRiderItems.LAUNCHER_ASTROSWITCH.asItem())setFormItemNoExtra(belt, FourzeRiderItems.BLANK_CROSS_ASTROSWITCH.asItem(), 2);
            if (getFormItem(belt, 3) == FourzeRiderItems.SUPER_LAUNCHER_ASTROSWITCH.get())setFormItemNoExtra(belt, FourzeRiderItems.BLANK_TRIANGLE_ASTROSWITCH.asItem(), 3);
            setFormItemNoExtra(belt, FourzeRiderItems.FOURZE_BASE_STATES.asItem(), 5);
        }

            if (getFormItem(belt, 5) == FourzeRiderItems.FOURZE_METEOR_NADESHIKO_FUSION_STATES.get()) {
                if (getFormItem(belt, 1) != FourzeRiderItems.BLANK_CIRCLE_ASTROSWITCH.get()
                        || getFormItem(belt, 2) != FourzeRiderItems.BLANK_CROSS_ASTROSWITCH.get() && getFormItem(belt, 2) != FourzeRiderItems.NADESHIKO_ASTROSWITCH_FUSION.get()
                        || getFormItem(belt, 3) != FourzeRiderItems.BLANK_TRIANGLE_ASTROSWITCH.get()) {
                    setFormItemNoExtra(belt, FourzeRiderItems.FOURZE_BASE_STATES.asItem(), 5);
                    setFormItemNoExtra(belt, FourzeRiderItems.BLANK_SQUARE_ASTROSWITCH.asItem(), 4);
                } else if (getFormItem(belt, 4) != FourzeRiderItems.FUSION_ASTROSWITCH.get()
                        & getFormItem(belt, 4) != FourzeRiderItems.FUSION_ASTROSWITCH_OG.get()) {
                    setFormItemNoExtra(belt, FourzeRiderItems.FOURZE_BASE_STATES.asItem(), 5);
                }
            }
            if (getFormItem(belt, 2) == FourzeRiderItems.NADESHIKO_ASTROSWITCH_FUSION.get() & getFormItem(belt, 5) != FourzeRiderItems.FOURZE_METEOR_NADESHIKO_FUSION_STATES.get()) {
                setFormItemNoExtra(belt, FourzeRiderItems.BLANK_CROSS_ASTROSWITCH.asItem(), 2);
            }
        if (getFormItem(belt, 5) == FourzeRiderItems.FOURZE_FUSION_STATES.get()) {
            if (getFormItem(belt, 1) != FourzeRiderItems.BLANK_CIRCLE_ASTROSWITCH.get()) {
                setFormItemNoExtra(belt, FourzeRiderItems.FOURZE_BASE_STATES.asItem(), 5);
                setFormItemNoExtra(belt, FourzeRiderItems.BLANK_SQUARE_ASTROSWITCH.asItem(), 4);
            } else if (getFormItem(belt, 4) != FourzeRiderItems.FUSION_ASTROSWITCH.get()
                    & getFormItem(belt, 4) != FourzeRiderItems.FUSION_ASTROSWITCH_OG.get()) {
                setFormItemNoExtra(belt, FourzeRiderItems.FOURZE_BASE_STATES.asItem(), 5);
            }
        }


            if ((getFormItem(belt, 1) == FourzeRiderItems.MAGNET_ASTROSWITCH_N.get()
                    && getFormItem(belt, 4) == FourzeRiderItems.MAGNET_ASTROSWITCH_S.get())
                    && (getFormItem(belt, 5) != FourzeRiderItems.FOURZE_MAGNET_STATES.get())) {
                setFormItemNoExtra(belt, FourzeRiderItems.FOURZE_MAGNET_STATES.asItem(), 5);
            }
            if ((getFormItem(belt, 1) == FourzeRiderItems.CLEAR_DRILL_ASTROSWITCH.get())
                    && (getFormItem(belt, 3) != FourzeRiderItems.BLANK_TRIANGLE_ASTROSWITCH.get())) {
                setFormItemNoExtra(belt, FourzeRiderItems.BLANK_CIRCLE_ASTROSWITCH.asItem(), 1);
                setFormItemNoExtra(belt, FourzeRiderItems.FOURZE_BASE_STATES.asItem(), 5);
            }
            if ((getFormItem(belt, 5) == FourzeRiderItems.SHIN_CHAN_ASTROSWITCH.get())) {
                if (getFormItem(belt, 1) != FourzeRiderItems.BLANK_CIRCLE_ASTROSWITCH.get()
                        || getFormItem(belt, 4) != FourzeRiderItems.BLANK_SQUARE_ASTROSWITCH.get()
                        || getFormItem(belt, 3) != FourzeRiderItems.BLANK_TRIANGLE_ASTROSWITCH.get()
                        || getFormItem(belt, 2) != FourzeRiderItems.BLANK_CROSS_ASTROSWITCH.get()) {
                    setFormItemNoExtra(belt, FourzeRiderItems.FOURZE_BASE_STATES.asItem(), 5);
                }
            }

    }

    public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
        super.SetUnlimitedModels(layerInfo,itemStack,rider,slot);
        double henshin_tick = getHenshinTick(itemStack, rider);
        if (slot==EquipmentSlot.HEAD&&isTransformingFromBlank(itemStack,rider)&&henshin_tick<23)layerInfo.add(new FourzeRingRenderLayerInfo());
    }

        @Override
    public String getText(ItemStack itemstack, EquipmentSlot equipmentSlot, LivingEntity livingEntity, String riderName) {
        boolean fly = livingEntity.getAttribute(KRCAttributes.WINGS_OUT).getBaseValue() == 1;
        double henshin_tick = getHenshinTick(itemstack, livingEntity);
        if (equipmentSlot == EquipmentSlot.FEET) {
            return "belts/" + getFormItem(itemstack, 5).getBeltTex();
        }
        if (equipmentSlot != EquipmentSlot.HEAD) return "blank";
        if (getFormItem(itemstack, 1, 31) == ModdedItemCore.BLANK_FORM.asItem()&henshin_tick>10) return "blank";
        else return riderName + getFormItem(itemstack, 5,henshin_tick).getFormName(fly);
    }

    public ResourceLocation getModelResource(ItemStack itemstack, RiderArmorItem animatable, EquipmentSlot slot, LivingEntity livingEntity) {

        double henshin_tick = getHenshinTick(itemstack, livingEntity);
        if (slot == EquipmentSlot.HEAD) {
            if (getFormItem(itemstack, 1).hasWingsIfFlying() && livingEntity.getAttribute(KRCAttributes.WINGS_OUT).getBaseValue() == 1) {
                return ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID, "geo/armor/" + getFormItem(itemstack, 5).getFlyingModel(this.riderName));
            }
            return ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID, "geo/armor/" + getFormItem(itemstack, 5,henshin_tick).getModel(this.riderName));
        }
        return super.getModelResource(itemstack, animatable, slot, livingEntity);
    }

    public double getRenderType(ItemStack stack, double num, LivingEntity rider) {
        double form_double = 1;
        RiderFormChangeItem form = getFormItem(stack, 1, 31);
        if (form == ModdedItemCore.BLANK_FORM.asItem()&num>10) form_double = 0;
        return form_double;
    }


    public boolean getGlowForSlot(ItemStack itemstack, EquipmentSlot currentSlot, LivingEntity livingEntity) {
        if (currentSlot == EquipmentSlot.FEET) {
            return getFormItem(itemstack, 1).getIsBeltGlowing();
        }
        if (isTransformed(livingEntity)) {
            switch (currentSlot) {
                case HEAD-> {
                    return true;
                }
                case LEGS ,CHEST -> {
                    return false;
                }
                default -> {
                }
            }
            return false;
        }
        return false;
    }

    @Override
    public boolean getPartsForSlot(ItemStack itemstack, EquipmentSlot currentSlot, String part) {
        switch (currentSlot) {
            case HEAD -> {
                return true;
            }
        }
        return false;
    }
}