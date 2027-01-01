package com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.custom.heisei_phase_2.ex_aid;

import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;
import com.kelco.kamenridercraft.world.attribute.KRCAttributes;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;

import java.util.Objects;


public class LevelOneRingRenderLayerInfo extends RenderLayerInfo {
    public LevelOneRingRenderLayerInfo(String core) {
        super(core, "transforming/lv1_ring", core);
    }

    public void ApplyRenderLayer(BakedGeoModel model, ItemStack stack, LivingEntity entity, float partialTick,
                                 MultiBufferSource bufferSource, PoseStack poseStack, int packedLight) {

        double tick = entity.getAttribute(KRCAttributes.IS_TRANSFORMING).getValue();

        GeoBone spin = model.getBone("spin").orElse(null);
        if (tick > 0 && spin != null) {
            spin.setRotY((entity.tickCount + partialTick) / 5f);
            spin.setHidden(false);

            for (int i = 1; i <= 6; ++i) {
                Objects.requireNonNull(model.getBone("reverse_" + i).orElse(null))
                        .setRotY(-((entity.tickCount + partialTick) / 5f));
                Objects.requireNonNull(model.getBone("reverse_" + i).orElse(null))
                        .setHidden(false);
            }
        }
    }

    public float getScaleX() {
        return 1.5f;
    }

    public float getScaleY() {
        return 1.5f;
    }

    public float getScaleZ() {
        return 1.5f;
    }

    public float getY() {
        return -0.25f;
    }
}