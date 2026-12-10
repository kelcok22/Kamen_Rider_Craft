package com.kelco.kamenridercraft.item.reiwa;

import com.kelco.kamenridercraft.KamenRiderCraftCore;
import com.kelco.kamenridercraft.effects.EffectCore;
import com.kelco.kamenridercraft.item.base_items.*;
import com.kelco.kamenridercraft.item.reiwa.gavv.BlizzardsorbeiItem;
import com.kelco.kamenridercraft.item.reiwa.gavv.GavvwhipirItem;
import com.kelco.kamenridercraft.item.reiwa.gavv.GochipodItem;
import com.kelco.kamenridercraft.item.reiwa.gavv.HitpressItem;
import com.kelco.kamenridercraft.particle.ModParticles;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.List;

public class GavvRiderItems {

	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(KamenRiderCraftCore.MOD_ID);

	public static List<Item> GUMMY= new ArrayList<>();
	public static List<Item> SNACK= new ArrayList<>();
	public static List<Item> MARSHMALLOW= new ArrayList<>();
	public static List<Item> CHOCO= new ArrayList<>();
	public static List<Item> CANDY= new ArrayList<>();
	public static List<Item> CAKE= new ArrayList<>();
	public static List<Item> COOKIE= new ArrayList<>();
	public static List<Item> PANCAKE= new ArrayList<>();
	public static List<Item> MOCHI= new ArrayList<>();
	public static List<Item> PUDDING= new ArrayList<>();
	public static List<Item> CORN= new ArrayList<>();
	public static List<Item> COFFEE= new ArrayList<>();
	public static List<Item> ALA_MODE= new ArrayList<>();
	public static List<Item> ICE_CREAM= new ArrayList<>();
	public static List<Item> LEGEND= new ArrayList<>();
	public static List<Item> SHOWA_LEGEND= new ArrayList<>();
	public static List<Item> HALLOWEEN= new ArrayList<>();
	public static List<Item> SENTAI= new ArrayList<>();

	public static List<Item> NEED_ITEM_KICKIN_PUNCHIN= new ArrayList<>();

