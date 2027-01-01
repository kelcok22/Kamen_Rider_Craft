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


public class KachidokiArmsRenderLayerInfo extends RenderLayerInfo {
    public KachidokiArmsRenderLayerInfo(String texture) {
        super("transforming/" + texture, "transforming/kachidoki_arms_fruit");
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
        GeoBone kachidoki_legs_1 = model.getBone("kachidoki_legs_1").orElse(null);
        GeoBone kachidoki_legs_2 = model.getBone("kachidoki_legs_2").orElse(null);
        GeoBone kachidoki_arms_1 = model.getBone("kachidoki_arms_1").orElse(null);
        GeoBone kachidoki_arms_2 = model.getBone("kachidoki_arms_2").orElse(null);
        GeoBone kachidoki_back_1 = model.getBone("kachidoki_back_1").orElse(null);
        GeoBone kachidoki_back_2 = model.getBone("kachidoki_back_2").orElse(null);
        GeoBone kachidoki_back_3 = model.getBone("kachidoki_back_3").orElse(null);
        GeoBone kachidoki_chest = model.getBone("kachidoki_chest").orElse(null);

        if (kachidoki_back_1 != null && kachidoki_back_2 != null && henshin_tick < 20) {
            kachidoki_back_2.setRotX(getMovement(240F, 20f, (float) (henshin_tick)));
            if (kachidoki_back_3 != null && henshin_tick < 18) {
                kachidoki_back_3.setRotX(getMovement(240F, 20f, (float) (henshin_tick)));
            }
        } else if (kachidoki_back_1 != null && kachidoki_back_2 != null && henshin_tick >= 20) {
            kachidoki_back_2.setRotX(0);
            if (kachidoki_back_3 != null) {
                kachidoki_back_3.setRotX(0);
            }
        }

        if (kachidoki_arms_1 != null && kachidoki_arms_2 != null && henshin_tick < 15) {
            kachidoki_arms_1.setRotX(getMovement(-90F, 6f, (float) (henshin_tick - 9)));
            kachidoki_arms_2.setRotX(getMovement(-90F, 6f, (float) (henshin_tick - 9)));
            kachidoki_arms_1.setPosX(getPosMovement(-5F, 6f, (float) (henshin_tick - 9)));
            kachidoki_arms_2.setPosX(getPosMovement(5F, 6f, (float) (henshin_tick - 9)));
            kachidoki_arms_1.setPosY(getPosMovement(-6F, 6f, (float) (henshin_tick - 9)));
            kachidoki_arms_2.setPosY(getPosMovement(-6F, 6f, (float) (henshin_tick - 9)));
        } else if (kachidoki_arms_1 != null && kachidoki_arms_2 != null && henshin_tick >= 15) {
            kachidoki_arms_1.setRotX(0);
            kachidoki_arms_2.setRotX(0);
            kachidoki_arms_1.setPosX(0);
            kachidoki_arms_2.setPosX(0);
            kachidoki_arms_1.setPosY(0);
            kachidoki_arms_2.setPosY(0);
        }

        if (kachidoki_legs_1 != null && kachidoki_legs_2 != null && henshin_tick < 20) {
            kachidoki_legs_1.setRotX(getMovement(90F, 10f, (float) (henshin_tick - 10)));
            kachidoki_legs_2.setRotX(getMovement(90F, 10f, (float) (henshin_tick - 10)));
        } else if (kachidoki_legs_1 != null && kachidoki_legs_2 != null && henshin_tick >= 20) {
            kachidoki_legs_1.setRotX(0);
            kachidoki_legs_2.setRotX(0);
        }

        if (kachidoki_chest != null && henshin_tick < 20) {
            kachidoki_chest.setPosY(getPosMovement(-6F, 11, (float) (henshin_tick - 9)));
            kachidoki_chest.setPosZ(getPosMovement(-1F, 11f, (float) (henshin_tick - 9)));
        } else if (kachidoki_chest != null && henshin_tick >= 20) {
            kachidoki_chest.setPosY(0);
            kachidoki_chest.setPosZ(0);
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