package com.kelco.kamenridercraft.entity.mobs.bosses;

import com.kelco.kamenridercraft.KamenRiderCraftCore;
import com.kelco.kamenridercraft.entity.mobs.foot_soldiers.BaseHenchmenEntity;
import com.kelco.kamenridercraft.item.base_items.RiderDriverItem;
import com.kelco.kamenridercraft.item.base_items.RiderFormChangeItem;
import com.kelco.kamenridercraft.item.extra_riders.CrossSeriesRiderItems;
import com.kelco.kamenridercraft.item.heisei_phase_1.*;
import com.kelco.kamenridercraft.item.heisei_phase_1.faiz.FaizDriverItem;
import com.kelco.kamenridercraft.item.heisei_phase_2.*;
import com.kelco.kamenridercraft.item.heisei_phase_2.gaim.Heisei15RiderLockseedItem;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LeapAtTargetGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class FifteenEntity extends BaseHenchmenEntity {


    public FifteenEntity(EntityType<? extends BaseHenchmenEntity> type, Level level) {
        super(type, level);
        NAME="rider_summon";
        this.setItemSlot(EquipmentSlot.HEAD, new ItemStack(GaimRiderItems.GAIM_HELMET.get()));
        this.setItemSlot(EquipmentSlot.CHEST, new ItemStack(GaimRiderItems.GAIM_CHESTPLATE.get()));
        this.setItemSlot(EquipmentSlot.LEGS, new ItemStack(GaimRiderItems.GAIM_LEGGINGS.get()));
        this.setItemSlot(EquipmentSlot.FEET, new ItemStack(GaimRiderItems.SENGOKU_DRIVER_FIFTEEN.get()));
        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(GaimRiderItems.YOMIMARU.get()));


        setDropChance(EquipmentSlot.MAINHAND, 0.0f);
        setDropChance(EquipmentSlot.OFFHAND, 0.0f);

    }



    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new FloatGoal(this));
        goalSelector.addGoal(3, new LeapAtTargetGoal(this, 0.6F));
        goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 8.0F));
        goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        addBehaviourGoals();

    }
    public void actuallyHurt(DamageSource damageSource, float amount) {

        super.actuallyHurt(damageSource,amount);

            ItemStack belt = getItemBySlot(EquipmentSlot.FEET);

            if (getItemBySlot(EquipmentSlot.FEET).getItem() == GaimRiderItems.SENGOKU_DRIVER_FIFTEEN.get()) {
                Item form =RiderDriverItem.getFormItem(belt,1);
                if (damageSource.getEntity() instanceof Player player) {
                    String name = null;
                    ItemStack belt2 = player.getItemBySlot(EquipmentSlot.FEET);
                    if (belt2.getItem() instanceof RiderDriverItem pb)name = pb.riderName;
                    ResourceLocation UsedFormItem =ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID, "heisei_"+name+"_lockseed");
                    if (BuiltInRegistries.ITEM.get(UsedFormItem) instanceof RiderFormChangeItem formItem) {
                        RiderDriverItem.setFormItem(belt, formItem, 1);
                    }
                }
                if (form ==RiderDriverItem.getFormItem(belt,1)){
                    if (random.nextInt(10)==1) {
                        RiderDriverItem.setFormItem(belt, Heisei15RiderLockseedItem.LOCKSEED.get(random.nextInt(Heisei15RiderLockseedItem.LOCKSEED.size())), 1);
                    }
                }
                Item newform =RiderDriverItem.getFormItem(belt,1);
                if(newform!=form){
                 if (newform==GaimRiderItems.HEISEI_GAIM_LOCKSEED.get()){
                     setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(GaimRiderItems.MUSOU_SABER.get()));
                     setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(GaimRiderItems.DAIDAIMARU.get()));
                 } else  if (newform==GaimRiderItems.HEISEI_WIZARD_LOCKSEED.get()){
                     setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(WizardRiderItems.WIZARSWORDSGUN.get()));
                     setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(Items.AIR));
                 }else  if (newform==GaimRiderItems.HEISEI_FOURZE_LOCKSEED.get()){
                     setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(FourzeRiderItems.BARIZUN_SWORD.get()));
                     setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(Items.AIR));
                 }else  if (newform==GaimRiderItems.HEISEI_OOO_LOCKSEED.get()){
                     setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(OOORiderItems.MEDAJALIBUR.get()));
                     setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(Items.AIR));
                 }else  if (newform==GaimRiderItems.HEISEI_W_LOCKSEED.get()){
                     setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(WRiderItems.PRISM_BICKER.get()));
                     setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(Items.AIR));
                 }else  if (newform==GaimRiderItems.HEISEI_DECADE_LOCKSEED.get()){
                     setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(DecadeRiderItems.RIDE_BOOKER.get()));
                     setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(Items.AIR));
                 }else  if (newform==GaimRiderItems.HEISEI_KIVA_LOCKSEED.get()){
                     setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(KivaRiderItems.GARULU_SABER.get()));
                     setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(Items.AIR));
                 }else  if (newform==GaimRiderItems.HEISEI_DEN_O_LOCKSEED.get()){
                     setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(DenORiderItems.DEN_GASHER_SWORD.get()));
                     setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(Items.AIR));
                 }else  if (newform==GaimRiderItems.HEISEI_KABUTO_LOCKSEED.get()){
                     setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(KabutoRiderItems.PERFECT_ZECTER.get()));
                     setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(Items.AIR));
                 }else  if (newform==GaimRiderItems.HEISEI_HIBIKI_LOCKSEED.get()){
                     setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(HibikiRiderItems.ARMED_SABER.get()));
                     setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(Items.AIR));
                 }else  if (newform==GaimRiderItems.HEISEI_BLADE_LOCKSEED.get()){
                     setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(BladeRiderItems.BLAYROUZER.get()));
                     setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(Items.AIR));
                 }else  if (newform==GaimRiderItems.HEISEI_FAIZ_LOCKSEED.get()){
                     setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(FaizRiderItems.FAIZ_EDGE.get()));
                     setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(Items.AIR));
                 }else  if (newform==GaimRiderItems.HEISEI_RYUKI_LOCKSEED.get()){
                     setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(RyukiRiderItems.DRAG_SABER.get()));
                     setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(Items.AIR));
                 }else  if (newform==GaimRiderItems.HEISEI_AGITO_LOCKSEED.get()){
                     setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(AgitoRiderItems.FLAME_SABER.get()));
                     setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(Items.AIR));
                 }else  if (newform==GaimRiderItems.HEISEI_KUUGA_LOCKSEED.get()){
                     setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(KuugaRiderItems.TITAN_SWORD.get()));
                     setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(Items.AIR));
                 }
                }
            }
        }


    public static AttributeSupplier.Builder setAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.FOLLOW_RANGE, 135.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.3F)
                .add(Attributes.ATTACK_DAMAGE, 1.0D)
                .add(Attributes.ARMOR, 3.0D)
                .add(Attributes.MAX_HEALTH, 45.0D);
    }
}