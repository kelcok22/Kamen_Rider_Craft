package com.kelco.kamenridercraft.entity.mobs.bosses;

import com.kelco.kamenridercraft.entity.mobs.foot_soldiers.BaseHenchmenEntity;
import com.kelco.kamenridercraft.item.base_items.RiderDriverItem;
import com.kelco.kamenridercraft.item.extra_riders.CrossSeriesRiderItems;
import com.kelco.kamenridercraft.item.heisei_phase_2.GaimRiderItems;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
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
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class BujinGaimEntity extends BaseHenchmenEntity {

    private static final EntityDataAccessor<Boolean> IS_RENGEZA =
            SynchedEntityData.defineId(BujinGaimEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> IS_SIC =
            SynchedEntityData.defineId(BujinGaimEntity.class, EntityDataSerializers.BOOLEAN);

    public BujinGaimEntity(EntityType<? extends BaseHenchmenEntity> type, Level level) {
        super(type, level);
        NAME="rider_summon";
        this.setItemSlot(EquipmentSlot.HEAD, new ItemStack(GaimRiderItems.GAIM_HELMET.get()));
        this.setItemSlot(EquipmentSlot.CHEST, new ItemStack(GaimRiderItems.GAIM_CHESTPLATE.get()));
        this.setItemSlot(EquipmentSlot.LEGS, new ItemStack(GaimRiderItems.GAIM_LEGGINGS.get()));
        this.setItemSlot(EquipmentSlot.FEET, new ItemStack(GaimRiderItems.SENGOKU_DRIVER_BUJIN_GAIM.get()));
	     this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(GaimRiderItems.BLOOD_DAIDAIMARU.get()));
        this.setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(GaimRiderItems.MUSOU_SABER.get()));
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
        super.actuallyHurt(damageSource, amount);
        boolean hasSIC= false;
        if (damageSource.getEntity() instanceof Player player) {
            Inventory inventory = player.getInventory();
            hasSIC = inventory.countItem(CrossSeriesRiderItems.KUUGA_AMAZING_MIGHTY_ARTIST.asItem()) != 0;
        }

        if (this.getHealth()<25) {
            ItemStack belt = getItemBySlot(EquipmentSlot.FEET);
            if (getItemBySlot(EquipmentSlot.FEET).getItem() == GaimRiderItems.SENGOKU_DRIVER_BUJIN_GAIM.get() & RiderDriverItem.getFormItem(belt, 2) == GaimRiderItems.BASIC_BUJIN_GAIM_CORE.asItem()) {
                if (hasSIC){
                    RiderDriverItem.setFormItem(belt, GaimRiderItems.OCHIMUSHA_LOCKSEED.get(), 1);
                    RiderDriverItem.setFormItem(belt, GaimRiderItems.BUJIN_GAIM_CORE_OCHIMUSHA.get(), 2);
                    setIsSIC();
                } else {
                    RiderDriverItem.setFormItem(belt, GaimRiderItems.RENGEZA_BUJIN_GAIM_CORE.get(), 2);
                    setIsRengeza();
                }
            }
        }
    }

    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(IS_RENGEZA, false);
        builder.define(IS_SIC, false);
    }
    private Boolean getIsRengeza() {
        return entityData.get(IS_RENGEZA);
    }
    private void setIsRengeza() {
        entityData.set(IS_RENGEZA, true);
    }

    private Boolean getIsSIC() {
        return entityData.get(IS_SIC);
    }
    private void setIsSIC() {
        entityData.set(IS_SIC, true);
    }


    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putBoolean("is_rengeza", getIsRengeza());
        compound.putBoolean("is_sic", getIsSIC());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        entityData.set(IS_RENGEZA, compound.getBoolean("is_rengeza"));
        entityData.set(IS_SIC, compound.getBoolean("is_sic"));
    }

    public static AttributeSupplier.Builder setAttributes() {
        return Monster.createMonsterAttributes()
        		.add(Attributes.FOLLOW_RANGE, 135.0D)
        		.add(Attributes.MOVEMENT_SPEED, 0.23F)
        		.add(Attributes.ATTACK_DAMAGE, 10.0D)
        		.add(Attributes.ARMOR, 3.0D)
        		.add(Attributes.MAX_HEALTH, 80.0D);
     }

    public void remove(Entity.RemovalReason p_149847_) {

        if (this.isDeadOrDying()) {
            if (level() instanceof ServerLevel serverLevel) {
                if (getIsSIC()) {
                    ItemEntity Lockseed = new ItemEntity(level(), getX(), getY(), getZ(),
                            new ItemStack(GaimRiderItems.OCHIMUSHA_LOCKSEED.get(), 1), 0, 0, 0);
                    Lockseed.setPickUpDelay(0);
                    level().addFreshEntity(Lockseed);
                }else if (getIsRengeza()) {
                    ItemEntity Lockseed = new ItemEntity(level(), getX(), getY(), getZ(),
                            new ItemStack(GaimRiderItems.RENGEZA_BUJIN_GAIM_CORE.get(), 1), 0, 0, 0);
                    Lockseed.setPickUpDelay(0);
                    level().addFreshEntity(Lockseed);
                }
            }
        }
        super.remove(p_149847_);
    }
}