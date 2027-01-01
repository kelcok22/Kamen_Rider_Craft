package com.kelco.kamenridercraft.item.heisei_phase_2;

import com.kelco.kamenridercraft.KamenRiderCraftCore;
import com.kelco.kamenridercraft.block.RiderBlocks;
import com.kelco.kamenridercraft.block.machine.FullbottlePurifier;
import com.kelco.kamenridercraft.block.machine.PandoraBox;
import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;
import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.custom.heisei_phase_2.build.BuildRenderLayerInfo;
import com.kelco.kamenridercraft.effects.EffectCore;
import com.kelco.kamenridercraft.entity.mobs.MobsCore;
import com.kelco.kamenridercraft.item.base_items.*;
import com.kelco.kamenridercraft.item.heisei_phase_1.DecadeRiderItems;
import com.kelco.kamenridercraft.item.heisei_phase_2.build.*;
import com.kelco.kamenridercraft.item.reboots.AmazonsRiderItems;
import com.kelco.kamenridercraft.network.payload.AnimPayload;
import com.kelco.kamenridercraft.particle.ModParticles;
import com.kelco.kamenridercraft.util.AnimationUtil;
import com.kelco.kamenridercraft.world.attribute.KRCAttributes;
import com.kelco.kamenridercraft.world.inventory.FullBottleHolderGuiMenu;
import io.netty.buffer.Unpooled;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemContainerContents;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.List;

import static com.kelco.kamenridercraft.item.KRCCreativeTabs.BUILD_TAB_ITEM;
import static com.kelco.kamenridercraft.item.heisei_phase_2.FourzeRiderItems.BILLY_THE_ROD;
import static com.kelco.kamenridercraft.item.heisei_phase_2.FourzeRiderItems.HEE_HACKGUN;
import static com.kelco.kamenridercraft.util.AnimationUtil.stopPosing;

