package com.kelco.kamenridercraft.item.heisei_phase_1;

import com.kelco.kamenridercraft.KamenRiderCraftCore;
import com.kelco.kamenridercraft.effects.EffectCore;
import com.kelco.kamenridercraft.item.base_items.*;
import com.kelco.kamenridercraft.item.heisei_phase_1.ryuki.AdventCardItem;
import com.kelco.kamenridercraft.item.heisei_phase_1.ryuki.AdventDeckItem;
import com.kelco.kamenridercraft.item.heisei_phase_1.ryuki.VBuckleItem;
import com.kelco.kamenridercraft.particle.ModParticles;
import com.kelco.kamenridercraft.util.AnimationUtil;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import static com.kelco.kamenridercraft.item.KRCCreativeTabs.*;

public class RyukiRiderItems {

	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(KamenRiderCraftCore.MOD_ID);

	public static final DeferredItem<Item> RYUKI_LOGO = ITEMS.register("ryuki_logo",
			() -> new BaseBannerPatternItem(TagKey.create(Registries.BANNER_PATTERN, ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID, "pattern_item/ryuki")), new Item.Properties()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> ADVENT_CARD = ITEMS.register("advent_card",
			() -> new RiderFormChangeItem(new Item.Properties(),"_blank","ryuki","v_buckle_belt",
					new MobEffectInstance(MobEffects.WEAKNESS, 40, 0,true,false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, riderName+".henshin");
                    }}}.setFormDelay(1).isGlowing().addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> DRAGREDER_ADVENT = ITEMS.register("dragreder_advent",
			() -> new RiderFormChangeItem(new Item.Properties(),"","ryuki","v_buckle_belt_ryuki",
					new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 0,true,false)){
                    public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                        super.transformationEffect(itemstack, player, tick);
                        if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                            AnimationUtil.playPose(player, riderName+".henshin");
                        }
                        if (tick == 15d) player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundSource.PLAYERS, 1.0F, 1F);
                        if (tick == 1d) {
                            ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                                    player.getX(), player.getY() + 1,
                                    player.getZ(), 100, 0, 0, 0, 1);
                        }
                    }
			}.setFormDelay(1).isGlowing().addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> DARKWING_ADVENT = ITEMS.register("darkwing_advent",
			() -> new RiderFormChangeItem(new Item.Properties(),"","knight","v_buckle_belt_knight",
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0,true,false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, "ryuki.henshin");
                    }
                    if (tick == 15d) player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundSource.PLAYERS, 1.0F, 1F);
                    if (tick == 1d) {
					((ServerLevel) player.level()).sendParticles(ModParticles.DARK_BLUE_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}}.setFormDelay(1).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> VOLCANCER_ADVENT = ITEMS.register("volcancer_advent",
			() -> new RiderFormChangeItem(new Item.Properties(),"","scissors","v_buckle_belt_scissors",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false)) {
                    public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                        super.transformationEffect(itemstack, player, tick);
                        if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                            AnimationUtil.playPose(player, "ryuki.henshin");
                        }
                        if (tick == 15d) player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundSource.PLAYERS, 1.0F, 1F);
                        if (tick == 1d) {
					((ServerLevel) player.level()).sendParticles(ModParticles.ORANGE_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}}.setFormDelay(1).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> MAGNUGIGA_ADVENT = ITEMS.register("magnugiga_advent",
			() -> new RiderFormChangeItem(new Item.Properties(),"","zolda","v_buckle_belt_zolda",
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0,true,false)){
                    public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, "ryuki.henshin");
                    }
                    if (tick == 15d) player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundSource.PLAYERS, 1.0F, 1F);
                    if (tick == 1d) {
					((ServerLevel) player.level()).sendParticles(ModParticles.GREEN_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}}.setFormDelay(1).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> EVILDIVER_ADVENT = ITEMS.register("evildiver_advent",
			() -> new RiderFormChangeItem(new Item.Properties(),"","raia","v_buckle_belt_raia",
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, "ryuki.henshin");
                    }
                    if (tick == 15d) player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundSource.PLAYERS, 1.0F, 1F);
                    if (tick == 1d) {
					((ServerLevel) player.level()).sendParticles(ModParticles.PINK_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}}.setFormDelay(1).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> METALGELAS_ADVENT = ITEMS.register("metalgelas_advent",
			() -> new RiderFormChangeItem(new Item.Properties(),"","gai","v_buckle_belt_gai",
					new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 3,true,false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, "ryuki.henshin");
                    }
                    if (tick == 15d) player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundSource.PLAYERS, 1.0F, 1F);
                    if (tick == 1d) {
					((ServerLevel) player.level()).sendParticles(ModParticles.GREY_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}}.setFormDelay(1).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> VENOSNAKER_ADVENT = ITEMS.register("venosnaker_advent",
			() -> new RiderFormChangeItem(new Item.Properties(),"","ouja","v_buckle_belt_ouja",
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, "ryuki.henshin");
                    }
                    if (tick == 15d) player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundSource.PLAYERS, 1.0F, 1F);
                    if (tick == 1d) {
					((ServerLevel) player.level()).sendParticles(ModParticles.PURPLE_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}}.setFormDelay(1).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> GOLDPHOENIX_ADVENT_SIC = ITEMS.register("goldphoenix_advent_sic",
			() -> new RiderFormChangeItem(new Item.Properties(),"_sic","odin","v_buckle_belt_odin",
					new MobEffectInstance(MobEffects.JUMP, 40, 4,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 5,true,false),
					new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
					new MobEffectInstance (MobEffects.DAMAGE_RESISTANCE, 40, 3,true,false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, "ryuki.henshin");
                    }
                    if (tick == 15d) player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundSource.PLAYERS, 1.0F, 1F);
                    if (tick == 1d) {
					((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ParticleTypes.FLAME,
							player.getX(), player.getY()+1,
							player.getZ(), 200, 0, 0, 0, 0.1);
				}
			}}.setFormDelay(1).isGold().setFlyingPosition("odin.flying").useBasicModel().setModelName("goldphoenix_advent"));

	public static final DeferredItem<Item> GOLDPHOENIX_ADVENT = ITEMS.register("goldphoenix_advent",
			() -> new RiderFormChangeItem(new Item.Properties(),"","odin","v_buckle_belt_odin",
					new MobEffectInstance(MobEffects.JUMP, 40, 4,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 5,true,false),
					new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
					new MobEffectInstance (MobEffects.DAMAGE_RESISTANCE, 40, 3,true,false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, "ryuki.henshin");
                    }
                    if (tick == 15d) player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundSource.PLAYERS, 1.0F, 1F);
                    if (tick == 1d) {
					((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ParticleTypes.FLAME,
							player.getX(), player.getY()+1,
							player.getZ(), 200, 0, 0, 0, 0.1);
				}
			}}.setFormDelay(1).isGold().setFlyingPosition("odin.flying").addSwitchForm(GOLDPHOENIX_ADVENT_SIC.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> DESTWILDER_ADVENT = ITEMS.register("destwilder_advent",
			() -> new RiderFormChangeItem(new Item.Properties(),"","tiger","v_buckle_belt_tiger",
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1,true,false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, "ryuki.henshin");
                    }
                    if (tick == 15d) player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundSource.PLAYERS, 1.0F, 1F);
                    if (tick == 1d) {
					((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}}.setFormDelay(1).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> GIGAZELLE_ADVENT = ITEMS.register("gigazelle_advent",
			() -> new RiderFormChangeItem(new Item.Properties(),"","imperer","v_buckle_belt_imperer",
					new MobEffectInstance(MobEffects.JUMP, 40, 3,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, "ryuki.henshin");
                    }
                    if (tick == 15d) player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundSource.PLAYERS, 1.0F, 1F);
                    if (tick == 1d) {
					((ServerLevel) player.level()).sendParticles(ModParticles.BROWN_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}}.setFormDelay(1).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> BLANCWING_ADVENT = ITEMS.register("blancwing_advent",
			() -> new RiderFormChangeItem(new Item.Properties(),"","femme","v_buckle_belt_femme",
					new MobEffectInstance(MobEffects.JUMP, 40, 3,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0,true,false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, "ryuki.henshin");
                    }
                    if (tick == 15d) player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundSource.PLAYERS, 1.0F, 1F);
                    if (tick == 1d) {
					((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}}.setFormDelay(1).changeModel("femme.geo.json").hasCape().addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> DRAGBLACKER_ADVENT = ITEMS.register("dragblacker_advent",
			() -> new RiderFormChangeItem(new Item.Properties(),"","ryuga","v_buckle_belt_ryuga",
					new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 0,true,false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, "ryuki.henshin");
                    }
                    if (tick == 15d) player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundSource.PLAYERS, 1.0F, 1F);
                    if (tick == 1d) {
					((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}}.setFormDelay(1).isGlowing().addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> BIOGREEZA_ADVENT = ITEMS.register("biogreeza_advent",
			() -> new RiderFormChangeItem(new Item.Properties(),"","verde","v_buckle_belt_verde",
					new MobEffectInstance(MobEffects.JUMP, 40, 5,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, "ryuki.henshin");
                    }
                    if (tick == 15d) player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundSource.PLAYERS, 1.0F, 1F);
                    if (tick == 1d) {
					((ServerLevel) player.level()).sendParticles(ModParticles.GREEN_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}}.setFormDelay(1).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> ABYSSLASHER_ADVENT = ITEMS.register("abysslasher_advent",
			() -> new RiderFormChangeItem(new Item.Properties(),"","abyss","v_buckle_belt_abyss",
					new MobEffectInstance(MobEffects.WATER_BREATHING, 40, 0,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, "ryuki.henshin");
                    }
                    if (tick == 15d) player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundSource.PLAYERS, 1.0F, 1F);
                    if (tick == 1d) {
					((ServerLevel) player.level()).sendParticles(ModParticles.CYAN_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}}.setFormDelay(1).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> PSYCOROGUE_ADVENT = ITEMS.register("psycorogue_advent",
			() -> new RiderFormChangeItem(new Item.Properties(),"","alternative","v_buckle_alternative_belt",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, "ryuki.henshin");
                    }
                    if (tick == 15d) player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundSource.PLAYERS, 1.0F, 2F);
                    if (tick == 1d) {
					((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}}.setFormDelay(1).addToList(RYUKI_TAB_ITEM));

    public static final DeferredItem<Item> GULDTHUNDER_ADVENT = ITEMS.register("guldthunder_advent",
            () -> new RiderFormChangeItem(new Item.Properties(),"","blade_mirror","v_buckle_belt_blade",
                    new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 30d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, "blade.henshin");
                    }
                    if (tick == 15d) player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundSource.PLAYERS, 1.0F, 1F);
                    if (tick == 1d) {
                    ((ServerLevel) player.level()).sendParticles(ModParticles.PINK_SPARK_PARTICLES.get(),
                            player.getX(), player.getY()+1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }
            }}.setFormDelay(1).isGold().addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> SURVIVE_REKKA_RYUGA = ITEMS.register("survive_rekka_ryuga",
			() -> new RiderFormChangeItem(new Item.Properties(),"_survive","ryuga","v_buckle_belt_ryuga_s",
					new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, "ryuki.henshin");
                    }
                    if (tick == 15d) player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundSource.PLAYERS, 1.0F, 1F);
                    if (tick == 1d) {
					((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 0.1);
				}
			}}.setFormDelay(1).isGlowing().changeModel("ryuki_survive.geo.json"));

	public static final DeferredItem<Item> SURVIVE_REKKA = ITEMS.register("survive_rekka",
			() -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.RARE),"_survive","ryuki","v_buckle_belt_ryuki_s",
					new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, "ryuki.henshin");
                    }
                    if (tick == 15d) player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundSource.PLAYERS, 1.0F, 1F);
                    if (tick == 1d) {
					((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ParticleTypes.FLAME,
							player.getX(), player.getY()+1,
							player.getZ(), 200, 0, 0, 0, 0.1);
				}
			}}.setFormDelay(1).addAlternative(SURVIVE_REKKA_RYUGA.get()).isGlowing().addToList(RYUKI_TAB_ITEM));


	public static final DeferredItem<Item> SURVIVE_SHIPPU_RAIA = ITEMS.register("survive_shippu_raia",
			() -> new RiderFormChangeItem(new Item.Properties(),"_survive","raia","v_buckle_belt_raia_s",
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 5,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 0,true,false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, "ryuki.henshin");
                    }
                    if (tick == 15d) player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundSource.PLAYERS, 1.0F, 1F);
                    if (tick == 1d) {
					((ServerLevel) player.level()).sendParticles(ModParticles.PINK_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ParticleTypes.FLAME,
							player.getX(), player.getY()+1,
							player.getZ(), 200, 0, 0, 0, 0.1);
				}
			}}.setFormDelay(1));

	public static final DeferredItem<Item> SURVIVE_SHIPPU_OUJA = ITEMS.register("survive_shippu_ouja",
			() -> new RiderFormChangeItem(new Item.Properties(),"_survive","ouja","v_buckle_belt_ouja",
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 5,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 0,true,false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, "ryuki.henshin");
                    }
                    if (tick == 15d) player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundSource.PLAYERS, 1.0F, 1F);
                    if (tick == 1d) {
					((ServerLevel) player.level()).sendParticles(ModParticles.PURPLE_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ParticleTypes.FLAME,
							player.getX(), player.getY()+1,
							player.getZ(), 200, 0, 0, 0, 0.1);
				}
			}}.setFormDelay(1).addAlternative(SURVIVE_SHIPPU_RAIA.get()));

	public static final DeferredItem<Item> SURVIVE_SHIPPU = ITEMS.register("survive_shippu",
			() -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.RARE),"_survive","knight","v_buckle_belt_knight_s",
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 5,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 0,true,false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, "ryuki.henshin");
                    }
                    if (tick == 15d) player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundSource.PLAYERS, 1.0F, 1F);
                    if (tick == 1d) {
					((ServerLevel) player.level()).sendParticles(ModParticles.DARK_BLUE_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ParticleTypes.FLAME,
							player.getX(), player.getY()+1,
							player.getZ(), 200, 0, 0, 0, 0.1);
				}
			}}.setFormDelay(1).addAlternative(SURVIVE_SHIPPU_OUJA.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> SURVIVE_MUGEN = ITEMS.register("survive_mugen",
			() -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.RARE),"_survive_mugen","ouja","v_buckle_belt_ouja_s",
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 5,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 0,true,false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, "ryuki.henshin");
                    }
                    if (tick == 15d) player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundSource.PLAYERS, 1.0F, 1F);
                    if (tick == 1d) {
					((ServerLevel) player.level()).sendParticles(ModParticles.PURPLE_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ParticleTypes.FLAME,
							player.getX(), player.getY()+1,
							player.getZ(), 200, 0, 0, 0, 0.1);
				}
			}}.setFormDelay(1).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> SURVIVE_BLACK = ITEMS.register("survive_black",
			() -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.RARE),"_survive_black","ryuki","v_buckle_belt_ryuki",
					new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)) {
                        AnimationUtil.playPose(player, "ryuki.henshin");
                    }
                    if (tick == 15d) player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundSource.PLAYERS, 1.0F, 1F);
                    if (tick == 1d) {
					((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ParticleTypes.FLAME,
							player.getX(), player.getY()+1,
							player.getZ(), 200, 0, 0, 0, 0.1);
				}
			}}.setFormDelay(1).isGlowing().addToList(RYUKI_TAB_ITEM));

    public static final DeferredItem<Item> AGITO_LEGEND_VENT = ITEMS.register("agito_legend_vent",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "ryuki", "alter_ring_belt",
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
            }.setHenshinTick(37).setFormDelay(1).changeRiderName("agito").isGlowing().IsBeltGlowing().useBasicModel().addToList(RYUKI_TAB_ITEM));

    public static final DeferredItem<Item> KUUGA_LEGEND_VENT= ITEMS.register("kuuga_legend_vent",
            () -> new RiderFormChangeItem(new Item.Properties(), "", "knight", "arcle_belt",
                    new MobEffectInstance(EffectCore.PUNCH, 40, 1, true, false)
                    , new MobEffectInstance(MobEffects.JUMP, 40, 0, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 30d) {
                        AnimationUtil.playPose(player, "kuuga.henshin");
                        player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.STONE_STEP, SoundSource.PLAYERS, 1.0F, 8F);

                    } else if (tick == 2d) {
                        ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                    }
                }
            }.setHenshinTick(35).setFormDelay(1).setSlotOneAbility("rider_punch", 1)
                    .setSlotTwoAbility("rider_kick", 1).IsBeltGlowing().isGlowing()
                    .IsBeltGlowing().changeRiderName("kuuga").useBasicModel().addToList(RYUKI_TAB_ITEM));

    public static final DeferredItem<Item> G3_X_LEGEND_VENT = ITEMS.register("g3_x_legend_vent",
            () -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON), "", "zolda", "g_buckle_belt",
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1, true, false)) {
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                   if (tick == 2d) {
                    ((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                    ((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
                            player.getX(), player.getY() + 1,
                            player.getZ(), 100, 0, 0, 0, 1);
                }}
            }.isGlowing().setFormDelay(1).IsBeltGlowing().changeRiderName("g3_x").useBasicModel().addToList(RYUKI_TAB_ITEM));

    public static final DeferredItem<Item> RYUKIHELMET = ITEMS.register("ryukihead",
			() -> new RiderArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.HELMET, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));
	public static final DeferredItem<Item> RYUKICHESTPLATE = ITEMS.register("ryukitroso",
			() -> new RiderArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.CHESTPLATE, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));
	public static final DeferredItem<Item> RYUKILEGGINGS = ITEMS.register("ryukilegs",
			() -> new RiderArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.LEGGINGS, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> RYUKIDRIVER = ITEMS.register("v_buckle_ryuki",
			() -> new VBuckleItem(ArmorMaterials.DIAMOND,"ryuki",DRAGREDER_ADVENT ,RYUKIHELMET,RYUKICHESTPLATE,RYUKILEGGINGS , new Item.Properties())
					.changeRepairItem(ADVENT_CARD.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> KNIGHTDRIVER = ITEMS.register("v_buckle_knight",
			() -> new VBuckleItem(ArmorMaterials.DIAMOND,"knight",DARKWING_ADVENT ,RYUKIHELMET,RYUKICHESTPLATE,RYUKILEGGINGS , new Item.Properties())
					.changeRepairItem(ADVENT_CARD.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> SCISSORSDRIVER = ITEMS.register("v_buckle_scissors",
			() -> new VBuckleItem(ArmorMaterials.DIAMOND,"scissors",VOLCANCER_ADVENT ,RYUKIHELMET,RYUKICHESTPLATE,RYUKILEGGINGS , new Item.Properties())
					.hideBeltFormInfo().changeRepairItem(ADVENT_CARD.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> ZOLDADRIVER = ITEMS.register("v_buckle_zolda",
			() -> new VBuckleItem(ArmorMaterials.DIAMOND,"zolda",MAGNUGIGA_ADVENT ,RYUKIHELMET,RYUKICHESTPLATE,RYUKILEGGINGS , new Item.Properties())
					.changeRepairItem(ADVENT_CARD.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> RAIADRIVER = ITEMS.register("v_buckle_raia",
			() -> new VBuckleItem(ArmorMaterials.DIAMOND,"raia",EVILDIVER_ADVENT ,RYUKIHELMET,RYUKICHESTPLATE,RYUKILEGGINGS , new Item.Properties())
					.changeRepairItem(ADVENT_CARD.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> GAIDRIVER = ITEMS.register("v_buckle_gai",
			() -> new VBuckleItem(ArmorMaterials.DIAMOND,"gai",METALGELAS_ADVENT ,RYUKIHELMET,RYUKICHESTPLATE,RYUKILEGGINGS , new Item.Properties())
					.hideBeltFormInfo().changeRepairItem(ADVENT_CARD.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> OUJADRIVER = ITEMS.register("v_buckle_ouja",
			() -> new VBuckleItem(ArmorMaterials.DIAMOND,"ouja",VENOSNAKER_ADVENT ,RYUKIHELMET,RYUKICHESTPLATE,RYUKILEGGINGS , new Item.Properties())
					.changeRepairItem(ADVENT_CARD.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> ODINDRIVER = ITEMS.register("v_buckle_odin",
			() -> new VBuckleItem(ArmorMaterials.DIAMOND,"odin",GOLDPHOENIX_ADVENT ,RYUKIHELMET,RYUKICHESTPLATE,RYUKILEGGINGS , new Item.Properties())
					.changeRepairItem(ADVENT_CARD.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> TIGERDRIVER = ITEMS.register("v_buckle_tiger",
			() -> new VBuckleItem(ArmorMaterials.DIAMOND,"tiger",DESTWILDER_ADVENT ,RYUKIHELMET,RYUKICHESTPLATE,RYUKILEGGINGS , new Item.Properties())
					.hideBeltFormInfo().changeRepairItem(ADVENT_CARD.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> IMPERERDRIVER = ITEMS.register("v_buckle_imperer",
			() -> new VBuckleItem(ArmorMaterials.DIAMOND,"imperer",GIGAZELLE_ADVENT ,RYUKIHELMET,RYUKICHESTPLATE,RYUKILEGGINGS , new Item.Properties())
					.hideBeltFormInfo().changeRepairItem(ADVENT_CARD.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> FEMMEDRIVER = ITEMS.register("v_buckle_femme",
			() -> new VBuckleItem(ArmorMaterials.DIAMOND,"femme",BLANCWING_ADVENT ,RYUKIHELMET,RYUKICHESTPLATE,RYUKILEGGINGS , new Item.Properties())
					.hideBeltFormInfo().changeRepairItem(ADVENT_CARD.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> RYUGADRIVER = ITEMS.register("v_buckle_ryuga",
			() -> new VBuckleItem(ArmorMaterials.DIAMOND,"ryuga",DRAGBLACKER_ADVENT ,RYUKIHELMET,RYUKICHESTPLATE,RYUKILEGGINGS , new Item.Properties())
					.changeRepairItem(ADVENT_CARD.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> VERDEDRIVER = ITEMS.register("v_buckle_verde",
			() -> new VBuckleItem(ArmorMaterials.DIAMOND,"verde",BIOGREEZA_ADVENT ,RYUKIHELMET,RYUKICHESTPLATE,RYUKILEGGINGS , new Item.Properties())
					.hideBeltFormInfo().changeRepairItem(ADVENT_CARD.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> ABYSSDRIVER = ITEMS.register("v_buckle_abyss",
			() -> new VBuckleItem(ArmorMaterials.DIAMOND,"abyss",ABYSSLASHER_ADVENT ,RYUKIHELMET,RYUKICHESTPLATE,RYUKILEGGINGS , new Item.Properties())
					.hideBeltFormInfo().changeRepairItem(ADVENT_CARD.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> FATALEDRIVER = ITEMS.register("v_buckle_fatale",
			() -> new VBuckleItem(ArmorMaterials.DIAMOND,"fatale",BLANCWING_ADVENT ,RYUKIHELMET,RYUKICHESTPLATE,RYUKILEGGINGS , new Item.Properties())
					.hideBeltFormInfo().overrideBeltText("v_buckle_belt_fatale").changeRepairItem(ADVENT_CARD.get()).addToList(RYUKI_TAB_ITEM)); //TODO: Add a new card and remove Override_belt_text

    public static final DeferredItem<Item> ALTERNATIVEDRIVER = ITEMS.register("alternative_v_buckle",
			() -> new VBuckleItem(ArmorMaterials.DIAMOND,"alternative",PSYCOROGUE_ADVENT ,RYUKIHELMET,RYUKICHESTPLATE,RYUKILEGGINGS , new Item.Properties())
					.hideBeltFormInfo().changeRepairItem(ADVENT_CARD.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> ALTERNATIVEZERODRIVER = ITEMS.register("alternative_zero_v_buckle",
			() -> new VBuckleItem(ArmorMaterials.DIAMOND,"alternative_zero",PSYCOROGUE_ADVENT ,RYUKIHELMET,RYUKICHESTPLATE,RYUKILEGGINGS , new Item.Properties())
					.hideBeltFormInfo().changeRepairItem(ADVENT_CARD.get()).addToList(RYUKI_TAB_ITEM));

    public static final DeferredItem<Item> BLADEDRIVER = ITEMS.register("v_buckle_blade",
            () -> new VBuckleItem(ArmorMaterials.DIAMOND,"blade_mirror",GULDTHUNDER_ADVENT ,RYUKIHELMET,RYUKICHESTPLATE,RYUKILEGGINGS , new Item.Properties())
                    .hideBeltFormInfo().changeRepairItem(ADVENT_CARD.get()).addToList(RYUKI_TAB_ITEM));


	public static final DeferredItem<Item> RIDE_VISOR = ITEMS.register("ride_visor",
			() -> new BaseItem(new Item.Properties().stacksTo(1)).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> RIDE_SABER = ITEMS.register("ride_saber",
			() -> new BaseSwordItem(Tiers.DIAMOND, 1, -2.4F, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> DRAG_VISOR = ITEMS.register("drag_visor",
			() -> new BaseItem(new Item.Properties().stacksTo(1)).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> DRAG_SABER = ITEMS.register("drag_saber",
			() -> new BaseSwordItem(Tiers.DIAMOND, 3, -2.4F, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> DRAG_CLAW = ITEMS.register("drag_claw",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 3, -2.4F, new Item.Properties()).setProjectile(BaseBlasterItem.BlasterProjectile.SMALL_FIREBALL).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> DRAG_SHIELD = ITEMS.register("drag_shield",
			() -> new BaseShieldItem(new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem( ADVENT_CARD.get()));

	public static final DeferredItem<Item> DRAG_VISOR_ZWEI = ITEMS.register("drag_visor_zwei",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 10, -2.4F, new Item.Properties().rarity(Rarity.UNCOMMON)).setProjectile(BaseBlasterItem.BlasterProjectile.LARGE_FIREBALL).setExplosionPower(1).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> DRAG_BLADE = ITEMS.register("drag_blade",
			() -> new BaseSwordItem(Tiers.DIAMOND, 11, -2.4F, new Item.Properties().rarity(Rarity.UNCOMMON)).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> DARK_VISOR = ITEMS.register("dark_visor",
			() -> new BaseSwordItem(Tiers.DIAMOND, 3, -2.4F, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> WING_LANCER = ITEMS.register("wing_lancer",
			() -> new BaseSwordItem(Tiers.DIAMOND, 5, -3F, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> DARK_BLADE = ITEMS.register("dark_blade",
			() -> new BaseSwordItem(Tiers.DIAMOND, 11, -2.4F, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> DARK_SHIELD = ITEMS.register("dark_visor_zwei",
			() -> new BaseShieldItem(new Item.Properties().rarity(Rarity.UNCOMMON)).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> DARK_ARROW = ITEMS.register("dark_arrow",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 11, -2.4F, new Item.Properties().rarity(Rarity.UNCOMMON)).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> SCISSORS_VISOR = ITEMS.register("scissors_visor",
			() -> new BaseSwordItem(Tiers.DIAMOND, 3, -2.4F, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> SCISSORS_PINCH = ITEMS.register("scissors_pinch",
			() -> new BaseSwordItem(Tiers.DIAMOND, 5, -3F, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> SHELL_DEFENSE = ITEMS.register("shell_defense",
			() -> new BaseShieldItem(new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> MAGNA_VISOR = ITEMS.register("magna_visor",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 3, -2.4F, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> GIGA_HORN = ITEMS.register("giga_horn",
			() -> new BaseSwordItem(Tiers.DIAMOND, 4, -3F, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> GIGA_LAUNCHER = ITEMS.register("giga_launcher",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 5, -3F, new Item.Properties()).setProjectile(BaseBlasterItem.BlasterProjectile.LARGE_FIREBALL).setExplosionPower(3).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> GIGA_ARMOR = ITEMS.register("giga_armor",
			() -> new BaseShieldItem(new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> EVIL_VISOR = ITEMS.register("evil_visor",
			() -> new BaseItem(new Item.Properties().stacksTo(1)).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> EVIL_WHIP = ITEMS.register("evil_whip",
			() -> new BaseSwordItem(Tiers.DIAMOND, 2, -2F, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> EVIL_VISOR_ZWEI = ITEMS.register("evil_visor_zwei",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 10, -2.4F, new Item.Properties().rarity(Rarity.UNCOMMON)).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> METAL_VISOR = ITEMS.register("metal_visor",
			() -> new BaseItem(new Item.Properties().stacksTo(1)).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> METAL_HORN = ITEMS.register("metal_horn",
			() -> new BaseSwordItem(Tiers.DIAMOND, 8, -3.4F, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> VENO_VISOR = ITEMS.register("veno_visor",
			() -> new BaseSwordItem(Tiers.DIAMOND, 4, -3F, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> VENO_SABER = ITEMS.register("veno_saber",
			() -> new BaseSwordItem(Tiers.DIAMOND, 3, -2.4F, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> VENO_VISOR_ZWEI = ITEMS.register("veno_visor_zwei",
			() -> new BaseSwordItem(Tiers.DIAMOND, 14, -2.4F, new Item.Properties().rarity(Rarity.UNCOMMON)).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> GOLD_VISOR = ITEMS.register("gold_visor",
			() -> new BaseSwordItem(Tiers.DIAMOND, 10, -3F, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> GOLD_SABER = ITEMS.register("gold_saber",
			() -> new BaseSwordItem(Tiers.DIAMOND, 9, -2.4F, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> GOLD_SHIELD = ITEMS.register("gold_shield",
			() -> new BaseShieldItem(new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> DEST_VISOR = ITEMS.register("dest_visor",
			() -> new BaseSwordItem(Tiers.DIAMOND, 3, -2.4F, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> DEST_CLAW = ITEMS.register("dest_claw",
			() -> new BaseSwordItem(Tiers.DIAMOND, 4, -2.6F, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> GAZELLE_VISOR = ITEMS.register("gazelle_visor",
			() -> new BaseItem(new Item.Properties().stacksTo(1)).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> GAZELLE_STAB = ITEMS.register("gazelle_stab",
			() -> new BaseSwordItem(Tiers.DIAMOND, 3, -2.4F, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> BLANC_VISOR = ITEMS.register("blanc_visor",
			() -> new BaseSwordItem(Tiers.DIAMOND, 4, -2.4F, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> WING_SLASHER = ITEMS.register("wing_slasher",
			() -> new BaseSwordItem(Tiers.DIAMOND,  6, -3F, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> WING_SHIELD = ITEMS.register("wing_shield",
			() -> new BaseShieldItem(new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> BLACK_DRAG_VISOR = ITEMS.register("black_drag_visor",
			() -> new BaseItem(new Item.Properties().stacksTo(1)).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> DRAG_SABER_RYUGA = ITEMS.register("drag_saber_ryuga",
			() -> new BaseSwordItem(Tiers.DIAMOND, 3, -2.4F, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> DRAG_CLAW_RYUGA = ITEMS.register("drag_claw_ryuga",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 3, -2.4F, new Item.Properties()).setProjectile(BaseBlasterItem.BlasterProjectile.SMALL_FIREBALL).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> DRAG_SHIELD_RYUGA = ITEMS.register("drag_shield_ryuga",
			() -> new BaseShieldItem(new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem( ADVENT_CARD.get()));

	public static final DeferredItem<Item> BLACK_DRAG_VISOR_ZWEI = ITEMS.register("black_drag_visor_zwei",
			() -> new BaseSwordItem(Tiers.DIAMOND, 11, -2.4F, new Item.Properties().rarity(Rarity.UNCOMMON)).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> BIO_VISOR = ITEMS.register("bio_visor",
			() -> new BaseItem(new Item.Properties().stacksTo(1)).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> BIO_WINDER = ITEMS.register("bio_winder",
			() -> new BaseSwordItem(Tiers.DIAMOND, 3, -2.4F, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> SLASH_VISOR = ITEMS.register("slash_visor",
			() -> new BaseItem(new Item.Properties().stacksTo(1)).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> SLASH_DAGGER = ITEMS.register("slash_dagger",
			() -> new BaseSwordItem(Tiers.DIAMOND, 9, -2.4F, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> ABYSS_VISOR = ITEMS.register("abyss_visor",
			() -> new BaseItem(new Item.Properties().stacksTo(1)).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> ABYSS_SABER = ITEMS.register("abyss_saber",
			() -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> ABYSS_CLAW = ITEMS.register("abyss_claw",
			() -> new BaseSwordItem(Tiers.DIAMOND, 7, -3F, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

    public static final DeferredItem<Item> GULD_VISOR = ITEMS.register("guld_visor",
            () -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).addToList(RYUKI_TAB_ITEM).changeRepairItem(ADVENT_CARD.get()));

	public static final DeferredItem<Item> RIDE_SABER_VENT = ITEMS.register("ride_saber_vent",
			() -> new AdventCardItem(new Item.Properties(), "ryuki", RIDE_VISOR.get(), RIDE_SABER.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> DRAG_SABER_VENT = ITEMS.register("drag_saber_vent",
			() -> new AdventCardItem(new Item.Properties(), "ryuki", DRAG_VISOR.get(), DRAG_SABER.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> DRAG_CLAW_VENT = ITEMS.register("drag_claw_vent",
			() -> new AdventCardItem(new Item.Properties(), "ryuki", DRAG_VISOR.get(), DRAG_CLAW.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> DRAG_SHIELD_VENT = ITEMS.register("drag_shield_vent",
			() -> new AdventCardItem(new Item.Properties(), "ryuki", DRAG_VISOR.get(), DRAG_SHIELD.get(), DRAG_SHIELD.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> DRAG_SHIELD_VENT_FORM = ITEMS.register("drag_shield_vent_form",
			() -> new RiderFormChangeItem(new Item.Properties(),"_drag_shield","ryuki","v_buckle_belt_ryuki",
					new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0,true,false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, riderName+".henshin");
                    }}}.setFormDelay(1).isGlowing().addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> DRAG_VISOR_ZWEI_VENT = ITEMS.register("drag_visor_zwei_vent",
			() -> new AdventCardItem(new Item.Properties(), "ryuki", DRAG_VISOR.get(), DRAG_VISOR_ZWEI.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> DRAG_BLADE_VENT = ITEMS.register("drag_blade_vent",
			() -> new AdventCardItem(new Item.Properties(), "ryuki", DRAG_VISOR.get(), DRAG_BLADE.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> RYUKI_TRICK_VENT = ITEMS.register("ryuki_trick_vent",
			() -> new AdventCardItem(new Item.Properties(), "ryuki", DRAG_VISOR.get(), "trick_vent").addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> FIREWALL_VENT = ITEMS.register("fire_wall_vent",
			() -> new AdventCardItem(new Item.Properties(), "ryuki", DRAG_VISOR.get(), "firewall_vent")
					.useBasicModel().addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> METEORBULLET_VENT = ITEMS.register("meteor_bullet_vent",
			() -> new AdventCardItem(new Item.Properties(), "ryuki", DRAG_VISOR.get(), "meteorbullet_vent")
					.useBasicModel().addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> WING_LANCER_VENT = ITEMS.register("wing_lancer_vent",
			() -> new AdventCardItem(new Item.Properties(), "knight", DARK_VISOR.get(), WING_LANCER.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> WING_WALL_VENT = ITEMS.register("wing_wall_vent",
			() -> new RiderFormChangeItem(new Item.Properties(),"_wing_wall","knight","v_buckle_belt_knight",
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0,true,false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, riderName+".henshin");
                    }}}.setFormDelay(1).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> KNIGHT_TRICK_VENT = ITEMS.register("knight_trick_vent",
			() -> new AdventCardItem(new Item.Properties(), "knight", DARK_VISOR.get(), "trick_vent_knight").addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> NASTY_VENT = ITEMS.register("nasty_vent",
			() -> new AdventCardItem(new Item.Properties(), "knight", DARK_VISOR.get(), "nasty_vent")
					.useBasicModel().addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> BLUST_VENT = ITEMS.register("blust_vent",
			() -> new AdventCardItem(new Item.Properties(), "knight", DARK_VISOR.get(), "blust_vent")
					.useBasicModel().addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> DARK_BLADE_VENT = ITEMS.register("dark_blade_vent",
			() -> new AdventCardItem(new Item.Properties(), "knight", DARK_VISOR.get(), DARK_BLADE.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> DARK_VISOR_ZWEI_VENT = ITEMS.register("dark_visor_zwei_vent",
			() -> new AdventCardItem(new Item.Properties(), "knight", DARK_VISOR.get(), DARK_SHIELD.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> DARK_ARROW_VENT = ITEMS.register("dark_arrow_vent",
			() -> new AdventCardItem(new Item.Properties(), "knight", DARK_VISOR.get(), DARK_ARROW.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> SCISSORS_PINCH_VENT = ITEMS.register("scissors_pinch_vent",
			() -> new AdventCardItem(new Item.Properties(), "scissors", SCISSORS_VISOR.get(), SCISSORS_PINCH.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> SHELL_DEFENSE_VENT = ITEMS.register("shell_defense_vent",
			() -> new AdventCardItem(new Item.Properties(), "scissors", SCISSORS_VISOR.get(), SHELL_DEFENSE.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> GIGA_HORN_VENT = ITEMS.register("giga_horn_vent",
			() -> new AdventCardItem(new Item.Properties(), "zolda", MAGNA_VISOR.get(), GIGA_HORN.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> GIGA_LAUNCHER_VENT = ITEMS.register("giga_launcher_vent",
			() -> new AdventCardItem(new Item.Properties(), "zolda", MAGNA_VISOR.get(), GIGA_LAUNCHER.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> GIGA_CANNON_VENT = ITEMS.register("giga_cannon_vent",
			() -> new RiderFormChangeItem(new Item.Properties(),"_giga_cannon","zolda","v_buckle_belt_zolda",
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0,true,false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, riderName+".henshin");
                    }}}.setFormDelay(1).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> GIGA_ARMOR_VENT = ITEMS.register("giga_armor_vent",
			() -> new AdventCardItem(new Item.Properties(), "zolda", MAGNA_VISOR.get(), GIGA_ARMOR.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> GIGA_TECTOR_VENT = ITEMS.register("giga_tector_vent",
			() -> new RiderFormChangeItem(new Item.Properties(),"_giga_tector","zolda","v_buckle_belt_zolda",
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0,true,false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, riderName+".henshin");
                    }}}.setFormDelay(1).changeModel("zolda.geo.json").addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> EVIL_WHIP_VENT = ITEMS.register("evil_whip_vent",
			() -> new AdventCardItem(new Item.Properties(), "raia", EVIL_VISOR.get(), EVIL_WHIP.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> EVIL_VISOR_ZWEI_VENT = ITEMS.register("evil_visor_zwei_vent",
			() -> new AdventCardItem(new Item.Properties(), "raia", EVIL_VISOR.get(), EVIL_VISOR_ZWEI.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> METAL_HORN_VENT = ITEMS.register("metal_horn_vent",
			() -> new AdventCardItem(new Item.Properties(), "gai", METAL_VISOR.get(), METAL_HORN.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> VENO_SABER_VENT = ITEMS.register("veno_saber_vent",
			() -> new AdventCardItem(new Item.Properties(), "ouja", VENO_VISOR.get(), VENO_SABER.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> VENO_VISOR_ZWEI_VENT = ITEMS.register("veno_visor_zwei_vent",
			() -> new AdventCardItem(new Item.Properties(), "ouja", VENO_VISOR.get(), VENO_VISOR_ZWEI.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> GOLD_SABER_VENT = ITEMS.register("gold_saber_vent",
			() -> new AdventCardItem(new Item.Properties(), "odin", GOLD_VISOR.get(), GOLD_SABER.get(), GOLD_SABER.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> GOLD_SHIELD_VENT = ITEMS.register("gold_shield_vent",
			() -> new AdventCardItem(new Item.Properties(), "odin", GOLD_VISOR.get(), GOLD_SHIELD.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> TIME_VENT = ITEMS.register("time_vent",
			() -> new AdventCardItem(new Item.Properties(), "odin", GOLD_VISOR.get(), "time_vent")
					.useBasicModel().addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> DEST_CLAW_VENT = ITEMS.register("dest_claw_vent",
			() -> new AdventCardItem(new Item.Properties(), "tiger", DEST_VISOR.get(), DEST_CLAW.get(), DEST_CLAW.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> FREEZE_VENT = ITEMS.register("freeze_vent",
			() -> new AdventCardItem(new Item.Properties(), "tiger", DEST_VISOR.get(), "freeze_vent")
					.useBasicModel().addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> GAZELLE_STAB_VENT = ITEMS.register("gazelle_stab_vent",
			() -> new AdventCardItem(new Item.Properties(), "imperer", GAZELLE_VISOR.get(), GAZELLE_STAB.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> WING_SLASHER_VENT = ITEMS.register("wing_slasher_vent",
			() -> new AdventCardItem(new Item.Properties(), "femme", BLANC_VISOR.get(), WING_SLASHER.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> WING_SHIELD_VENT = ITEMS.register("wing_shield_vent",
			() -> new AdventCardItem(new Item.Properties(), "femme", BLANC_VISOR.get(), WING_SHIELD.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> DRAG_SABER_VENT_RYUGA = ITEMS.register("drag_saber_vent_ryuga",
			() -> new AdventCardItem(new Item.Properties(), "ryuga", BLACK_DRAG_VISOR.get(), DRAG_SABER_RYUGA.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> DRAG_CLAW_VENT_RYUGA = ITEMS.register("drag_claw_vent_ryuga",
			() -> new AdventCardItem(new Item.Properties(), "ryuga", BLACK_DRAG_VISOR.get(), DRAG_CLAW_RYUGA.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> DRAG_SHIELD_VENT_RYUGA = ITEMS.register("drag_shield_vent_ryuga",
			() -> new AdventCardItem(new Item.Properties(), "ryuga", BLACK_DRAG_VISOR.get(), DRAG_SHIELD_RYUGA.get(), DRAG_SHIELD_RYUGA.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> DRAG_SHIELD_VENT_FORM_RYUGA = ITEMS.register("drag_shield_vent_form_ryuga",
			() -> new RiderFormChangeItem(new Item.Properties(),"_drag_shield","ryuga","v_buckle_belt_ryuga",
					new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0,true,false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 40d&RiderDriverItem.isTransformingFromBlank(itemstack,player)){
                        AnimationUtil.playPose(player, riderName+".henshin");
                    }}}.setFormDelay(1).isGlowing().changeModel("ryuki_drag_shield.geo.json").addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> BLACK_DRAG_VISOR_ZWEI_VENT = ITEMS.register("black_drag_visor_zwei_vent",
			() -> new AdventCardItem(new Item.Properties(), "ryuga", BLACK_DRAG_VISOR.get(), BLACK_DRAG_VISOR_ZWEI.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> BIO_WINDER_VENT = ITEMS.register("bio_winder_vent",
			() -> new AdventCardItem(new Item.Properties(), "verde", BIO_VISOR.get(), BIO_WINDER.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> CLEAR_VENT = ITEMS.register("clear_vent",
			() -> new AdventCardItem(new Item.Properties(), "verde", BIO_VISOR.get(), "clear_vent")
					.useBasicModel().addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> SLASH_DAGGER_VENT = ITEMS.register("slash_dagger_vent",
			() -> new AdventCardItem(new Item.Properties(), "alternative", SLASH_VISOR.get(), SLASH_DAGGER.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> ACCELE_VENT = ITEMS.register("accele_vent",
			() -> new AdventCardItem(new Item.Properties(), "alternative", SLASH_VISOR.get(), "accele_vent").addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> ABYSS_SABER_VENT = ITEMS.register("abyss_saber_vent",
			() -> new AdventCardItem(new Item.Properties(), "abyss", ABYSS_VISOR.get(), ABYSS_SABER.get(), ABYSS_SABER.get()).addToList(RYUKI_TAB_ITEM));

	public static final DeferredItem<Item> ABYSS_CLAW_VENT = ITEMS.register("abyss_claw_vent",
			() -> new AdventCardItem(new Item.Properties(), "abyss", ABYSS_VISOR.get(), ABYSS_CLAW.get()).addToList(RYUKI_TAB_ITEM));


	/**
	 abyssmash
	 **/

	public static final DeferredItem<Item> BLANK_DECK = ITEMS.register("advent_deck_blank",
			() -> new AdventDeckItem(new Item.Properties()).addToList(RYUKI_TAB_ITEM).keepItem());
	public static final DeferredItem<Item> RYUKI_DECK = ITEMS.register("advent_deck_ryuki",
			() -> new AdventDeckItem(new Item.Properties()).addToList(RYUKI_TAB_ITEM).keepItem());
	public static final DeferredItem<Item> KNIGHT_DECK = ITEMS.register("advent_deck_knight",
			() -> new AdventDeckItem(new Item.Properties()).addToList(RYUKI_TAB_ITEM).keepItem());
	public static final DeferredItem<Item> ZOLDA_DECK = ITEMS.register("advent_deck_zolda",
			() -> new AdventDeckItem(new Item.Properties()).addToList(RYUKI_TAB_ITEM).keepItem());
	public static final DeferredItem<Item> OUJA_DECK = ITEMS.register("advent_deck_ouja",
			() -> new AdventDeckItem(new Item.Properties()).addToList(RYUKI_TAB_ITEM).keepItem());
	public static final DeferredItem<Item> SCISSORS_DECK = ITEMS.register("advent_deck_scissors",
			() -> new AdventDeckItem(new Item.Properties()).addToList(RYUKI_TAB_ITEM).keepItem());
	public static final DeferredItem<Item> RAIA_DECK = ITEMS.register("advent_deck_raia",
			() -> new AdventDeckItem(new Item.Properties()).addToList(RYUKI_TAB_ITEM).keepItem());
	public static final DeferredItem<Item> GAI_DECK = ITEMS.register("advent_deck_gai",
			() -> new AdventDeckItem(new Item.Properties()).addToList(RYUKI_TAB_ITEM).keepItem());
	public static final DeferredItem<Item> TIGER_DECK = ITEMS.register("advent_deck_tiger",
			() -> new AdventDeckItem(new Item.Properties()).addToList(RYUKI_TAB_ITEM).keepItem());
	public static final DeferredItem<Item> IMPERER_DECK = ITEMS.register("advent_deck_imperer",
			() -> new AdventDeckItem(new Item.Properties()).addToList(RYUKI_TAB_ITEM).keepItem());
	public static final DeferredItem<Item> VERDE_DECK = ITEMS.register("advent_deck_verde",
			() -> new AdventDeckItem(new Item.Properties()).addToList(RYUKI_TAB_ITEM).keepItem());
	public static final DeferredItem<Item> FEMME_DECK = ITEMS.register("advent_deck_femme",
			() -> new AdventDeckItem(new Item.Properties()).addToList(RYUKI_TAB_ITEM).keepItem());
	public static final DeferredItem<Item> RYUGA_DECK = ITEMS.register("advent_deck_ryuga",
			() -> new AdventDeckItem(new Item.Properties()).addToList(RYUKI_TAB_ITEM).keepItem());
	public static final DeferredItem<Item> ODIN_DECK = ITEMS.register("advent_deck_odin",
			() -> new AdventDeckItem(new Item.Properties()).addToList(RYUKI_TAB_ITEM).keepItem());
	public static final DeferredItem<Item> ABYSS_DECK = ITEMS.register("advent_deck_abyss",
			() -> new AdventDeckItem(new Item.Properties()).addToList(RYUKI_TAB_ITEM).keepItem());
	public static final DeferredItem<Item> FATALE_DECK = ITEMS.register("advent_deck_fatale",
			() -> new AdventDeckItem(new Item.Properties()).addToList(RYUKI_TAB_ITEM).keepItem());
	public static final DeferredItem<Item> ALTERNATIVE_DECK = ITEMS.register("advent_deck_alternative",
			() -> new AdventDeckItem(new Item.Properties()).addToList(RYUKI_TAB_ITEM).keepItem());
    public static final DeferredItem<Item> BLADE_DECK = ITEMS.register("advent_deck_blade",
            () -> new AdventDeckItem(new Item.Properties()).addToList(RYUKI_TAB_ITEM).keepItem());
	public static final DeferredItem<Item> RYUKI_SURVIVE_DECK = ITEMS.register("advent_deck_ryuki_survive",
			() -> new AdventDeckItem(new Item.Properties().rarity(Rarity.RARE)).addToList(RYUKI_TAB_ITEM));
	public static final DeferredItem<Item> KNIGHT_SURVIVE_DECK = ITEMS.register("advent_deck_knight_survive",
			() -> new AdventDeckItem(new Item.Properties().rarity(Rarity.RARE)).addToList(RYUKI_TAB_ITEM));
	public static final DeferredItem<Item> OUJA_SURVIVE_DECK = ITEMS.register("advent_deck_ouja_survive",
			() -> new AdventDeckItem(new Item.Properties().rarity(Rarity.RARE)).addToList(RYUKI_TAB_ITEM));
	public static final DeferredItem<Item> RAIA_SURVIVE_DECK = ITEMS.register("advent_deck_raia_survive",
			() -> new AdventDeckItem(new Item.Properties().rarity(Rarity.RARE)).addToList(RYUKI_TAB_ITEM));
	public static final DeferredItem<Item> RYUGA_SURVIVE_DECK = ITEMS.register("advent_deck_ryuga_survive",
			() -> new AdventDeckItem(new Item.Properties().rarity(Rarity.RARE)).addToList(RYUKI_TAB_ITEM));

	public static void register(IEventBus eventBus) {ITEMS.register(eventBus);}
}