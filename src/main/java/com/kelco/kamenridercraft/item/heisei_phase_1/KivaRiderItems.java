package com.kelco.kamenridercraft.item.heisei_phase_1;


import com.kelco.kamenridercraft.KamenRiderCraftCore;
import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;
import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.custom.general.HenshinLineRenderLayerInfo;
import com.kelco.kamenridercraft.effects.EffectCore;
import com.kelco.kamenridercraft.entity.mobs.MobsCore;
import com.kelco.kamenridercraft.item.base_items.*;
import com.kelco.kamenridercraft.item.heisei_phase_1.kiva.ArmMonsterStatueItem;
import com.kelco.kamenridercraft.item.heisei_phase_1.kiva.IxabeltItem;
import com.kelco.kamenridercraft.item.heisei_phase_1.kiva.KivatBeltItem;
import com.kelco.kamenridercraft.particle.ModParticles;
import com.kelco.kamenridercraft.util.AnimationUtil;
import com.kelco.kamenridercraft.world.inventory.FueslotGuiMenu;
import io.netty.buffer.Unpooled;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.List;

import static com.kelco.kamenridercraft.item.KRCCreativeTabs.KIVA_TAB_ITEM;

public class KivaRiderItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(KamenRiderCraftCore.MOD_ID);

    public static final DeferredItem<Item> KIVA_LOGO = ITEMS.register("kiva_logo",
            () -> new BaseBannerPatternItem(TagKey.create(Registries.BANNER_PATTERN, ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID, "pattern_item/kiva")), new Item.Properties()).addToList(KIVA_TAB_ITEM));

    public static final DeferredItem<Item> FUESTLE = ITEMS.register("fuestle",
            () -> new BaseItem(new Item.Properties()).addToList(KIVA_TAB_ITEM));

    public static final DeferredItem<Item> FAKE_FUESTLE = ITEMS.register("fuestlefake",
            () -> new BaseItem(new Item.Properties()).addToList(KIVA_TAB_ITEM));


    public static List<Item> NEED_ITEM_DOGABAKI = new ArrayList<>();


    public static final DeferredItem<Item> DOGABAKI = ITEMS.register("dogabaki",
            () -> new RiderFormChangeItem(new Item.Properties(), "_dogabaki", "kiva", "kivat_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.HUNGER, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 30d & !RiderDriverItem.isTransformingFromBlank(itemstack, player)) {
                        AnimationUtil.playPose(player, "gaim.henshin_standard_or_switch");
                    }
                    if (tick == 3d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.CHAIN_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                        ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 35, 0, 0, 0, 1);
                        ((ServerLevel) player.level()).sendParticles(ModParticles.GREEN_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 35, 0, 0, 0, 1);
                        ((ServerLevel) player.level()).sendParticles(ModParticles.PURPLE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 35, 0, 0, 0, 1);
                    }
                }

                public void SetTransformationUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot, double henshin_tick) {
                    if (slot == EquipmentSlot.HEAD && !RiderDriverItem.isTransformingFromBlank(itemStack, rider) && henshin_tick < 23 && RiderDriverItem.wasSlotChanged(itemStack, 1)) {
                        layerInfo.add(new HenshinLineRenderLayerInfo("kiva_chains", "kiva_dogga"));
                    }
                }
            }.setFormDelay(3).setSlotTwoAbility("kiva_kick", 1).IsBeltGlowing().isGlowing().addNeedItemList(NEED_ITEM_DOGABAKI));

    public static final DeferredItem<Item> WAKE_UP_FUESTLE = ITEMS.register("wakeupfuestle",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "kiva", "kivat_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 30d & RiderDriverItem.isTransformingFromBlank(itemstack, player)) {
                        AnimationUtil.playPose(player, "kiva.henshin");
                    }
                    if (tick == 3d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.GLASS_PARTICLES.get(), player.getX(), player.getY() + 1, player.getZ(), 100, 0, 0, 0, 1);
                    }
                }
            }.setFormDelay(3).setSlotTwoAbility("kiva_kick", 1).addShiftForm(DOGABAKI.get()).IsBeltGlowing().isGlowing().addToList(NEED_ITEM_DOGABAKI).addToList(KIVA_TAB_ITEM));

    public static final DeferredItem<Item> GARULU_FUESTLE = ITEMS.register("garulufuestle",
            () -> new RiderFormChangeItem(new Item.Properties(), "_garulu", "kiva", "kivat_belt_g",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 30d & !RiderDriverItem.isTransformingFromBlank(itemstack, player)) {
                        AnimationUtil.playPose(player, "gaim.henshin_standard_or_switch");
                    }
                    if (tick == 3d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.CHAIN_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                        ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                }

                public void SetTransformationUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot, double henshin_tick) {
                    if (slot == EquipmentSlot.HEAD && !RiderDriverItem.isTransformingFromBlank(itemStack, rider) && henshin_tick < 23 && RiderDriverItem.wasSlotChanged(itemStack, 1)) {
                        layerInfo.add(new HenshinLineRenderLayerInfo("kiva_chains", "kiva_garulu"));
                    }
                }
            }.setFormDelay(3).addShiftForm(DOGABAKI.get()).IsBeltGlowing().isGlowing().addToList(NEED_ITEM_DOGABAKI).addToList(KIVA_TAB_ITEM));

    public static final DeferredItem<Item> BASSHAA_FUESTLE = ITEMS.register("basshaafuestle",
            () -> new RiderFormChangeItem(new Item.Properties(), "_basshaa", "kiva", "kivat_belt_b",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 30d & !RiderDriverItem.isTransformingFromBlank(itemstack, player)) {
                        AnimationUtil.playPose(player, "gaim.henshin_standard_or_switch");
                    }
                    if (tick == 3d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.CHAIN_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                        ((ServerLevel) player.level()).sendParticles(ModParticles.GREEN_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                }

                public void SetTransformationUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot, double henshin_tick) {
                    if (slot == EquipmentSlot.HEAD && !RiderDriverItem.isTransformingFromBlank(itemStack, rider) && henshin_tick < 23 && RiderDriverItem.wasSlotChanged(itemStack, 1)) {
                        layerInfo.add(new HenshinLineRenderLayerInfo("kiva_chains", "kiva_basshaa"));
                    }
                }
            }.setFormDelay(3).addShiftForm(DOGABAKI.get()).IsBeltGlowing().isGlowing().addToList(NEED_ITEM_DOGABAKI).addToList(KIVA_TAB_ITEM));

    public static final DeferredItem<Item> DOGGA_FUESTLE = ITEMS.register("doggafuestle",
            () -> new RiderFormChangeItem(new Item.Properties(), "_dogga", "kiva", "kivat_belt_d",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 30d & !RiderDriverItem.isTransformingFromBlank(itemstack, player)) {
                        AnimationUtil.playPose(player, "gaim.henshin_standard_or_switch");
                    }
                    if (tick == 3d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.CHAIN_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                        ((ServerLevel) player.level()).sendParticles(ModParticles.PURPLE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                }

                public void SetTransformationUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot, double henshin_tick) {
                    if (slot == EquipmentSlot.HEAD && !RiderDriverItem.isTransformingFromBlank(itemStack, rider) && henshin_tick < 23 && RiderDriverItem.wasSlotChanged(itemStack, 1)) {
                        layerInfo.add(new HenshinLineRenderLayerInfo("kiva_chains", "kiva_dogga"));
                    }
                }
            }.setFormDelay(3).addShiftForm(DOGABAKI.get()).IsBeltGlowing().isGlowing().addToList(NEED_ITEM_DOGABAKI).addToList(KIVA_TAB_ITEM));

    public static final DeferredItem<Item> DOGABAKI_EMPEROR = ITEMS.register("dogabaki_emperor",
            () -> new RiderFormChangeItem(new Item.Properties(), "_dogabaki_emperor", "kiva", "kivat_belt_e",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 4, true, false),
                    new MobEffectInstance(MobEffects.REGENERATION, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.HUNGER, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_BAT_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.CHAIN_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 35, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GREEN_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 35, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.PURPLE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 35, 0, 0, 0, 1);
                }
            }.IsBeltGlowing().isGlowing().hasCape().addNeedItem(WAKE_UP_FUESTLE.get()).addNeedItem(GARULU_FUESTLE.get()).addNeedItem(BASSHAA_FUESTLE.get()).addNeedItem(DOGGA_FUESTLE.get()));

    public static final DeferredItem<Item> DORAN_FUESTLE = ITEMS.register("doranfuestle",
            () -> new BaseItem(new Item.Properties()).addToList(KIVA_TAB_ITEM).useBasicModel());

    public static final DeferredItem<Item> BUROON_FUESTLE = ITEMS.register("buroonfuestle",
            () -> new BaseItem(new Item.Properties()).addToList(KIVA_TAB_ITEM).useBasicModel());

    public static final DeferredItem<Item> TATSULOT = ITEMS.register("tatsulot",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.RARE), "_emperor", "kiva", "kivat_belt_e",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.REGENERATION, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_BAT_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 200, 0, 0, 0, 1);
                }
            }.IsBeltGlowing().isGlowing().hasCape().addShiftForm(DOGABAKI_EMPEROR.get()).addToList(KIVA_TAB_ITEM));


    public static final DeferredItem<Item> KIVATTE_FUESTLE = ITEMS.register("kiva_says_fuestle",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.RARE), "_red_emperor", "kiva", "kivat_belt_r",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.REGENERATION, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_BAT_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 200, 0, 0, 0, 1);
                }
            }.hasCape().IsBeltGlowing().isGlowing().changeModel("kiva_emperor.geo.json").addNeedItem(TATSULOT.get()).addToList(KIVA_TAB_ITEM));


    public static final DeferredItem<Item> KNUCKLE_FUESTLE_BURST = ITEMS.register("knucklefuestle_burst",
            () -> new RiderFormChangeItem(new Item.Properties(), "_burst", "ixa", "ixa_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 200, 0, 0, 0, 1);
                }
            }.isGlowing()
    );

    public static final DeferredItem<Item> KNUCKLE_FUESTLE = ITEMS.register("knucklefuestle",
            () -> new RiderFormChangeItem(new Item.Properties(), "_save", "ixa", "ixa_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 200, 0, 0, 0, 1);
                }
            }.addSwitchForm(KNUCKLE_FUESTLE_BURST.get()).addToList(KIVA_TAB_ITEM));

    public static final DeferredItem<Item> CALIBUR_FUESTLE = ITEMS.register("caliburfuestle",
            () -> new BaseItem(new Item.Properties()).addToList(KIVA_TAB_ITEM));

    public static final DeferredItem<Item> FAKE_GARULU_FUESTLE = ITEMS.register("fakegarulufuestle",
            () -> new BaseItem(new Item.Properties()).addToList(KIVA_TAB_ITEM).useBasicModel());

    public static final DeferredItem<Item> FAKE_BASSHAA_FUESTLE = ITEMS.register("fakebasshaafuestle",
            () -> new BaseItem(new Item.Properties()).addToList(KIVA_TAB_ITEM).useBasicModel());

    public static final DeferredItem<Item> FAKE_DOGGA_FUESTLE = ITEMS.register("fakedoggafuestle",
            () -> new BaseItem(new Item.Properties()).addToList(KIVA_TAB_ITEM).useBasicModel());

    public static final DeferredItem<Item> RISER_FUESTLE = ITEMS.register("risingfuestle",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON), "_rising", "ixa", "ixa_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.DARK_BLUE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 200, 0, 0, 0, 1);
                }
            }.isGlowing().addToList(KIVA_TAB_ITEM));


    public static final DeferredItem<Item> WAKE_UP_FUESTLE_SAGA = ITEMS.register("sagafuestle",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "saga", "sagarc_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GLASS_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 200, 0, 0, 0, 1);
                }
            }.isGlowing().addToList(KIVA_TAB_ITEM));


    public static final DeferredItem<Item> WAKE_UP_FUESTLE_DARK_KIVA = ITEMS.register("darkwakeupfuestle",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "dark_kiva", "dark_kivat_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.REGENERATION, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GLASS_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 200, 0, 0, 0, 1);
                }
            }.hasCape().IsBeltGlowing().isGlowing().addToList(KIVA_TAB_ITEM));


    public static final DeferredItem<Item> WAKE_UP_FUESTLE_NEW_KIVA = ITEMS.register("newwakeupfuestle",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "new_kiva", "new_kivat_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GLASS_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 200, 0, 0, 0, 1);
                }
            }.IsBeltGlowing().isGlowing().changeRiderName("kiva").addToList(KIVA_TAB_ITEM));

    public static final DeferredItem<Item> FLIGHT_STYLE_FUESTLE = ITEMS.register("flight_style_fuestle",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.RARE), "_flight_style", "kiva", "kivat_belt_e",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false),
                    new MobEffectInstance(EffectCore.GLIDE, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_BAT_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 200, 0, 0, 0, 1);
                }
            }.setModifiedPosition("flight_style.modifier")
                    .setModifiedPositionLayer("position_1")
                    .setModifiedPositionConditions("on_ground")
                    .setGlidingPosition("flight_style.gliding")
                    .setSlotOneAbility("flight_boost", 1)
                    .isGlowing().IsBeltGlowing().addNeedForm(TATSULOT.get()).useBasicModel().setModelName("keyfuestle"));


    public static final DeferredItem<Item> WAKE_UP_FUESTLE_ARC = ITEMS.register("keyfuestle_arc",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON), "", "arc", "arc_kivat_belt",
                    new MobEffectInstance(EffectCore.BIG, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GLASS_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 200, 0, 0, 0, 1);
                }
            }.addAlternative(FLIGHT_STYLE_FUESTLE.get()).IsBeltGlowing().isGlowing()
    );


    public static final DeferredItem<Item> WAKE_UP_FUESTLE_ARC_LEGEND = ITEMS.register("keyfuestle_arc_legend",
            () -> new RiderFormChangeItem(new Item.Properties(), "_legend", "arc", "arc_kivat_belt_mecha",
                    new MobEffectInstance(EffectCore.BIG, 40, 1, true, false),
                    new MobEffectInstance(EffectCore.FLYING, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 0, true, false))
                    .IsBeltGlowing().isGlowing());

    public static final DeferredItem<Item> WAKE_UP_FUESTLE_REY_WA = ITEMS.register("keyfuestle_rey",
            () -> new RiderFormChangeItem(new Item.Properties(), "_wake_up", "rey", "rey_kivat_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GLASS_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 200, 0, 0, 0, 1);
                }
            }.canSnowWalk().IsBeltGlowing().isGlowing());

    public static final DeferredItem<Item> WAKE_UP_FUESTLE_REY = ITEMS.register("keyfuestle",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "rey", "rey_kivat_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GLASS_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 200, 0, 0, 0, 1);
                }
            }.canSnowWalk().IsBeltGlowing().isGlowing().addSwitchForm(WAKE_UP_FUESTLE_REY_WA.get()).addAlternative(WAKE_UP_FUESTLE_ARC.get()).addToList(KIVA_TAB_ITEM));


    public static final DeferredItem<Item> WAKE_UP_FUESTLE_KIVALA_P = ITEMS.register("kivalafuestle_p",
            () -> new RiderFormChangeItem(new Item.Properties(), "_p", "kivala", "kivala_belt_p",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GLASS_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 200, 0, 0, 0, 1);
                }
            }.IsBeltGlowing().isGlowing().changeModel("kivala.geo.json"));


    public static final DeferredItem<Item> WAKE_UP_FUESTLE_KIVALA = ITEMS.register("kivalafuestle",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "kivala", "kivala_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GLASS_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 200, 0, 0, 0, 1);
                }
            }.IsBeltGlowing().isGlowing().addSwitchForm(WAKE_UP_FUESTLE_KIVALA_P.get()).addToList(KIVA_TAB_ITEM));


    public static final DeferredItem<Item> MOOSE_FANGIRE_CORE = ITEMS.register("moose_fangire",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "moose_fangire", "blank",
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GLASS_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 200, 0, 0, 0, 1);
                }
            }.useBasicModel().setModelName("moose_fangire_belt"));

    public static final DeferredItem<Item> KIVAHELMET = ITEMS.register("kivahead",
            () -> new RiderArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.HELMET, new Item.Properties()).addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));
    public static final DeferredItem<Item> KIVACHESTPLATE = ITEMS.register("kivatroso",
            () -> new RiderArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.CHESTPLATE, new Item.Properties()).addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));
    public static final DeferredItem<Item> KIVALEGGINGS = ITEMS.register("kivalegs",
            () -> new RiderArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.LEGGINGS, new Item.Properties()).addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));

    public static final DeferredItem<Item> KIVAT_BELT = ITEMS.register("kivadriver",
            () -> new KivatBeltItem(ArmorMaterials.DIAMOND, "kiva", WAKE_UP_FUESTLE, KIVAHELMET, KIVACHESTPLATE, KIVALEGGINGS, new Item.Properties().component(DataComponents.CONTAINER, ItemContainerContents.EMPTY)) {
                @Override
                public void openInventory(ServerPlayer player, InteractionHand hand, ItemStack itemstack) {
                    player.openMenu(new MenuProvider() {
                        @Override
                        public Component getDisplayName() {
                            return Component.translatable("fueslot_gui.text");
                        }

                        @Override
                        public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
                            FriendlyByteBuf packetBuffer = new FriendlyByteBuf(Unpooled.buffer());
                            packetBuffer.writeBlockPos(player.blockPosition());
                            packetBuffer.writeByte(hand == InteractionHand.MAIN_HAND ? 0 : 1);
                            return new FueslotGuiMenu(id, inventory, packetBuffer, itemstack);
                        }
                    });
                }
            }.hasInventoryGui().addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));

    public static final DeferredItem<Item> IXA_BELT = ITEMS.register("ixa_belt",
            () -> new IxabeltItem(ArmorMaterials.DIAMOND, "ixa", KNUCKLE_FUESTLE, KIVAHELMET, KIVACHESTPLATE, KIVALEGGINGS, new Item.Properties().component(DataComponents.CONTAINER, ItemContainerContents.EMPTY)) {
                @Override
                public void openInventory(ServerPlayer player, InteractionHand hand, ItemStack itemstack) {
                    player.openMenu(new MenuProvider() {
                        @Override
                        public Component getDisplayName() {
                            return Component.translatable("fueslot_gui.text");
                        }

                        @Override
                        public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
                            FriendlyByteBuf packetBuffer = new FriendlyByteBuf(Unpooled.buffer());
                            packetBuffer.writeBlockPos(player.blockPosition());
                            packetBuffer.writeByte(hand == InteractionHand.MAIN_HAND ? 0 : 1);
                            return new FueslotGuiMenu(id, inventory, packetBuffer, itemstack);
                        }
                    }, buf -> {
                        buf.writeBlockPos(player.blockPosition());
                        buf.writeByte(hand == InteractionHand.MAIN_HAND ? 0 : 1);
                    });
                }
            }.hasInventoryGui().addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));

    public static final DeferredItem<Item> PROTO_IXA_BELT = ITEMS.register("proto_ixa_belt",
            () -> new IxabeltItem(ArmorMaterials.DIAMOND, "proto_ixa", KNUCKLE_FUESTLE, KIVAHELMET, KIVACHESTPLATE, KIVALEGGINGS, new Item.Properties().component(DataComponents.CONTAINER, ItemContainerContents.EMPTY)) {
                @Override
                public void openInventory(ServerPlayer player, InteractionHand hand, ItemStack itemstack) {
                    player.openMenu(new MenuProvider() {
                        @Override
                        public Component getDisplayName() {
                            return Component.translatable("fueslot_gui.text");
                        }

                        @Override
                        public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
                            FriendlyByteBuf packetBuffer = new FriendlyByteBuf(Unpooled.buffer());
                            packetBuffer.writeBlockPos(player.blockPosition());
                            packetBuffer.writeByte(hand == InteractionHand.MAIN_HAND ? 0 : 1);
                            return new FueslotGuiMenu(id, inventory, packetBuffer, itemstack);
                        }
                    }, buf -> {
                        buf.writeBlockPos(player.blockPosition());
                        buf.writeByte(hand == InteractionHand.MAIN_HAND ? 0 : 1);
                    });
                }
            }.hasInventoryGui().hideBeltFormInfo().addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));

    public static final DeferredItem<Item> PROTO_IXA_BELT_FIRST = ITEMS.register("proto_ixa_belt_first",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "ixa_first", KNUCKLE_FUESTLE, KIVAHELMET, KIVACHESTPLATE, KIVALEGGINGS, new Item.Properties().component(DataComponents.CONTAINER, ItemContainerContents.EMPTY))
                    .hasInventoryGui().overrideBeltText("ixa_buckle").hideBeltFormInfo().addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));


    public static final DeferredItem<Item> SAGARC_BELT = ITEMS.register("sagarc_belt",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "saga", WAKE_UP_FUESTLE_SAGA, KIVAHELMET, KIVACHESTPLATE, KIVALEGGINGS, new Item.Properties()).hideBeltFormInfo().addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));

    public static final DeferredItem<Item> DARK_KIVAT_BELT = ITEMS.register("darkkivadriver",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "dark_kiva", WAKE_UP_FUESTLE_DARK_KIVA, KIVAHELMET, KIVACHESTPLATE, KIVALEGGINGS, new Item.Properties().component(DataComponents.CONTAINER, ItemContainerContents.EMPTY)) {
                @Override
                public void openInventory(ServerPlayer player, InteractionHand hand, ItemStack itemstack) {
                    player.openMenu(new MenuProvider() {
                        @Override
                        public Component getDisplayName() {
                            return Component.translatable("fueslot_gui.text");
                        }

                        @Override
                        public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
                            FriendlyByteBuf packetBuffer = new FriendlyByteBuf(Unpooled.buffer());
                            packetBuffer.writeBlockPos(player.blockPosition());
                            packetBuffer.writeByte(hand == InteractionHand.MAIN_HAND ? 0 : 1);
                            return new FueslotGuiMenu(id, inventory, packetBuffer, itemstack);
                        }
                    }, buf -> {
                        buf.writeBlockPos(player.blockPosition());
                        buf.writeByte(hand == InteractionHand.MAIN_HAND ? 0 : 1);
                    });
                }
            }.hasInventoryGui().hideBeltFormInfo().addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));

    public static final DeferredItem<Item> NEW_KIVAT_BELT = ITEMS.register("newkivadriver",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "new_kiva", WAKE_UP_FUESTLE_NEW_KIVA, KIVAHELMET, KIVACHESTPLATE, KIVALEGGINGS, new Item.Properties().component(DataComponents.CONTAINER, ItemContainerContents.EMPTY)) {
                @Override
                public void openInventory(ServerPlayer player, InteractionHand hand, ItemStack itemstack) {
                    player.openMenu(new MenuProvider() {
                        @Override
                        public Component getDisplayName() {
                            return Component.translatable("fueslot_gui.text");
                        }

                        @Override
                        public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
                            FriendlyByteBuf packetBuffer = new FriendlyByteBuf(Unpooled.buffer());
                            packetBuffer.writeBlockPos(player.blockPosition());
                            packetBuffer.writeByte(hand == InteractionHand.MAIN_HAND ? 0 : 1);
                            return new FueslotGuiMenu(id, inventory, packetBuffer, itemstack);
                        }
                    }, buf -> {
                        buf.writeBlockPos(player.blockPosition());
                        buf.writeByte(hand == InteractionHand.MAIN_HAND ? 0 : 1);
                    });
                }
            }.hasInventoryGui().hideBeltFormInfo().addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));

    public static final DeferredItem<Item> REY_KIVAT_BELT = ITEMS.register("reydriver",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "rey", WAKE_UP_FUESTLE_REY, KIVAHELMET, KIVACHESTPLATE, KIVALEGGINGS, new Item.Properties()).addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));

    public static final DeferredItem<Item> ARC_KIVAT_BELT = ITEMS.register("arcdriver",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "arc", WAKE_UP_FUESTLE_ARC, KIVAHELMET, KIVACHESTPLATE, KIVALEGGINGS, new Item.Properties()) {
                @Override
                public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
                    super.inventoryTick(stack, level, entity, slotId, isSelected);
                    if (entity instanceof Player player) {
                        ResourceKey<Level> MOON = ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse("kamenridercraft:moon"));
                        if (getFormItem(stack, 1) == WAKE_UP_FUESTLE_ARC.get() & level.dimension() == MOON) {
                            RiderFormChangeItem alternativeItem_form_change = (RiderFormChangeItem) WAKE_UP_FUESTLE_ARC_LEGEND.get();
                            alternativeItem_form_change.use(level, player, InteractionHand.MAIN_HAND);
                        }
                    }
                }
            }.addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));

    public static final DeferredItem<Item> KIVALA_BELT = ITEMS.register("kivaladriver",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "kivala", WAKE_UP_FUESTLE_KIVALA, KIVAHELMET, KIVACHESTPLATE, KIVALEGGINGS, new Item.Properties()).hideBeltFormInfo().addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));
    public static final DeferredItem<Item> MOOSE_FANGIRE_BELT = ITEMS.register("moose_fangire_belt",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "moose_fangire", MOOSE_FANGIRE_CORE, KIVAHELMET, KIVACHESTPLATE, KIVALEGGINGS, new Item.Properties()).hideBeltFormInfo().addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));


    public static final DeferredItem<Item> GARULU_SABER = ITEMS.register("garulu_saber",
            () -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));

    public static final DeferredItem<Item> BASSHAA_MAGNUM = ITEMS.register("basshaamagnum",
            () -> new BaseBlasterItem(Tiers.DIAMOND, 3, -2.4F, new Item.Properties()).addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));

    public static final DeferredItem<Item> DOGGA_HAMMER = ITEMS.register("dogga_hammer",
            () -> new BaseSwordItem(Tiers.DIAMOND, 7, -2.4F, new Item.Properties()).addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));

    public static final DeferredItem<Item> GARULU_SABER_TATSULOT = ITEMS.register("garulu_saber_tatsulot",
            () -> new BaseSwordItem(Tiers.DIAMOND, 7, -2.4F, new Item.Properties().rarity(Rarity.UNCOMMON)).addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));

    public static final DeferredItem<Item> BASSHAA_MAGNUM_TATSULOT = ITEMS.register("basshaa_magnum_tatsulot",
            () -> new BaseBlasterItem(Tiers.DIAMOND, 6, -2.4F, new Item.Properties().rarity(Rarity.UNCOMMON)).addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));

    public static final DeferredItem<Item> DOGGA_HAMMER_TATSULOT = ITEMS.register("dogga_hammer_tatsulot",
            () -> new BaseSwordItem(Tiers.DIAMOND, 9, -2.4F, new Item.Properties().rarity(Rarity.UNCOMMON)).addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));

    public static final DeferredItem<Item> ZANVAT_SWORD = ITEMS.register("zanbatsword",
            () -> new BaseSwordItem(Tiers.DIAMOND, 9, -2.4F, new Item.Properties().rarity(Rarity.UNCOMMON)).addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));

    public static final DeferredItem<Item> ZANVAT_SWORD_PAST = ITEMS.register("zanbatsword_core",
            () -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));

    public static final DeferredItem<Item> IXA_KNUCKLE = ITEMS.register("ixa_knuckle",
            () -> new BaseSwordItem(Tiers.DIAMOND, 3, -2.4F, new Item.Properties()).addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));

    public static final DeferredItem<Item> IXA_CALIBER = ITEMS.register("ixa_caliber",
            () -> new BaseBlasterItem(Tiers.DIAMOND, 9, -2.4F, new Item.Properties()).IsSwordGun().addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));

    public static final DeferredItem<Item> IXA_RISER = ITEMS.register("ixariser",
            () -> new BaseBlasterItem(Tiers.DIAMOND, 4, -2.4F, new Item.Properties().rarity(Rarity.UNCOMMON)).addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));

    public static final DeferredItem<Item> JACORDER = ITEMS.register("jacorder",
            () -> new BaseSwordItem(Tiers.DIAMOND, 6, -2.4F, new Item.Properties()).addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));

    public static final DeferredItem<Item> ARC_TRIDENT = ITEMS.register("arc_trident",
            () -> new BaseSwordItem(Tiers.DIAMOND, 8, -2.4F, new Item.Properties()).addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));

    public static final DeferredItem<Item> KIVALA_SABER = ITEMS.register("kivala_saber",
            () -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));

    public static final DeferredItem<Item> FANGIRE_SLAYER = ITEMS.register("fangire_slayer",
            () -> new BaseSwordItem(Tiers.DIAMOND, 3, -2.4F, new Item.Properties()).addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));

    public static final DeferredItem<Item> FANGIRE_BUSTER = ITEMS.register("fangire_buster",
            () -> new BaseBlasterItem(Tiers.DIAMOND, 2, -2.4F, new Item.Properties()).addToList(KIVA_TAB_ITEM).changeRepairItem(FUESTLE.get()));

    public static final DeferredItem<Item> BLOODY_ROSE = ITEMS.register("bloody_rose",
            () -> new BaseItem(new Item.Properties()).useBasicModel().addToList(KIVA_TAB_ITEM));

    public static final DeferredItem<Item> GARULU_STATUE = ITEMS.register("garulu_statue",
            () -> new ArmMonsterStatueItem(new Item.Properties(), MobsCore.GARULU).addToList(KIVA_TAB_ITEM).useBasicModel());

    public static final DeferredItem<Item> BASSHAA_STATUE = ITEMS.register("basshaa_statue",
            () -> new ArmMonsterStatueItem(new Item.Properties(), MobsCore.BASSHAA).addToList(KIVA_TAB_ITEM).useBasicModel());

    public static final DeferredItem<Item> DOGGA_STATUE = ITEMS.register("dogga_statue",
            () -> new ArmMonsterStatueItem(new Item.Properties(), MobsCore.DOGGA).addToList(KIVA_TAB_ITEM).useBasicModel());

    public static final DeferredItem<Item> KIVAT_THE_BAT_3RD = ITEMS.register("kivat_the_bat_3rd",
            () -> new BaseItem(new Item.Properties()).useBasicModel());

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}