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


public class GaimArmsRenderLayerInfo extends RenderLayerInfo {
    String model;

    public GaimArmsRenderLayerInfo(String texture, String model) {
        super("transforming/" + texture, "transforming/" + model);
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

        if (this.model.contains("banana")) {
            GeoBone body = model.getBone("body").orElse(null);
            if (body != null) {
                body.updateScale(1.1f, 1.1f, 1.1f);
            }
            GeoBone orange_3 = model.getBone("orange_3").orElse(null);
            GeoBone banana_back = model.getBone("banana_back").orElse(null);
            GeoBone orange_4 = model.getBone("orange_4").orElse(null);
            GeoBone banana_1 = model.getBone("banana_1").orElse(null);
            GeoBone banana_2 = model.getBone("banana_2").orElse(null);

            if (banana_1 != null && banana_2 != null && henshin_tick < 8) {
                banana_1.setPosY(getPosMovement(0f, -7f, 8f, (float) (henshin_tick)));
                banana_2.setPosY(getPosMovement(0f, -7f, 8f, (float) (henshin_tick)));
            } else if (banana_1 != null && banana_2 != null && henshin_tick >= 8) {
                banana_1.setPosY(0);
                banana_2.setPosY(0);
            }

            if (orange_3 != null && henshin_tick < 8) {
                orange_3.setRotX(getMovement(0f, 180F, 8f, (float) (henshin_tick)));
                if (banana_back != null && henshin_tick < 8) {
                    banana_back.setRotX(getMovement(0f, 270F, 8f, (float) (henshin_tick)));
                }
            } else if (orange_3 != null && henshin_tick >= 8) {
                orange_3.setRotX(0);
                if (banana_back != null) {
                    banana_back.setRotX(0);
                }
            }

            if (orange_4 != null && henshin_tick < 8) {
                orange_4.setRotX(getMovement(0f, -155F, 8f, (float) (henshin_tick)));
            } else if (orange_4 != null && henshin_tick >= 8) {
                orange_4.setRotX(0);
            }

        } else {
            GeoBone body = model.getBone("body").orElse(null);
            if (body != null) {
                body.updateScale(1, 1, 1);
            }
        }

        if (this.model.contains("energy")) {
            GeoBone body = model.getBone("body").orElse(null);
            if (body != null) {
                body.updateScale(1.1f, 1.1f, 1.1f);
            }

            GeoBone orange_1 = model.getBone("orange_1").orElse(null);
            GeoBone orange_1_upper = model.getBone("orange_1_upper").orElse(null);
            GeoBone orange_2 = model.getBone("orange_2").orElse(null);
            GeoBone orange_2_upper = model.getBone("orange_2_upper").orElse(null);
            GeoBone orange_3 = model.getBone("orange_3").orElse(null);
            GeoBone orange_3_upper = model.getBone("orange_3_upper").orElse(null);
            GeoBone orange_4 = model.getBone("orange_4").orElse(null);
            GeoBone orange_4_upper = model.getBone("orange_4_upper").orElse(null);
            GeoBone lemon_energy_cape = model.getBone("lemon_energy_cape").orElse(null);
            GeoBone lemon_energy_cape_front = model.getBone("lemon_energy_cape_front").orElse(null);
            GeoBone lemon_energy_side = model.getBone("lemon_energy_side").orElse(null);
            GeoBone peach_upper = model.getBone("peach_upper").orElse(null);
            GeoBone peach_back = model.getBone("peach_back").orElse(null);
            GeoBone cherry_1 = model.getBone("cherry_1").orElse(null);
            GeoBone cherry_2 = model.getBone("cherry_2").orElse(null);
            GeoBone melon_energy_1 = model.getBone("melon_energy_1").orElse(null);
            GeoBone melon_energy_2 = model.getBone("melon_energy_2").orElse(null);
            GeoBone dragon_left_shoulder = model.getBone("dragon_left_shoulder").orElse(null);
            GeoBone dragon_right_shoulder = model.getBone("dragon_right_shoulder").orElse(null);

            if (dragon_left_shoulder != null && dragon_right_shoulder != null && henshin_tick < 6) {
                dragon_left_shoulder.setPosY(getPosMovement(0f, -6f, 6f, (float) (henshin_tick)));
                dragon_right_shoulder.setPosY(getPosMovement(0f, -6f, 6f, (float) (henshin_tick)));
                dragon_left_shoulder.setPosX(getPosMovement(0f, 8f, 6f, (float) (henshin_tick)));
                dragon_right_shoulder.setPosX(getPosMovement(0f, -8f, 6f, (float) (henshin_tick)));
            } else if (dragon_left_shoulder != null && dragon_right_shoulder != null && henshin_tick >= 6) {
                dragon_left_shoulder.updatePosition(0, 0, 0);
                dragon_right_shoulder.updatePosition(0, 0, 0);
            }

            if (melon_energy_1 != null && melon_energy_2 != null && henshin_tick < 6) {
                melon_energy_1.setRotZ(getMovement(0f, -40, 6f, (float) (henshin_tick)));
                melon_energy_2.setRotZ(getMovement(0f, -250, 6f, (float) (henshin_tick)));
                melon_energy_2.setPosY(getPosMovement(0f, -4f, 6f, (float) (henshin_tick)));
            } else if (melon_energy_1 != null && melon_energy_2 != null && henshin_tick >= 6) {
                melon_energy_1.setRotZ(0);
                melon_energy_2.setRotZ(0);
                melon_energy_2.setRotY(0);
            }

            if (cherry_1 != null && cherry_2 != null && henshin_tick < 6) {
                cherry_1.updateScale(0.75f, 0.75f, 0.75f);
                cherry_2.updateScale(0.75f, 0.75f, 0.75f);
                cherry_1.setPosY(getPosMovement(0f, -8f, 6f, (float) (henshin_tick)));
                cherry_2.setPosY(getPosMovement(0f, -8f, 6f, (float) (henshin_tick)));
                cherry_1.setPosX(getPosMovement(0f, 4f, 6f, (float) (henshin_tick)));
                cherry_2.setPosX(getPosMovement(0f, 4f, 6f, (float) (henshin_tick)));
                cherry_2.setRotY(getMovement(0f, -180, 6f, (float) (henshin_tick)));
                cherry_2.setRotZ(getMovement(0f, 20, 6f, (float) (henshin_tick)));
            } else if (cherry_1 != null && cherry_2 != null && henshin_tick >= 6) {
                cherry_1.updateScale(1f, 1f, 1f);
                cherry_2.updateScale(1f, 1f, 1f);
                cherry_1.updatePosition(0, 0, 0);
                cherry_2.updatePosition(0, 0, 0);
                cherry_2.setRotY(0);
                cherry_2.setRotZ(0);
            }

            if (peach_upper != null && peach_back != null && henshin_tick < 8) {
                peach_upper.setRotZ(getMovement(0f, 165, 8f, (float) (henshin_tick)));
                peach_upper.updateScale(0.6f, 0.6f, 0.6f);
                peach_upper.setPosY(getPosMovement(0f, -3f, 8f, (float) (henshin_tick)));
                peach_upper.setPosX(getPosMovement(0f, -6f, 8f, (float) (henshin_tick)));
                peach_back.setRotY(getMovement(0f, -90, 8f, (float) (henshin_tick)));
            } else if (peach_upper != null && peach_back != null && henshin_tick >= 8) {
                peach_upper.updateScale(1f, 1f, 1f);
                peach_upper.updatePosition(0f, 0f, 0f);
                peach_upper.setRotZ(0);
                peach_back.setRotY(0);
            }

            if (lemon_energy_cape != null && lemon_energy_cape_front != null && henshin_tick < 4) {
                lemon_energy_cape.setPosY(getPosMovement(0f, -18f, 4f, (float) (henshin_tick)));
                lemon_energy_cape.updateScale(1.2f, 1.2f, 1.2f);
                lemon_energy_cape_front.setHidden(true);
            } else if (lemon_energy_cape != null && lemon_energy_cape_front != null && henshin_tick >= 4) {
                lemon_energy_cape.setPosY(0);
                lemon_energy_cape_front.setHidden(false);
                lemon_energy_cape.updateScale(1f, 1f, 1f);
            }

            if (lemon_energy_side != null && henshin_tick < 10) {
                lemon_energy_side.setPosY(getPosMovement(0f, -8f, 10f, (float) (henshin_tick)));
                lemon_energy_side.setPosX(getPosMovement(0f, -8f, 10f, (float) (henshin_tick)));
                lemon_energy_side.updateScale(0.6f, 0.6f, 0.6f);
            } else if (lemon_energy_side != null && henshin_tick >= 10) {
                lemon_energy_side.updateScale(1f, 1f, 1f);
                lemon_energy_side.updatePosition(0, 0, 0);
            }

            if (orange_1 != null && henshin_tick < 8) {
                orange_1.setRotZ(getMovement(0f, 140F, 8f, (float) (henshin_tick)));
                if (orange_1_upper != null && henshin_tick < 4) {
                    orange_1_upper.setRotZ(getMovement(0f, -150F, 4f, (float) (henshin_tick)));
                }
            } else if (orange_1 != null && henshin_tick >= 8) {
                orange_1.setRotZ(0);
                if (orange_1_upper != null) {
                    orange_1_upper.setRotZ(0);
                }
            }

            if (orange_2 != null && henshin_tick < 8) {
                orange_2.setRotZ(getMovement(0f, -140F, 8f, (float) (henshin_tick)));
                if (orange_2_upper != null && henshin_tick < 4) {
                    orange_2_upper.setRotZ(getMovement(0f, 150F, 4f, (float) (henshin_tick)));
                }
            } else if (orange_2 != null && henshin_tick >= 8) {
                orange_2.setRotZ(0);
                if (orange_2_upper != null) {
                    orange_2_upper.setRotZ(0);
                }
            }

            if (orange_3 != null && henshin_tick < 8) {
                orange_3.setRotX(getMovement(0f, 180F, 8f, (float) (henshin_tick)));
                if (orange_3_upper != null && henshin_tick < 6) {
                    orange_3_upper.setRotX(getMovement(0f, 140F, 6f, (float) (henshin_tick)));
                }
            } else if (orange_3 != null && henshin_tick >= 8) {
                orange_3.setRotX(0);
                if (orange_3_upper != null) {
                    orange_3_upper.setRotX(0);
                }
            }

            if (orange_4 != null && henshin_tick < 8) {
                orange_4.setRotX(getMovement(0f, -155F, 8f, (float) (henshin_tick)));
                if (orange_4_upper != null && henshin_tick < 6) {
                    orange_4_upper.setRotX(getMovement(0f, 120F, 6f, (float) (henshin_tick)));
                }
            } else if (orange_4 != null && henshin_tick >= 8) {
                orange_4.setRotX(0);
                if (orange_4_upper != null) {
                    orange_4_upper.setRotX(0);
                }
            }
        } else {
            GeoBone body = model.getBone("body").orElse(null);
            if (body != null) {
                body.updateScale(1, 1, 1);
            }
        }

        if (this.model.contains("orange") || this.model.contains("ichigo") && !this.model.contains("rider") || this.model.contains("kiwi") ||
                this.model.contains("ringo") || this.model.contains("melon") || this.model.contains("mango")
                || this.model.contains("zakuro") || this.model.contains("w_arms_fruit") || this.model.contains("ooo")) {
            GeoBone orange_1 = model.getBone("orange_1").orElse(null);
            GeoBone orange_1_upper = model.getBone("orange_1_upper").orElse(null);
            GeoBone orange_2 = model.getBone("orange_2").orElse(null);
            GeoBone orange_2_upper = model.getBone("orange_2_upper").orElse(null);
            GeoBone orange_3 = model.getBone("orange_3").orElse(null);
            GeoBone orange_3_upper = model.getBone("orange_3_upper").orElse(null);
            GeoBone orange_4 = model.getBone("orange_4").orElse(null);
            GeoBone orange_4_upper = model.getBone("orange_4_upper").orElse(null);
            GeoBone apple_1_upper = model.getBone("apple_1_upper").orElse(null);
            GeoBone apple_2_upper = model.getBone("apple_2_upper").orElse(null);
            GeoBone strawberry_upper = model.getBone("strawberry_upper").orElse(null);
            GeoBone dragon_left_shoulder = model.getBone("left_shoulder").orElse(null);
            GeoBone dragon_right_shoulder = model.getBone("right_shoulder").orElse(null);
            GeoBone lemon_energy_cape = model.getBone("lemon_energy_cape").orElse(null);
            GeoBone lemon_energy_cape_front = model.getBone("lemon_energy_cape_front").orElse(null);

            if (dragon_left_shoulder != null && dragon_right_shoulder != null && henshin_tick < 6) {
                dragon_left_shoulder.setPosY(getPosMovement(0f, -10f, 6f, (float) (henshin_tick)));
                dragon_right_shoulder.setPosY(getPosMovement(0f, -10f, 6f, (float) (henshin_tick)));
                dragon_left_shoulder.setPosX(getPosMovement(0f, 6f, 6f, (float) (henshin_tick)));
                dragon_right_shoulder.setPosX(getPosMovement(0f, -6f, 6f, (float) (henshin_tick)));
            } else if (dragon_left_shoulder != null && dragon_right_shoulder != null && henshin_tick >= 6) {
                dragon_left_shoulder.updatePosition(0, 0, 0);
                dragon_right_shoulder.updatePosition(0, 0, 0);
            }


            if (lemon_energy_cape != null && lemon_energy_cape_front != null && henshin_tick < 4) {
                lemon_energy_cape.setPosY(getPosMovement(0f, -18f, 4f, (float) (henshin_tick)));
                lemon_energy_cape.updateScale(1.2f, 1.2f, 1.2f);
                lemon_energy_cape_front.setHidden(true);
            } else if (lemon_energy_cape != null && lemon_energy_cape_front != null && henshin_tick >= 4) {
                lemon_energy_cape.setPosY(0);
                lemon_energy_cape_front.setHidden(false);
                lemon_energy_cape.updateScale(1f, 1f, 1f);
            }

            if (strawberry_upper != null && henshin_tick < 8) {
                strawberry_upper.setRotZ(getMovement(0f, -70F, 8f, (float) (henshin_tick)));
            } else if (strawberry_upper != null && henshin_tick >= 8) {
                strawberry_upper.setRotZ(0);
            }

            if (this.model.contains("ichigo")) {
                GeoBone strawberry_under = model.getBone("strawberry_under").orElse(null);
                GeoBone strawberry_side = model.getBone("strawberry_side").orElse(null);
                if (strawberry_under != null && henshin_tick < 14) {
                    strawberry_under.setRotZ(140F * Mth.DEG_TO_RAD);
                } else if (strawberry_under != null && henshin_tick < 16) {
                    strawberry_under.setRotZ(getMovement(0f, 140F, 3f, (float) (henshin_tick)));
                } else if (strawberry_under != null && henshin_tick >= 16) {
                    strawberry_under.setRotZ(0);
                }

                if (strawberry_side != null && henshin_tick < 6) {
                    strawberry_side.setRotY(getMovement(0f, 90F, 2f, (float) (henshin_tick)));
                } else if (strawberry_side != null && henshin_tick >= 4) {
                    strawberry_side.setRotY(0);
                }
            }

            if (apple_1_upper != null && henshin_tick < 6) {
                apple_1_upper.setRotZ(getMovement(0f, -120F, 6f, (float) (henshin_tick)));
            } else if (apple_1_upper != null && henshin_tick >= 6) {
                apple_1_upper.setRotZ(0);
            }

            if (apple_2_upper != null && henshin_tick < 6) {
                apple_2_upper.setRotZ(getMovement(0f, 120F, 6f, (float) (henshin_tick)));
            } else if (apple_2_upper != null && henshin_tick >= 6) {
                apple_2_upper.setRotZ(0);
            }

            if (orange_1 != null && henshin_tick < 8) {
                orange_1.setRotZ(getMovement(0f, 140F, 8f, (float) (henshin_tick)));
                if (orange_1_upper != null && henshin_tick < 4) {
                    orange_1_upper.setRotZ(getMovement(0f, -150F, 4f, (float) (henshin_tick)));
                }
            } else if (orange_1 != null && henshin_tick >= 8) {
                orange_1.setRotZ(0);
                if (orange_1_upper != null) {
                    orange_1_upper.setRotZ(0);
                }
            }

            if (orange_2 != null && henshin_tick < 8) {
                orange_2.setRotZ(getMovement(0f, -140F, 8f, (float) (henshin_tick)));
                if (orange_2_upper != null && henshin_tick < 4) {
                    orange_2_upper.setRotZ(getMovement(0f, 150F, 4f, (float) (henshin_tick)));
                }
            } else if (orange_2 != null && henshin_tick >= 8) {
                orange_2.setRotZ(0);
                if (orange_2_upper != null) {
                    orange_2_upper.setRotZ(0);
                }
            }

            if (orange_3 != null && henshin_tick < 8) {
                orange_3.setRotX(getMovement(0f, 180F, 8f, (float) (henshin_tick)));
                if (orange_3_upper != null && henshin_tick < 6) {
                    orange_3_upper.setRotX(getMovement(0f, 140F, 6f, (float) (henshin_tick)));
                }
            } else if (orange_3 != null && henshin_tick >= 8) {
                orange_3.setRotX(0);
                if (orange_3_upper != null) {
                    orange_3_upper.setRotX(0);
                }
            }

            if (orange_4 != null && henshin_tick < 8) {
                orange_4.setRotX(getMovement(0f, -155F, 8f, (float) (henshin_tick)));
                if (orange_4_upper != null && henshin_tick < 6) {
                    orange_4_upper.setRotX(getMovement(0f, 120F, 6f, (float) (henshin_tick)));
                }
            } else if (orange_4 != null && henshin_tick >= 8) {
                orange_4.setRotX(0);
                if (orange_4_upper != null) {
                    orange_4_upper.setRotX(0);
                }
            }
        } else if (this.model.contains("jimbar")) {
            GeoBone orange_1 = model.getBone("jimbar_1").orElse(null);
            GeoBone orange_1_upper = model.getBone("jimbar_1_upper").orElse(null);
            if (orange_1 != null && henshin_tick < 8) {
                orange_1.setRotZ(getMovement(0f, 160F, 8f, (float) (henshin_tick)));
                if (orange_1_upper != null) {
                    orange_1_upper.setRotZ(getMovement(0f, -200f, 8f, (float) henshin_tick));

                }
            } else if (orange_1 != null && henshin_tick >= 8) {
                orange_1.setRotZ(0);
                if (orange_1_upper != null) {
                    orange_1_upper.setRotZ(0);
                }
            }
            GeoBone orange_2 = model.getBone("jimbar_2").orElse(null);
            GeoBone orange_2_upper = model.getBone("jimbar_2_upper").orElse(null);
            if (orange_2 != null && henshin_tick < 8) {
                orange_2.setRotZ(getMovement(0f, -160F, 8f, (float) (henshin_tick)));
                if (orange_2_upper != null) {
                    orange_2_upper.setRotZ(getMovement(0f, 200f, 8f, (float) henshin_tick));
                }
            } else if (orange_2 != null && henshin_tick >= 8) {
                orange_2.setRotZ(0);
                if (orange_2_upper != null) {
                    orange_2_upper.setRotZ(0);
                }
            }
            GeoBone orange_3 = model.getBone("jimbar_3").orElse(null);
            GeoBone orange_3_upper = model.getBone("jimbar_3_upper").orElse(null);

            if (orange_3 != null && henshin_tick < 8) {
                orange_3.setRotX(getMovement(0f, 180F, 8f, (float) (henshin_tick)));
                if (orange_3_upper != null && henshin_tick < 6) {
                    orange_3_upper.setRotX(getMovement(0f, -180F, 8f, (float) (henshin_tick)));
                }
            } else if (orange_3 != null && henshin_tick >= 8) {
                orange_3.setRotX(0);
                if (orange_3_upper != null) {
                    orange_3_upper.setRotX(0);
                }
            }
            GeoBone orange_4 = model.getBone("jimbar_4").orElse(null);
            GeoBone orange_4_upper = model.getBone("jimbar_4_upper").orElse(null);
            GeoBone orange_4_upper2 = model.getBone("jimbar_4_upper2").orElse(null);
            if (orange_4 != null && henshin_tick < 8) {
                orange_4.setRotX(getMovement(0f, -180F, 8f, (float) (henshin_tick)));
                if (orange_4_upper != null) {
                    orange_4_upper.setRotX(getMovement(0f, 180F, 8f, (float) (henshin_tick)));
                }
                if (orange_4_upper2 != null) {
                    orange_4_upper2.setRotX(getMovement(0f, -180F, 8f, (float) (henshin_tick)));
                }
            } else if (orange_4 != null && henshin_tick >= 8) {
                orange_4.setRotX(0);
                if (orange_4_upper != null) {
                    orange_4_upper.setRotX(0);
                }
                if (orange_4_upper2 != null) {
                    orange_4_upper2.setRotX(0);
                }
            }
        } else if (this.model.contains("drive") || this.model.contains("rider_ichigo") || this.model.contains("fourze")
                || this.model.contains("kuuga") || this.model.contains("agito") || this.model.contains("ryuki")
                || this.model.contains("faiz") || this.model.contains("blade") || this.model.contains("hibiki")
                || this.model.contains("kabuto") || this.model.contains("den_o") || this.model.contains("kiva")
                || this.model.contains("decade") || this.model.contains("wizard") || this.model.contains("gaim")
                || this.model.contains("budou") || this.model.contains("pine") || this.model.contains("matsubokkuri")
                || this.model.contains("durian")) {
            GeoBone pine_1 = model.getBone("pine_1").orElse(null);
            GeoBone pine_1_upper = model.getBone("pine_1_upper").orElse(null);
            GeoBone pine_2 = model.getBone("pine_2").orElse(null);
            GeoBone pine_2_upper = model.getBone("pine_2_upper").orElse(null);
            GeoBone pine_3 = model.getBone("pine_3").orElse(null);
            GeoBone pine_3_upper = model.getBone("pine_3_upper").orElse(null);
            GeoBone pine_4 = model.getBone("pine_4").orElse(null);
            GeoBone pine_4_upper = model.getBone("pine_4_upper").orElse(null);

            if (pine_1 != null) {
                if (henshin_tick < 8) {
                    pine_1.setRotZ(getMovement(0f, 90F, 8f, (float) (henshin_tick)));
                    if (pine_1_upper != null) {
                        pine_1_upper.setRotZ(getMovement(0f, -90F, 8f, (float) (henshin_tick)));
                    }
                } else {
                    pine_1.setRotZ(0);
                    if (pine_1_upper != null) {
                        pine_1_upper.setRotZ(0);
                    }
                }
            }

            if (pine_2 != null) {
                if (henshin_tick < 8) {
                    pine_2.setRotZ(getMovement(0f, -90F, 8f, (float) (henshin_tick)));
                    if (pine_2_upper != null) {
                        pine_2_upper.setRotZ(getMovement(0f, 90F, 8f, (float) (henshin_tick)));
                    }
                } else {
                    pine_2.setRotZ(0);
                    if (pine_2_upper != null) {
                        pine_2_upper.setRotZ(0);
                    }
                }
            }
            if (pine_3 != null && henshin_tick < 8) {
                pine_3.setRotX(getMovement(0f, 180F, 8f, (float) (henshin_tick)));
                if (pine_3_upper != null) {
                    pine_3_upper.setRotX(getMovement(0f, -145F, 8f, (float) (henshin_tick)));
                }
            } else if (pine_3 != null && henshin_tick >= 8) {
                pine_3.setRotX(0);
                if (pine_3_upper != null) {
                    pine_3_upper.setRotX(0);
                }
            }

            if (pine_4 != null && henshin_tick < 8) {
                pine_4.setRotX(getMovement(0f, -155F, 8f, (float) (henshin_tick)));
                if (pine_4_upper != null) {
                    pine_4_upper.setRotX(getMovement(0f, 125F, 8f, (float) (henshin_tick)));
                }
            } else if (pine_4 != null && henshin_tick >= 8) {
                pine_4.setRotX(22.5f * Mth.DEG_TO_RAD);
                if (pine_4_upper != null) {
                    pine_4_upper.setRotX(-55 * Mth.DEG_TO_RAD);
                }
            }
        } else if (this.model.contains("kachidoki")) {
            GeoBone kachidoki_legs_1 = model.getBone("kachidoki_legs_1").orElse(null);
            GeoBone kachidoki_legs_2 = model.getBone("kachidoki_legs_2").orElse(null);
            GeoBone kachidoki_arms_1 = model.getBone("kachidoki_arms_1").orElse(null);
            GeoBone kachidoki_arms_2 = model.getBone("kachidoki_arms_2").orElse(null);
            GeoBone kachidoki_back_1 = model.getBone("kachidoki_back_1").orElse(null);
            GeoBone kachidoki_back_2 = model.getBone("kachidoki_back_2").orElse(null);
            GeoBone kachidoki_back_3 = model.getBone("kachidoki_back_3").orElse(null);
            GeoBone kachidoki_chest = model.getBone("kachidoki_chest").orElse(null);

            if (kachidoki_back_1 != null && kachidoki_back_2 != null && henshin_tick < 20) {
                kachidoki_back_2.setRotX(getMovement(0f, 240F, 20f, (float) (henshin_tick)));
                if (kachidoki_back_3 != null && henshin_tick < 18) {
                    kachidoki_back_3.setRotX(getMovement(0f, 240F, 20f, (float) (henshin_tick)));
                }
            } else if (kachidoki_back_1 != null && kachidoki_back_2 != null && henshin_tick >= 20) {
                kachidoki_back_2.setRotX(0);
                if (kachidoki_back_3 != null) {
                    kachidoki_back_3.setRotX(0);
                }
            }

            if (kachidoki_arms_1 != null && kachidoki_arms_2 != null && henshin_tick < 15) {
                kachidoki_arms_1.setRotX(getMovement(0f, -90F, 6f, (float) (henshin_tick - 9)));
                kachidoki_arms_2.setRotX(getMovement(0f, -90F, 6f, (float) (henshin_tick - 9)));
                kachidoki_arms_1.setPosX(getPosMovement(0f, -5F, 6f, (float) (henshin_tick - 9)));
                kachidoki_arms_2.setPosX(getPosMovement(0f, 5F, 6f, (float) (henshin_tick - 9)));
                kachidoki_arms_1.setPosY(getPosMovement(0f, -6F, 6f, (float) (henshin_tick - 9)));
                kachidoki_arms_2.setPosY(getPosMovement(0f, -6F, 6f, (float) (henshin_tick - 9)));
            } else if (kachidoki_arms_1 != null && kachidoki_arms_2 != null && henshin_tick >= 15) {
                kachidoki_arms_1.setRotX(0);
                kachidoki_arms_2.setRotX(0);
                kachidoki_arms_1.setPosX(0);
                kachidoki_arms_2.setPosX(0);
                kachidoki_arms_1.setPosY(0);
                kachidoki_arms_2.setPosY(0);
            }

            if (kachidoki_legs_1 != null && kachidoki_legs_2 != null && henshin_tick < 20) {
                kachidoki_legs_1.setRotX(getMovement(0f, 90F, 10f, (float) (henshin_tick - 10)));
                kachidoki_legs_2.setRotX(getMovement(0f, 90F, 10f, (float) (henshin_tick - 10)));
            } else if (kachidoki_legs_1 != null && kachidoki_legs_2 != null && henshin_tick >= 20) {
                kachidoki_legs_1.setRotX(0);
                kachidoki_legs_2.setRotX(0);
            }

            if (kachidoki_chest != null && henshin_tick < 20) {
                kachidoki_chest.setPosY(getPosMovement(0f, -6F, 11, (float) (henshin_tick - 9)));
                kachidoki_chest.setPosZ(getPosMovement(0f, -1F, 11f, (float) (henshin_tick - 9)));
            } else if (kachidoki_chest != null && henshin_tick >= 20) {
                kachidoki_chest.setPosY(0);
                kachidoki_chest.setPosZ(0);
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