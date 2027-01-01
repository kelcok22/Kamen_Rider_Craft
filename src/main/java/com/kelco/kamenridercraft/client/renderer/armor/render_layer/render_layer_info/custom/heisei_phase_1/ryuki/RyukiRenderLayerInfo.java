package com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.custom.heisei_phase_1.ryuki;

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


public class RyukiRenderLayerInfo extends RenderLayerInfo {
    private final String texture;
    private final String model;
    private final int TYPE;

    public RyukiRenderLayerInfo(String texture, String model, int num) {
        super(texture, model);
        this.texture = texture;
        this.model = model;
        TYPE = num;
    }

    public void ApplyRenderLayer(BakedGeoModel model, ItemStack stack, LivingEntity entity, float partialTick,
                                 MultiBufferSource pBufferSource, PoseStack poseStack, int packedLight) {
        GeoBone bone = model.getBone("body").orElse(null);
        if (bone != null) {
            if (TYPE == 1) {
                bone.setPosX((float) (entity.getAttribute(KRCAttributes.IS_TRANSFORMING).getBaseValue() - partialTick) * 2);
                bone.setPosZ(0);
            } else if (TYPE == 2) {
                bone.setPosX((float) (-entity.getAttribute(KRCAttributes.IS_TRANSFORMING).getBaseValue() - partialTick) * 2);
                bone.setPosZ(0);
            } else {
                bone.setPosZ((float) (-entity.getAttribute(KRCAttributes.IS_TRANSFORMING).getBaseValue() - partialTick) * 2);
                bone.setPosX(0);
            }
            bone.setScaleZ(0.1f);
            bone.setRotY(entity.tickCount + partialTick);
        }
    }

    public RenderType getRenderType(float partialTick, LivingEntity livingEntity) {
        return RenderType.eyes(ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID,
                "textures/armor/" + texture + ".png"));
    }

    public String getModel(float partialTick, LivingEntity RIDER) {
        return model;
    }
}