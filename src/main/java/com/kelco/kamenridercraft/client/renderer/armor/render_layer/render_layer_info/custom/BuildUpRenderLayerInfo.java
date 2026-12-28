package com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.custom;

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


public class BuildUpRenderLayerInfo extends RenderLayerInfo {
    private final String Text;
    private final String Model;
    private final int NUM;

    public BuildUpRenderLayerInfo(String texture, String model, int num) {
        super(texture, model);
        Text=texture;
        Model=model;
        NUM=num;
    }

    public void ApplyRenderLayer(BakedGeoModel model, ItemStack stack, LivingEntity entity, float partialTick, MultiBufferSource pBufferSource, PoseStack poseStack, int packedLight) {
        GeoBone bone= model.getBone("body").orElse(null);

        Float time = (float) (entity.getAttribute(KRCAttributes.IS_TRANSFORMING).getBaseValue()-partialTick)*5;
        if (time >20) time =20f;
        if (bone!=null){
            if (NUM==2){
                bone.setPosZ(time);

            }
            else{
                bone.setPosZ(-time);
            }
        }

    }
    public String getModel(float partialTick, LivingEntity RIDER) {
        return Model;
    }

}