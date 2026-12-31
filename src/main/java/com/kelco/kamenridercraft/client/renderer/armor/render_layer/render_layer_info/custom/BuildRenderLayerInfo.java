package com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.custom;

import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;
import com.kelco.kamenridercraft.world.attribute.KRCAttributes;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;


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
        if (this.model.contains("biotic")) {
            GeoBone body = model.getBone("body").orElse(null);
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
            GeoBone math_1 = model.getBone("math_1").orElse(null);
            GeoBone math_2 = model.getBone("math_2").orElse(null);
            GeoBone math_3 = model.getBone("math_3").orElse(null);
            GeoBone math_4 = model.getBone("math_4").orElse(null);

            if (math_1 != null && math_2 != null && henshin_tick < 60d && henshin_tick > 39d) {
                math_1.setPosZ(getPosMovement(0f, -15f, 26f, (float) (henshin_tick)));
                math_2.setPosZ(getPosMovement(0f, -12f, 22f, (float) (henshin_tick)));
                math_3.setPosZ(getPosMovement(0f, -18f, 18f, (float) (henshin_tick)));
                math_4.setPosZ(getPosMovement(0f, -13f, 14f, (float) (henshin_tick)));
            }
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

    public float getScaleX() {
        return 1f;
    }

    public float getScaleY() {
        return 1f;
    }

    public float getScaleZ() {
        return 1f;
    }

    public float getX() {
        return 0f;
    }

    public float getY() {
        return 0f;
    }

    public float getZ() {
        return 0f;
    }
}