package com.kelco.kamenridercraft.item.extra_riders;

import com.kelco.kamenridercraft.KamenRiderCraftCore;
import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;
import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.custom.general.MiniRenderLayerInfo;
import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.custom.heisei_phase_2.gaim.SicSuikaArmsRenderLayerInfo;
import com.kelco.kamenridercraft.effects.EffectCore;
import com.kelco.kamenridercraft.item.base_items.BaseItem;
import com.kelco.kamenridercraft.item.base_items.RiderDriverItem;
import com.kelco.kamenridercraft.item.base_items.RiderFormChangeItem;
import com.kelco.kamenridercraft.item.heisei_phase_1.KuugaRiderItems;
import com.kelco.kamenridercraft.item.heisei_phase_1.hibiki.OniFormChangeItem;
import com.kelco.kamenridercraft.item.heisei_phase_2.GaimRiderItems;
import com.kelco.kamenridercraft.particle.ModParticles;
import com.kelco.kamenridercraft.world.attribute.KRCAttributes;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;

import static com.kelco.kamenridercraft.item.KRCCreativeTabs.ZX_TAB_ITEM;
import static com.kelco.kamenridercraft.item.heisei_phase_1.BladeRiderItems.*;

public class CrossSeriesRiderItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(KamenRiderCraftCore.MOD_ID);

    public static final DeferredItem<Item> KAMEN_RIDER_SPIRITS_MANGA = ITEMS.register("kamen_rider_spirits_manga",
            () -> new BaseItem(new Item.Properties()).addToList(ZX_TAB_ITEM));

    public static final DeferredItem<Item> SIC_KUROKAGE_TOOPERS_SUIKA_CORE = ITEMS.register("sic_suika_core",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "kurokage_troopers", "blank",
                    new MobEffectInstance(MobEffects.SATURATION, 40, 0, true, false),
                    new MobEffectInstance(EffectCore.BIG, 40, 0, true, false)) {
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (!RiderDriverItem.isTransformingFromBlank(itemStack, rider) || RiderDriverItem.isTransformingFromBlank(itemStack, rider) && rider.getAttribute(KRCAttributes.IS_TRANSFORMING).getBaseValue() < 10) {
                        if (slot == EquipmentSlot.HEAD) {
                            layerInfo.add(new SicSuikaArmsRenderLayerInfo("sic_suika_arms_yoroi_mode", "sic_suika_arms_yoroi_mode"));
                            layerInfo.add(new MiniRenderLayerInfo(((RiderDriverItem) itemStack.getItem()).riderName, ((RiderDriverItem) itemStack.getItem()).riderName));
                        } else if (slot == EquipmentSlot.FEET) {
                            layerInfo.add(new MiniRenderLayerInfo("belts/sengoku_driver_belt_" + ((RiderDriverItem) itemStack.getItem()).riderName, null));
                            layerInfo.add(new MiniRenderLayerInfo("belts/parts/sengoku_driver_suika_arms", null));
                        }
                    }
                }
            }.changeSlot(2).addNeedForm(GaimRiderItems.SUIKA_LOCKSEED.asItem()).setFormDelay(10).setModelName("gaim_logo").useBasicModel());


    public static final DeferredItem<Item> SIC_KUROKAGE_TOOPERS_CORE = ITEMS.register("sic_kurokage_troopers_core",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "kurokage_troopers", "sengoku_driver_belt_kurokage_troopers",
                    new MobEffectInstance(MobEffects.SATURATION, 40, 0, true, false)) {
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (slot == EquipmentSlot.HEAD && !RiderDriverItem.isTransforming(rider)) {
                        layerInfo.add(new RenderLayerInfo("part/kurokage_bata", "part/kachidoki_bata_r"));
                        layerInfo.add(new RenderLayerInfo("part/sic_kurokage_hat", "part/sic_kurokage_hat"));
                    }
                }
            }.changeSlot(2).addAlternative(SIC_KUROKAGE_TOOPERS_SUIKA_CORE.get()).addIncompatibleForm(GaimRiderItems.SUIKA_LOCKSEED.asItem()).setFormDelay(10).setModelName("gaim_logo").useBasicModel());


    public static final DeferredItem<Item> GREEN_KING_STONE_ARTIST = ITEMS.register("green_king_stone_artist",
            () -> new RiderFormChangeItem(new Item.Properties(), "_artist", "shadow_moon", "shadow_charger_belt_artist",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false)
                    , new MobEffectInstance(MobEffects.DIG_SPEED, 40, 0, true, false)
                    , new MobEffectInstance(EffectCore.DARK_AURA, 40, 0, true, false)
                    , new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.DARK_RED_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 50, 0, 0, 0, 1);
                }
            }.hasSD().addAlternative(SIC_KUROKAGE_TOOPERS_CORE.get()).isGlowing().hasCape().useBasicModel().setModelName("green_king_stone"));


    public static final DeferredItem<Item> TYPHOON_CORE_ARTIST = ITEMS.register("typhoon_core_artist",
            () -> new RiderFormChangeItem(new Item.Properties(), "_artist", "ichigo", "typhoon_belt_artist",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false), new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false)
                    , new MobEffectInstance(MobEffects.JUMP, 40, 2, true, false)).addAlternative(GREEN_KING_STONE_ARTIST.get()).isGlowing());

    public static final DeferredItem<Item> DOUBLE_TYPHOON_CORE_ARTIST = ITEMS.register("double_typhoon_core_artist",
            () -> new RiderFormChangeItem(new Item.Properties(), "_artist", "v3", "double_typhoon_belt_artist",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false)
                    , new MobEffectInstance(MobEffects.JUMP, 40, 2, true, false)
                    , new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false))
                    .isGlowing().addAlternative(TYPHOON_CORE_ARTIST.get()));

    public static final DeferredItem<Item> RIDERMAN_BELT_CORE_ARTIST = ITEMS.register("riderman_belt_core_artist",
            () -> new RiderFormChangeItem(new Item.Properties(), "_artist", "riderman", "riderman_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false)
                    , new MobEffectInstance(MobEffects.REGENERATION, 200, 0, true, false)
                    , new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2, true, false))
                    .isGlowing().setShowFace().addAlternative(DOUBLE_TYPHOON_CORE_ARTIST.get()));

    public static final DeferredItem<Item> CONDORER_WHEEL_PRE_AMAZON = ITEMS.register("condorer_wheel_pre_amazon",
            () -> new RiderFormChangeItem(new Item.Properties(), "_pre", "amazon", "condorer_belt",
                    new MobEffectInstance(MobEffects.WEAKNESS, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false))
                    .changeModel("amazon.geo.json").isGlowing().addAlternative(RIDERMAN_BELT_CORE_ARTIST.get()));

    public static final DeferredItem<Item> ELECTRER_CORE_ARTIST = ITEMS.register("electrer_core_artist",
            () -> new RiderFormChangeItem(new Item.Properties(), "_artist", "stronger", "electrer_belt_artist",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false)
                    , new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 1, true, false)
                    , new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false)
                    , new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false))
                    .changeModel("stronger.geo.json").hasCape().isGlowing().addAlternative(CONDORER_WHEEL_PRE_AMAZON.get()));

    public static final DeferredItem<Item> TACKLE_CORE_ARTIST = ITEMS.register("tackle_core_artist",
            () -> new RiderFormChangeItem(new Item.Properties(), "_artist", "tackle", "tackle_belt_artist",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false)
                    , new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 1, true, false)
                    , new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false)
                    , new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false))
                    .changeModel("tackle.geo.json").hasCape().isGlowing().setShowUnder().addAlternative(ELECTRER_CORE_ARTIST.get()));

    public static final DeferredItem<Item> EVOLUTION_GIRAFFA_SIC = ITEMS.register("evolution_giraffa_sic",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON), "_king_sic", "garren", "garren_buckle_king_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 0, true, false),
                    new MobEffectInstance(EffectCore.FLYING, 40, 4, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 300, 0, 0, 0, 1);
                }
            }.isGlowing().isGold().addNeedForm(EVOLUTION_GIRAFFA.get()).addNeedItem(ROUZE_ABSORBER.get()).hasCape().hasFlyingWings("garren_king_sic_wing.geo.json").addNeedItem(ABSORB_SERPENT.get()).addAlternative(TACKLE_CORE_ARTIST.get()));

    public static final DeferredItem<Item> HENSHIN_ONSA_GOUKI_SIC = ITEMS.register("henshin_onsa_gouki_sic",
            () -> new OniFormChangeItem(new Item.Properties(), "_sic", "gouki", "goukidriver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.changeModel("gouki.geo.json").changeBeltModel("geo/belts/hibiki_belt.geo.json").isGlowing().addAlternative(EVOLUTION_GIRAFFA_SIC.get()));

    public static final DeferredItem<Item> HENSHIN_ONIBUE_TOKI_SIC = ITEMS.register("henshin_onibue_toki_sic",
            () -> new OniFormChangeItem(new Item.Properties(), "_sic", "touki", "tokidriver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ParticleTypes.GUST_EMITTER_SMALL,
                            player.getX(), player.getY() + 1,
                            player.getZ(), 25, 0, 0, 0, 0.1);
                }
            }.changeModel("touki.geo.json").changeBeltModel("geo/belts/ibuki_belt.geo.json").isGlowing().addAlternative(HENSHIN_ONSA_GOUKI_SIC.get()));

    public static final DeferredItem<Item> HENSHIN_ONIBUE_SHOUKI_SIC = ITEMS.register("henshin_onibue_shouki_sic",
            () -> new OniFormChangeItem(new Item.Properties(), "_sic", "shouki", "shoukidriver_belt",
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ParticleTypes.GUST_EMITTER_SMALL,
                            player.getX(), player.getY() + 1,
                            player.getZ(), 25, 0, 0, 0, 0.1);
                }
            }.changeBeltModel("geo/belts/ibuki_belt.geo.json").isGlowing().addAlternative(HENSHIN_ONIBUE_TOKI_SIC.get()));

    public static final DeferredItem<Item> HENSHIN_KIGEN_BANKI_SIC = ITEMS.register("henshin_kigen_banki_sic",
            () -> new OniFormChangeItem(new Item.Properties(), "_sic", "banki", "bankidriver_belt",
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE,
                            player.getX(), player.getY() + 1,
                            player.getZ(), 300, 0, 0, 0, 0.1);
                    LightningBolt thunder = new LightningBolt(EntityType.LIGHTNING_BOLT, player.level());
                    thunder.setVisualOnly(true);
                    thunder.setPos(player.getX(), -1 + player.getY(), player.getZ());
                    player.level().addFreshEntity(thunder);
                }
            }.changeModel("banki.geo.json").changeBeltModel("geo/belts/todoroki_belt.geo.json").isGlowing().addAlternative(HENSHIN_ONIBUE_SHOUKI_SIC.get()));

    public static final DeferredItem<Item> HENSHIN_ONIBUE_AKIRA_SIC = ITEMS.register("henshin_onibue_akira_sic",
            () -> new OniFormChangeItem(new Item.Properties(), "_sic", "transformed_akira", "akiradriver_belt_sic",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.WATER_BREATHING, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ParticleTypes.GUST_EMITTER_SMALL,
                            player.getX(), player.getY() + 1,
                            player.getZ(), 25, 0, 0, 0, 0.1);
                }
            }.changeBeltModel("geo/belts/ibuki_belt.geo.json").isGlowing().addAlternative(HENSHIN_KIGEN_BANKI_SIC.get()));

    public static final DeferredItem<Item> KUUGA_AMAZING_MIGHTY_ARTIST = ITEMS.register("kuuga_amazing_mighty_artist",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON), "_artist", "kuuga", "arcle_belt_r",
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2, true, false),
                    new MobEffectInstance(EffectCore.PUNCH, 40, 4, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.IsBeltGlowing().isGlowing().addNeedForm(KuugaRiderItems.KUUGA_AMAZING_MIGHTY.get(), 1).addAlternative(HENSHIN_ONIBUE_AKIRA_SIC.get())
                    .addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.MISC_TAB_ITEMS).keepItem());

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
