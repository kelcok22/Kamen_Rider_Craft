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


public class JimberArmsRenderLayerInfo extends RenderLayerInfo {
    String model;

    public JimberArmsRenderLayerInfo(String texture) {
        super("transforming/" + texture, "transforming/jimbar_arms_fruit");
        this.model = model.toLowerCase();
    }

    private float xOffset(float tickCount) {
        return tickCount * 0.2F;
    }

    public void ApplyRenderLayer(BakedGeoModel model, ItemStack stack, LivingEntity entity, float partialTick,
                                 MultiBufferSource bufferSource, PoseStack poseStack, int packedLight) {
        GeoBone bone = model.getBone("body").orElse(null);
        double henshin_tick = entity.getAttribute(KRCAttributes.IS_TRANSFORMING).getValue() - partialTick;

        if (bone != null) {
            double drop = henshin_tick;
            if (henshin_tick < 10) {
                drop = 10;
            }
            bone.setPosY((float) (drop - 10) * 3);
        }
        GeoBone jimbar_1 = model.getBone("jimbar_1").orElse(null);
        GeoBone jimbar_1_upper = model.getBone("jimbar_1_upper").orElse(null);
        GeoBone jimbar_2 = model.getBone("jimbar_2").orElse(null);
        GeoBone jimbar_2_upper = model.getBone("jimbar_2_upper").orElse(null);
        GeoBone jimbar_3 = model.getBone("jimbar_3").orElse(null);
        GeoBone jimbar_3_upper = model.getBone("jimbar_3_upper").orElse(null);
        GeoBone jimbar_4 = model.getBone("jimbar_4").orElse(null);
        GeoBone jimbar_4_upper = model.getBone("jimbar_4_upper").orElse(null);
        GeoBone jimbar_4_upper2 = model.getBone("jimbar_4_upper2").orElse(null);

        if (jimbar_1 != null && henshin_tick < 8) {
            jimbar_1.setRotZ(getMovement(160F, 8f, (float) (henshin_tick)));
            if (jimbar_1_upper != null) {
                jimbar_1_upper.setRotZ(getMovement(-200f, 8f, (float) henshin_tick));

            }
        } else if (jimbar_1 != null && henshin_tick >= 8) {
            jimbar_1.setRotZ(0);
            if (jimbar_1_upper != null) {
                jimbar_1_upper.setRotZ(0);
            }
        }

        if (jimbar_2 != null && henshin_tick < 8) {
            jimbar_2.setRotZ(getMovement(-160F, 8f, (float) (henshin_tick)));
            if (jimbar_2_upper != null) {
                jimbar_2_upper.setRotZ(getMovement(200f, 8f, (float) henshin_tick));
            }
        } else if (jimbar_2 != null && henshin_tick >= 8) {
            jimbar_2.setRotZ(0);
            if (jimbar_2_upper != null) {
                jimbar_2_upper.setRotZ(0);
            }
        }

        if (jimbar_3 != null && henshin_tick < 8) {
            jimbar_3.setRotX(getMovement(180F, 8f, (float) (henshin_tick)));
            if (jimbar_3_upper != null && henshin_tick < 6) {
                jimbar_3_upper.setRotX(getMovement(-180F, 8f, (float) (henshin_tick)));
            }
        } else if (jimbar_3 != null && henshin_tick >= 8) {
            jimbar_3.setRotX(0);
            if (jimbar_3_upper != null) {
                jimbar_3_upper.setRotX(0);
            }
        }

        if (jimbar_4 != null && henshin_tick < 8) {
            jimbar_4.setRotX(getMovement(-180F, 8f, (float) (henshin_tick)));
            if (jimbar_4_upper != null) {
                jimbar_4_upper.setRotX(getMovement(180F, 8f, (float) (henshin_tick)));
            }
            if (jimbar_4_upper2 != null) {
                jimbar_4_upper2.setRotX(getMovement(-180F, 8f, (float) (henshin_tick)));
            }
        } else if (jimbar_4 != null && henshin_tick >= 8) {
            jimbar_4.setRotX(0);
            if (jimbar_4_upper != null) {
                jimbar_4_upper.setRotX(0);
            }
            if (jimbar_4_upper2 != null) {
                jimbar_4_upper2.setRotX(0);
            }
        }
    }

    private float getMovement(float end, float tickTotal, float currentTick) {
        if (currentTick < 0) {
            return end;
        }
        return Mth.lerp((tickTotal - currentTick) / tickTotal, (float) 0.0, end) * Mth.DEG_TO_RAD;
    }

    private float getPosMovement(float end, float tickTotal, float currentTick) {
        if (currentTick < 0) {
            return end;
        }
        return Mth.lerp((tickTotal - currentTick) / tickTotal, (float) 0.0, end);
    }
}