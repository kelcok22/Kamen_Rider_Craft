package com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.custom.heisei_phase_2.gaim;

import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import software.bernie.geckolib.cache.object.BakedGeoModel;


public class SicSuikaArmsRenderLayerInfo extends RenderLayerInfo {
    public SicSuikaArmsRenderLayerInfo(String texture, String model) {
        super(texture, model);
    }

    public void ApplyRenderLayer(BakedGeoModel model, ItemStack stack, LivingEntity entity, float partialTick,
                                 MultiBufferSource pBufferSource, PoseStack poseStack, int packedLight) {
        model.getBone("guns").ifPresent(cannon -> model.getBone("armorHead").ifPresent(Head
                -> cannon.setRotX((Head.getRotX() / 2))));
        model.getBone("guns2").ifPresent(cannon -> model.getBone("armorHead").ifPresent(Head
                -> cannon.setRotX((Head.getRotX() / 2))));
        model.getBone("gun_base").ifPresent(gun_base -> model.getBone("armorHead").ifPresent(Head
                -> gun_base.setRotY((Head.getRotY()))));
        model.getBone("gun_base2").ifPresent(gun_base -> model.getBone("armorHead").ifPresent(Head
                -> gun_base.setRotY((Head.getRotY()))));
    }
}