package com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.custom.heisei_phase_2.build;

import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;
import com.kelco.kamenridercraft.world.attribute.KRCAttributes;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;


public class BuildUpRenderLayerInfo extends RenderLayerInfo {
    private final String model;
    private final int TYPE;

    public BuildUpRenderLayerInfo(String texture, String model, int num) {
        super(texture, model);
        this.model = model;
        TYPE = num;
    }

    public void ApplyRenderLayer(BakedGeoModel model, ItemStack stack, LivingEntity entity, float partialTick,
                                 MultiBufferSource pBufferSource, PoseStack poseStack, int packedLight) {
        GeoBone body = model.getBone("body").orElse(null);
        float time = (float) (entity.getAttribute(KRCAttributes.IS_TRANSFORMING).getBaseValue() - partialTick) * 5;
        if (time > 20) {
            time = 20f;
        }
        if (body != null) {
            if (TYPE == 2) {
                body.setPosZ(time);
            } else {
                body.setPosZ(-time);
            }
        }
    }

    public String getModel(float partialTick, LivingEntity RIDER) {
        return model;
    }
}