package com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.custom.heisei_phase_2.fourze;

import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import software.bernie.geckolib.cache.object.BakedGeoModel;


public class MagnetCannonRenderLayerInfo extends RenderLayerInfo {
    public MagnetCannonRenderLayerInfo(String texture, String model) {
        super(texture, model);
    }

    public void ApplyRenderLayer(BakedGeoModel model, ItemStack stack, LivingEntity entity, float partialTick,
                                 MultiBufferSource pBufferSource, PoseStack poseStack, int packedLight) {
        model.getBone("cannonRight").ifPresent(cannonRight -> cannonRight.setRotX((float) entity.getLookAngle().y / 2));
        model.getBone("cannonLeft").ifPresent(cannonLeft -> cannonLeft.setRotX((float) entity.getLookAngle().y / 2));
    }
}