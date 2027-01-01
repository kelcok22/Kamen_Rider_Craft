package com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.custom.heisei_phase_2.gaim;

import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;
import com.kelco.kamenridercraft.world.attribute.KRCAttributes;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;


public class GaimKiwamiArmsRenderLayerInfo extends RenderLayerInfo {
    String model;
    float num;
    final static float KIWAMI_ROT = 32.72727272727272727273f;

    public GaimKiwamiArmsRenderLayerInfo(String texture, String model, float num) {
        super("transforming/" + texture, "transforming/" + model);
        this.model = model.toLowerCase();
        this.num = num;
    }

    private float xOffset(float tickCount) {
        return tickCount * 0.2F;
    }

    public void ApplyRenderLayer(BakedGeoModel model, ItemStack stack, LivingEntity entity, float partialTick,
                                 MultiBufferSource bufferSource, PoseStack poseStack, int packedLight) {
        GeoBone bone = model.getBone("body").orElse(null);
        GeoBone arms = model.getBone("arms").orElse(null);
        double henshin_tick = entity.getAttribute(KRCAttributes.IS_TRANSFORMING).getValue() - partialTick;

        if (bone != null) {
            double drop = henshin_tick;
            if (henshin_tick < 10) {
                drop = 10;
            }
            bone.setRotY(-(float) ((-henshin_tick / 10) + ((num * KIWAMI_ROT) * Mth.DEG_TO_RAD)));
            bone.setPosY((float) (drop - 10) * 3);
        }

        if (arms != null) {
            double drop = 50f;
            if (henshin_tick < 5) {
                drop = 10 * henshin_tick;
            }
            arms.setRotY((float) ((-henshin_tick / 10) + ((num * KIWAMI_ROT) * Mth.DEG_TO_RAD)));
            arms.setPosX((float) drop);
        }
    }

    private float getMovement(float start, float end, float tickTotal, float currentTick) {
        if (currentTick < 0) {
            return end;
        }
        return Mth.lerp((tickTotal - currentTick) / tickTotal, start, end) * Mth.DEG_TO_RAD;
    }

    private float getPosMovement(float start, float end, float tickTotal, float currentTick) {
        if (currentTick < 0) {
            return end;
        }
        return Mth.lerp((tickTotal - currentTick) / tickTotal, start, end);
    }
}