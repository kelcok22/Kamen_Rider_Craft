package com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.custom.heisei_phase_2.build;

import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;
import com.kelco.kamenridercraft.world.attribute.KRCAttributes;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;

import java.util.Objects;


public class BuildRenderLayerInfo extends RenderLayerInfo {
    String model;

    public BuildRenderLayerInfo(String texture, String model) {
        super(texture, "transforming/" + model);
        this.model = model.toLowerCase();
    }

    private float xOffset(float tickCount) {
        return tickCount * 0.2F;
    }

    public void ApplyRenderLayer(BakedGeoModel model, ItemStack stack, LivingEntity entity, float partialTick,
                                 MultiBufferSource bufferSource, PoseStack poseStack, int packedLight) {
        double henshin_tick = entity.getAttribute(KRCAttributes.IS_TRANSFORMING).getValue() - partialTick;
        GeoBone body = model.getBone("body").orElse(null);

        if (this.model.contains("biotic") && body != null) {
            if (henshin_tick >= 15 && henshin_tick <= 30) {
                body.setScaleZ((0.01f + 15 - (float) (henshin_tick - 15)) / 15);
            } else if (henshin_tick >= 5 && henshin_tick <= 15) {
                body.setScaleZ(1);
            } else if (henshin_tick < 5) {
                body.setScaleZ(((float) henshin_tick + 0.001f) / 5);
            } else {
                body.setScaleZ(0);
            }
        }

        if (this.model.contains("math")) {
            if (henshin_tick < 60d && henshin_tick > 39d) {
                for (int i = 1; i <= 4; ++i) {
                    Objects.requireNonNull(model.getBone("math_" + i).orElse(null))
                            .setPosZ(getPosMovement(-15f + -(i * 1.25f),
                                    (14 + (i * 2)), (float) (henshin_tick)));
                }
            }
        }
    }

    private float getPosMovement(float end, float tickTotal, float currentTick) {
        if (currentTick < 0) {
            return end;
        }
        return Mth.lerp((tickTotal - currentTick) / tickTotal, (float) -3.0, end);
    }
}