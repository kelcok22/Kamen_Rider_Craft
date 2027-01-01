package com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.custom.heisei_phase_2.w;

import com.kelco.kamenridercraft.KamenRiderCraftCore;
import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;
import com.kelco.kamenridercraft.world.attribute.KRCAttributes;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;


public class AccelRenderLayerInfo extends RenderLayerInfo {
    public AccelRenderLayerInfo() {
        super(RenderType.breezeEyes(ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID,
                "textures/armor/transforming/aqua_henshin.png")), "transforming/meteor_storm");
    }

    private float xOffset(float tickCount) {
        return tickCount * 0.2F;
    }

    public void ApplyRenderLayer(BakedGeoModel model, ItemStack stack, LivingEntity entity, float partialTick,
                                 MultiBufferSource bufferSource, PoseStack poseStack, int packedLight) {
        GeoBone storm = model.getBone("storm").orElse(null);
        if (storm != null && entity.getAttribute(KRCAttributes.IS_TRANSFORMING).getValue() <= 18D) {
            storm.setRotZ(-(entity.tickCount + partialTick) / 2.5f);
            storm.setHidden(false);
            storm.updateScale(1.5f, 1.5f, 1.5f);
        } else if (storm != null) {
            storm.setHidden(true);
        }
    }

    public RenderType getRenderType(float partialTick, LivingEntity livingEntity) {
        return RenderType.breezeWind(ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID,
                "textures/armor/transforming/accel_henshin.png"), 0, 0.0F);
    }

    public float getY() {
        return 0.15f;
    }
}