package com.kelco.kamenridercraft.item.heisei_phase_1;

import com.kelco.kamenridercraft.KamenRiderCraftCore;
import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;
import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.custom.GlowHenshinRenderLayerInfo;
import com.kelco.kamenridercraft.effects.EffectCore;
import com.kelco.kamenridercraft.item.base_items.*;
import com.kelco.kamenridercraft.network.payload.AnimPayload;
import com.kelco.kamenridercraft.particle.ModParticles;
import com.kelco.kamenridercraft.util.AnimationUtil;
import com.kelco.kamenridercraft.world.attribute.KRCAttributes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;

import static com.kelco.kamenridercraft.item.KRCCreativeTabs.AGITO_TAB_ITEM;
import static com.kelco.kamenridercraft.item.base_items.NeoBaseBlasterItem.BlasterPreset.AUTO_BLASTER;

public class AgitoRiderItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(KamenRiderCraftCore.MOD_ID);

    public static final DeferredItem<Item> AGITO_LOGO = ITEMS.register("agito_logo",
            () -> new BaseBannerPatternItem(TagKey.create(Registries.BANNER_PATTERN, ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID, "pattern_item/agito")), new Item.Properties()).addToList(AGITO_TAB_ITEM));

    public static final DeferredItem<Item> SEED_OF_AGITO = ITEMS.register("agito_of_seed",
            () -> new BaseItem(new Item.Properties()).addToList(AGITO_TAB_ITEM));

    public static final DeferredItem<Item> AGITO_GROUND = ITEMS.register("agito_ground",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "agito", "alter_ring_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 33d) {
                        AnimationUtil.playPose(player, "agito.henshin");
                    } else if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                }
            }.setHenshinTick(37).setFormDelay(1).isGlowing().IsBeltGlowing().addToList(AGITO_TAB_ITEM));


    public static final DeferredItem<Item> AGITO_STORM = ITEMS.register("agito_storm",
            () -> new RiderFormChangeItem(new Item.Properties(), "_storm", "agito", "alter_ring_belt_s",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().IsBeltGlowing().addToList(AGITO_TAB_ITEM));

    public static final DeferredItem<Item> AGITO_FLAME = ITEMS.register("agito_flame",
            () -> new RiderFormChangeItem(new Item.Properties(), "_flame", "agito", "alter_ring_belt_f",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().IsBeltGlowing().addToList(AGITO_TAB_ITEM));

    public static final DeferredItem<Item> AGITO_TRINITY = ITEMS.register("agito_trinity",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON), "_trinity", "agito", "alter_ring_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 30d) {
                        AnimationUtil.playPose(player, "agito.trinity_henshin");
                    } else if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                        ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                        ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                }
            }.setHenshinTick(30).setFormDelay(1).isGlowing().IsBeltGlowing().addToList(AGITO_TAB_ITEM));

    public static final DeferredItem<Item> AGITO_BURNING = ITEMS.register("agito_burning",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON), "_burning", "agito", "alter_ring_belt_b",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 20d) {
                        AnimationUtil.playPose(player, "agito.burning_henshin");
                    } else if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                        ((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                }
            }.setHenshinTick(20).setFormDelay(1).isGlowing().IsBeltGlowing().addToList(AGITO_TAB_ITEM));

    public static final DeferredItem<Item> AGITO_SHINING = ITEMS.register("agito_shining",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.RARE), "_shining", "agito", "alter_ring_belt_b",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3, true, false)) {

                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    super.SetUnlimitedModels(layerInfo, itemStack, rider, slot);
                }

                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 20d) {
                        AnimationUtil.playPose(player, "agito.burning_henshin");
                    } else if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                        ((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                }
            }.setHenshinTick(20).setFormDelay(1).isGlowing().IsBeltGlowing().addToList(AGITO_TAB_ITEM));

    public static final DeferredItem<Item> ICONGA_NO_AKAI_AGITO = ITEMS.register("iconga_no_akai_agito",
            () -> new RiderFormChangeItem(new Item.Properties(), "_iconga_no_akai", "agito", "alter_ring_belt_f",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 33d) {
                        AnimationUtil.playPose(player, "agito.henshin");
                    } else if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                }
            }.setHenshinTick(37).isGlowing().IsBeltGlowing().useBasicModel().addToList(AGITO_TAB_ITEM));


    public static final DeferredItem<Item> GILLS = ITEMS.register("gills",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "gills", "meta_factor_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 1d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.DARK_GREEN_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 0.1);
                    }
                    if (tick == 30d) {
                        PacketDistributor.sendToAllPlayers(new AnimPayload("gills.henshin", "attack", false, player.getStringUUID()));
                    }
                    if (tick == 10d) {
                        if (player instanceof Player && player.onGround()) {
                            Vec3 initialVec = player.getDeltaMovement();
                            Vec3 climbVec = new Vec3(initialVec.x, 1, initialVec.z);
                            player.setDeltaMovement(climbVec.scale(0.97D));
                            player.hurtMarked = true;
                        }

                    }
                }
            }.setFormDelay(0).isGlowing().addToList(AGITO_TAB_ITEM));

    public static final DeferredItem<Item> EXCEED_GILLS = ITEMS.register("exceed_gills",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON), "_exceed", "gills", "meta_factor_belt_e",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 1d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.DARK_GREEN_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);

                        ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(0).isGlowing().addToList(AGITO_TAB_ITEM));

    public static final DeferredItem<Item> GOLD_EXCEED_GILLS = ITEMS.register("gold_exceed_gills",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.RARE), "_gold_exceed", "gills", "meta_factor_belt_g",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 1d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);

                        ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(0).isGold().isGlowing().changeModel("gills_exceed.geo.json").addToList(AGITO_TAB_ITEM));


    public static final DeferredItem<Item> ANOTHER_AGITO = ITEMS.register("another_agito",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "another_agito", "ank_point_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 3, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.DARK_GREEN_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().hasCape().addToList(AGITO_TAB_ITEM));

    public static final DeferredItem<Item> AGITO_MIRACLE_WORLD = ITEMS.register("agito_miracle_world",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON), "", "agito_miracle_world", "alter_ring_belt_b",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false),
                    new MobEffectInstance(EffectCore.FIRE_PUNCH, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, true, false),
                    new MobEffectInstance(EffectCore.DARK_AURA, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 20d) {
                        AnimationUtil.playPose(player, "agito.burning_henshin");
                    } else if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                        ((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                }
            }.setHenshinTick(20).setFormDelay(1).isGlowing().IsBeltGlowing().useBasicModel().setModelName("agito_burning").addToList(AGITO_TAB_ITEM));


    public static final DeferredItem<Item> MIRAGE_AGITO = ITEMS.register("agito_miracle",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.EPIC), "", "mirage_agito", "alter_ring_mirage_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 4, true, false),
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 300, 0, 0, 0, 1);
                }
            }.isGlowing().IsBeltGlowing().addToList(AGITO_TAB_ITEM));


    public static final DeferredItem<Item> ANOTHER_AGITO_KOJI = ITEMS.register("another_agito_koji",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "another_agito_koji", "ank_point_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 3, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().hasCape().addToList(AGITO_TAB_ITEM));

    public static final DeferredItem<Item> ANOTHER_AGITO_BURNING = ITEMS.register("another_agito_burning_form",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON), "_burning", "another_agito_koji", "ank_point_belt_b",
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 5, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.PURPLE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().hasCape().addToList(AGITO_TAB_ITEM));

    public static final DeferredItem<Item> GILL_AGITO = ITEMS.register("gill_agito",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "gill_agito", "gill_agito_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0, true, false),
                    new MobEffectInstance(EffectCore.DARK_AURA, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.YELLOW_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.setFormDelay(1).isGlowing().useBasicModel().addToList(AGITO_TAB_ITEM));

    public static final DeferredItem<Item> GILL_AGITO_TRINITY = ITEMS.register("gill_agito_trinity",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON), "", "gill_agito_trinity", "gill_agito_trinity_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.setFormDelay(1).setSlotOneAbility("cannon", 1).isGlowing().useBasicModel().addToList(AGITO_TAB_ITEM));

    public static final DeferredItem<Item> GILL_AGITO_SHINING = ITEMS.register("gill_agito_shining",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.RARE), "", "gill_agito_shining", "gill_agito_shining_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3, true, false),
                    new MobEffectInstance(EffectCore.BIG, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.setFormDelay(1).isGlowing().useBasicModel().addToList(AGITO_TAB_ITEM));


    public static final DeferredItem<Item> BLANK_G_SYSTEM_CHIP = ITEMS.register("g3core",
            () -> new BaseItem(new Item.Properties()).addToList(AGITO_TAB_ITEM));

    public static final DeferredItem<Item> G3_CHIP = ITEMS.register("g3",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "g3", "g_buckle_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().IsBeltGlowing().addToList(AGITO_TAB_ITEM));


    public static final DeferredItem<Item> G3_X_CHIP = ITEMS.register("g3x",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON), "", "g3_x", "g_buckle_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().IsBeltGlowing().addToList(AGITO_TAB_ITEM));

    public static final DeferredItem<Item> G3_MILD_CHIP = ITEMS.register("g3mild",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "g3_mild", "g_buckle_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().IsBeltGlowing().addToList(AGITO_TAB_ITEM));

    public static final DeferredItem<Item> G4_CHIP = ITEMS.register("g4",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON), "", "g4", "g_buckle_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.POISON, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().IsBeltGlowing().addToList(AGITO_TAB_ITEM));

    public static final DeferredItem<Item> G4_X_CHIP = ITEMS.register("g4x",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.RARE), "", "g4_x", "g_buckle_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().IsBeltGlowing().addToList(AGITO_TAB_ITEM));

    public static final DeferredItem<Item> G6_CHIP = ITEMS.register("g6",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON), "", "g6", "g_buckle_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false),
                    new MobEffectInstance(EffectCore.GLIDE, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.CYAN_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.hasFlyingWings("g6.geo.json").isGlowing().IsBeltGlowing().useBasicModel().addToList(AGITO_TAB_ITEM));

    public static final DeferredItem<Item> G7_CHIP = ITEMS.register("g7",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.EPIC), "", "g7", "g_buckle_belt_7",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.ORANGE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.setSlotTwoAbility("rider_kick", 1).isGlowing().IsBeltGlowing().useBasicModel().addToList(AGITO_TAB_ITEM));


    public static final DeferredItem<Item> G1_CHIP = ITEMS.register("g1",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "g1", "g_buckle_belt_1",
                    new MobEffectInstance(MobEffects.WEAKNESS, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().IsBeltGlowing().addToList(AGITO_TAB_ITEM));

    public static final DeferredItem<Item> V1_CHIP = ITEMS.register("v1",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "v1", "blank",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.addToList(AGITO_TAB_ITEM));

    public static final DeferredItem<Item> AGITOHELMET = ITEMS.register("agitohead",
            () -> new RiderArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.HELMET, new Item.Properties()).addToList(AGITO_TAB_ITEM).changeRepairItem(SEED_OF_AGITO.get()));
    public static final DeferredItem<Item> AGITOCHESTPLATE = ITEMS.register("agitotroso",
            () -> new RiderArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.CHESTPLATE, new Item.Properties()).addToList(AGITO_TAB_ITEM).changeRepairItem(SEED_OF_AGITO.get()));
    public static final DeferredItem<Item> AGITOLEGGINGS = ITEMS.register("agitolegs",
            () -> new RiderArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.LEGGINGS, new Item.Properties()).addToList(AGITO_TAB_ITEM).changeRepairItem(SEED_OF_AGITO.get()));


    public static final DeferredItem<Item> ALTERING = ITEMS.register("alter_ring",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "agito", AGITO_GROUND, AGITOHELMET, AGITOCHESTPLATE, AGITOLEGGINGS, new Item.Properties()).addToList(AGITO_TAB_ITEM).changeRepairItem(SEED_OF_AGITO.get()));

    public static final DeferredItem<Item> ALTERING_REIKO = ITEMS.register("alter_ring_reiko",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "female_agito", AGITO_TRINITY, AGITOHELMET, AGITOCHESTPLATE, AGITOLEGGINGS, new Item.Properties().rarity(Rarity.UNCOMMON)).addToList(AGITO_TAB_ITEM).changeRepairItem(SEED_OF_AGITO.get()));


    public static final DeferredItem<Item> META_FACTOR = ITEMS.register("meta_factor",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "gills", GILLS, AGITOHELMET, AGITOCHESTPLATE, AGITOLEGGINGS, new Item.Properties()) {
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    super.SetUnlimitedModels(layerInfo, itemStack, rider, slot);
                    if (slot == EquipmentSlot.HEAD) {
                        double henshin = rider.getAttribute(KRCAttributes.IS_TRANSFORMING).getValue();
                        if (RiderDriverItem.isTransforming(rider) && henshin < 10) {
                            layerInfo.add(new GlowHenshinRenderLayerInfo(getFormItem(itemStack, 1).getRiderName(riderName) + getFormItem(itemStack, 1).getFormName(false), getFormItem(itemStack, 1).getModel(this.riderName), 1));
                        }
                    }
                }
            }.addToList(AGITO_TAB_ITEM).changeRepairItem(SEED_OF_AGITO.get()));

    public static final DeferredItem<Item> ANK_POINT = ITEMS.register("ank_point",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "another_agito", ANOTHER_AGITO, AGITOHELMET, AGITOCHESTPLATE, AGITOLEGGINGS, new Item.Properties())
                    .hideBeltFormInfo().addToList(AGITO_TAB_ITEM).changeRepairItem(SEED_OF_AGITO.get()));

    public static final DeferredItem<Item> G_BUCKLE_G3 = ITEMS.register("g3_belt",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "g3", G3_CHIP, AGITOHELMET, AGITOCHESTPLATE, AGITOLEGGINGS, new Item.Properties())
                    .hideBeltFormInfo().addToList(AGITO_TAB_ITEM).changeRepairItem(BLANK_G_SYSTEM_CHIP.get()));

    public static final DeferredItem<Item> G_BUCKLE_G3_X = ITEMS.register("g3_x_belt",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "g3_x", G3_X_CHIP, AGITOHELMET, AGITOCHESTPLATE, AGITOLEGGINGS, new Item.Properties().rarity(Rarity.UNCOMMON))
                    .hideBeltFormInfo().addToList(AGITO_TAB_ITEM).changeRepairItem(BLANK_G_SYSTEM_CHIP.get()));

    public static final DeferredItem<Item> G_BUCKLE_G3_MILD = ITEMS.register("g3_mild_belt",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "g3_mild", G3_MILD_CHIP, AGITOHELMET, AGITOCHESTPLATE, AGITOLEGGINGS, new Item.Properties())
                    .hideBeltFormInfo().addToList(AGITO_TAB_ITEM).changeRepairItem(BLANK_G_SYSTEM_CHIP.get()));

    public static final DeferredItem<Item> G_BUCKLE_G4 = ITEMS.register("g4_belt",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "g4", G4_CHIP, AGITOHELMET, AGITOCHESTPLATE, AGITOLEGGINGS, new Item.Properties().rarity(Rarity.UNCOMMON))
                    .hideBeltFormInfo().addToList(AGITO_TAB_ITEM).changeRepairItem(BLANK_G_SYSTEM_CHIP.get()));

    public static final DeferredItem<Item> G_BUCKLE_G4_X = ITEMS.register("g4_x_belt",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "g4_x", G4_X_CHIP, AGITOHELMET, AGITOCHESTPLATE, AGITOLEGGINGS, new Item.Properties().rarity(Rarity.RARE))
                    .hideBeltFormInfo().addToList(AGITO_TAB_ITEM).changeRepairItem(BLANK_G_SYSTEM_CHIP.get()));

    public static final DeferredItem<Item> G_BUCKLE_G6 = ITEMS.register("g6_belt",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "g6", G6_CHIP, AGITOHELMET, AGITOCHESTPLATE, AGITOLEGGINGS, new Item.Properties().rarity(Rarity.RARE))
                    .hideBeltFormInfo().addToList(AGITO_TAB_ITEM).changeRepairItem(BLANK_G_SYSTEM_CHIP.get()));

    public static final DeferredItem<Item> G_BUCKLE_G7 = ITEMS.register("g7_belt",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "g7", G7_CHIP, AGITOHELMET, AGITOCHESTPLATE, AGITOLEGGINGS, new Item.Properties().rarity(Rarity.EPIC))
                    .hideBeltFormInfo().useBasicModel().addToList(AGITO_TAB_ITEM).changeRepairItem(BLANK_G_SYSTEM_CHIP.get()));

    public static final DeferredItem<Item> G_BUCKLE_G1 = ITEMS.register("g1_belt",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "g1", G1_CHIP, AGITOHELMET, AGITOCHESTPLATE, AGITOLEGGINGS, new Item.Properties())
                    .hideBeltFormInfo().addToList(AGITO_TAB_ITEM).changeRepairItem(BLANK_G_SYSTEM_CHIP.get()));

    public static final DeferredItem<Item> V1_BELT = ITEMS.register("v1_belt",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "v1", V1_CHIP, AGITOHELMET, AGITOCHESTPLATE, AGITOLEGGINGS, new Item.Properties())
                    .hideBeltFormInfo().addToList(AGITO_TAB_ITEM).changeRepairItem(BLANK_G_SYSTEM_CHIP.get()));

    public static final DeferredItem<Item> ALTERING_MIRACLE_WORLD = ITEMS.register("alter_ring_miracle_world",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "agito_miracle_world", AGITO_MIRACLE_WORLD, AGITOHELMET, AGITOCHESTPLATE, AGITOLEGGINGS, new Item.Properties().rarity(Rarity.EPIC)).hideBeltFormInfo().useBasicModel().addToList(AGITO_TAB_ITEM).changeRepairItem(SEED_OF_AGITO.get()));

    public static final DeferredItem<Item> ALTERING_MIRAGE = ITEMS.register("alter_ring_miracle",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "mirage_agito", MIRAGE_AGITO, AGITOHELMET, AGITOCHESTPLATE, AGITOLEGGINGS, new Item.Properties().rarity(Rarity.EPIC)).addToList(AGITO_TAB_ITEM).changeRepairItem(SEED_OF_AGITO.get()));

    public static final DeferredItem<Item> ANK_POINT_BURNING = ITEMS.register("ank_point_burning",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "another_agito_koji", ANOTHER_AGITO_KOJI, AGITOHELMET, AGITOCHESTPLATE, AGITOLEGGINGS, new Item.Properties()).addToList(AGITO_TAB_ITEM).changeRepairItem(SEED_OF_AGITO.get()));

    public static final DeferredItem<Item> GILL_AGITO_ALTERING = ITEMS.register("gill_agito_alter_ring",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "gill_agito", GILL_AGITO, AGITOHELMET, AGITOCHESTPLATE, AGITOLEGGINGS, new Item.Properties()){
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    super.SetUnlimitedModels(layerInfo, itemStack, rider, slot);
                    if (slot == EquipmentSlot.HEAD) {
                        double henshin = rider.getAttribute(KRCAttributes.IS_TRANSFORMING).getValue();
                        if (RiderDriverItem.isTransforming(rider) && henshin < 10) {
                            layerInfo.add(new GlowHenshinRenderLayerInfo(getFormItem(itemStack, 1).getRiderName(riderName) + getFormItem(itemStack, 1).getFormName(false), getFormItem(itemStack, 1).getModel(this.riderName), 1));
                        }
                    }
                }
            }.hideBeltFormInfo().addToList(AGITO_TAB_ITEM).useBasicModel().changeRepairItem(SEED_OF_AGITO.get()));

    public static final DeferredItem<Item> GILL_AGITO_TRINITY_ALTERING = ITEMS.register("gill_agito_trinity_alter_ring",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "gill_agito_trinity", GILL_AGITO_TRINITY, AGITOHELMET, AGITOCHESTPLATE, AGITOLEGGINGS, new Item.Properties()){
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    super.SetUnlimitedModels(layerInfo, itemStack, rider, slot);
                    if (slot == EquipmentSlot.HEAD) {
                        double henshin = rider.getAttribute(KRCAttributes.IS_TRANSFORMING).getValue();
                        if (RiderDriverItem.isTransforming(rider) && henshin < 10) {
                            layerInfo.add(new GlowHenshinRenderLayerInfo(getFormItem(itemStack, 1).getRiderName(riderName) + getFormItem(itemStack, 1).getFormName(false), getFormItem(itemStack, 1).getModel(this.riderName), 1));
                        }
                    }
                }
            }.hideBeltFormInfo().addToList(AGITO_TAB_ITEM).useBasicModel().changeRepairItem(SEED_OF_AGITO.get()));

    public static final DeferredItem<Item> GILL_AGITO_SHINING_ALTERING = ITEMS.register("gill_agito_shining_alter_ring",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "gill_agito_shining", GILL_AGITO_SHINING, AGITOHELMET, AGITOCHESTPLATE, AGITOLEGGINGS, new Item.Properties()){
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    super.SetUnlimitedModels(layerInfo, itemStack, rider, slot);
                    if (slot == EquipmentSlot.HEAD) {
                        double henshin = rider.getAttribute(KRCAttributes.IS_TRANSFORMING).getValue();
                        if (RiderDriverItem.isTransforming(rider) && henshin < 10) {
                            layerInfo.add(new GlowHenshinRenderLayerInfo(getFormItem(itemStack, 1).getRiderName(riderName) + getFormItem(itemStack, 1).getFormName(false), getFormItem(itemStack, 1).getModel(this.riderName), 1));
                        }
                    }
                }
            }.hideBeltFormInfo().addToList(AGITO_TAB_ITEM).useBasicModel().changeRepairItem(SEED_OF_AGITO.get()));


    public static final DeferredItem<Item> FLAME_SABER = ITEMS.register("flame_saber",
            () -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).addToList(AGITO_TAB_ITEM).changeRepairItem(SEED_OF_AGITO.get()));
    public static final DeferredItem<Item> STORM_HALBERD = ITEMS.register("storm_halberd",
            () -> new BaseSwordItem(Tiers.DIAMOND, 3, -2.4F, new Item.Properties()).addToList(AGITO_TAB_ITEM).changeRepairItem(SEED_OF_AGITO.get()));

    public static final DeferredItem<Item> SHINING_CALIBER = ITEMS.register("shining_caliber_summoned",
            () -> new BaseSwordItem(Tiers.DIAMOND, 7, -2.4F, new Item.Properties().rarity(Rarity.UNCOMMON)).addToList(AGITO_TAB_ITEM).changeRepairItem(SEED_OF_AGITO.get()));
    public static final DeferredItem<Item> SHINING_CALIBER_TWIN = ITEMS.register("shining_caliber",
            () -> new BaseSwordItem(Tiers.DIAMOND, 7, -2.4F, new Item.Properties().rarity(Rarity.UNCOMMON)).addToList(AGITO_TAB_ITEM).changeRepairItem(SEED_OF_AGITO.get()));


    public static final DeferredItem<Item> GUARD_ACCELLER = ITEMS.register("guard_acceller",
            () -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).addToList(AGITO_TAB_ITEM).changeRepairItem(SEED_OF_AGITO.get()));
    public static final DeferredItem<Item> GM_01_SCORPION = ITEMS.register("gm_01_scorpion",
            () -> new NeoBaseBlasterItem(new Item.Properties(), -4F, -2.4F).setPreset(NeoBaseBlasterItem.BlasterPreset.BLASTER).setRepairItem(SEED_OF_AGITO.get()).addToList(AGITO_TAB_ITEM));
    public static final DeferredItem<Item> GG_02_SALAMANDER = ITEMS.register("gg_02_salamander",
            () -> new NeoBaseBlasterItem(new Item.Properties(), -4F, -2.4F).setPreset(NeoBaseBlasterItem.BlasterPreset.LARGE_VANILLA_FIREBALL).setRepairItem(SEED_OF_AGITO.get()).addToList(AGITO_TAB_ITEM));
    public static final DeferredItem<Item> GS_03_DESTROYER = ITEMS.register("gs_03_destroyer",
            () -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).addToList(AGITO_TAB_ITEM).changeRepairItem(SEED_OF_AGITO.get()));
    public static final DeferredItem<Item> GA_04_ANTARES = ITEMS.register("ga_04_antares",
            () -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).addToList(AGITO_TAB_ITEM).changeRepairItem(SEED_OF_AGITO.get()));
    public static final DeferredItem<Item> GX_05_KERBEROS = ITEMS.register("gx_05_kerberos",
            () -> new NewBaseBlasterItem(new Item.Properties().rarity(Rarity.UNCOMMON)).setPreset(NewBaseBlasterItem.BlasterPreset.AUTO_BLASTER).addToList(AGITO_TAB_ITEM)
                    .changeRepairItem(SEED_OF_AGITO.get()));
    public static final DeferredItem<Item> GX_LAUNCHER = ITEMS.register("gx_launcher",
            () -> new NeoBaseBlasterItem(new Item.Properties(), -4F, -2.4F).setPreset(NeoBaseBlasterItem.BlasterPreset.ROCKET).setModelAndTexture("gx_rocket", "rocket").setRepairItem(SEED_OF_AGITO.get()).addToList(AGITO_TAB_ITEM));
    public static final DeferredItem<Item> GK_06_UNICORN = ITEMS.register("gk_06_unicorn",
            () -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties().rarity(Rarity.RARE)).addToList(AGITO_TAB_ITEM).changeRepairItem(SEED_OF_AGITO.get()));
    public static final DeferredItem<Item> GH_09_ORTHRUS = ITEMS.register("gh_09_orthrus",
            () -> new NeoBaseBlasterItem(new Item.Properties(), -4F, -2.4F).setPreset(NeoBaseBlasterItem.BlasterPreset.BURST_BLASTER).setRepairItem(SEED_OF_AGITO.get()).addToList(AGITO_TAB_ITEM));
    public static final DeferredItem<Item> GZ_10_OROCHI = ITEMS.register("gz_10_orochi",
            () -> new BaseSwordItem(Tiers.DIAMOND, 7, -2.4F, new Item.Properties().rarity(Rarity.RARE)).addToList(AGITO_TAB_ITEM).changeRepairItem(SEED_OF_AGITO.get()));
    public static final DeferredItem<Item> G3_SHIELD = ITEMS.register("g3_shield",
            () -> new BaseShieldItem(new Item.Properties()).addToList(AGITO_TAB_ITEM).changeRepairItem(SEED_OF_AGITO.get()));
    public static final DeferredItem<Item> G3_X_SHIELD = ITEMS.register("g3x_shield",
            () -> new BaseShieldItem(new Item.Properties().rarity(Rarity.UNCOMMON)).addToList(AGITO_TAB_ITEM).changeRepairItem(SEED_OF_AGITO.get()));


    public static final DeferredItem<Item> G4_GIGANT = ITEMS.register("g4_gigant",
            () -> new NeoBaseBlasterItem(new Item.Properties(), -4F, -2.4F).setPreset(NeoBaseBlasterItem.BlasterPreset.ROCKET).setMaxAmmo(4).setFireRate(15).setReloadTime(200).singleFire(false).setExplosivePower(3).setModelAndTexture("g4_rocket", "g4_rocket").setRepairItem(SEED_OF_AGITO.get()).addToList(AGITO_TAB_ITEM));


    public static final DeferredItem<Item> V1_SHOT = ITEMS.register("v1_shot",
            () -> new NeoBaseBlasterItem(new Item.Properties(), -4F, -2.4F).setPreset(NeoBaseBlasterItem.BlasterPreset.BLASTER).setRepairItem(SEED_OF_AGITO.get()).addToList(AGITO_TAB_ITEM));


    public static final DeferredItem<Item> JUDGEMENT_STAFF = ITEMS.register("judgment_staff",
            () -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).addToList(AGITO_TAB_ITEM).changeRepairItem(SEED_OF_AGITO.get()));
    public static final DeferredItem<Item> RESENTMENT_DU_SANGA = ITEMS.register("el_of_the_water_staff",
            () -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).addToList(AGITO_TAB_ITEM).changeRepairItem(SEED_OF_AGITO.get()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}