package com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.custom.heisei_phase_2.fourze;

import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;
import com.kelco.kamenridercraft.item.base_items.RiderDriverItem;
import com.kelco.kamenridercraft.world.attribute.KRCAttributes;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.util.Color;


public class ModuleRenderLayerInfo extends RenderLayerInfo {
    private final int SLOT;
    private final int LINE_COLOR;

    public ModuleRenderLayerInfo(String texture, String model, int lineColor, int slot) {
        super(texture, model);
        SLOT = slot;
        LINE_COLOR = lineColor;
    }

    public ModuleRenderLayerInfo(String texture, String model, String glow, int lineColor, int slot) {
        super(texture, model, glow);
        SLOT = slot;
        LINE_COLOR = lineColor;
    }

    public void ApplyRenderLayer(BakedGeoModel model, ItemStack stack, LivingEntity entity,
                                 float partialTick, MultiBufferSource pBufferSource, PoseStack poseStack, int packedLight) {
    }

    public RenderType getRenderType(float partialTick, LivingEntity RIDER) {
        if (RiderDriverItem.isTransformingFromBlank(RIDER.getItemBySlot(EquipmentSlot.FEET), RIDER)
                || RiderDriverItem.isTransforming(RIDER)
                && RiderDriverItem.wasSlotChanged(RIDER.getItemBySlot(EquipmentSlot.FEET), SLOT)
                && RIDER.getAttribute(KRCAttributes.IS_TRANSFORMING).getBaseValue() < 21) {
            return RenderType.debugLineStrip(1);
        } else {
            return super.getRenderType(partialTick, RIDER);
        }
    }

    public int getColor(float partialTick, LivingEntity RIDER) {
        if (RiderDriverItem.isTransformingFromBlank(RIDER.getItemBySlot(EquipmentSlot.FEET), RIDER)
                || RiderDriverItem.isTransforming(RIDER)
                && RiderDriverItem.wasSlotChanged(RIDER.getItemBySlot(EquipmentSlot.FEET), SLOT)
                && RIDER.getAttribute(KRCAttributes.IS_TRANSFORMING).getBaseValue() < 21) {
            return LINE_COLOR;
        } else {
            return Color.WHITE.getColor();
        }
    }
}