public class BuildRiderItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(KamenRiderCraftCore.MOD_ID);

    public static List<Item> NEED_ITEM_BI_KAISER = new ArrayList<>();
    public static List<Item> NEED_ITEM_HELL_BROS = new ArrayList<>();
    public static List<Item> NEED_ITEM_EVOLTO = new ArrayList<>();

    public static final DeferredItem<Item> BUILD_LOGO = ITEMS.register("build_logo",
            () -> new BaseBannerPatternItem(TagKey.create(Registries.BANNER_PATTERN, ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID, "pattern_item/build")), new Item.Properties()).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> NEBULA_GAS_SAMPLE = ITEMS.register("nebula_gas_sample",
            () -> new BaseItem(new Item.Properties().food((new FoodProperties.Builder()).nutrition(1).fast().saturationModifier(0.8f).alwaysEdible().effect(() -> new MobEffectInstance(EffectCore.HAZARD_LEVEL, 500, 0), 1.0F).build()))
                    .setItemAnimation(UseAnim.DRINK).changeKeptItem(AmazonsRiderItems.EMPTY_VIAL.get()).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> FULL_BOTTLE = ITEMS.register("full_bottle",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "", "build_driver_belt") {
                public void SetTransformationUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot, double henshin_tick) {
                    if (slot == EquipmentSlot.HEAD && RiderDriverItem.isTransforming(rider) && henshin_tick > 40) {
                        layerInfo.add(new BuildRenderLayerInfo("transforming/build_math", "build_math"));
                    }
                    if (slot == EquipmentSlot.HEAD && RiderDriverItem.isTransforming(rider) && henshin_tick < 35) {
                        layerInfo.add(new BuildRenderLayerInfo("belts/parts/build_driver_belt"
                                + RiderDriverItem.getFormItem(itemStack, 1).getFormName(false), "build_lines_biotic"));
                        layerInfo.add(new BuildRenderLayerInfo("belts/parts/build_driver_belt"
                                + RiderDriverItem.getFormItem(itemStack, 2).getFormName(false), "build_lines_abiotic"));
                    }
                }

                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    if (tick == 60d) {
                        stopPosing(player);
                        PacketDistributor.sendToAllPlayers(new AnimPayload("build.two_bottles", "attack", false, player.getStringUUID()));
                    }
                    if (tick == 40d) {
                        AnimationUtil.playPose(player, "build.henshin_legs");
                        PacketDistributor.sendToAllPlayers(new AnimPayload("build.henshin", "attack", true, player.getStringUUID()));
                    }
                    if (tick == 30D && !RiderDriverItem.isTransformingFromBlank(itemstack, player)) {
                        AnimationUtil.playPose(player, "build.henshin_legs");
                        PacketDistributor.sendToAllPlayers(new AnimPayload("build.henshin", "attack", true, player.getStringUUID()));
                        player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.STONE_STEP, SoundSource.PLAYERS, 1.0F, 8F);
                    }
                    if (tick == 1D) {
                        ((ServerLevel) player.level()).sendParticles(ParticleTypes.WHITE_SMOKE,
                                player.getX(), player.getY() + 1,
                                player.getZ(), 500, 0, 0, 0, 0.05);
                    }
                    super.transformationEffect(itemstack, player, tick);
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> SCLASH_JELLY = ITEMS.register("sclash_jelly",
            () -> new BaseItem(new Item.Properties()).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> SMASH_BOTTLE = ITEMS.register("smash_bottle",
            () -> new BaseItem(new Item.Properties()).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> GOLDEN_BANGLE = ITEMS.register("golden_bangle",
            () -> new BaseItem(new Item.Properties()).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> PANDORA_PANEL_TOUTO = ITEMS.register("pandora_panel_touto",
            () -> new PandoraPanelItem(RiderBlocks.PANDORA_PANEL_BLOCK.get()).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> PANDORA_PANEL_HOKUTO = ITEMS.register("pandora_panel_hokuto",
            () -> new PandoraPanelItem(RiderBlocks.PANDORA_PANEL_BLOCK.get()).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> PANDORA_PANEL_SEITO = ITEMS.register("pandora_panel_seito",
            () -> new PandoraPanelItem(RiderBlocks.PANDORA_PANEL_BLOCK.get()).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> LAST_PANDORA_PANEL_BLACK = ITEMS.register("last_pandora_panel_black",
            () -> new PandoraPanelItem(RiderBlocks.PANDORA_PANEL_BLOCK.get()).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> LAST_PANDORA_PANEL_WHITE = ITEMS.register("last_pandora_panel_white",
            () -> new PandoraPanelItem(RiderBlocks.PANDORA_PANEL_BLOCK.get()).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> RABBIT_FULL_BOTTLE = ITEMS.register("rabbit_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_rabbit", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> TANK_FULL_BOTTLE = ITEMS.register("tank_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_tank", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false),
                    new MobEffectInstance(EffectCore.PUNCH, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(RABBIT_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> GORILLA_FULL_BOTTLE = ITEMS.register("gorilla_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_gorilla", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false),
                    new MobEffectInstance(EffectCore.PUNCH, 40, 5, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.BROWN_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> DIAMOND_FULL_BOTTLE = ITEMS.register("diamond_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_diamond", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.CYAN_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(GORILLA_FULL_BOTTLE.get()).changeSlot(2).setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> TAKA_FULL_BOTTLE_CROSS_Z = ITEMS.register("taka_full_bottle_cross_z",
            () -> new RiderFormChangeItem(new Item.Properties(), "_taka", "cross_z_charge", "sclash_driver_belt_taka",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, true, false),
                    new MobEffectInstance(EffectCore.FLYING, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.ORANGE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 20, 0, 0, 0, 1);
                }
            }.changeModel("default_wings_armor.geo.json").setModelName("taka_full_bottle").useBasicModel());

    public static final DeferredItem<Item> TAKA_FULL_BOTTLE = ITEMS.register("taka_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_taka", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.JUMP, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, true, false),
                    new MobEffectInstance(EffectCore.FLYING, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.ORANGE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addAlternative(TAKA_FULL_BOTTLE_CROSS_Z.get()).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> GATLING_FULL_BOTTLE = ITEMS.register("gatling_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_gatling", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.GREY_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(TAKA_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> NINJA_FULL_BOTTLE = ITEMS.register("ninja_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_ninja", "build", "build_driver_belt",
                    new MobEffectInstance(EffectCore.STEALTH, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 3, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.PURPLE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> COMIC_FULL_BOTTLE = ITEMS.register("comic_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_comic", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.JUMP, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.YELLOW_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(NINJA_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> PANDA_FULL_BOTTLE = ITEMS.register("panda_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_panda", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> ROCKET_FULL_BOTTLE = ITEMS.register("rocket_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_rocket", "build", "build_driver_belt",
                    new MobEffectInstance(EffectCore.BOOST, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.CYAN_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(PANDA_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> HARINEZUMI_FULL_BOTTLE = ITEMS.register("harinezumi_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_harinezumi", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> SHOUBOUSHA_FULL_BOTTLE = ITEMS.register("shoubousha_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_shoubousha", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(HARINEZUMI_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> LION_FULL_BOTTLE = ITEMS.register("lion_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_lion", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.YELLOW_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> SOUJIKI_FULL_BOTTLE = ITEMS.register("soujiki_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_soujiki", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.CYAN_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(LION_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> DRAGON_FULL_BOTTLE_BUILD = ITEMS.register("dragon_full_bottle_build",
            () -> new FullBottleItem(new Item.Properties(), "_dragon", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.HUNGER, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.DARK_BLUE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).setModelName("dragon_full_bottle").useBasicModel());

    public static final DeferredItem<Item> DRAGON_FULL_BOTTLE = ITEMS.register("dragon_full_bottle",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "cross_z", "build_driver_belt_cross_z",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 3, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.DARK_BLUE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                }
            }.isGlowing().addAlternative(DRAGON_FULL_BOTTLE_BUILD.get()).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> LOCK_FULL_BOTTLE = ITEMS.register("lock_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_lock", "build", "build_driver_belt") {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(DRAGON_FULL_BOTTLE_BUILD.get()).isGold().setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> KAIZOKU_FULL_BOTTLE = ITEMS.register("kaizoku_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_kaizoku", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 5, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.CYAN_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> DENSHA_FULL_BOTTLE = ITEMS.register("densha_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_densha", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 3, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.GREEN_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(KAIZOKU_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> OCTOPUS_FULL_BOTTLE = ITEMS.register("octopus_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_octopus", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.WATER_BREATHING, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.PINK_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.hasCape().setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> LIGHT_FULL_BOTTLE = ITEMS.register("light_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_light", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.YELLOW_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(OCTOPUS_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> PHOENIX_FULL_BOTTLE = ITEMS.register("phoenix_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_phoenix", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.hasCape().setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> ROBOT_FULL_BOTTLE = ITEMS.register("robot_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_robot", "build", "build_driver_belt",
                    new MobEffectInstance(EffectCore.PUNCH, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.GREY_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(PHOENIX_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> WOLF_FULL_BOTTLE = ITEMS.register("wolf_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_wolf", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.GREY_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> SMAPHO_FULL_BOTTLE = ITEMS.register("smapho_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_smapho", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(WOLF_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> UNICORN_FULL_BOTTLE = ITEMS.register("unicorn_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_unicorn", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.CYAN_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> KESHIGOMU_FULL_BOTTLE = ITEMS.register("keshigomu_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_keshigomu", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(UNICORN_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> ROSE_FULL_BOTTLE = ITEMS.register("rose_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_rose", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> HELICOPTER_FULL_BOTTLE = ITEMS.register("helicopter_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_helicopter", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(EffectCore.FLYING, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.CYAN_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(ROSE_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> TURTLE_FULL_BOTTLE = ITEMS.register("turtle_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_turtle", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.WATER_BREATHING, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.GREEN_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> WATCH_FULL_BOTTLE = ITEMS.register("watch_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_watch", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 3, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.GREY_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(TURTLE_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> KUMA_FULL_BOTTLE = ITEMS.register("kuma_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_kuma", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> TELEVI_FULL_BOTTLE = ITEMS.register("televi_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_televi", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(KUMA_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> KABUTOMUSHI_FULL_BOTTLE = ITEMS.register("kabutomushi_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_kabutomushi", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.BROWN_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> CAMERA_FULL_BOTTLE = ITEMS.register("camera_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_camera", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(KABUTOMUSHI_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> SPIDER_FULL_BOTTLE = ITEMS.register("spider_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_spider", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.PURPLE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> REIZOUKO_FULL_BOTTLE = ITEMS.register("reizouko_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_reizouko", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(SPIDER_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> DOG_FULL_BOTTLE = ITEMS.register("dog_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_dog", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.ORANGE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> MIC_FULL_BOTTLE = ITEMS.register("mic_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_mic", "build", "build_driver_belt",
                    new MobEffectInstance(EffectCore.PUNCH, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.GREY_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(DOG_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> SANTA_CLAUS_FULL_BOTTLE = ITEMS.register("santa_claus_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_santa_claus", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.JUMP, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> CAKE_FULL_BOTTLE = ITEMS.register("cake_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_cake", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.SATURATION, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(SANTA_CLAUS_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> TORA_FULL_BOTTLE = ITEMS.register("tora_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_tora", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.YELLOW_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> UFO_FULL_BOTTLE = ITEMS.register("ufo_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_ufo", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.JUMP, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.PINK_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }

                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (slot == EquipmentSlot.HEAD && !RiderDriverItem.isTransformingFromBlank(itemStack, rider) || slot == EquipmentSlot.HEAD && RiderDriverItem.isTransformingFromBlank(itemStack, rider) && rider.getAttribute(KRCAttributes.IS_TRANSFORMING).getBaseValue() < 10) {
                        layerInfo.add(new RenderLayerInfo("part/build_ufo", "build_ufo", "build_ufo"));
                    }
                }
            }.bestMatch(TORA_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> KUJIRA_FULL_BOTTLE = ITEMS.register("kujira_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_kujira", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.WATER_BREATHING, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.DARK_BLUE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> JET_FULL_BOTTLE = ITEMS.register("jet_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_jet", "build", "build_driver_belt",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(KUJIRA_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> SHIKA_FULL_BOTTLE = ITEMS.register("shika_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_shika", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.DARK_BLUE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> PYRAMID_FULL_BOTTLE = ITEMS.register("pyramid_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_pyramid", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(SHIKA_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> KIRIN_FULL_BOTTLE = ITEMS.register("kirin_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_kirin", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.YELLOW_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> SENPUUKI_FULL_BOTTLE = ITEMS.register("senpuuki_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_senpuuki", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.CYAN_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(KIRIN_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> PENGUIN_FULL_BOTTLE = ITEMS.register("penguin_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_penguin", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.WATER_BREATHING, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).canSnowWalk().addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> SKEBO_FULL_BOTTLE = ITEMS.register("skebo_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_skebo", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.GREEN_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(PENGUIN_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> SAME_FULL_BOTTLE = ITEMS.register("same_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_same", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.WATER_BREATHING, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.DARK_BLUE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> BIKE_FULL_BOTTLE = ITEMS.register("bike_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_bike", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(SAME_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> HACHI_FULL_BOTTLE = ITEMS.register("hachi_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_hachi", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.YELLOW_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> SENSUIKAN_FULL_BOTTLE = ITEMS.register("sensuikan_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_sensuikan", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.WATER_BREATHING, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(HACHI_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> SAI_FULL_BOTTLE = ITEMS.register("sai_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_sai", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.GREY_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> DRYER_FULL_BOTTLE = ITEMS.register("dryer_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_dryer", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(SAI_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> BAT_FULL_BOTTLE = ITEMS.register("bat_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_bat", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.PURPLE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> ENGINE_FULL_BOTTLE = ITEMS.register("engine_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_engine", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.DARK_RED_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(BAT_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> OBAKE_FULL_BOTTLE = ITEMS.register("obake_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_obake", "build", "build_driver_belt",
                    new MobEffectInstance(EffectCore.GHOST, 40, 0, true, false),
                    new MobEffectInstance(EffectCore.STEALTH, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> MAGNET_FULL_BOTTLE = ITEMS.register("magnet_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_magnet", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(OBAKE_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> SCORPION_FULL_BOTTLE = ITEMS.register("scorpion_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_scorpion", "build", "build_driver_belt",
                    new MobEffectInstance(EffectCore.ANTIPOISON, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.DARK_RED_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> GOLD_FULL_BOTTLE = ITEMS.register("gold_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_gold", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(SCORPION_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).isGold().addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.FULLBOTTLE_PURIFIER));

    public static final DeferredItem<Item> PANDORA_BOTTLE = ITEMS.register("pandora_bottle",
            () -> new BaseItem(new Item.Properties()).addToList(BUILD_TAB_ITEM).addToList(PandoraBox.PANDORA_BOTTLE).useBasicModel());

    public static final DeferredItem<Item> RABBIT_TANK_SPARKLING = ITEMS.register("rabbittank_sparkling_full_bottle",
            () -> new FullBottleItem(new Item.Properties().rarity(Rarity.UNCOMMON), "_sparkling", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ParticleTypes.BUBBLE,
                            player.getX(), player.getY() + 1,
                            player.getZ(), 10, 0, 0, 0, 1);
                }
            }.alsoChange1stSlot(RABBIT_FULL_BOTTLE.get()).alsoChange2ndSlot(TANK_FULL_BOTTLE.get()).changeSlot(3).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> HAZARD_TRIGGER = ITEMS.register("hazard_trigger",
            () -> new HazardTriggerItem(new Item.Properties().rarity(Rarity.UNCOMMON), "_hazard", "build", "build_driver_belt_hazard",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.HUNGER, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.changeSlot(3).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> LOW_RABBIT_FULL_BOTTLE = ITEMS.register("low_rabbit_full_bottle",
            () -> new BaseItem(new Item.Properties().rarity(Rarity.UNCOMMON)).addToList(BUILD_TAB_ITEM).addToList(FullbottlePurifier.BANGLE_REFINED));

    public static final DeferredItem<Item> FULLFULL_TANK_BOTTLE = ITEMS.register("fullfull_tank_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_tank", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.REGENERATION, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.alsoChange1stSlot(RABBIT_FULL_BOTTLE.get()).alsoChange2ndSlot(TANK_FULL_BOTTLE.get()).changeSlot(3)
                    .setModelName("fullfull_rabbit_tank_bottle").useBasicModel());

    public static final DeferredItem<Item> FULLFULL_RABBIT_TANK_BOTTLE = ITEMS.register("fullfull_rabbit_tank_bottle",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON), "_rabbit", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.REGENERATION, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.addSwitchForm(FULLFULL_TANK_BOTTLE.get()).alsoChange1stSlot(RABBIT_FULL_BOTTLE.get()).alsoChange2ndSlot(TANK_FULL_BOTTLE.get()).changeSlot(3).addNeedItem(HAZARD_TRIGGER.get()).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> UNFINISHED_GENIUS_FULL_BOTTLE = ITEMS.register("unfinished_genius_full_bottle",
            () -> new BaseItem(new Item.Properties().rarity(Rarity.UNCOMMON)).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> GENIUS_FULL_BOTTLE = ITEMS.register("genius_full_bottle",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.RARE), "_genius", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.REGENERATION, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 4, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, true, false),
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.WATER_BREATHING, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.SATURATION, 40, 0, true, false),
                    new MobEffectInstance(EffectCore.FLYING, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.RANDOM_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 150, 0, 0, 0, 1);
                }
            }.alsoChange1stSlot(RABBIT_FULL_BOTTLE.get()).alsoChange2ndSlot(TANK_FULL_BOTTLE.get()).changeSlot(3).addToList(DecadeRiderItems.COMPLETE_21_FORMS).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> GOLD_RABBIT_FULL_BOTTLE = ITEMS.register("gold_rabbit_full_bottle",
            () -> new FullBottleItem(new Item.Properties().rarity(Rarity.UNCOMMON), "_gold_rabbit", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.JUMP, 40, 3, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).isGold().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> SILVER_DRAGON_FULL_BOTTLE = ITEMS.register("silver_dragon_full_bottle",
            () -> new FullBottleItem(new Item.Properties().rarity(Rarity.UNCOMMON), "_silver_dragon", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 3, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.GREY_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.bestMatch(GOLD_RABBIT_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> CROSS_Z_BUILD_CAN = ITEMS.register("cross_z_build_can",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.EPIC), "_cross_z", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 4, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.REGENERATION, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 5, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, true, false),
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.WATER_BREATHING, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.SATURATION, 40, 1, true, false),
                    new MobEffectInstance(EffectCore.FLYING, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GREY_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ParticleTypes.BUBBLE,
                            player.getX(), player.getY() + 1,
                            player.getZ(), 10, 0, 0, 0, 1);
                }
            }.alsoChange1stSlot(RABBIT_FULL_BOTTLE.get()).alsoChange2ndSlot(TANK_FULL_BOTTLE.get()).changeSlot(3).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> MOMOTAROS_FULL_BOTTLE = ITEMS.register("momotaros_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_momotaros", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.isLegend("den_o").bestMatch(DENSHA_FULL_BOTTLE.get()).setFormDelay(1).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> RIDER_CARD_FULL_BOTTLE = ITEMS.register("rider_card_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_rider_card", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.isLegend("decade").bestMatch(CAMERA_FULL_BOTTLE.get()).setFormDelay(1).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> TANTEI_FULL_BOTTLE = ITEMS.register("tantei_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_tantei", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false),
                    new MobEffectInstance(EffectCore.PUNCH, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.PURPLE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> USB_MEMORY_FULL_BOTTLE = ITEMS.register("usb_memory_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_usb_memory", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.GREEN_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.isLegend("decade_w").bestMatch(TANTEI_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> MEDAL_FULL_BOTTLE = ITEMS.register("medal_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_medal", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false),
                    new MobEffectInstance(EffectCore.PUNCH, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.isLegend("decade_ooo").bestMatch(TAKA_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> YUUJOU_FULL_BOTTLE = ITEMS.register("yuujou_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_yuujou", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false)) {
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (itemStack.getItem() instanceof BuildDriverItem belt && belt.isBestMatch(itemStack, belt.getHenshinTick(itemStack, rider)) && belt.isLegendMatch(itemStack, belt.getHenshinTick(itemStack, rider)) != 0) {
                        if (slot == EquipmentSlot.HEAD) {
                            if (rider.getItemBySlot(EquipmentSlot.MAINHAND).getItem() == BILLY_THE_ROD.asItem()) {
                                layerInfo.add(new RenderLayerInfo("module/fourze_elek_module", "module/fourze_elek_module"));
                            } else if (rider.getItemBySlot(EquipmentSlot.MAINHAND).getItem() == HEE_HACKGUN.asItem()) {
                                layerInfo.add(new RenderLayerInfo("module/fourze_fire_module", "default"));
                            } else {
                                layerInfo.add(new RenderLayerInfo("module/fourze_module_circle", "default"));
                            }
                            layerInfo.add(new RenderLayerInfo("module/fourze_module_square", "default"));
                        }
                    }
                }

                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.isLegend("fourze").bestMatch(ROCKET_FULL_BOTTLE.get()).setFormDelay(1).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> MAHOUTSUKAI_FULL_BOTTLE = ITEMS.register("mahoutsukai_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_mahoutsukai", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.DARK_RED_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.isLegend("wizard").bestMatch(DIAMOND_FULL_BOTTLE.get()).setFormDelay(1).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> ORANGE_FULL_BOTTLE = ITEMS.register("orange_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_orange", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.SATURATION, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.ORANGE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.isLegend("decade_gaim").bestMatch(LOCK_FULL_BOTTLE.get()).setFormDelay(1).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> PARKA_FULL_BOTTLE = ITEMS.register("parka_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_parka", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.ORANGE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.isLegend("decade_ghost").bestMatch(OBAKE_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> DOCTOR_FULL_BOTTLE = ITEMS.register("doctor_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_doctor", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.SATURATION, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(1).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> GAME_FULL_BOTTLE = ITEMS.register("game_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "_game", "build", "build_driver_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.PINK_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 50, 0, 0, 0, 1);
                    }
                }
            }.isLegend("ex_aid").bestMatch(DOCTOR_FULL_BOTTLE.get()).setFormDelay(1).changeSlot(2).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> DRAGON_SCLASH_JELLY = ITEMS.register("dragon_sclash_jelly",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON), "", "cross_z_charge", "sclash_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false)) {
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    layerInfo.add(new RenderLayerInfo("cross_z_charge_jelly", null, "cross_z_charge_jelly_glowmask"));
                }

                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.CYAN_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GREY_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                }
            }.isGlowing().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> DRAGON_MAGMA_FULL_BOTTLE = ITEMS.register("dragon_magma_full_bottle",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON), "_magma", "cross_z", "build_driver_belt_magma",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 3, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ParticleTypes.SMALL_FLAME,
                            player.getX(), player.getY() + 1,
                            player.getZ(), 20, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                }
            }.isGlowing().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> GREAT_DRAGON_EVOL_BOTTLE = ITEMS.register("great_dragon_evol_bottle",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON), "_great", "cross_z", "build_driver_belt_great",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.DARK_BLUE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.DARK_RED_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                }
            }.isGlowing().changeModel("cross_z.geo.json").addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> MUSCLE_GALAXY_FULL_BOTTLE = ITEMS.register("muscle_galaxy_full_bottle",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.RARE), "_evol", "cross_z", "build_driver_belt_evol",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, true, false),
                    new MobEffectInstance(EffectCore.FLYING, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.CYAN_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                }
            }.isGlowing().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> ROBOT_SCLASH_JELLY = ITEMS.register("robot_sclash_jelly",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "grease", "sclash_driver_belt_grease",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                }
            }.isGold().isGlowing().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> NORTH_BLIZZARD_FULL_BOTTLE = ITEMS.register("north_blizzard_full_bottle",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON), "", "grease_blizzard", "build_driver_belt_blizzard",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false),
                    new MobEffectInstance(EffectCore.PUNCH, 40, 3, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.CYAN_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ParticleTypes.SNOWFLAKE,
                            player.getX(), player.getY() + 1,
                            player.getZ(), 30, 0, 0, 0, 0.5);
                }
            }.canSnowWalk().isGlowing().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> GREASE_FULL_BOTTLE = ITEMS.register("grease_full_bottle",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON), "_perfect_kingdom", "grease_blizzard", "build_driver_belt_perfect_kingdom",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 2, true, false),
                    new MobEffectInstance(EffectCore.PUNCH, 40, 4, true, false),
                    new MobEffectInstance(EffectCore.FLYING, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.RANDOM_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                }
            }.isGlowing().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> CROCODILE_CRACK_FULL_BOTTLE = ITEMS.register("crocodile_crack_full_bottle",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "rogue", "sclash_driver_belt_rogue",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 3, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.PURPLE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 70, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 30, 0, 0, 0, 1);
                }
            }.isGlowing().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> PRIME_ROGUE_FULL_BOTTLE = ITEMS.register("prime_rogue_full_bottle",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON), "", "prime_rogue", "build_driver_belt_prime",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.PURPLE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                }
            }.isGlowing().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> COBRA_EVOL_BOTTLE = ITEMS.register("cobra_evol_bottle",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "evol", "evol_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.DARK_RED_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                }
            }.isGlowing().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> RIDER_SYSTEM_EVOL_BOTTLE = ITEMS.register("rider_system_evol_bottle",
            () -> new BaseItem(new Item.Properties()).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> DRAGON_EVOL_BOTTLE = ITEMS.register("dragon_evol_bottle",
            () -> new RiderFormChangeItem(new Item.Properties(), "_dragon", "evol", "evol_driver_belt_d",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.DARK_BLUE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                }
            }.isGlowing().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> RABBIT_EVOL_BOTTLE = ITEMS.register("rabbit_evol_bottle",
            () -> new RiderFormChangeItem(new Item.Properties(), "_rabbit", "evol", "evol_driver_belt_r",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                }
            }.isGlowing().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> EVOL_TRIGGER_KAIJIN = ITEMS.register("evol_trigger_kaijin",
            () -> new RiderFormChangeItem(new Item.Properties(), "_kaijin", "evol", "evol_driver_belt_b",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, true, false),
                    new MobEffectInstance(EffectCore.FLYING, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.PINK_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                }
            }.addNeedItem(LAST_PANDORA_PANEL_BLACK.get()).addNeedItemList(NEED_ITEM_EVOLTO).setModelName("evol_trigger").useBasicModel());

    public static final DeferredItem<Item> EVOL_TRIGGER = ITEMS.register("evol_trigger",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON), "_black_hole", "evol", "evol_driver_belt_b",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, true, false),
                    new MobEffectInstance(EffectCore.FLYING, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                }
            }.isGlowing().hasCape().addShiftForm(EVOL_TRIGGER_KAIJIN.get()).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> EVOL_X_FULL_BOTTLE = ITEMS.register("evol_x_full_bottle",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.RARE), "_x", "evol", "evol_driver_belt_evol_x",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, true, false),
                    new MobEffectInstance(EffectCore.FLYING, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.CYAN_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                }
            }.isGlowing().useBasicModel().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> MAD_ROGUE_BOTTLES = ITEMS.register("mad_rogue_bottles",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "mad_rogue", "evol_driver_belt_mad_rogue",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 2, true, false),
                    new MobEffectInstance(EffectCore.FLYING, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.PURPLE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                }
            }.isGlowing().hasFlyingWings(null));

    public static final DeferredItem<Item> KILLBUS_SPIDER_FULL_BOTTLE = ITEMS.register("killbus_spider_full_bottle",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "killbus", "build_driver_belt_killbus",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                }
            }.isGlowing().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> METAL_TANK_TANK_FULL_BOTTLE = ITEMS.register("metal_tank_tank_full_bottle",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "metal_build", "build_driver_belt_metal",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> METAL_FULL_BOTTLE = ITEMS.register("metal_full_bottle",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "phantom_build", "build_driver_belt_metal",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false),
                    new MobEffectInstance(EffectCore.FLYING, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.DARK_GREEN_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                }
            }.isGlowing().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> LOST_BAT_FULL_BOTTLE = ITEMS.register("lost_bat_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "", "night_rogue", "blank",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false),
                    new MobEffectInstance(EffectCore.FLYING, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_BAT_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE,
                            player.getX(), player.getY() + 1,
                            player.getZ(), 30, 0, 0, 0, 0.5);
                }
            }.isGlowing().hasFlyingWings(null).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> LOST_COBRA_FULL_BOTTLE = ITEMS.register("lost_cobra_full_bottle",
            () -> new FullBottleItem(new Item.Properties(), "", "blood_stalk", "blank",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE,
                            player.getX(), player.getY() + 1,
                            player.getZ(), 30, 0, 0, 0, 0.5);
                }
            }.isGlowing().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> BLACK_LOST_COBRA_FULL_BOTTLE = ITEMS.register("black_lost_cobra_full_bottle",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "blood", "build_driver_belt_blood",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, true, false),
                    new MobEffectInstance(EffectCore.FLYING, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                }
            }.isGlowing().addToList(BUILD_TAB_ITEM).addToList(NEED_ITEM_EVOLTO));

    public static final DeferredItem<Item> BLACK_LOST_BAT_FULL_BOTTLE = ITEMS.register("black_lost_bat_full_bottle",
            () -> new BaseItem(new Item.Properties()).addToList(BUILD_TAB_ITEM).addToList(NEED_ITEM_EVOLTO));

    public static final DeferredItem<Item> BLACK_LOST_CD_FULL_BOTTLE = ITEMS.register("black_lost_cd_full_bottle",
            () -> new BaseItem(new Item.Properties()).addToList(BUILD_TAB_ITEM).addToList(NEED_ITEM_EVOLTO));

    public static final DeferredItem<Item> BLACK_LOST_CASTLE_FULL_BOTTLE = ITEMS.register("black_lost_castle_full_bottle",
            () -> new BaseItem(new Item.Properties()).addToList(BUILD_TAB_ITEM).addToList(NEED_ITEM_EVOLTO));

    public static final DeferredItem<Item> BLACK_LOST_KUWAGATA_FULL_BOTTLE = ITEMS.register("black_lost_kuwagata_full_bottle",
            () -> new BaseItem(new Item.Properties()).addToList(BUILD_TAB_ITEM).addToList(NEED_ITEM_EVOLTO));

    public static final DeferredItem<Item> BLACK_LOST_FUKUROU_FULL_BOTTLE = ITEMS.register("black_lost_fukurou_full_bottle",
            () -> new BaseItem(new Item.Properties()).addToList(BUILD_TAB_ITEM).addToList(NEED_ITEM_EVOLTO));

    public static final DeferredItem<Item> BLACK_LOST_SHIMAUMA_FULL_BOTTLE = ITEMS.register("black_lost_shimauma_full_bottle",
            () -> new BaseItem(new Item.Properties()).addToList(BUILD_TAB_ITEM).addToList(NEED_ITEM_EVOLTO));

    public static final DeferredItem<Item> BLACK_LOST_SPANNER_FULL_BOTTLE = ITEMS.register("black_lost_spanner_full_bottle",
            () -> new BaseItem(new Item.Properties()).addToList(BUILD_TAB_ITEM).addToList(NEED_ITEM_EVOLTO));

    public static final DeferredItem<Item> BLACK_LOST_HAMMER_FULL_BOTTLE = ITEMS.register("black_lost_hammer_full_bottle",
            () -> new BaseItem(new Item.Properties()).addToList(BUILD_TAB_ITEM).addToList(NEED_ITEM_EVOLTO));

    public static final DeferredItem<Item> BLACK_LOST_HASAMI_FULL_BOTTLE = ITEMS.register("black_lost_hasami_full_bottle",
            () -> new BaseItem(new Item.Properties()).addToList(BUILD_TAB_ITEM).addToList(NEED_ITEM_EVOLTO));

    public static final DeferredItem<Item> LOST_CASTLE_FULL_BOTTLE = ITEMS.register("lost_castle_full_bottle",
            () -> new BaseItem(new Item.Properties()).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> LOST_KUWAGATA_FULL_BOTTLE = ITEMS.register("lost_kuwagata_full_bottle",
            () -> new BaseItem(new Item.Properties()).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> LOST_FUKUROU_FULL_BOTTLE = ITEMS.register("lost_fukurou_full_bottle",
            () -> new BaseItem(new Item.Properties()).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> GEAR_BI_KAISER = ITEMS.register("gear_bi_kaiser",
            () -> new RiderFormChangeItem(new Item.Properties(), "_bi", "kaiser", "blank",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 4, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, true, false),
                    new MobEffectInstance(MobEffects.WATER_BREATHING, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false),
                    new MobEffectInstance(EffectCore.FIRE_PUNCH, 40, 4, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                }
            }.isGlowing().addNeedItemList(NEED_ITEM_BI_KAISER).setModelName("gear_engine_red").useBasicModel());

    public static final DeferredItem<Item> GEAR_ENGINE_RED = ITEMS.register("gear_engine_red",
            () -> new RiderFormChangeItem(new Item.Properties(), "_reverse", "kaiser", "blank",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, true, false),
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().addShiftForm(GEAR_BI_KAISER.get()).addToList(NEED_ITEM_BI_KAISER).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> GEAR_REMOCON_BLUE = ITEMS.register("gear_remocon_blue",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "kaiser", "blank",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 5, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, true, false),
                    new MobEffectInstance(MobEffects.WATER_BREATHING, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                }
            }.isGlowing().addShiftForm(GEAR_BI_KAISER.get()).addToList(NEED_ITEM_BI_KAISER).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> GEAR_HELL_BROS = ITEMS.register("gear_hell_bros",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "hell_bros", "blank",
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.CYAN_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                }
            }.isGlowing().addNeedItemList(NEED_ITEM_HELL_BROS).setModelName("gear_engine").useBasicModel());

    public static final DeferredItem<Item> GEAR_ENGINE = ITEMS.register("gear_engine",
            () -> new RiderFormChangeItem(new Item.Properties(), "_engine", "hell_bros", "blank",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().addShiftForm(GEAR_HELL_BROS.get()).addToList(NEED_ITEM_HELL_BROS).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> GEAR_REMOCON = ITEMS.register("gear_remocon",
            () -> new RiderFormChangeItem(new Item.Properties(), "_remocon", "hell_bros", "blank",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.CYAN_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().addShiftForm(GEAR_HELL_BROS.get()).addToList(NEED_ITEM_HELL_BROS).addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> BUTTOBASOUL_FULL_BOTTLE = ITEMS.register("buttobasoul_full_bottle",
            () -> new BaseItem(new Item.Properties()).useBasicModel().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> GANBARIZING_FULL_BOTTLE = ITEMS.register("ganbarizing_full_bottle",
            () -> new BaseItem(new Item.Properties()).useBasicModel().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> KAMEN_RIDER_FULL_BOTTLE = ITEMS.register("kamen_rider_full_bottle",
            () -> new BaseItem(new Item.Properties()).useBasicModel().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> SUPER_SENTAI_FULL_BOTTLE = ITEMS.register("super_sentai_full_bottle",
            () -> new BaseItem(new Item.Properties()).useBasicModel().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> EX_AID_FULL_BOTTLE = ITEMS.register("ex_aid_full_bottle",
            () -> new BaseItem(new Item.Properties()).useBasicModel().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> GHOST_FULL_BOTTLE = ITEMS.register("ghost_full_bottle",
            () -> new BaseItem(new Item.Properties()).useBasicModel().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> DRIVE_FULL_BOTTLE = ITEMS.register("drive_full_bottle",
            () -> new BaseItem(new Item.Properties()).useBasicModel().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> GAIM_FULL_BOTTLE = ITEMS.register("gaim_full_bottle",
            () -> new BaseItem(new Item.Properties()).useBasicModel().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> WIZARD_FULL_BOTTLE = ITEMS.register("wizard_full_bottle",
            () -> new BaseItem(new Item.Properties()).useBasicModel().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> FOURZE_FULL_BOTTLE = ITEMS.register("fourze_full_bottle",
            () -> new BaseItem(new Item.Properties()).useBasicModel().addToList(BUILD_TAB_ITEM));

    public static final DeferredItem<Item> BUILD_PHONE = ITEMS.register("build_phone",
            () -> new SummonBikeItem(new Item.Properties(), MobsCore.MACEHINE_BUILDER)
                    .useBasicModel().addToList(BUILD_TAB_ITEM));


    public static final DeferredItem<Item> BUILD_HELMET = ITEMS.register("buildhead",
            () -> new RiderArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.HELMET, new Item.Properties()).addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));
    public static final DeferredItem<Item> BUILD_CHESTPLATE = ITEMS.register("buildtroso",
            () -> new RiderArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.CHESTPLATE, new Item.Properties()).addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));
    public static final DeferredItem<Item> BUILD_LEGGINGS = ITEMS.register("buildlegs",
            () -> new RiderArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.LEGGINGS, new Item.Properties()).addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));


    public static final DeferredItem<Item> BUILD_DRIVER = ITEMS.register("build_driver",
            () -> new BuildDriverItem(ArmorMaterials.DIAMOND, "build", RABBIT_FULL_BOTTLE, BUILD_HELMET, BUILD_CHESTPLATE, BUILD_LEGGINGS,
                    new Item.Properties()).addExtraBaseFormItems(TANK_FULL_BOTTLE, FULL_BOTTLE).addToList(BUILD_TAB_ITEM)
                    .addToList(DecadeRiderItems.NEO_DIEND_SUMMON_BELTS).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> BUILD_DRIVER_CROSS_Z = ITEMS.register("build_driver_cross_z",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "cross_z", DRAGON_FULL_BOTTLE, BUILD_HELMET, BUILD_CHESTPLATE, BUILD_LEGGINGS,
                    new Item.Properties().component(DataComponents.CONTAINER, ItemContainerContents.EMPTY)) {
                @Override
                public void openInventory(ServerPlayer player, InteractionHand hand, ItemStack itemstack) {
                    player.openMenu(new MenuProvider() {
                        @Override
                        public Component getDisplayName() {
                            return Component.translatable("fullbottle_holder.text");
                        }

                        @Override
                        public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
                            FriendlyByteBuf packetBuffer = new FriendlyByteBuf(Unpooled.buffer());
                            packetBuffer.writeBlockPos(player.blockPosition());
                            packetBuffer.writeByte(hand == InteractionHand.MAIN_HAND ? 0 : 1);
                            return new FullBottleHolderGuiMenu(id, inventory, packetBuffer, itemstack);
                        }
                    }, buf -> buf.writeBlockPos(player.blockPosition()));
                }
            }.hasInventoryGui().addToList(BUILD_TAB_ITEM).addToList(DecadeRiderItems.NEO_DIEND_SUMMON_BELTS)
                    .changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> BUILD_DRIVER_GREASE = ITEMS.register("build_driver_grease",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "grease_blizzard", NORTH_BLIZZARD_FULL_BOTTLE, BUILD_HELMET, BUILD_CHESTPLATE, BUILD_LEGGINGS,
                    new Item.Properties().rarity(Rarity.UNCOMMON).component(DataComponents.CONTAINER, ItemContainerContents.EMPTY)) {
                @Override
                public void openInventory(ServerPlayer player, InteractionHand hand, ItemStack itemstack) {
                    player.openMenu(new MenuProvider() {
                        @Override
                        public Component getDisplayName() {
                            return Component.translatable("fullbottle_holder.text");
                        }

                        @Override
                        public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
                            FriendlyByteBuf packetBuffer = new FriendlyByteBuf(Unpooled.buffer());
                            packetBuffer.writeBlockPos(player.blockPosition());
                            packetBuffer.writeByte(hand == InteractionHand.MAIN_HAND ? 0 : 1);
                            return new FullBottleHolderGuiMenu(id, inventory, packetBuffer, itemstack);
                        }
                    }, buf -> buf.writeBlockPos(player.blockPosition()));
                }
            }.hasInventoryGui().addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> BUILD_DRIVER_ROGUE = ITEMS.register("build_driver_rogue",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "prime_rogue", PRIME_ROGUE_FULL_BOTTLE, BUILD_HELMET, BUILD_CHESTPLATE, BUILD_LEGGINGS,
                    new Item.Properties().rarity(Rarity.UNCOMMON).component(DataComponents.CONTAINER, ItemContainerContents.EMPTY)) {
                @Override
                public void openInventory(ServerPlayer player, InteractionHand hand, ItemStack itemstack) {
                    player.openMenu(new MenuProvider() {
                        @Override
                        public Component getDisplayName() {
                            return Component.translatable("fullbottle_holder.text");
                        }

                        @Override
                        public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
                            FriendlyByteBuf packetBuffer = new FriendlyByteBuf(Unpooled.buffer());
                            packetBuffer.writeBlockPos(player.blockPosition());
                            packetBuffer.writeByte(hand == InteractionHand.MAIN_HAND ? 0 : 1);
                            return new FullBottleHolderGuiMenu(id, inventory, packetBuffer, itemstack);
                        }
                    }, buf -> buf.writeBlockPos(player.blockPosition()));
                }
            }.hasInventoryGui().hideBeltFormInfo().addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> BUILD_DRIVER_BLOOD = ITEMS.register("build_driver_blood",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "blood", BLACK_LOST_COBRA_FULL_BOTTLE, BUILD_HELMET, BUILD_CHESTPLATE, BUILD_LEGGINGS,
                    new Item.Properties().component(DataComponents.CONTAINER, ItemContainerContents.EMPTY)) {
                @Override
                public void openInventory(ServerPlayer player, InteractionHand hand, ItemStack itemstack) {
                    player.openMenu(new MenuProvider() {
                        @Override
                        public Component getDisplayName() {
                            return Component.translatable("fullbottle_holder.text");
                        }

                        @Override
                        public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
                            FriendlyByteBuf packetBuffer = new FriendlyByteBuf(Unpooled.buffer());
                            packetBuffer.writeBlockPos(player.blockPosition());
                            packetBuffer.writeByte(hand == InteractionHand.MAIN_HAND ? 0 : 1);
                            return new FullBottleHolderGuiMenu(id, inventory, packetBuffer, itemstack);
                        }
                    }, buf -> buf.writeBlockPos(player.blockPosition()));
                }
            }.hasInventoryGui().hideBeltFormInfo().addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> BUILD_DRIVER_KILLBUS = ITEMS.register("build_driver_killbus",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "killbus", KILLBUS_SPIDER_FULL_BOTTLE, BUILD_HELMET, BUILD_CHESTPLATE, BUILD_LEGGINGS,
                    new Item.Properties().component(DataComponents.CONTAINER, ItemContainerContents.EMPTY)) {
                @Override
                public void openInventory(ServerPlayer player, InteractionHand hand, ItemStack itemstack) {
                    player.openMenu(new MenuProvider() {
                        @Override
                        public Component getDisplayName() {
                            return Component.translatable("fullbottle_holder.text");
                        }

                        @Override
                        public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
                            FriendlyByteBuf packetBuffer = new FriendlyByteBuf(Unpooled.buffer());
                            packetBuffer.writeBlockPos(player.blockPosition());
                            packetBuffer.writeByte(hand == InteractionHand.MAIN_HAND ? 0 : 1);
                            return new FullBottleHolderGuiMenu(id, inventory, packetBuffer, itemstack);
                        }
                    }, buf -> buf.writeBlockPos(player.blockPosition()));
                }
            }.hasInventoryGui().hideBeltFormInfo().addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> BUILD_DRIVER_METAL = ITEMS.register("build_driver_metal",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "metal_build", METAL_TANK_TANK_FULL_BOTTLE, BUILD_HELMET, BUILD_CHESTPLATE, BUILD_LEGGINGS,
                    new Item.Properties().component(DataComponents.CONTAINER, ItemContainerContents.EMPTY)) {
                @Override
                public void openInventory(ServerPlayer player, InteractionHand hand, ItemStack itemstack) {
                    player.openMenu(new MenuProvider() {
                        @Override
                        public Component getDisplayName() {
                            return Component.translatable("fullbottle_holder.text");
                        }

                        @Override
                        public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
                            FriendlyByteBuf packetBuffer = new FriendlyByteBuf(Unpooled.buffer());
                            packetBuffer.writeBlockPos(player.blockPosition());
                            packetBuffer.writeByte(hand == InteractionHand.MAIN_HAND ? 0 : 1);
                            return new FullBottleHolderGuiMenu(id, inventory, packetBuffer, itemstack);
                        }
                    }, buf -> buf.writeBlockPos(player.blockPosition()));
                }
            }.hasInventoryGui().hideBeltFormInfo().addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> BUILD_DRIVER_PHANTOM = ITEMS.register("build_driver_phantom",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "phantom_build", METAL_FULL_BOTTLE, BUILD_HELMET, BUILD_CHESTPLATE, BUILD_LEGGINGS,
                    new Item.Properties().component(DataComponents.CONTAINER, ItemContainerContents.EMPTY)) {
                @Override
                public void openInventory(ServerPlayer player, InteractionHand hand, ItemStack itemstack) {
                    player.openMenu(new MenuProvider() {
                        @Override
                        public Component getDisplayName() {
                            return Component.translatable("fullbottle_holder.text");
                        }

                        @Override
                        public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
                            FriendlyByteBuf packetBuffer = new FriendlyByteBuf(Unpooled.buffer());
                            packetBuffer.writeBlockPos(player.blockPosition());
                            packetBuffer.writeByte(hand == InteractionHand.MAIN_HAND ? 0 : 1);
                            return new FullBottleHolderGuiMenu(id, inventory, packetBuffer, itemstack);
                        }
                    }, buf -> buf.writeBlockPos(player.blockPosition()));
                }
            }.hasInventoryGui().hideBeltFormInfo().addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> SCLASH_DRIVER = ITEMS.register("sclash_driver",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "cross_z_charge", DRAGON_SCLASH_JELLY, BUILD_HELMET, BUILD_CHESTPLATE, BUILD_LEGGINGS,
                    new Item.Properties().rarity(Rarity.UNCOMMON)).addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> SCLASH_DRIVER_GREASE = ITEMS.register("sclash_driver_grease",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "grease", ROBOT_SCLASH_JELLY, BUILD_HELMET, BUILD_CHESTPLATE, BUILD_LEGGINGS,
                    new Item.Properties()).hideBeltFormInfo().addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> SCLASH_DRIVER_ROGUE = ITEMS.register("sclash_driver_rogue",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "rogue", CROCODILE_CRACK_FULL_BOTTLE, BUILD_HELMET, BUILD_CHESTPLATE, BUILD_LEGGINGS,
                    new Item.Properties()).hideBeltFormInfo().addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> EVOL_DRIVER = ITEMS.register("evol_driver",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "evol", COBRA_EVOL_BOTTLE, BUILD_HELMET, BUILD_CHESTPLATE, BUILD_LEGGINGS,
                    new Item.Properties().rarity(Rarity.UNCOMMON)).addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> EVOL_DRIVER_MAD_ROGUE = ITEMS.register("evol_driver_mad_rogue",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "mad_rogue", MAD_ROGUE_BOTTLES, BUILD_HELMET, BUILD_CHESTPLATE, BUILD_LEGGINGS,
                    new Item.Properties()).hideBeltFormInfo().addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> TRANSTEAM_GUN_NIGHT_ROGUE = ITEMS.register("transteam_gun_night_rogue",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "night_rogue", LOST_BAT_FULL_BOTTLE, BUILD_HELMET, BUILD_CHESTPLATE, BUILD_LEGGINGS,
                    new Item.Properties()).hideBeltFormInfo().addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> TRANSTEAM_GUN_BLOOD_STALK = ITEMS.register("transteam_gun_blood_stalk",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "blood_stalk", LOST_COBRA_FULL_BOTTLE, BUILD_HELMET, BUILD_CHESTPLATE, BUILD_LEGGINGS
                    , new Item.Properties()).hideBeltFormInfo().addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> NEBULA_STEAM_GUN_KAISER = ITEMS.register("nebula_steam_gun_kaiser",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "kaiser", GEAR_REMOCON_BLUE, BUILD_HELMET, BUILD_CHESTPLATE, BUILD_LEGGINGS,
                    new Item.Properties()).addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> NEBULA_STEAM_GUN_HELL_BROS = ITEMS.register("nebula_steam_gun_hell_bros",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "hell_bros", GEAR_REMOCON, BUILD_HELMET, BUILD_CHESTPLATE, BUILD_LEGGINGS,
                    new Item.Properties()).addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> DRILL_CRUSHER = ITEMS.register("drill_crusher",
            () -> new BaseBlasterItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).IsSwordGun().addToList(BUILD_TAB_ITEM).addToList(DecadeRiderItems.NEO_DIEND_SUMMON_WEAPONS).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> HAWK_GATLINGER = ITEMS.register("hawk_gatlinger",
            () -> new BaseBlasterItem(Tiers.DIAMOND, 0, -2.4F, new Item.Properties()).addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> KOMA_NINPOUTOU = ITEMS.register("4koma_ninpoutou",
            () -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> KAIZOKU_HASSYAR = ITEMS.register("kaizoku_hassyar",
            () -> new BaseBlasterItem(Tiers.DIAMOND, 4, -2.4F, new Item.Properties()).addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> TWIN_BREAKER = ITEMS.register("twin_breaker",
            () -> new BaseBlasterItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties().rarity(Rarity.UNCOMMON)).IsSwordGun().addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> BEAT_CROSSER = ITEMS.register("beat_crosser",
            () -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).addToList(BUILD_TAB_ITEM).addToList(DecadeRiderItems.NEO_DIEND_SUMMON_WEAPONS).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> FULLBOTTLE_BUSTER = ITEMS.register("fullbottle_buster",
            () -> new BaseBlasterItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties().rarity(Rarity.UNCOMMON)).IsSwordGun().addToList(BUILD_TAB_ITEM).addToList(DecadeRiderItems.COMPLETE_21_WEAPONS).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> MAGMA_KNUCKLE = ITEMS.register("magma_knuckle",
            () -> new BaseSwordItem(Tiers.DIAMOND, 4, -2.4F, new Item.Properties().rarity(Rarity.UNCOMMON)).addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> BLIZZARD_KNUCKLE = ITEMS.register("blizzard_knuckle",
            () -> new BaseSwordItem(Tiers.DIAMOND, 4, -2.4F, new Item.Properties().rarity(Rarity.UNCOMMON)).addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> TRANSTEAM_GUN = ITEMS.register("transteam_gun",
            () -> new TransteamGunItem(Tiers.DIAMOND, 0, -2.4F, new Item.Properties()).addToList(BUILD_TAB_ITEM)
                    .changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> TRANSTEAM_GUN_RIFLE_MODE = ITEMS.register("transteam_gun_rifle",
            () -> new BaseBlasterItem(Tiers.DIAMOND, 4, -2.4F, new Item.Properties()).addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> STEAM_BLADE = ITEMS.register("steam_blade",
            () -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> NEBULASTEAM_GUN = ITEMS.register("nebulasteam_gun",
            () -> new NebulasteamGunItem(Tiers.DIAMOND, 0, -2.4F, new Item.Properties()).addToList(BUILD_TAB_ITEM)
                    .changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> NEBULASTEAM_GUN_RIFLE_MODE = ITEMS.register("nebulasteam_gun_rifle",
            () -> new BaseBlasterItem(Tiers.DIAMOND, 4, -2.4F, new Item.Properties()).addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));

    public static final DeferredItem<Item> NANBA_WALKING_STICK = ITEMS.register("nanba_walking_stick",
            () -> new BaseSwordItem(Tiers.DIAMOND, 1, -2.4F, new Item.Properties()).addToList(BUILD_TAB_ITEM).changeRepairItem(FULL_BOTTLE.get()));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}