	public static final DeferredItem<Item> GAVV_LOGO = ITEMS.register("gavv_logo",
			() -> new BaseBannerPatternItem(TagKey.create(Registries.BANNER_PATTERN, ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID, "pattern_item/gavv")), new Item.Properties()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> BLANK_GOCHIZO = ITEMS.register("blank_gochizo",
			() -> new BaseItem(new Item.Properties()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> PROTOTYPE_CUP_GOCHIZO = ITEMS.register("prototype_cup_gochizo",
			() -> new BaseItem(new Item.Properties()).useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> HEATPRESS = ITEMS.register("heatpress",
			() -> new HitpressItem(new Item.Properties()).useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> GRANUTE_TOOTH = ITEMS.register("granute_tooth",
			() -> new BaseItem(new Item.Properties()).useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> POPPINGUMMY_GOCHIZO = ITEMS.register("poppingummy_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","gavv","henshin_belt_gavv_belt",
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false)
					,new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.GUMMI_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 34, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.GUMMI_PARTICLES2.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 34, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.GUMMI_PARTICLES3.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 34, 0, 0, 0, 1);
				}
			}.isGlowing().addToList(GUMMY,3).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> POPPINGUMMY_GOCHIZO_PEACH = ITEMS.register("poppingummy_gochizo_peach",
			() -> new RiderFormChangeItem(new Item.Properties(),"_peach","do_not_work","valenbuckle_belt")
					.useBasicModel().addToList(GUMMY).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> POPPINGUMMY_GOCHIZO_HONEY = ITEMS.register("poppingummy_gochizo_honey",
			() -> new RiderFormChangeItem(new Item.Properties(),"_honey","do_not_work","valenbuckle_belt")
					.useBasicModel().addToList(GUMMY).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> POPPINGUMMY_GOCHIZO_MUSCAT = ITEMS.register("poppingummy_gochizo_muscat",
			() -> new RiderFormChangeItem(new Item.Properties(),"_muscat","do_not_work","valenbuckle_belt")
					.useBasicModel().addToList(GUMMY).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> KICKINGUMMY_PUNCHINGUMMY_GOCHIZO_VALEN = ITEMS.register("kickingummy_punchingummy_gochizo_valen",
			() -> new RiderFormChangeItem(new Item.Properties(),"_kickin_punchin","valen_frappe_custom","vrastumgear_belt_frappe",
					new MobEffectInstance(EffectCore.PUNCH, 40, 1,true,false)
					,new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(EffectCore.BLIZZARD, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.GUMMI_PARTICLES2.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 34, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.GUMMI_PARTICLES3.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 34, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.BROWN_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}.isGlowing().addNeedItemList(NEED_ITEM_KICKIN_PUNCHIN).setModelName("poppingummy_gochizo").useBasicModel());

	public static final DeferredItem<Item> KICKINGUMMY_PUNCHINGUMMY_GOCHIZO = ITEMS.register("kickingummy_punchingummy_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_kickin_punchin","gavv","henshin_belt_gavv_belt_kickin",
					new MobEffectInstance(EffectCore.PUNCH, 40, 1,true,false)
					,new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.GUMMI_PARTICLES2.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 34, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.GUMMI_PARTICLES3.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 34, 0, 0, 0, 1);
				}
			}.isGlowing().addAlternative(KICKINGUMMY_PUNCHINGUMMY_GOCHIZO_VALEN.get()).addNeedItemList(NEED_ITEM_KICKIN_PUNCHIN).setModelName("poppingummy_gochizo").useBasicModel());


	public static final DeferredItem<Item> PUNCHINGUMMY_GOCHIZO_VALEN = ITEMS.register("punchingummy_gochizo_valen",
			() -> new RiderFormChangeItem(new Item.Properties(),"_punchin","valen_frappe_custom","vrastumgear_belt_frappe",
					new MobEffectInstance(EffectCore.PUNCH, 40, 1,true,false)
					,new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(EffectCore.BLIZZARD, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2,true,false)) {
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.GUMMI_PARTICLES2.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 34, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.BROWN_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}.isGlowing().setModelName("punchingummy_gochizo").useBasicModel());

	public static final DeferredItem<Item> PUNCHINGUMMY_GOCHIZO = ITEMS.register("punchingummy_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_punchin","gavv","henshin_belt_gavv_belt_punchin",
					new MobEffectInstance(EffectCore.PUNCH, 40, 1,true,false)
					,new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false)) {
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.GUMMI_PARTICLES2.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 34, 0, 0, 0, 1);
				}
			}.isGlowing().addAlternative(PUNCHINGUMMY_GOCHIZO_VALEN.get()).addShiftForm(KICKINGUMMY_PUNCHINGUMMY_GOCHIZO.get())
					.addToList(NEED_ITEM_KICKIN_PUNCHIN).addToList(GUMMY,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> KICKINGUMMY_GOCHIZO_VALEN = ITEMS.register("kickingummy_gochizo_valen",
			() -> new RiderFormChangeItem(new Item.Properties(),"_kickin","valen_frappe_custom","vrastumgear_belt_frappe",
					new MobEffectInstance(EffectCore.PUNCH, 40, 3,true,false)
					,new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(EffectCore.BLIZZARD, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.GUMMI_PARTICLES3.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 34, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.BROWN_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}.isGlowing().setModelName("kickingummy_gochizo").useBasicModel());

	public static final DeferredItem<Item> KICKINGUMMY_GOCHIZO = ITEMS.register("kickingummy_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_kickin","gavv","henshin_belt_gavv_belt_kickin",
					new MobEffectInstance(EffectCore.PUNCH, 40, 3,true,false)
					,new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.GUMMI_PARTICLES3.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 34, 0, 0, 0, 1);
				}
			}.isGlowing().addAlternative(KICKINGUMMY_GOCHIZO_VALEN.get()).addShiftForm(KICKINGUMMY_PUNCHINGUMMY_GOCHIZO.get()).addToList(NEED_ITEM_KICKIN_PUNCHIN)
					.addToList(GUMMY,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> FISHINGGUMMY_GOCHIZO = ITEMS.register("tsurigummy_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_fishingummy","gavv","henshin_belt_gavv_belt",
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false)
					,new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.GUMMI_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 34, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.GUMMI_PARTICLES2.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 34, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.GUMMI_PARTICLES3.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 34, 0, 0, 0, 1);
				}
			}.setSlotOneAbility("fish", 1).isGlowing().addToList(GUMMY,1).useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> ZAKUZAKUCHIPS_GOCHIZO = ITEMS.register("zakuzakuchips_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_zakuzaku_chips","gavv","henshin_belt_gavv_belt_zakuzaku",
					new MobEffectInstance(EffectCore.SLASH, 40, 1,true,false)
					,new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.SNACK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 40, 0, 0, 0, 1);
				}
			}.isGlowing().addToList(SNACK,5).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> ZAKUZAKUCHIPS_GOCHIZO_GARLIC = ITEMS.register("zakuzakuchips_gochizo_garlic",
			() -> new RiderFormChangeItem(new Item.Properties(),"_garlic","do_not_work","valenbuckle_belt")
					.useBasicModel().addToList(SNACK).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> ZAKUZAKUCHIPS_GOCHIZO_BARLIC = ITEMS.register("zakuzakuchips_gochizo_barbecue",
			() -> new RiderFormChangeItem(new Item.Properties(),"_barbecue","do_not_work","valenbuckle_belt")
					.useBasicModel().addToList(SNACK).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());


	public static final DeferredItem<Item> HIRIHIRICHIPS_GOCHIZO = ITEMS.register("hirihirichips_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_zakuzaku_chips","gavv","henshin_belt_gavv_belt_hirihiri",
					new MobEffectInstance(EffectCore.FIRE_SLASH, 40, 1,true,false)
					,new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.SNACK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 40, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ParticleTypes.FLAME,
							player.getX(), player.getY()+1,
							player.getZ(), 30, 0, 0, 0, 0.2);
				}
			}.isGlowing().addToList(SNACK,3).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> FUWAMALLOW_GOCHIZO = ITEMS.register("fuwamallow_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_fuwamallow","gavv","henshin_belt_gavv_belt_fuwamallow",
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false)
					,new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.MARSHMALLOW_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 40, 0, 0, 0, 1);
				}
			}.isGlowing().addToList(MARSHMALLOW,5).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> FUWAMALLOW_GOCHIZO_LEMON = ITEMS.register("fuwamallow_gochizo_lemon",
			() -> new RiderFormChangeItem(new Item.Properties(),"_lemon","do_not_work","valenbuckle_belt")
					.useBasicModel().addToList(MARSHMALLOW).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> MARUMALLOW_GOCHIZO = ITEMS.register("marumallow_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_marumallow","gavv","henshin_belt_gavv_belt_marumallow",
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false)
					,new MobEffectInstance(EffectCore.BIG, 40, 0,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.MARSHMALLOW_PARTICLES.get(),
							player.getX(), player.getY()+2,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			} .isGlowing().changeModel("gavv_marumallow.geo.json").changeBeltModel("geo/belts/gavv_marumallow_belt.geo.json").addToList(MARSHMALLOW,2).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> CHOCODAN_GOCHIZO = ITEMS.register("chocodan_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_chocodan","gavv","henshin_belt_gavv_belt_chocodan",
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false)
					,new MobEffectInstance(EffectCore.SHOT_BOOST, 40, 0,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.CHOCO_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 40, 0, 0, 0, 1);
				}
			}.isGlowing().addToList(CHOCO,9).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> CHOCODAN_GOCHIZO_STRAWBERRY  = ITEMS.register("chocodan_gochizo_strawberry",
			() -> new RiderFormChangeItem(new Item.Properties(),"_strawberry","do_not_work","valenbuckle_belt")
					.useBasicModel().addToList(CHOCO).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> CHOCODAN_GOCHIZO_MATCHA  = ITEMS.register("chocodan_gochizo_matcha",
			() -> new RiderFormChangeItem(new Item.Properties(),"_matcha","do_not_work","valenbuckle_belt")
					.useBasicModel().addToList(CHOCO).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> CHOCODON_GOCHIZO = ITEMS.register("chocodon_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","valen","valenbuckle_belt",
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false)
					,new MobEffectInstance(EffectCore.SHOT_BOOST, 40, 0,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.CHOCO_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 40, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.GREY_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 40, 0, 0, 0, 1);
				}
			}.isGlowing().addToList(CHOCO,9).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> CHOCOLD_GOCHIZO = ITEMS.register("chocold_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON),"_chocold","valen","valenbuckle_belt",
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1,true,false)
					,new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false)
					,new MobEffectInstance(MobEffects.HUNGER, 40, 2,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.CHOCO_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 40, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 40, 0, 0, 0, 1);
				}
			}.isGlowing().changeModel("valen.geo.json").useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> GURUCAN_GOCHIZO_VALEN = ITEMS.register("gurucan_gochizo_valen",
			() -> new RiderFormChangeItem(new Item.Properties(),"_gurucan","valen_frappe_custom","vrastumgear_belt_frappe",
					new MobEffectInstance(EffectCore.GRAVITY, 40, 0,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 1,true,false),
					new MobEffectInstance(EffectCore.BLIZZARD, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2,true,false)) {
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.CANDY_PARTICLES.get(),
							player.getX(), player.getY() + 1,
							player.getZ(), 20, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.CANDY_PARTICLES2.get(),
							player.getX(), player.getY() + 1,
							player.getZ(), 20, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.CANDY_PARTICLES3.get(),
							player.getX(), player.getY() + 1,
							player.getZ(), 20, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.CANDY_PARTICLES4.get(),
							player.getX(), player.getY() + 1,
							player.getZ(), 20, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.BROWN_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}.isGlowing().setModifiedPosition("big_shoes.modifier").setModifiedPositionLayer("position_1").setModelName("gurucan_gochizo").useBasicModel());


	public static final DeferredItem<Item> GURUCAN_GOCHIZO = ITEMS.register("gurucan_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_gurucan","gavv","henshin_belt_gavv_belt_gurucan",
					new MobEffectInstance(EffectCore.BIG, 40, 0,true,false)
					,new MobEffectInstance(EffectCore.GRAVITY, 40, 0,true,false)
					,new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1,true,false)
					,new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 1,true,false)) {
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.CANDY_PARTICLES.get(),
							player.getX(), player.getY() + 2,
							player.getZ(), 20, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.CANDY_PARTICLES2.get(),
							player.getX(), player.getY() + 2,
							player.getZ(), 20, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.CANDY_PARTICLES3.get(),
							player.getX(), player.getY() + 2,
							player.getZ(), 20, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.CANDY_PARTICLES4.get(),
							player.getX(), player.getY() + 2,
							player.getZ(), 20, 0, 0, 0, 1);
				}
			}.isGlowing().addAlternative(GURUCAN_GOCHIZO_VALEN.get()).addToList(CANDY,5).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> GURUCAN_GOCHIZO_MILK  = ITEMS.register("gurucan_gochizo_matcha_milk",
			() -> new RiderFormChangeItem(new Item.Properties(),"_matcha milk","do_not_work","valenbuckle_belt")
					.useBasicModel().addToList(CANDY).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> GURUCAN_GOCHIZO_ORANGE  = ITEMS.register("gurucan_gochizo_orange",
			() -> new RiderFormChangeItem(new Item.Properties(),"_orange","do_not_work","valenbuckle_belt")
					.useBasicModel().addToList(CANDY).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> VROCAN_GOCHIZO = ITEMS.register("vrocan_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_gurucan","do_not_work","henshin_belt_gavv_belt")
					.isGlowing().addToList(CANDY,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> BAKUCAN_GOCHIZO = ITEMS.register("bakucan_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_bakucan","gavv","henshin_belt_gavv_belt_bakucan",
					new MobEffectInstance(EffectCore.BIG, 40, 0,true,false)
					,new MobEffectInstance(EffectCore.GRAVITY, 40, 0,true,false)
					,new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1,true,false)
					,new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 1,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.CANDY_PARTICLES.get(),
							player.getX(), player.getY() + 2,
							player.getZ(), 20, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.CANDY_PARTICLES2.get(),
							player.getX(), player.getY() + 2,
							player.getZ(), 20, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.CANDY_PARTICLES3.get(),
							player.getX(), player.getY() + 2,
							player.getZ(), 20, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.CANDY_PARTICLES4.get(),
							player.getX(), player.getY() + 2,
							player.getZ(), 20, 0, 0, 0, 1);
				}
			}.setSlotOneAbility("cannon", 1).isGlowing().addToList(CANDY,3).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> PARTEA_GOCHIZO = ITEMS.register("partea_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_partea","gavv","henshin_belt_gavv_belt_partea",
					new MobEffectInstance(EffectCore.PUNCH, 40, 1,true,false)
					,new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}.isGlowing().useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> KINCHOCO_GOCHIZO = ITEMS.register("kinchoco_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_kinchoco","gavv","henshin_belt_gavv_belt_kinchoco",
					new MobEffectInstance(EffectCore.SHOT_BOOST, 40, 1,true,false)
					,new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.GOLD_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}.isGlowing().useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> UIROU_GOCHIZO = ITEMS.register("uirou_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_uirou","gavv","henshin_belt_gavv_belt_uirou",
					new MobEffectInstance(EffectCore.SLASH, 40, 1,true,false)
					,new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}.isGlowing().useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> MENSEN_GOCHIZO = ITEMS.register("mensen_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_mensen","gavv","henshin_belt_gavv_belt_mensen",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0,true,false)
					,new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.PINK_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}.isGlowing().useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> TAKOSEN_GOCHIZO = ITEMS.register("takosen_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_takosen","gavv","henshin_belt_gavv_belt_takosen",
					new MobEffectInstance(EffectCore.LONG_ARM, 40, 1,true,false)
					,new MobEffectInstance(MobEffects.DIG_SPEED, 40, 1,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}.isGlowing().useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> NINGYO_GOCHIZO = ITEMS.register("ningyo_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_ningyo","gavv","henshin_belt_gavv_belt_ningyo",
					new MobEffectInstance(EffectCore.SLASH, 40, 1,true,false)
					,new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}.isGlowing().useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> BUSHEL_GOCHIZO = ITEMS.register("bushel_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_bushel","valen","henshin_belt_gavv_belt_bushel",
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0,true,false)
					,new MobEffectInstance(EffectCore.EXPLOSION_SLASH, 40, 0,true,false)
					,new MobEffectInstance(EffectCore.CHRISTMAS, 40, 0,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}.isGlowing().addToList(CAKE,5).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> KUNGFU_RAMEN_GOCHIZO = ITEMS.register("kungfu_ramen_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_shieldsnack","gavv","henshin_belt_gavv_belt_shieldsnack",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0,true,false)
					,new MobEffectInstance(EffectCore.PUNCH, 40, 2,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.SNACK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 40, 0, 0, 0, 1);
				}
			}.isGlowing().useBasicModel().addToList(SNACK,2).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> CHOCO_TREASURE_GOCHIZO = ITEMS.register("choco_treasure_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_shieldsnack","gavv","henshin_belt_gavv_belt_choco_treasure",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0,true,false)
					,new MobEffectInstance(EffectCore.PUNCH, 40, 2,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.SNACK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 40, 0, 0, 0, 1);

					((ServerLevel) player.level()).sendParticles(ModParticles.CHOCO_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 40, 0, 0, 0, 1);
				}
			}.isGlowing().addNeedForm(KUNGFU_RAMEN_GOCHIZO.get()).useBasicModel().addToList(CHOCO,3).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> UMAIBO_GOCHIZO = ITEMS.register("umaibo_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_shot_snack","gavv","henshin_belt_gavv_belt_shot_snack",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0,true,false)
					,new MobEffectInstance(EffectCore.PUNCH, 40, 2,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.SNACK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 40, 0, 0, 0, 1);
				}
			}.isGlowing().hasCape().useBasicModel().addToList(CORN,3).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> CAKING_GOCHIZO = ITEMS.register("caking_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON),"_caking","gavv","henshin_belt_gavv_belt_caking",
					new MobEffectInstance(MobEffects.HUNGER, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 10, 0, 0, 0, 1);
				}
			}.isGlowing().hasCape().addToList(CAKE,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> BLIZZARDSORBEI_GOCHIZO = ITEMS.register("blizzardsorbei_gochizo",
			() -> new BlizzardsorbeiItem(new Item.Properties().rarity(Rarity.UNCOMMON),"_blizzardsorbet","gavv","henshin_belt_gavv_belt_blizzardsorbet",
					new MobEffectInstance(EffectCore.BLIZZARD, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.CYAN_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 40, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 40, 0, 0, 0, 1);
				}
			}.isGlowing().addToList(ICE_CREAM,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> GOCHIPOD_MASTER = ITEMS.register("gochipod_master",
			() -> new RiderFormChangeItem(new Item.Properties(),"_master","gavv","henshin_belt_gavv_belt_master",
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 6,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.GUMMI_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 300, 0, 0, 0, 1);
				}
			}.isGlowing().useBasicModel().setModelName("gochipod"));


	public static final DeferredItem<Item> GOCHIPOD = ITEMS.register("gochipod",
			() -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.RARE),"_over","gavv","henshin_belt_gavv_belt_over",
					new MobEffectInstance(EffectCore.PUNCH, 40, 6,true,false),
					new MobEffectInstance(EffectCore.EXPLOSION_PUNCH, 40, 0,true,false),
					new MobEffectInstance(EffectCore.GRAVITY, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.GUMMI_PARTICLES3.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 300, 0, 0, 0, 1);

				}
			}.isGlowing().addSwitchForm(GOCHIPOD_MASTER.get()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> GOCHIPOD_EMPTY = ITEMS.register("gochipod_empty",
			() -> new GochipodItem(new Item.Properties())
					.useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));



	public static final DeferredItem<Item> AMAZINGGUMMY = ITEMS.register("amazingummy_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.RARE),"_amazingummy","gavv","henshin_belt_gavv_belt_amazingummy",
					new MobEffectInstance(EffectCore.PUNCH, 40, 5,true,false),
					new MobEffectInstance(EffectCore.FIRE_PUNCH, 40, 0,true,false),
					new MobEffectInstance(EffectCore.RADAR, 40, 0,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 2,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ParticleTypes.FLAME,
							player.getX(), player.getY()+1,
							player.getZ(), 300, 0, 0, 0, 0.2);
				}
			}.isGlowing().useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> HEXENHEIM_GOCHIZO = ITEMS.register("hexenheim_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.RARE),"_hexenheim","gavv","henshin_belt_gavv_belt_hexenheim",
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
					new MobEffectInstance(EffectCore.SLASH, 40, 3,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.GUMMI_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 34, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.GUMMI_PARTICLES2.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 34, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.GUMMI_PARTICLES3.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 34, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.CHOCO_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 34, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.MARSHMALLOW_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 34, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.CANDY_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 34, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.CANDY_PARTICLES2.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 34, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.CANDY_PARTICLES3.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 34, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.CANDY_PARTICLES4.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 34, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.PUDDING_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 34, 0, 0, 0, 1);
				}
			}.isGlowing().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> UEHOUSE_GOCHIZO = ITEMS.register("uehouse_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","vrastumgear_belt")
					.isGlowing().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());


	public static final DeferredItem<Item> DOUMARU_GOCHIZO = ITEMS.register("doumaru_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_doumaru","valen","valenbuckle_belt",
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false)
					,new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.CHOCO_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 40, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 10, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.CYAN_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 10, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.YELLOW_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 10, 0, 0, 0, 1);
				}
			}.isGlowing().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> FRAPPEIS_GOCHIZO = ITEMS.register("frappeis_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON),"","valen_frappe_custom","vrastumgear_belt_frappe",
					new MobEffectInstance(EffectCore.BLIZZARD, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.BROWN_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}
					.isGlowing().useBasicModel().addToList(COFFEE,3).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> CHOCORAPPA_GOCHIZO = ITEMS.register("chocorappa_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON),"_parfait_mode","valen_frappe_custom","vrastumgear_belt_parfait",
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 3,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.BROWN_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.PINK_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}.isGlowing().hasCape().useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> DOPPUDDING_GOCHIZO = ITEMS.register("doppudding_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","vram","vrastumgear_belt",
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false)
					,new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.PUDDING_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}.isGlowing().useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> PURUJELLY_GOCHIZO = ITEMS.register("purujelly_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_jelly","vram","vrastumgear_belt_jelly",
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false)
					,new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false)
					,new MobEffectInstance(EffectCore.STEALTH, 40, 1,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.PINK_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}.isGlowing().useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> PURUJELLY_NOIR_GOCHIZO = ITEMS.register("purujelly_noir_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_jellynoir","vram","vrastumgear_belt_jelly_noir",
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false)
					,new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false)
					,new MobEffectInstance(EffectCore.STEALTH, 40, 1,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.DARK_RED_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}.isGlowing().useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));


	public static final DeferredItem<Item> PUDDINTE_GOCHIZO = ITEMS.register("puddinte_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON),"_a_la_mode","vram","vrastumgear_belt_mode",
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1,true,false)
					,new MobEffectInstance(MobEffects.JUMP, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.PUDDING_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 200, 0, 0, 0, 1);

					((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}.isGlowing().useBasicModel().addToList(ALA_MODE,3).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> SHOUMA_DOPPUDDING_GOCHIZO = ITEMS.register("shouma_doppudding_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","vrastumgear_belt")
					.isGlowing().addToList(PUDDING,3).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> PRUJELLY_GOCHIZO = ITEMS.register("prujelly_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","vrastumgear_belt")
					.isGlowing().addToList(PUDDING,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> SPARKINGUMMY_GOCHIZO = ITEMS.register("sparkingummy_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","bitter_gavv","henshin_belt_bitter_gavv_belt",
					new MobEffectInstance(MobEffects.REGENERATION, 40, 1,true,false)
					,new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false)) {
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.BROWN_SPARK_PARTICLES.get(),
							player.getX(), player.getY() + 1,
							player.getZ(), 100, 0, 0, 0, 0.1);
				}
			}.isGlowing().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> BREACOOKIE_GOCHIZO = ITEMS.register("breacookie_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_cookie","bitter_gavv","henshin_belt_bitter_gavv_belt",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1,true,false)
					,new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(new ItemParticleOption(ParticleTypes.ITEM, new ItemStack(Items.COOKIE)),
							player.getX(), player.getY()+1,
							player.getZ(), 300, 0, 0, 0, 0.2);
				}
			}.isGlowing().changeModel("bitter_gavv.geo.json").addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> BAKIBAKISTICK_GOCHIZO = ITEMS.register("bakibakistick_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_bakibaki_stick","bitter_gavv","henshin_belt_bitter_gavv_belt",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0,true,false)
					,new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false)
					,new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.SNACK_PARTICLES.get(),
							player.getX(), player.getY() + 1,
							player.getZ(), 100, 0, 0, 0, 1);
				}
			}.isGlowing().changeModel("bitter_gavv.geo.json").addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> MARBLEBREACOOKIE_GOCHIZO = ITEMS.register("marble_breacookie_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_marblebreacookie","bitter_gavv","henshin_belt_bitter_gavv_belt",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1,true,false)
					,new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(new ItemParticleOption(ParticleTypes.ITEM, new ItemStack(Items.COOKIE)),
							player.getX(), player.getY()+1,
							player.getZ(), 300, 0, 0, 0, 0.2);
				}
			}.isGlowing().changeModel("bitter_gavv.geo.json").addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());


	public static final DeferredItem<Item> VROCANSPICY_GOCHIZO = ITEMS.register("vrocanspicy_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_bitter_gavv_belt")
					.isGlowing().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> TERROR_GOCHIZO_C3 = ITEMS.register("terror_gochizo_c3",
			() -> new RiderFormChangeItem(new Item.Properties(),"_c3","caries","henshin_belt_caries_gavv_belt_c3",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false)
					,new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 3,true,false)
					,new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(),
							player.getX(), player.getY() + 1,
							player.getZ(), 200, 0, 0, 0, 0.1);
					((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
							player.getX(), player.getY() + 1,
							player.getZ(), 50, 0, 0, 0, 0.1);
					((ServerLevel) player.level()).sendParticles(ModParticles.PURPLE_SPARK_PARTICLES.get(),
							player.getX(), player.getY() + 1,
							player.getZ(), 50, 0, 0, 0, 0.1);
				}
			}.isGlowing().changeModel("default_cape.geo.json").hasCape().useBasicModel().setModelName("terror_gochizo"));

	public static final DeferredItem<Item> TERROR_GOCHIZO = ITEMS.register("terror_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","caries","henshin_belt_caries_gavv_belt",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1,true,false)
					,new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.WHITE_SPARK_PARTICLES.get(),
							player.getX(), player.getY() + 1,
							player.getZ(), 200, 0, 0, 0, 0.1);
					((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
							player.getX(), player.getY() + 1,
							player.getZ(), 50, 0, 0, 0, 0.1);
					((ServerLevel) player.level()).sendParticles(ModParticles.PURPLE_SPARK_PARTICLES.get(),
							player.getX(), player.getY() + 1,
							player.getZ(), 50, 0, 0, 0, 0.1);
				}
			}.isGlowing().addSwitchForm(TERROR_GOCHIZO_C3.get()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> COOKIEKIE_GOCHIZO = ITEMS.register("cookiekie_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_cookiekie","do_not_work","valenbuckle_belt")
					.addToList(COOKIE,5).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> BYUNBEI_GOCHIZO = ITEMS.register("byunbei_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_byunbei","do_not_work","valenbuckle_belt")
					.addToList(COOKIE,4).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> ELEGANMACARON_GOCHIZO = ITEMS.register("eleganmacaron_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_eleganmacaron","do_not_work","valenbuckle_belt")
					.addToList(COOKIE,4).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> CARAMELMEL_GOCHIZO = ITEMS.register("caramelmel_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_caramelmel","do_not_work","valenbuckle_belt")
					.addToList(CANDY,2).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> POPBURN_GOCHIZO = ITEMS.register("popburn_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_popburn","do_not_work","valenbuckle_belt")
					.addToList(CORN,3).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> POPBURN_GOCHIZO_CARAMEL = ITEMS.register("popburn_gochizo_caramel",
			() -> new RiderFormChangeItem(new Item.Properties(),"_popburn","do_not_work","valenbuckle_belt")
					.addToList(CORN).useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> OSHIRUKO_GOCHIZO = ITEMS.register("oshiruko_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_oshiruko","do_not_work","valenbuckle_belt")
					.addToList(MARSHMALLOW,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> BUBBLERAMUNE_GOCHIZO = ITEMS.register("bubbleramune_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_bubbleramune","do_not_work","valenbuckle_belt")
					.addToList(CANDY,2).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> BUBBLERAMUNEPEACH_GOCHIZO = ITEMS.register("bubbleramune_gochizo_peach",
			() -> new RiderFormChangeItem(new Item.Properties(),"_bubbleramune_peach","do_not_work","valenbuckle_belt")
					.addToList(CANDY,2).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> WAFUSAKU_GOCHIZO = ITEMS.register("wafusaku_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_wafusaku","do_not_work","valenbuckle_belt")
					.addToList(PANCAKE,2).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> MOFUPACHI_GOCHIZO = ITEMS.register("mofupachi_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_mofupachi","do_not_work","valenbuckle_belt")
					.addToList(CANDY,2).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> HAGIGORO_GOCHIZO = ITEMS.register("hagigoro_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_hagigoro","do_not_work","valenbuckle_belt")
					.addToList(MOCHI,2).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> HOTCAKEN_GOCHIZO = ITEMS.register("hotcaken_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_hotcaken","do_not_work","valenbuckle_belt")
					.addToList(PANCAKE,2).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> HAPPIMUFFI_GOCHIZO = ITEMS.register("happimuffi_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_happimuffi","do_not_work","valenbuckle_belt")
					.addToList(CAKE).useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> KONPEITON_GOCHIZO = ITEMS.register("konpeiton_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_konpeiton","do_not_work","valenbuckle_belt")
					.addToList(CANDY).useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));


	public static final DeferredItem<Item> CREPUNA_GOCHIZO = ITEMS.register("crepuna_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_crepuna","do_not_work","valenbuckle_belt")
					.addToList(PANCAKE,2).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> AMONDCOKIKKIE_GOCHIZO = ITEMS.register("amondcokikkie_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_amondcokikkie","do_not_work","valenbuckle_belt")
					.addToList(COOKIE,2).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> DORANOSUKE_GOCHIZO = ITEMS.register("doranosuke_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_doranosuke","do_not_work","valenbuckle_belt")
					.addToList(PANCAKE,2).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> MITARAMOTTI_GOCHIZO = ITEMS.register("mitaramotti_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_mitaramotti","do_not_work","valenbuckle_belt")
					.addToList(MOCHI,2).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> MOGIMARU_GOCHIZO = ITEMS.register("mogimaru_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_mogimaru","do_not_work","valenbuckle_belt")
					.addToList(MOCHI,2).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> SPORKI_GOCHIZO = ITEMS.register("sporki_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_sporki","do_not_work","valenbuckle_belt")
					.addToList(CAKE,2).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> GUMGUMGUM_GOCHIZO = ITEMS.register("gumgumgum_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_gumgumgum","do_not_work","valenbuckle_belt")
					.addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> MORIAGARAMUNE_GOCHIZO = ITEMS.register("morinagaramune_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_morinagaramune","do_not_work","valenbuckle_belt")
					.addToList(CANDY,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> ANGELPIE_GOCHIZO = ITEMS.register("angelpie_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_angelpie","do_not_work","valenbuckle_belt")
					.addToList(MARSHMALLOW,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> ARTCANDY_GOCHIZO = ITEMS.register("artcandy_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_artcandy","do_not_work","valenbuckle_belt")
					.addToList(CANDY,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> BONCHIAGE_GOCHIZO = ITEMS.register("bonchiage_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_bonchiage","do_not_work","valenbuckle_belt")
					.addToList(SNACK,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> CHOCOBALL_GOCHIZO = ITEMS.register("chocoball_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_chocoball","do_not_work","valenbuckle_belt")
					.addToList(CHOCO,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> CHOCOPIE_GOCHIZO = ITEMS.register("chocopie_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_chocopie","do_not_work","valenbuckle_belt")
					.addToList(COOKIE,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> CRUNKY_GOCHIZO = ITEMS.register("crunky_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_crunky","do_not_work","valenbuckle_belt")
					.addToList(CHOCO,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> CUSTARDCAKE_GOCHIZO = ITEMS.register("custardcake_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_custardcake","do_not_work","valenbuckle_belt")
					.addToList(CAKE,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> GHANA_GOCHIZO = ITEMS.register("ghana_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_ghana","do_not_work","valenbuckle_belt")
					.addToList(CHOCO,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> HAPPYTURN_GOCHIZO = ITEMS.register("happyturn_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_happyturn","do_not_work","valenbuckle_belt")
					.addToList(SNACK,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> HICHEW_GOCHIZO = ITEMS.register("hichew_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_hichew","do_not_work","valenbuckle_belt")
					.addToList(GUMMY,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> KOALAMARCH_GOCHIZO = ITEMS.register("koalamarch_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_koalamarch","do_not_work","valenbuckle_belt")
					.addToList(COOKIE,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> MEITOALPHABET_GOCHIZO = ITEMS.register("meitoalphabet_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_meitoalphabet","do_not_work","valenbuckle_belt")
					.addToList(CHOCO,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> MOONLIGHTCOOKIE_GOCHIZO = ITEMS.register("moonlightcookie_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_moonlight","do_not_work","valenbuckle_belt")
					.addToList(COOKIE,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> OTTOTTO_GOCHIZO = ITEMS.register("ottotto_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_ottotto","do_not_work","valenbuckle_belt")
					.addToList(SNACK,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> PIENOMI_GOCHIZO = ITEMS.register("pienomi_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_pienomi","do_not_work","valenbuckle_belt")
					.addToList(COOKIE,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> PEANUTAGE_GOCHIZO = ITEMS.register("peanutage_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_peanutage","do_not_work","valenbuckle_belt")
					.addToList(SNACK,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> PUKUPUKUTAI_GOCHIZO = ITEMS.register("pukupukutai_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_pukupukutai","do_not_work","valenbuckle_belt")
					.addToList(COOKIE,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> TARAKOMENTAIKO_GOCHIZO = ITEMS.register("tarakomentaiko_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_tarakomentaiko","do_not_work","valenbuckle_belt")
					.addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> TOPPO_GOCHIZO = ITEMS.register("toppo_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_toppo","do_not_work","valenbuckle_belt")
					.addToList(COOKIE,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> TIROLCHOCOLATE_GOCHIZO = ITEMS.register("tirolchocolate_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_tirolchocolate","do_not_work","valenbuckle_belt")
					.addToList(CHOCO,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> TIROLCHOCOLATE_GOCHIZO_VARIETY = ITEMS.register("tirolchocolate_gochizo_variety",
			() -> new RiderFormChangeItem(new Item.Properties(),"_tirolchocolate","valen","henshin_belt_gavv_belt_chocodan",
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false)
					,new MobEffectInstance(EffectCore.SHOT_BOOST, 40, 0,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.CHOCO_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 40, 0, 0, 0, 1);
				}
			}.isGlowing().addToList(CHOCO,2).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> STRAWBERRYJELLYTIROL_GOCHIZO = ITEMS.register("strawberryjellytirol_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_strawberryjellytirol","do_not_work","valenbuckle_belt")
					.addToList(CHOCO,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> NOUGATTIROL_GOCHIZO = ITEMS.register("nougattirol_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_nougattirol","do_not_work","valenbuckle_belt")
					.addToList(CHOCO,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> MILKTIROL_GOCHIZO = ITEMS.register("milktirol_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_milktirol","do_not_work","valenbuckle_belt")
					.addToList(CHOCO,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> BISPINKTIROL_GOCHIZO = ITEMS.register("bispinktirol_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_bispinktirol","do_not_work","valenbuckle_belt")
					.addToList(CHOCO,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> WHITEANDCOOKIESTIROL_GOCHIZO = ITEMS.register("whiteandcookiestirol_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_whiteandcookiestirol","do_not_work","valenbuckle_belt")
					.addToList(CHOCO,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> CRUNCHTIROL_GOCHIZO = ITEMS.register("crunchtirol_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_crunchtirol","do_not_work","valenbuckle_belt")
					.addToList(CHOCO,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> ALMONDTIROL_GOCHIZO = ITEMS.register("almondtirol_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_almondtirol","do_not_work","valenbuckle_belt")
					.addToList(CHOCO,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> BISBLUETIROL_GOCHIZO = ITEMS.register("bisbluetirol_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_bisbluetirol","do_not_work","valenbuckle_belt")
					.addToList(CHOCO,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> TERIYAKI_UMAIBO_GOCHIZO = ITEMS.register("teriyaki_umaibo_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_umaibo","do_not_work","valenbuckle_belt")
					.addToList(CORN,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> SALAD_UMAIBO_GOCHIZO = ITEMS.register("salad_umaibo_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_umaibo","do_not_work","valenbuckle_belt")
					.addToList(CORN,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> TONKATSU_UMAIBO_GOCHIZO = ITEMS.register("tonkatsu_umaibo_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_umaibo","do_not_work","valenbuckle_belt")
					.addToList(CORN,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> POTAGE_UMAIBO_GOCHIZO = ITEMS.register("potage_umaibo_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_umaibo","do_not_work","valenbuckle_belt")
					.addToList(CORN,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> NATTO_UMAIBO_GOCHIZO = ITEMS.register("natto_umaibo_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_umaibo","do_not_work","valenbuckle_belt")
					.addToList(CORN,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> SALAMI_UMAIBO_GOCHIZO = ITEMS.register("salami_umaibo_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_umaibo","do_not_work","valenbuckle_belt")
					.addToList(CORN,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> TAKOYAKI_UMAIBO_GOCHIZO = ITEMS.register("takoyaki_umaibo_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_umaibo","do_not_work","valenbuckle_belt")
					.addToList(CORN,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> MENTAIKO_UMAIBO_GOCHIZO = ITEMS.register("mentaiko_umaibo_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_umaibo","do_not_work","valenbuckle_belt")
					.addToList(CORN,1).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> CHARAPAKI_GOCHIZO = ITEMS.register("charapaki_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_charapaki","gavv","henshin_belt_gavv_belt_charapaki",
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false)
					,new MobEffectInstance(EffectCore.SHOT_BOOST, 40, 0,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.CHOCO_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 40, 0, 0, 0, 1);
				}
			}.isGlowing().addToList(CHOCO,3).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> CHARAPAKI_GOCHIZO_SPECIAL = ITEMS.register("charapaki_gochizo_special",
			() -> new RiderFormChangeItem(new Item.Properties(),"_charapaki_special","gavv","henshin_belt_gavv_belt_charapaki_special",
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0,true,false)
					,new MobEffectInstance(EffectCore.SHOT_BOOST, 40, 0,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.CHOCO_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 40, 0, 0, 0, 1);
				}
			}.isGlowing().addToList(CHOCO,3).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> OPE_DUMMY_GOCHIZO = ITEMS.register("ope_dummy_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> PLE_DUMMY_GOCHIZO = ITEMS.register("ple_dummy_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> POPPINGUMMY_GOCHIZO_HALLOWEEN = ITEMS.register("poppingummy_gochizo_halloween",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> CHOCOZON_GOCHIZO = ITEMS.register("chocozon_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> DORACAN_GOCHIZO = ITEMS.register("doracan_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> PUMPKIN_GOCHIZO = ITEMS.register("pumpkin_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> POPPINGUMMY_GOCHIZO_CHARADECO = ITEMS.register("poppingummy_gochizo_charadeco_ver",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> MERRYCHRISTMAS_GOCHIZO = ITEMS.register("merrychristmas_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_merrychristmas","do_not_work","valenbuckle_belt")
					.addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> KAMENRIDERGUMMY_GOCHIZO = ITEMS.register("kamenridergummy_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_kamenridergummy","do_not_work","valenbuckle_belt")
					.addToList(GUMMY,2).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).useBasicModel());

	public static final DeferredItem<Item> ZEZTZ_GOCHIZO = ITEMS.register("zeztz_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> GAVV_GOCHIZO = ITEMS.register("gavv_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> VALEN_GOCHIZO = ITEMS.register("valen_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> VRAM_GOCHIZO = ITEMS.register("vram_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> GOTCHARD_GOCHIZO = ITEMS.register("gotchard_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> GEATS_GOCHIZO = ITEMS.register("geats_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> REVI_GOCHIZO = ITEMS.register("revi_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> VICE_GOCHIZO = ITEMS.register("vice_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> SABER_GOCHIZO = ITEMS.register("saber_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> ZERO_ONE_GOCHIZO = ITEMS.register("zero_one_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> ZI_O_GOCHIZO = ITEMS.register("zi_o_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> BUILD_GOCHIZO = ITEMS.register("build_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> EX_AID_GOCHIZO = ITEMS.register("ex_aid_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> GHOST_GOCHIZO = ITEMS.register("ghost_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> DRIVE_GOCHIZO = ITEMS.register("drive_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> GAIM_GOCHIZO = ITEMS.register("gaim_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> WIZARD_GOCHIZO = ITEMS.register("wizard_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> FOURZE_GOCHIZO = ITEMS.register("fourze_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> OOO_GOCHIZO = ITEMS.register("ooo_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> W_GOCHIZO = ITEMS.register("w_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> DECADE_GOCHIZO = ITEMS.register("decade_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> KIVA_GOCHIZO = ITEMS.register("kiva_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> DEN_O_GOCHIZO = ITEMS.register("den_o_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> KABUTO_GOCHIZO = ITEMS.register("kabuto_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> HIBIKI_GOCHIZO = ITEMS.register("hibiki_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> BLADE_GOCHIZO = ITEMS.register("blade_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> FAIZ_GOCHIZO = ITEMS.register("faiz_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> RYUKI_GOCHIZO = ITEMS.register("ryuki_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> AGITO_GOCHIZO = ITEMS.register("agito_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> KUUGA_GOCHIZO = ITEMS.register("kuuga_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> J_GOCHIZO = ITEMS.register("j_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(SHOWA_LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> ZO_GOCHIZO = ITEMS.register("zo_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(SHOWA_LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> SHIN_GOCHIZO = ITEMS.register("shin_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(SHOWA_LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> BLACK_RX_GOCHIZO = ITEMS.register("black_rx_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(SHOWA_LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	static final DeferredItem<Item> SHADOWMOON_GOCHIZO = ITEMS.register("shadowmoon_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(SHOWA_LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	static final DeferredItem<Item> BLACK_GOCHIZO = ITEMS.register("black_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(SHOWA_LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	static final DeferredItem<Item> ZX_GOCHIZO = ITEMS.register("zx_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(SHOWA_LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	static final DeferredItem<Item> SUPER_1_GOCHIZO = ITEMS.register("super_1_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(SHOWA_LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	static final DeferredItem<Item> SKYRIDER_GOCHIZO = ITEMS.register("skyrider_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(SHOWA_LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	static final DeferredItem<Item> STRONGER_GOCHIZO = ITEMS.register("stronger_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(SHOWA_LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	static final DeferredItem<Item> AMAZON_GOCHIZO = ITEMS.register("amazon_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(SHOWA_LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	static final DeferredItem<Item> X_GOCHIZO = ITEMS.register("x_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(SHOWA_LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	static final DeferredItem<Item> RIDERMAN_GOCHIZO = ITEMS.register("riderman_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(SHOWA_LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	static final DeferredItem<Item> V3_GOCHIZO = ITEMS.register("v3_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(SHOWA_LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	static final DeferredItem<Item> NIGO_GOCHIZO = ITEMS.register("nigo_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(SHOWA_LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	static final DeferredItem<Item> ICHIGO_GOCHIZO = ITEMS.register("ichigo_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"","do_not_work","henshin_belt_gavv_belt")
					.useBasicModel().addToList(SHOWA_LEGEND).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> BOONBOOMGER_GOCHIZO = ITEMS.register("boonboomger_gochizo",
			() -> new RiderFormChangeItem(new Item.Properties(),"_boonboomger","gavv","henshin_belt_gavv_belt_boonboomger",
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 4,true,false)
					,new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false)){
				public void transformationEffect(ItemStack itemstack, LivingEntity player) {
					super.transformationEffect(itemstack, player);
					((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 10, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 10, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.PINK_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 10, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 10, 0, 0, 0, 1);
					((ServerLevel) player.level()).sendParticles(ModParticles.ORANGE_SPARK_PARTICLES.get(),
							player.getX(), player.getY()+1,
							player.getZ(), 10, 0, 0, 0, 1);
				}
			}.isGlowing().addToList(SENTAI).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> JEEB_MIMIC_KEY = ITEMS.register("jeeb_mimic_key",
			() -> new RiderFormChangeItem(new Item.Properties(),"","jeeb","blank",
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1,true,false)
					,new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0,true,false)
					,new MobEffectInstance(EffectCore.SLASH, 40, 0,true,false))
					.useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> SHIITA_MIMIC_KEY = ITEMS.register("shiita_mimic_key",
			() -> new RiderFormChangeItem(new Item.Properties(),"","shiita","blank",
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1,true,false)
					,new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0,true,false)
					,new MobEffectInstance(EffectCore.SHOT_BOOST, 40, 0,true,false))
					.useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> NYELV_MIMIC_KEY = ITEMS.register("nyelv_mimic_key",
			() -> new RiderFormChangeItem(new Item.Properties(),"","nyelv","blank",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false)
					,new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false)
					,new MobEffectInstance(EffectCore.RIDER_POISON_HAND, 40, 1,true,false))
					.useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> GLOTTA_MIMIC_KEY = ITEMS.register("glotta_mimic_key",
			() -> new RiderFormChangeItem(new Item.Properties(),"","glotta","blank",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false)
					,new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false)
					,new MobEffectInstance(EffectCore.SLASH, 40, 1,true,false))
					.useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> LANGO_MIMIC_KEY = ITEMS.register("lango_mimic_key",
			() -> new RiderFormChangeItem(new Item.Properties(),"","lango","blank",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false)
					,new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false)
					,new MobEffectInstance(EffectCore.EXPLOSION_SLASH, 40, 1,true,false))
					.isGlowing().useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> BOCCA_MIMIC_KEY = ITEMS.register("bocca_mimic_key",
			() -> new RiderFormChangeItem(new Item.Properties(),"","bocca","blank",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false)
					,new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false)
					,new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1,true,false)
					,new MobEffectInstance(EffectCore.PUNCH, 40, 1,true,false))
					.addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM));

	public static final DeferredItem<Item> GAVV_HELMET = ITEMS.register("gavv_head",
			() -> new RiderArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.HELMET, new Item.Properties()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM)
					.changeRepairItem(BLANK_GOCHIZO.get()));
	public static final DeferredItem<Item> GAVV_CHESTPLATE = ITEMS.register("gavv_troso",
			() -> new RiderArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.CHESTPLATE, new Item.Properties()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM)
					.changeRepairItem(BLANK_GOCHIZO.get()));
	public static final DeferredItem<Item> GAVV_LEGGINGS = ITEMS.register("gavv_legs",
			() -> new RiderArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.LEGGINGS, new Item.Properties()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM)
					.changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> HENSHIN_BELT_GAVV = ITEMS.register("henshin_belt_gavv",
			() -> new RiderDriverItem(ArmorMaterials.DIAMOND,"gavv",POPPINGUMMY_GOCHIZO ,GAVV_HELMET,GAVV_CHESTPLATE,GAVV_LEGGINGS , new Item.Properties())
					.addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).changeRepairItem(BLANK_GOCHIZO.get()));


	public static final DeferredItem<Item> VALENBUCKLE = ITEMS.register("valenbuckle",
			() -> new RiderDriverItem(ArmorMaterials.DIAMOND,"valen",CHOCODON_GOCHIZO ,GAVV_HELMET,GAVV_CHESTPLATE,GAVV_LEGGINGS , new Item.Properties())
                    .overrideBeltText("valenbuckle_belt").addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> VRASTUMGEAR_VALEN = ITEMS.register("vrastumgear_valen",
			() -> new RiderDriverItem(ArmorMaterials.DIAMOND,"valen_frappe_custom",FRAPPEIS_GOCHIZO ,GAVV_HELMET,GAVV_CHESTPLATE,GAVV_LEGGINGS , new Item.Properties().rarity(Rarity.UNCOMMON))
					.useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> VRASTUMGEAR = ITEMS.register("vrastumgear",
			() -> new RiderDriverItem(ArmorMaterials.DIAMOND,"vram",DOPPUDDING_GOCHIZO ,GAVV_HELMET,GAVV_CHESTPLATE,GAVV_LEGGINGS , new Item.Properties())
					.useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> HENSHIN_BELT_BITTER_GAVV = ITEMS.register("henshin_belt_bitter_gavv",
			() -> new RiderDriverItem(ArmorMaterials.DIAMOND,"bitter_gavv",SPARKINGUMMY_GOCHIZO ,GAVV_HELMET,GAVV_CHESTPLATE,GAVV_LEGGINGS , new Item.Properties())
					.addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).changeRepairItem(BLANK_GOCHIZO.get()).useBasicModel());

	public static final DeferredItem<Item> BAKEBUCKLE = ITEMS.register("bakebuckle",
			() -> new RiderDriverItem(ArmorMaterials.DIAMOND,"bake",BREACOOKIE_GOCHIZO ,GAVV_HELMET,GAVV_CHESTPLATE,GAVV_LEGGINGS , new Item.Properties())
					.overrideBeltText("bakebuckle_belt").addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> HENSHIN_BELT_CARIES_GAVV = ITEMS.register("henshin_belt_caries_gavv",
			() -> new RiderDriverItem(ArmorMaterials.DIAMOND,"caries",TERROR_GOCHIZO ,GAVV_HELMET,GAVV_CHESTPLATE,GAVV_LEGGINGS , new Item.Properties())
					.useBasicModel().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> JEEB_MIMICDEVISER = ITEMS.register("jeeb_mimicdeviser",
			() -> new RiderDriverItem(ArmorMaterials.DIAMOND,"jeeb",JEEB_MIMIC_KEY ,GAVV_HELMET,GAVV_CHESTPLATE,GAVV_LEGGINGS , new Item.Properties())
					.hideBeltFormInfo().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> SHIITA_MIMICDEVISER = ITEMS.register("shiita_mimicdeviser",
			() -> new RiderDriverItem(ArmorMaterials.DIAMOND,"shiita",SHIITA_MIMIC_KEY ,GAVV_HELMET,GAVV_CHESTPLATE,GAVV_LEGGINGS , new Item.Properties())
					.hideBeltFormInfo().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> NYELV_MIMICDEVISER = ITEMS.register("nyelv_mimicdeviser",
			() -> new RiderDriverItem(ArmorMaterials.DIAMOND,"nyelv",NYELV_MIMIC_KEY ,GAVV_HELMET,GAVV_CHESTPLATE,GAVV_LEGGINGS , new Item.Properties())
					.hideBeltFormInfo().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> GLOTTA_MIMICDEVISER = ITEMS.register("glotta_mimicdeviser",
			() -> new RiderDriverItem(ArmorMaterials.DIAMOND,"glotta",GLOTTA_MIMIC_KEY ,GAVV_HELMET,GAVV_CHESTPLATE,GAVV_LEGGINGS , new Item.Properties())
					.hideBeltFormInfo().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> LANGO_MIMICDEVISER = ITEMS.register("lango_mimicdeviser",
			() -> new RiderDriverItem(ArmorMaterials.DIAMOND,"lango",LANGO_MIMIC_KEY ,GAVV_HELMET,GAVV_CHESTPLATE,GAVV_LEGGINGS , new Item.Properties())
					.hideBeltFormInfo().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> BOCCA_MIMICDEVISER = ITEMS.register("bocca_mimicdeviser",
			() -> new RiderDriverItem(ArmorMaterials.DIAMOND,"bocca",BOCCA_MIMIC_KEY ,GAVV_HELMET,GAVV_CHESTPLATE,GAVV_LEGGINGS , new Item.Properties())
					.hideBeltFormInfo().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> GAVVGABLADE = ITEMS.register("gavvgablade",
			() -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM)
					.changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> ZAKUZAKUCHIPSLASHER = ITEMS.register("zakuzakuchipslasher",
			() -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM)
					.changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> ZAKUZAKUCHIPSLASHER_CHOCO = ITEMS.register("zakuzakuchipslasher_choco",
			() -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM)
					.changeRepairItem(BLANK_GOCHIZO.get()));


	public static final DeferredItem<Item> CHOCODANGUN = ITEMS.register("chocodangun",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 3, -2.4F, new Item.Properties()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM)
					.changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> CHOCODONGUN = ITEMS.register("chocodongun",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 3, -2.4F, new Item.Properties()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM)
					.changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> XMAX_GAVV = ITEMS.register("xmax_gavv",
			() -> new BaseAxeItem(Tiers.DIAMOND, 7, -2.4F, new Item.Properties()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> SHIELD_SNACK_SHIELD = ITEMS.register("shield_snack_shield",
			() -> new BaseShieldItem(new Item.Properties()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> SHIELD_SNACK_CHOCO_SHIELD = ITEMS.register("shield_snack_shield_choco",
			() -> new BaseShieldItem(new Item.Properties()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> GAVVWHIPIR = ITEMS.register("gavvwhipir",
			() -> new GavvwhipirItem(Tiers.DIAMOND, 7, -2.4F, new Item.Properties().rarity(Rarity.UNCOMMON)).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM)
					.changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> HEXEN_BLADE = ITEMS.register("hexen_blade",
			() -> new BaseSwordItem(Tiers.DIAMOND, 8, -2F, new Item.Properties().rarity(Rarity.RARE)).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM)
					.changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> VALENBUSTER = ITEMS.register("valenbuster",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 3, -2.4F, new Item.Properties()).isHenshinItem(VALENBUCKLE.get()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM)
					.changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> XMAX_VALEN = ITEMS.register("xmax_valen",
			() -> new BaseAxeItem(Tiers.DIAMOND, 7, -2.4F, new Item.Properties()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> VRAMBREAKER = ITEMS.register("vrambreaker",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 4, -2F, new Item.Properties()).IsSwordGun().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM)
					.changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> SILVER_DEFENSER = ITEMS.register("silver_defenser",
			() -> new BaseShieldItem(new Item.Properties().rarity(Rarity.UNCOMMON)).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM).changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> BITTER_GAVVGABLADE = ITEMS.register("bitter_gavvgablade",
			() -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM)
					.changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> BAKEMAGNUM = ITEMS.register("bakemagnum",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 3, -2.4F, new Item.Properties()).isHenshinItem(BAKEBUCKLE.get()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM)
					.changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> JEEB_DAGGER = ITEMS.register("jeeb_dagger",
			() -> new BaseSwordItem(Tiers.DIAMOND, 4, -2F, new Item.Properties()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM)
					.changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> JEEB_SWORD = ITEMS.register("jeeb_sword",
			() -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM)
					.changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> SHIITA_GUN = ITEMS.register("shiita_gun",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 4, -2F, new Item.Properties()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM)
					.changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> NYELV_BOW = ITEMS.register("nyelv_bow",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 4, -2F, new Item.Properties()).IsSwordGun().addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM)
					.changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> GLOTTA_SCYTHE = ITEMS.register("glotta_scythe",
			() -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM)
					.changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> LANGO_SWORD = ITEMS.register("lango_sword",
			() -> new BaseSwordItem(Tiers.DIAMOND, 6, -2F, new Item.Properties()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM)
					.changeRepairItem(BLANK_GOCHIZO.get()));


	public static final DeferredItem<Item> AGENT_BLASTER = ITEMS.register("agent_blaster",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 2, -1.4F, new Item.Properties()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM)
					.changeRepairItem(HEATPRESS.get()));

	public static final DeferredItem<Item> WHIPPED_ROD = ITEMS.register("whipped_rod",
			() -> new BaseSwordItem(Tiers.DIAMOND, 4, -2.4F, new Item.Properties()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM)
					.changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> NINGYO_SWORD = ITEMS.register("ningyo_sword",
			() -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM)
					.changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> MENSEN_KANABO = ITEMS.register("mensen_kanabo",
			() -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM)
					.changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> UIROU_TONFA_1 = ITEMS.register("uirou_tonfa_1",
			() -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM)
					.changeRepairItem(BLANK_GOCHIZO.get()));

	public static final DeferredItem<Item> UIROU_TONFA_2 = ITEMS.register("uirou_tonfa_2",
			() -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).addToList(com.kelco.kamenridercraft.item.KRCCreativeTabs.GAVV_TAB_ITEM)
					.changeRepairItem(BLANK_GOCHIZO.get()));

	public static void register(IEventBus eventBus) {ITEMS.register(eventBus);}
}