package com.kelco.kamenridercraft.client.renderer.armor.render_layer;

import com.kelco.kamenridercraft.KamenRiderCraftCore;
import com.kelco.kamenridercraft.client.model.armor.RiderArmorLayerModel;
import com.kelco.kamenridercraft.client.renderer.armor.RiderArmorRenderer;
import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;
import com.kelco.kamenridercraft.item.base_items.RiderArmorItem;
import com.kelco.kamenridercraft.item.base_items.RiderDriverItem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

import java.util.ArrayList;
import java.util.List;


public class RiderRenderLayer<T extends RiderArmorItem> extends GeoRenderLayer<T> {
    public RiderRenderLayer(GeoRenderer<T> renderer) {
        super(renderer);
    }

    public static void matchModelPartRot(GeoBone from, GeoBone to) {
        to.updateRotation(from.getRotX(), from.getRotY(), from.getRotZ());
    }

    protected void applyBaseTransformations(BakedGeoModel bakedModel, BakedGeoModel newModel) {
        String[] boneNames = new String[]{"armorHead", "armorBody", "armorRightArm", "armorLeftArm", "armorRightLeg", "armorLeftLeg"};
        for (String boneName : boneNames) {
            GeoBone bakedHead = bakedModel.getBone(boneName).orElse(null);
            GeoBone head = newModel.getBone(boneName).orElse(null);
            if (head != null & bakedHead != null) {
                matchModelPartRot(bakedHead, head);
                head.updatePosition(bakedHead.getPosX(), bakedHead.getPosY(), bakedHead.getPosZ());
                head.updateScale(bakedHead.getScaleX(),bakedHead.getScaleY(),bakedHead.getScaleZ());
            }
        }
    }


    protected void resetChildBones(GeoBone bone ) {
            for (GeoBone bone2 : bone.getChildBones()) {
                bone2.updatePosition( 0, 0, 0);
                bone2.updateRotation(bone2.getInitialSnapshot().getRotX(), bone2.getInitialSnapshot().getRotY(), bone2.getInitialSnapshot().getRotZ());
                bone2.updateScale(bone2.getInitialSnapshot().getScaleX(),bone2.getInitialSnapshot().getScaleY(),bone2.getInitialSnapshot().getScaleZ());
                resetChildBones(bone2);
            }
    }

    protected void resetBones(BakedGeoModel bakedModel) {
        for (GeoBone bone : bakedModel.topLevelBones()) {
            if(bone.hasPositionChanged())bone.updatePosition( 0, 0, 0);
            bone.updateRotation(bone.getInitialSnapshot().getRotX(), bone.getInitialSnapshot().getRotY(), bone.getInitialSnapshot().getRotZ());
            bone.updateScale(bone.getInitialSnapshot().getScaleX(),bone.getInitialSnapshot().getScaleY(),bone.getInitialSnapshot().getScaleZ());
            resetChildBones(bone);
        }
    }


    protected void applyCustomAnimations(RenderLayerInfo renderLayerInfo, BakedGeoModel bakedModel, ItemStack stack,
                                         LivingEntity entity, float partialTick, MultiBufferSource bufferSource,
                                         PoseStack poseStack, int packedLight) {
        renderLayerInfo.ApplyRenderLayer(bakedModel, stack, entity, partialTick, bufferSource, poseStack, packedLight);
    }

    public GeoModel<T> getGeoModel(String name, EquipmentSlot slot) {
        return new RiderArmorLayerModel() {
            @Override
            public ResourceLocation getModelResource(RiderArmorItem animatable) {
                if (slot == EquipmentSlot.FEET)
                    return ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID, "geo/belts/" + name);
                return ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID, "geo/armor/" + name);
            }
        };
    }

    public BakedGeoModel getBakedModel(T animatable, GeoModel<T> model) {
        return getGeoModel().getBakedModel(model.getModelResource(animatable, getRenderer()));
    }

    @Nullable
    protected RenderType getRenderType(ResourceLocation text) {
        if (text.getPath().equals((ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID, "textures/armor/blank.png")).getPath()) ||
                text.getPath().equals((ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID, "textures/armor/tire/no_tire.png")).getPath()))
            return null;
        return RenderType.entityTranslucent(text);
    }

    /**
     * This is the method that is actually called by the render for your render layer to function
     * <p>
     * This is called <i>after</i> the animatable has been rendered, but before supplementary rendering like nametags
     */
    @Override
    public void render(PoseStack poseStack, T animatable, BakedGeoModel bakedModel, @Nullable RenderType renderType,
                       MultiBufferSource bufferSource, @Nullable VertexConsumer buffer, float partialTick, int packedLight, int packedOverlay) {
        if (this.getRenderer() instanceof RiderArmorRenderer renderer2) {
            LivingEntity RIDER = renderer2.GetEntity();
            if (RIDER != null && RIDER.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof RiderDriverItem belt) {
                List<RenderLayerInfo> layerInfo = new ArrayList<>();
                belt.SetUnlimitedModels(layerInfo, RIDER.getItemBySlot(EquipmentSlot.FEET), RIDER, renderer2.getCurrentSlot());
                if (renderer2.getCurrentSlot() == EquipmentSlot.FEET || belt.isTransformed(RIDER)) {
                    if (!layerInfo.isEmpty()) {
                        for (RenderLayerInfo renderLayerInfo : layerInfo) {

                            renderType = renderLayerInfo.getRenderType(partialTick, RIDER);
                            String model = renderLayerInfo.getModel(partialTick, RIDER);
                            poseStack.pushPose();
                            poseStack.popPose();
                            BakedGeoModel bakedGeoModel = model != null ? getBakedModel(animatable, getGeoModel(model, renderer2.getCurrentSlot())) : bakedModel;
                            poseStack.scale(renderLayerInfo.getScaleX(), renderLayerInfo.getScaleY(), renderLayerInfo.getScaleZ());
                            poseStack.translate(renderLayerInfo.getX(), renderLayerInfo.getY(), renderLayerInfo.getZ());
                            if (model != null) {
                                resetBones(bakedGeoModel);
                                applyBaseTransformations(bakedModel, bakedGeoModel);
                                applyCustomAnimations(renderLayerInfo, bakedGeoModel, RIDER.getItemBySlot(EquipmentSlot.FEET),
                                        RIDER, partialTick, bufferSource, poseStack, packedLight);

                            }

                            if (renderType != null) {
                                getRenderer().reRender(bakedGeoModel, poseStack, bufferSource, animatable, renderType,
                                        bufferSource.getBuffer(renderType), partialTick, packedLight, packedOverlay,
                                        renderLayerInfo.getColor(partialTick,RIDER));
                            }
                            if (renderLayerInfo.isGlowing()) {
                                renderType = RenderType.breezeEyes(ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID,
                                        "textures/armor/" + renderLayerInfo.getGlowTexture() + ".png"));
                                getRenderer().reRender(bakedGeoModel, poseStack, bufferSource, animatable, renderType,
                                        bufferSource.getBuffer(renderType), partialTick, LightTexture.FULL_SKY, packedOverlay,
                                        renderLayerInfo.getColor(partialTick,RIDER));
                            }


                        }
                    }
                }
            }
        }

    }
}