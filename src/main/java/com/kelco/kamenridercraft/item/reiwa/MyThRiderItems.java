package com.kelco.kamenridercraft.item.reiwa;

import com.kelco.kamenridercraft.KamenRiderCraftCore;
import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;
import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.custom.reiwa.my_th.MutnRenderLayerInfo;
import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.custom.reiwa.my_th.WolfFrameRenderLayerInfo;
import com.kelco.kamenridercraft.effects.EffectCore;
import com.kelco.kamenridercraft.item.base_items.*;
import com.kelco.kamenridercraft.particle.ModParticles;
import com.kelco.kamenridercraft.util.AnimationUtil;
import com.kelco.kamenridercraft.world.attribute.KRCAttributes;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.List;

import static com.kelco.kamenridercraft.item.KRCCreativeTabs.MY_TH_TAB_ITEM;
import static com.kelco.kamenridercraft.item.base_items.NewBaseBlasterItem.BlasterPreset.BLASTER;
import static com.kelco.kamenridercraft.item.base_items.NewBaseBlasterItem.BlasterPreset.BURST_BLASTER;


public class MyThRiderItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(KamenRiderCraftCore.MOD_ID);

    public static List<Item> NEED_ITEM_RISING = new ArrayList<>();

    public static final DeferredItem<Item> HAMMER_BORN_BUCKLE = ITEMS.register("hammer_born_buckle",
            () -> new BaseItem(new Item.Properties()).useBasicModel().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> SLASH_BORN_BUCKLE = ITEMS.register("slash_born_buckle",
            () -> new BaseItem(new Item.Properties()).useBasicModel().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> BITE_BORN_BUCKLE = ITEMS.register("bite_born_buckle",
            () -> new BaseItem(new Item.Properties()).useBasicModel().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> SHOT_BORN_BUCKLE = ITEMS.register("shot_born_buckle",
            () -> new BaseItem(new Item.Properties()).useBasicModel().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> RIDE_X_EGGS_1_RID = ITEMS.register("ride_x_eggs_1_rid",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "rid", "my_th_driver_belt_rid",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0, true, false),
                    new MobEffectInstance(EffectCore.PUNCH, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.YELLOW_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().IsBeltGlowing().hasCape().setModelName("ride_x_eggs_1").useBasicModel());

    public static final DeferredItem<Item> RIDE_X_EGGS_1 = ITEMS.register("ride_x_eggs_1",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "my_th", "my_th_driver_belt",
                    new MobEffectInstance(MobEffects.JUMP, 40, 0, true, false),
                    new MobEffectInstance(EffectCore.CLIMBING, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 30d) {
                        player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.OMINOUS_BOTTLE_DISPOSE, SoundSource.PLAYERS, 1.0F, 1F);
                        AnimationUtil.playPose(player, "my_th.pose");
                        ((ServerLevel) player.level()).sendParticles(ModParticles.MY_TH_GEM_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                    if (tick == 10d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.CYAN_SPARK_PARTICLES.get(), player.getX(), player.getY() + 1, player.getZ(), 100, 0, 0, 0, 1);
                    }
                }
            }.isGlowing().IsBeltGlowing().addAlternative(RIDE_X_EGGS_1_RID.get()).changeBeltModel("geo/belts/zeztz_riderbelt.geo.json").hasCape().useBasicModel().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> RIDE_X_EGGS_1_ORIGIN = ITEMS.register("ride_x_eggs_1_origin",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "black_my_th", "my_th_driver_belt_black_my_th",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0, true, false),
                    new MobEffectInstance(EffectCore.PUNCH, 40, 2, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().IsBeltGlowing().hasCape().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> RIDE_X_EGGS_1_EN_MY_TH = ITEMS.register("ride_x_eggs_1_en_my_th",
            () -> new RiderFormChangeItem(new Item.Properties(), "_fire_flame", "my_th", "my_th_driver_belt_fire_flame",
                    new MobEffectInstance(MobEffects.JUMP, 40, 0, true, false),
                    new MobEffectInstance(EffectCore.CLIMBING, 40, 2, true, false),
                    new MobEffectInstance(EffectCore.FIRE_PUNCH, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ParticleTypes.FLAME,
                            player.getX(), player.getY() + 1,
                            player.getZ(), 300, 0, 0, 0, 0.1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().IsBeltGlowing().hasCape().changeBeltModel("geo/belts/zeztz_riderbelt.geo.json").setModelName("ride_x_eggs_1_maou"));


    public static final DeferredItem<Item> RIDE_X_EGGS_1_MAOU = ITEMS.register("ride_x_eggs_1_maou",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "maou", "maou_driver_belt",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false),
                    new MobEffectInstance(EffectCore.FIRE_SLASH, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ParticleTypes.FLAME,
                            player.getX(), player.getY() + 1,
                            player.getZ(), 300, 0, 0, 0, 0.1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().addAlternative(RIDE_X_EGGS_1_EN_MY_TH.get()).useBasicModel().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> RIDE_X_EGGS_2 = ITEMS.register("ride_x_eggs_2",
            () -> new RiderFormChangeItem(new Item.Properties(), "_frog_frame", "my_th", "my_th_driver_belt_frog",
                    new MobEffectInstance(MobEffects.JUMP, 40, 3, true, false),
                    new MobEffectInstance(EffectCore.SWIFT_SWIM, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 30d) {
                        player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.OMINOUS_BOTTLE_DISPOSE, SoundSource.PLAYERS, 1.0F, 1F);
                        ((ServerLevel) player.level()).sendParticles(ModParticles.MY_TH_GEM_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                    if (tick == 10d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.GREEN_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                }
            }.isGlowing().IsBeltGlowing().changeBeltModel("geo/belts/zeztz_riderbelt.geo.json").addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> RIDE_X_EGGS_3_RID = ITEMS.register("ride_x_eggs_3_rid",
            () -> new RiderFormChangeItem(new Item.Properties(), "_tiger", "rid", "my_th_driver_belt_tigre",
                    new MobEffectInstance(EffectCore.SLASH, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().IsBeltGlowing().hasCape().addNeedItem(SLASH_BORN_BUCKLE.get()).setModelName("ride_x_egg_3"));

    public static final DeferredItem<Item> RIDE_X_EGGS_3_TIGRE = ITEMS.register("ride_x_eggs_3_tigre",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "tigre", "my_th_driver_belt_tigre",
                    new MobEffectInstance(EffectCore.SLASH, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().IsBeltGlowing().hasCape().addAlternative(RIDE_X_EGGS_3_RID.get()).setModelName("ride_x_egg_3"));

    public static final DeferredItem<Item> RIDE_X_EGGS_3 = ITEMS.register("ride_x_eggs_3",
            () -> new RiderFormChangeItem(new Item.Properties(), "_orca_frame", "my_th", "my_th_driver_belt_orca",
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.WATER_BREATHING, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 30d) {
                        player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.OMINOUS_BOTTLE_DISPOSE, SoundSource.PLAYERS, 1.0F, 1F);
                        ((ServerLevel) player.level()).sendParticles(ModParticles.MY_TH_GEM_ORCA_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                    if (tick == 10d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.YELLOW_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                }
            }.isGlowing().IsBeltGlowing().addAlternative(RIDE_X_EGGS_3_TIGRE.get()).changeBeltModel("geo/belts/zeztz_riderbelt.geo.json").hasCape().useBasicModel().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> RIDE_X_EGGS_4_RISING = ITEMS.register("ride_x_eggs_4_rising",
            () -> new RiderFormChangeItem(new Item.Properties(), "_rabbit_rising", "my_th", "my_th_driver_belt_rabbit_rising",
                    new MobEffectInstance(MobEffects.JUMP, 40, 2, true, false),
                    new MobEffectInstance(EffectCore.SLASH, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 30d) {
                        player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.OMINOUS_BOTTLE_DISPOSE, SoundSource.PLAYERS, 1.0F, 1F);
                        ((ServerLevel) player.level()).sendParticles(ModParticles.MY_TH_GEM_TURTLE_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                    if (tick == 10d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.PINK_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                }
            }.isGlowing().IsBeltGlowing().addNeedItemList(NEED_ITEM_RISING).changeBeltModel("geo/belts/zeztz_riderbelt.geo.json"));


    public static final DeferredItem<Item> RIDE_X_EGGS_4_DATT = ITEMS.register("ride_x_eggs_4_datt",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "datt", "my_th_driver_belt_datt",
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.PINK_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.CYAN_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().IsBeltGlowing().hasCape().setModelName("ride_x_eggs_4").useBasicModel());

    public static final DeferredItem<Item> RIDE_X_EGGS_4 = ITEMS.register("ride_x_eggs_4",
            () -> new RiderFormChangeItem(new Item.Properties(), "_turtle_frame", "my_th", "my_th_driver_belt_turtle",
                    new MobEffectInstance(MobEffects.JUMP, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 0, true, false)) {
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    Item back = MyThRiderItems.FRAME_MY_TH_BACK.get();
                    if (rider.getMainHandItem().getItem() != back && rider.getOffhandItem().getItem() != back && slot == EquipmentSlot.HEAD) {
                        layerInfo.add(new RenderLayerInfo("my_th_turtle_frame_back", null));
                    }
                }

                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 30d) {
                        player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.OMINOUS_BOTTLE_DISPOSE, SoundSource.PLAYERS, 1.0F, 1F);
                        ((ServerLevel) player.level()).sendParticles(ModParticles.MY_TH_GEM_TURTLE_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                    if (tick == 10d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.ORANGE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                }
            }.isGlowing().IsBeltGlowing().addAlternative(RIDE_X_EGGS_4_DATT.get()).addShiftForm(RIDE_X_EGGS_4_RISING.get()).changeBeltModel("geo/belts/zeztz_riderbelt.geo.json").hasCape().addToList(MY_TH_TAB_ITEM));


    //replace as needed once ryuz actually debuts lmao
    public static final DeferredItem<Item> RIDE_X_EGGS_5_RYUZ = ITEMS.register("ride_x_eggs_5_ryuz",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "blank", "my_th_driver_belt_ryuz",
                    new MobEffectInstance(EffectCore.SLASH, 40, 1, true, false),
                    new MobEffectInstance(EffectCore.LONG_ARM, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().IsBeltGlowing().hasCape().setModelName("ride_x_eggs_5"));

    public static final DeferredItem<Item> RIDE_X_EGGS_5_RISING_PURGED = ITEMS.register("ride_x_eggs_5_rising_purged",
            () -> new RiderFormChangeItem(new Item.Properties(), "_dragon_rising_purged", "my_th", "my_th_driver_belt_dragon_rising",
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false),
                    new MobEffectInstance(EffectCore.SLASH, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.YELLOW_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().IsBeltGlowing().hasCape().addNeedItemList(NEED_ITEM_RISING).changeBeltModel("geo/belts/zeztz_riderbelt.geo.json").setModelName("ride_x_eggs_5"));


    public static final DeferredItem<Item> RIDE_X_EGGS_5_RISING = ITEMS.register("ride_x_eggs_5_rising",
            () -> new RiderFormChangeItem(new Item.Properties(), "_dragon_rising", "my_th", "my_th_driver_belt_dragon_rising",
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 0, true, false),
                    new MobEffectInstance(EffectCore.SLASH, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 30d) {
                        player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.OMINOUS_BOTTLE_DISPOSE, SoundSource.PLAYERS, 1.0F, 1F);
                        ((ServerLevel) player.level()).sendParticles(ModParticles.MY_TH_GEM_EAGLE_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                        LightningBolt thunder = new LightningBolt(EntityType.LIGHTNING_BOLT, player.level());
                        thunder.setVisualOnly(true);
                        thunder.setPos(player.getX(), -1 + player.getY(), player.getZ());
                        player.level().addFreshEntity(thunder);
                    }
                    if (tick == 10d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                        ((ServerLevel) player.level()).sendParticles(ModParticles.YELLOW_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                }
            }.setSlotOneAbility("cannon", 1).isGlowing().IsBeltGlowing().hasCape().addNeedItemList(NEED_ITEM_RISING).addAlternative(RIDE_X_EGGS_5_RYUZ.get()).addSwitchForm(RIDE_X_EGGS_5_RISING_PURGED.get()).changeBeltModel("geo/belts/zeztz_riderbelt.geo.json").setModelName("ride_x_eggs_5"));

    public static final DeferredItem<Item> RIDE_X_EGGS_5_QUADRUPED = ITEMS.register("ride_x_eggs_5_quadruped",
            () -> new RiderFormChangeItem(new Item.Properties(), "_qilin_frame_quadruped", "my_th", "my_th_driver_belt_qilin",
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 4, true, false),
                    new MobEffectInstance(EffectCore.THUNDER_PUNCH, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    LightningBolt thunder = new LightningBolt(EntityType.LIGHTNING_BOLT, player.level());
                    thunder.setVisualOnly(true);
                    thunder.setPos(player.getX(), -1 + player.getY(), player.getZ());
                    player.level().addFreshEntity(thunder);
                }
            }.isGlowing().IsBeltGlowing().changeBeltModel("geo/belts/zeztz_riderbelt.geo.json").hasCape().setModelName("ride_x_eggs_5"));


    public static final DeferredItem<Item> RIDE_X_EGGS_5 = ITEMS.register("ride_x_eggs_5",
            () -> new RiderFormChangeItem(new Item.Properties(), "_qilin_frame", "my_th", "my_th_driver_belt_qilin",
                    new MobEffectInstance(MobEffects.JUMP, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(EffectCore.THUNDER_PUNCH, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 30d) {
                        player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.OMINOUS_BOTTLE_DISPOSE, SoundSource.PLAYERS, 1.0F, 1F);
                        ((ServerLevel) player.level()).sendParticles(ModParticles.MY_TH_GEM_EAGLE_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                    if (tick == 10d) {
                        LightningBolt thunder = new LightningBolt(EntityType.LIGHTNING_BOLT, player.level());
                        thunder.setVisualOnly(true);
                        thunder.setPos(player.getX(), -1 + player.getY(), player.getZ());
                        player.level().addFreshEntity(thunder);
                        ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                }
            }.isGlowing().IsBeltGlowing().addShiftForm(RIDE_X_EGGS_5_RISING.get()).addSwitchForm(RIDE_X_EGGS_5_QUADRUPED.get()).changeBeltModel("geo/belts/zeztz_riderbelt.geo.json").hasCape().addToList(MY_TH_TAB_ITEM));


    public static final DeferredItem<Item> RIDE_X_EGGS_6_JYAO = ITEMS.register("ride_x_eggs_6_jyao",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "jyao", "my_th_driver_belt_jyao",
                    new MobEffectInstance(EffectCore.SLASH, 40, 1, true, false),
                    new MobEffectInstance(EffectCore.LONG_ARM, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GREEN_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().IsBeltGlowing().hasCape().setModelName("ride_x_egg_6"));

    public static final DeferredItem<Item> RIDE_X_EGGS_6 = ITEMS.register("ride_x_eggs_6",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "empty", "my_th_driver_belt_turtle",
                    new MobEffectInstance(MobEffects.JUMP, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 0, true, false)) {
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    Item back = MyThRiderItems.FRAME_MY_TH_BACK.get();
                    if (rider.getMainHandItem().getItem() != back && rider.getOffhandItem().getItem() != back && slot == EquipmentSlot.HEAD) {
                        layerInfo.add(new RenderLayerInfo("my_th_turtle_frame_back", null));
                    }
                }

                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.OMINOUS_BOTTLE_DISPOSE, SoundSource.PLAYERS, 1.0F, 1F);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.MY_TH_GEM_TURTLE_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().IsBeltGlowing().addAlternative(RIDE_X_EGGS_6_JYAO.get()).changeBeltModel("geo/belts/zeztz_riderbelt.geo.json").hasCape().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> RIDE_X_EGGS_7_VALTZ = ITEMS.register("ride_x_eggs_6_valtz",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "empty", "my_th_driver_belt_valtz",
                    new MobEffectInstance(EffectCore.SLASH, 40, 1, true, false),
                    new MobEffectInstance(EffectCore.LONG_ARM, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().IsBeltGlowing().hasCape().setModelName("ride_x_egg_6"));

    public static final DeferredItem<Item> RIDE_X_EGGS_7 = ITEMS.register("ride_x_eggs_7",
            () -> new RiderFormChangeItem(new Item.Properties(), "_deer_frame", "my_th", "my_th_driver_belt_deer",
                    new MobEffectInstance(MobEffects.JUMP, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, true, false),
                    new MobEffectInstance(EffectCore.RAM, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 30d) {
                        player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.OMINOUS_BOTTLE_DISPOSE, SoundSource.PLAYERS, 1.0F, 1F);
                        ((ServerLevel) player.level()).sendParticles(ModParticles.MY_TH_GEM_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                    if (tick == 10d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.ORANGE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                }
            }.isGlowing().IsBeltGlowing().addAlternative(RIDE_X_EGGS_7_VALTZ.get()).changeBeltModel("geo/belts/zeztz_riderbelt.geo.json").hasCape().addToList(MY_TH_TAB_ITEM));


    public static final DeferredItem<Item> RIDE_X_EGGS_8_MUTN = ITEMS.register("ride_x_eggs_8_mutn",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "mutn", "my_th_driver_belt_mutn",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false),
                    new MobEffectInstance(EffectCore.KNOCKBACK_BOOST, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0, true, false)) {
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (slot == EquipmentSlot.HEAD) {
                        layerInfo.add(new MutnRenderLayerInfo("mutn_wool", "mutn"));
                    }
                }

                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.PINK_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().IsBeltGlowing().setModelName("ride_x_eggs_8").useBasicModel());

    public static final DeferredItem<Item> RIDE_X_EGGS_8 = ITEMS.register("ride_x_eggs_8",
            () -> new RiderFormChangeItem(new Item.Properties(), "_wolf_frame", "my_th", "my_th_driver_belt_wolf",
                    new MobEffectInstance(MobEffects.JUMP, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2, true, false)) {
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (slot == EquipmentSlot.HEAD) {
                        layerInfo.add(new WolfFrameRenderLayerInfo("my_th_wolf_frame_muzzle", "my_th_wolf_frame_muzzle"));
                    }
                }

                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 30d) {
                        player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.OMINOUS_BOTTLE_DISPOSE, SoundSource.PLAYERS, 1.0F, 1F);
                        ((ServerLevel) player.level()).sendParticles(ModParticles.MY_TH_GEM_WOLF_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                    if (tick == 10d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.PURPLE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                }
            }.isGlowing().IsBeltGlowing().addAlternative(RIDE_X_EGGS_8_MUTN.get()).changeBeltModel("geo/belts/zeztz_riderbelt.geo.json").hasCape().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> RIDE_X_EGGS_9 = ITEMS.register("ride_x_eggs_9",
            () -> new RiderFormChangeItem(new Item.Properties(), "_crab_frame", "my_th", "my_th_driver_belt_crab",
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0, true, false),
                    new MobEffectInstance(EffectCore.SLASH, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 30d) {
                        player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.OMINOUS_BOTTLE_DISPOSE, SoundSource.PLAYERS, 1.0F, 1F);
                        ((ServerLevel) player.level()).sendParticles(ModParticles.MY_TH_GEM_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                    if (tick == 10d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.PINK_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                }
            }.isGlowing().IsBeltGlowing().changeBeltModel("geo/belts/zeztz_riderbelt.geo.json").hasCape().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> RIDE_X_EGGS_10_KEI = ITEMS.register("ride_x_eggs_10_kei",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "kei", "my_th_driver_belt_kei",
                    new MobEffectInstance(EffectCore.GLIDE, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.SLOW_FALLING, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.setGlidingPosition("arm_wing.gliding").isGlowing().IsBeltGlowing().hasCape().setModelName("ride_x_eggs_10"));

    public static final DeferredItem<Item> RIDE_X_EGGS_10 = ITEMS.register("ride_x_eggs_10",
            () -> new RiderFormChangeItem(new Item.Properties(), "_salmon_frame", "my_th", "my_th_driver_belt_salmon",
                    new MobEffectInstance(MobEffects.JUMP, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.WATER_BREATHING, 40, 0, true, false),
                    new MobEffectInstance(EffectCore.PUNCH, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 30d) {
                        player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.OMINOUS_BOTTLE_DISPOSE, SoundSource.PLAYERS, 1.0F, 1F);
                        ((ServerLevel) player.level()).sendParticles(ModParticles.MY_TH_GEM_TURTLE_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                    if (tick == 10d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.ORANGE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                }
            }.isGlowing().IsBeltGlowing().addAlternative(RIDE_X_EGGS_10_KEI.get()).changeBeltModel("geo/belts/zeztz_riderbelt.geo.json").hasCape().useBasicModel().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> RIDE_X_EGGS_10_FIRE = ITEMS.register("ride_x_eggs_10_fire",
            () -> new RiderFormChangeItem(new Item.Properties(), "_fire_salmon_frame", "my_th", "my_th_driver_belt_fire_salmon",
                    new MobEffectInstance(MobEffects.JUMP, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.WATER_BREATHING, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false),
                    new MobEffectInstance(EffectCore.FIRE_PUNCH, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 30d) {
                        player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.OMINOUS_BOTTLE_DISPOSE, SoundSource.PLAYERS, 1.0F, 1F);
                        ((ServerLevel) player.level()).sendParticles(ModParticles.MY_TH_GEM_TURTLE_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                    if (tick == 10d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.ORANGE_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                        ((ServerLevel) player.level()).sendParticles(ParticleTypes.FLAME,
                                player.getX(), player.getY() + 1,
                                player.getZ(), 300, 0, 0, 0, 0.1);
                    }
                }
            }.isGlowing().IsBeltGlowing().changeBeltModel("geo/belts/zeztz_riderbelt.geo.json").hasCape().addToList(MY_TH_TAB_ITEM));


    public static final DeferredItem<Item> RIDE_X_EGGS_11_VANKEN = ITEMS.register("ride_x_eggs_11_vanken",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "vanken", "my_th_driver_belt_vanken",
                    new MobEffectInstance(EffectCore.SHOT_BOOST, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BROWN_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.ORANGE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().IsBeltGlowing().hasCape().setModelName("ride_x_eggs_11").useBasicModel());

    public static final DeferredItem<Item> RIDE_X_EGGS_11 = ITEMS.register("ride_x_eggs_11",
            () -> new RiderFormChangeItem(new Item.Properties(), "_eagle_frame", "my_th", "my_th_driver_belt_eagle",
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false),
                    new MobEffectInstance(EffectCore.GLIDE, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 30d) {
                        player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.OMINOUS_BOTTLE_DISPOSE, SoundSource.PLAYERS, 1.0F, 1F);
                        ((ServerLevel) player.level()).sendParticles(ModParticles.MY_TH_GEM_EAGLE_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                    if (tick == 10d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                }
            }.setGlidingPosition("my-th.gliding").isGlowing().IsBeltGlowing().addAlternative(RIDE_X_EGGS_11_VANKEN.get()).changeBeltModel("geo/belts/zeztz_riderbelt.geo.json").hasCape().setSlotOneAbility("flight_boost", 1).addToList(MY_TH_TAB_ITEM));

//put here as a placeholder until we add them
    //public static final DeferredItem<Item> RIDE_X_EGGS_12_BOAR_RIDER = ITEMS.register("ride_x_eggs_12_boar_rider",
    //() -> new RiderFormChangeItem(new Item.Properties(),"","boar_rider_idk_lmao","my_th_driver_belt_boar",
    //new MobEffectInstance(EffectCore.SLASH, 40, 1,true,false),
    //new MobEffectInstance(EffectCore.LONG_ARM, 40, 1,true,false)){
    //public void transformationEffect(ItemStack itemstack, LivingEntity player) {
    //super.transformationEffect(itemstack, player);
    //((ServerLevel) player.level()).sendParticles(ModParticles.GREEN_SPARK_PARTICLES.get(),
    //player.getX(), player.getY()+1,
    //player.getZ(), 100, 0, 0, 0, 1);
    //((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
    //player.getX(), player.getY()+1,
    // player.getZ(), 100, 0, 0, 0, 1);
    // }
    //}.isGlowing().IsBeltGlowing().hasCape().setModelName("ride_x_egg_12"));

    public static final DeferredItem<Item> RIDE_X_EGGS_12 = ITEMS.register("ride_x_eggs_12",
            () -> new RiderFormChangeItem(new Item.Properties(), "_butterfly_frame", "my_th", "my_th_driver_belt_butterfly",
                    new MobEffectInstance(MobEffects.JUMP, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.SLOW_FALLING, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 40, 0, true, false),
                    new MobEffectInstance(EffectCore.GLIDE, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 30d) {
                        player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.OMINOUS_BOTTLE_DISPOSE, SoundSource.PLAYERS, 1.0F, 1F);
                        ((ServerLevel) player.level()).sendParticles(ModParticles.MY_TH_GEM_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                    if (tick == 10d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.CYAN_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                }
            }.setGlidingPosition("my-th.gliding").isGlowing().IsBeltGlowing().changeBeltModel("geo/belts/zeztz_riderbelt.geo.json").hasCape().setSlotOneAbility("flight_boost", 1).addToList(MY_TH_TAB_ITEM));


    public static final DeferredItem<Item> HARINEZUMI_SEED_X_EGGS = ITEMS.register("harinezumi_seed_x_egg",
            () -> new RiderFormChangeItem(new Item.Properties(), "_hedgehog", "my_th", "my_th_driver_belt_hedgehog",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0, true, false),
                    new MobEffectInstance(EffectCore.PUNCH, 40, 2, true, false),
                    new MobEffectInstance(EffectCore.REFLECT, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.YELLOW_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().IsBeltGlowing().changeBeltModel("geo/belts/zeztz_riderbelt.geo.json").hasCape().useBasicModel().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> ZOU_SEED_X_EGGS = ITEMS.register("zou_seed_x_eggs",
            () -> new RiderFormChangeItem(new Item.Properties(), "_elephant", "my_th", "my_th_driver_belt_elephant",
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0, true, false),
                    new MobEffectInstance(EffectCore.PUNCH, 40, 3, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player) {
                    super.transformationEffect(itemstack, player);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.CYAN_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }.isGlowing().IsBeltGlowing().changeBeltModel("geo/belts/zeztz_riderbelt.geo.json").hasCape().setModifiedPosition("big_shoes.modifier").setModifiedPositionLayer("position_1").useBasicModel().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> MY_TH_SEED_X_EGGS_CHRISTMAS = ITEMS.register("my_th_seed_x_eggs_christmas",
            () -> new BaseItem(new Item.Properties()).useBasicModel().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> MY_TH_SEED_X_EGGS_CHARADECO = ITEMS.register("my_th_seed_x_eggs_charadeco",
            () -> new BaseItem(new Item.Properties()).useBasicModel().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> ZEZTZ_RIDE_X_EGGS = ITEMS.register("zeztz_ride_x_eggs",
            () -> new BaseItem(new Item.Properties()).useBasicModel().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> MY_TH_HELMET = ITEMS.register("my_th_head",
            () -> new RiderArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.HELMET, new Item.Properties()).changeRepairItem("gear/seed_x-eggs").useBasicModel().addToList(MY_TH_TAB_ITEM));
    public static final DeferredItem<Item> MY_TH_CHESTPLATE = ITEMS.register("my_th_troso",
            () -> new RiderArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.CHESTPLATE, new Item.Properties()).changeRepairItem("gear/seed_x-eggs").useBasicModel().addToList(MY_TH_TAB_ITEM));
    public static final DeferredItem<Item> MY_TH_LEGGINGS = ITEMS.register("my_th_legs",
            () -> new RiderArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.LEGGINGS, new Item.Properties()).changeRepairItem("gear/seed_x-eggs").useBasicModel().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> MY_TH_DRIVER = ITEMS.register("my_th_driver",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "my_th", RIDE_X_EGGS_1, MY_TH_HELMET, MY_TH_CHESTPLATE, MY_TH_LEGGINGS, new Item.Properties()) {
                public String getText(ItemStack itemStack, EquipmentSlot equipmentSlot, LivingEntity rider, String riderName) {
                    if (rider.getAttribute(KRCAttributes.IS_TRANSFORMING).getBaseValue() != 0) {
                        if (equipmentSlot != EquipmentSlot.FEET && getFormItem(itemStack, 1).is(ItemTags.create(ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID, "gear/my_th_henshin_forms"))) && (rider.getAttribute(KRCAttributes.IS_TRANSFORMING).getBaseValue() < 30) & (rider.getAttribute(KRCAttributes.IS_TRANSFORMING).getBaseValue() > 10)) {
                            return "my_th_henshin";
                        }
                    }
                    return super.getText(itemStack, equipmentSlot, rider, riderName);
                }

                public ResourceLocation getModelResource(ItemStack itemStack, RiderArmorItem animatable, EquipmentSlot equipmentSlot, LivingEntity rider) {
                    double transformingTick = getHenshinTick(itemStack, rider);
                    if (equipmentSlot != EquipmentSlot.FEET && getFormItem(itemStack, 1).is(ItemTags.create(ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID, "gear/my_th_henshin_forms"))) && (rider.getAttribute(KRCAttributes.IS_TRANSFORMING).getBaseValue() < 30) & (rider.getAttribute(KRCAttributes.IS_TRANSFORMING).getBaseValue() > 10)) {
                        return ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID, "geo/armor/default.geo.json");
                    }
                    return ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID, "geo/armor/" + getFormItem(itemStack, 1, transformingTick).getModel(this.riderName));
                }
            }.changeRepairItem("gear/seed_x-eggs").useBasicModel().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> MY_TH_DRIVER_HAMMER_ON_BLACK = ITEMS.register("my_th_driver_hammer_on_black",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "black_my_th", RIDE_X_EGGS_1_ORIGIN, MY_TH_HELMET, MY_TH_CHESTPLATE, MY_TH_LEGGINGS, new Item.Properties()).hideBeltFormInfo().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> MY_TH_DRIVER_HAMMER_ON = ITEMS.register("my_th_driver_hammer_on",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "rid", RIDE_X_EGGS_1_RID, MY_TH_HELMET, MY_TH_CHESTPLATE, MY_TH_LEGGINGS, new Item.Properties()).useBasicModel().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> MY_TH_DRIVER_SLASH_ON_TIGRE = ITEMS.register("my_th_driver_slash_on_tigre",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "tigre", RIDE_X_EGGS_3_TIGRE, MY_TH_HELMET, MY_TH_CHESTPLATE, MY_TH_LEGGINGS, new Item.Properties()).hideBeltFormInfo().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> MY_TH_DRIVER_SLASH_ON = ITEMS.register("my_th_driver_slash_on",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "datt", RIDE_X_EGGS_4_DATT, MY_TH_HELMET, MY_TH_CHESTPLATE, MY_TH_LEGGINGS, new Item.Properties()).hideBeltFormInfo().useBasicModel().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> MY_TH_DRIVER_BITE_ON = ITEMS.register("my_th_driver_bite_on",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "jyao", RIDE_X_EGGS_6_JYAO, MY_TH_HELMET, MY_TH_CHESTPLATE, MY_TH_LEGGINGS, new Item.Properties()).hideBeltFormInfo().useBasicModel().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> MY_TH_DRIVER_BITE_ON_MUTN = ITEMS.register("my_th_driver_bite_on_mutn",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "mutn", RIDE_X_EGGS_8_MUTN, MY_TH_HELMET, MY_TH_CHESTPLATE, MY_TH_LEGGINGS, new Item.Properties()).hideBeltFormInfo().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> MY_TH_DRIVER_SHOT_ON_KEI = ITEMS.register("my_th_driver_shot_on_kei",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "kei", RIDE_X_EGGS_10_KEI, MY_TH_HELMET, MY_TH_CHESTPLATE, MY_TH_LEGGINGS, new Item.Properties()).hideBeltFormInfo().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> MY_TH_DRIVER_SHOT_ON = ITEMS.register("my_th_driver_shot_on",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "vanken", RIDE_X_EGGS_11_VANKEN, MY_TH_HELMET, MY_TH_CHESTPLATE, MY_TH_LEGGINGS, new Item.Properties()).hideBeltFormInfo().useBasicModel().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> MAOU_DRIVER = ITEMS.register("maou_driver",
            () -> new RiderDriverItem(ArmorMaterials.DIAMOND, "maou", RIDE_X_EGGS_1_MAOU, MY_TH_HELMET, MY_TH_CHESTPLATE, MY_TH_LEGGINGS, new Item.Properties()).hideBeltFormInfo().useBasicModel().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> MY_TH_EDGE = ITEMS.register("my_th_edge",
            () -> new BaseBlasterItem(Tiers.DIAMOND, 5, -2F, new Item.Properties()).IsSwordGun().addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> FRAME_MY_TH_BACK = ITEMS.register("frame_my_th_back",
            () -> new BaseShieldItem(new Item.Properties()).addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> X_RISE_THRASHER = ITEMS.register("x_rise_thrasher",
            () -> new BaseSwordItem(Tiers.DIAMOND, 10, -2F, new Item.Properties()).addToList(KamenRiderCraftCore.MY_TH_CHANGING_ITEM).addToList(MY_TH_TAB_ITEM).addToList(NEED_ITEM_RISING));

    public static final DeferredItem<Item> RID_MAGNUM = ITEMS.register("rid_magnum",
            () -> new NewBaseBlasterItem(new Item.Properties()).setPreset(BLASTER).setModelAndTexture("cyan_laser", "short_laser").addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> MAOU_BLADE = ITEMS.register("maou_blade",
            () -> new BaseSwordGunItem(Tiers.DIAMOND, 9, -2.4F, new Item.Properties()).setPreset(BURST_BLASTER).setProjDamage(8).addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> RABBIT_SWORD = ITEMS.register("rabbit_sword",
            () -> new BaseSwordItem(Tiers.DIAMOND, 5, -2F, new Item.Properties()).addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> SNAKE_SCYTHE = ITEMS.register("snake_scythe",
            () -> new BaseSwordItem(Tiers.DIAMOND, 5, -2F, new Item.Properties()).addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> DOG_GUN = ITEMS.register("dog_gun",
            () -> new NewBaseBlasterItem(new Item.Properties()).setPreset(BURST_BLASTER).setProjDamage(8).addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> SHEEP_HAMMER = ITEMS.register("sheep_hammer",
            () -> new BaseSwordItem(Tiers.DIAMOND, 5, -2F, new Item.Properties()).addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> TIGER_DAO = ITEMS.register("tiger_dao",
            () -> new BaseSwordItem(Tiers.DIAMOND, 5, -2F, new Item.Properties()).addToList(MY_TH_TAB_ITEM));

    public static final DeferredItem<Item> KEI_TRIDENT = ITEMS.register("kei_trident",
            () -> new BaseSwordItem(Tiers.DIAMOND, 5, -2F, new Item.Properties()).addToList(MY_TH_TAB_ITEM));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
