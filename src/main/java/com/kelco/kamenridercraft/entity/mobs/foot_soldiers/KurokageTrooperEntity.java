package com.kelco.kamenridercraft.entity.mobs.foot_soldiers;

import com.kelco.kamenridercraft.entity.mobs.MobsCore;
import com.kelco.kamenridercraft.entity.mobs.bosses.MirrorRiderEntity;
import com.kelco.kamenridercraft.item.base_items.RiderDriverItem;
import com.kelco.kamenridercraft.item.extra_riders.CrossSeriesRiderItems;
import com.kelco.kamenridercraft.item.heisei_phase_1.RyukiRiderItems;
import com.kelco.kamenridercraft.item.heisei_phase_2.GaimRiderItems;

import com.kelco.kamenridercraft.item.misc_items.MusicDiscItems;
import com.kelco.kamenridercraft.level.ModGameRules;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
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
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import static com.kelco.kamenridercraft.util.MiscUtil.canSpawnBoss;

public class KurokageTrooperEntity extends BaseHenchmenEntity {

    private BaseHenchmenEntity boss;
    private static final EntityDataAccessor<Boolean> IS_SUIKA =
            SynchedEntityData.defineId(KurokageTrooperEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> IS_SIC =
            SynchedEntityData.defineId(KurokageTrooperEntity.class, EntityDataSerializers.BOOLEAN);

    public KurokageTrooperEntity(EntityType<? extends BaseHenchmenEntity> type, Level level) {
        super(type, level);
        NAME = "rider_summon";
        this.setItemSlot(EquipmentSlot.HEAD, new ItemStack(GaimRiderItems.GAIM_HELMET.get()));
        this.setItemSlot(EquipmentSlot.CHEST, new ItemStack(GaimRiderItems.GAIM_CHESTPLATE.get()));
        this.setItemSlot(EquipmentSlot.LEGS, new ItemStack(GaimRiderItems.GAIM_LEGGINGS.get()));
        this.setItemSlot(EquipmentSlot.FEET, new ItemStack(GaimRiderItems.SENGOKU_DRIVER_KUROKAGE_TOOPERS.get()));
        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(GaimRiderItems.KAGEMATSU.get()));
    }

    public void actuallyHurt(DamageSource damageSource, float amount) {
        super.actuallyHurt(damageSource, amount);
        int rand2 = random.nextInt(50);

        boolean hasArms= false;
        if (damageSource.getEntity() instanceof Player player) {
            Inventory inventory = player.getInventory();
            hasArms = inventory.countItem(GaimRiderItems.LEMON_ENERGY_LOCKSEED.get()) != 0||inventory.countItem(GaimRiderItems.PEACH_ENERGY_LOCKSEED.get()) != 0||inventory.countItem(GaimRiderItems.CHERRY_ENERGY_LOCKSEED.get()) != 0||inventory.countItem(GaimRiderItems.MELON_ENERGY_LOCKSEED.get()) != 0;
        }
        boolean hasSIC= false;
        if (damageSource.getEntity() instanceof Player player) {
            Inventory inventory = player.getInventory();
            hasSIC = inventory.countItem(CrossSeriesRiderItems.KUUGA_AMAZING_MIGHTY_ARTIST.asItem()) != 0;
        }

        if (hasSIC&&!getIsSuika()) {
            ItemStack belt = getItemBySlot(EquipmentSlot.FEET);
            if (getItemBySlot(EquipmentSlot.FEET).getItem() == GaimRiderItems.SENGOKU_DRIVER_KUROKAGE_TOOPERS.get() & RiderDriverItem.getFormItem(belt, 2) != CrossSeriesRiderItems.SIC_KUROKAGE_TOOPERS_CORE.asItem()) {
                RiderDriverItem.setFormItem(belt, CrossSeriesRiderItems.SIC_KUROKAGE_TOOPERS_CORE.asItem(), 2);
                setIsSIC();
            }
        }

        if (hasArms&&rand2==1) {
            ItemStack belt = getItemBySlot(EquipmentSlot.FEET);
            if (getItemBySlot(EquipmentSlot.FEET).getItem() == GaimRiderItems.SENGOKU_DRIVER_KUROKAGE_TOOPERS.get() & RiderDriverItem.getFormItem(belt, 1) != GaimRiderItems.SUIKA_LOCKSEED.asItem()) {
                RiderDriverItem.setFormItem(belt, GaimRiderItems.SUIKA_LOCKSEED.get(), 1);
                if (hasSIC||getIsSIC())RiderDriverItem.setFormItem(belt, CrossSeriesRiderItems.SIC_KUROKAGE_TOOPERS_SUIKA_CORE.get(), 2);
                else RiderDriverItem.setFormItem(belt, GaimRiderItems.SUIKA_CORE.get(), 2);
                setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(GaimRiderItems.SUIKA_SOJINTO.get()));
                setIsSuika();
            }
        }
    }
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(IS_SUIKA, false);
        builder.define(IS_SIC, false);
    }
    private Boolean getIsSuika() {
        return entityData.get(IS_SUIKA);
    }
    private void setIsSuika() {
        entityData.set(IS_SUIKA, true);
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
        compound.putBoolean("is_suika", getIsSuika());
        compound.putBoolean("is_sic", getIsSIC());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        entityData.set(IS_SUIKA, compound.getBoolean("is_suika"));
        entityData.set(IS_SIC, compound.getBoolean("is_sic"));
    }

    public void remove(Entity.RemovalReason p_149847_) {

        if (this.isDeadOrDying()) {
            if (level() instanceof ServerLevel serverLevel) {
                if (getIsSuika()) {
                        ItemEntity Lockseed = new ItemEntity(level(), getX(), getY(), getZ(),
                                new ItemStack(GaimRiderItems.SUIKA_LOCKSEED.get(), 1), 0, 0, 0);
                    Lockseed.setPickUpDelay(0);
                        level().addFreshEntity(Lockseed);
                }
                if (getIsSIC()&&random.nextInt(10)==1) {
                    ItemEntity Lockseed = new ItemEntity(level(), getX(), getY(), getZ(),
                            new ItemStack(GaimRiderItems.NATSUMIKAN_LOCKSEED.get(), 1), 0, 0, 0);
                    Lockseed.setPickUpDelay(0);
                    level().addFreshEntity(Lockseed);
                }
            }
            double chance = this.random.nextDouble();
            int gamerule = this.level().getGameRules().getInt(ModGameRules.RULE_BOSS_SPAWN_PERCENTAGE);

            if (chance * 100.0 <= gamerule && (this.lastHurtByPlayer != null && canSpawnBoss(this.lastHurtByPlayer) || !(this.getLastAttacker() instanceof Player) && chance * 200.0 <= gamerule)) {
                int bossChoice = this.random.nextInt(4);
                switch (bossChoice) {
                    case 0:
                        boss = MobsCore.ZANGETSU_SHIN.get().create(this.level());
                        if (boss != null && this.getLastAttacker() instanceof Player playerIn && this.level().getGameRules().getBoolean(ModGameRules.RULE_BOSS_HENSHIN_ANNOUNCEMENTS)) {
                            playerIn.sendSystemMessage(Component.translatable("henshin.kamenridercraft.zangetsu_shin"));
                        }
                        break;
                    case 1:
                        boss = MobsCore.MARIKA.get().create(this.level());
                        if (boss != null && this.getLastAttacker() instanceof Player playerIn && this.level().getGameRules().getBoolean(ModGameRules.RULE_BOSS_HENSHIN_ANNOUNCEMENTS)) {
                            playerIn.sendSystemMessage(Component.translatable("henshin.kamenridercraft.marika"));
                        }
                        break;
                    case 2:
                        boss = MobsCore.DUKE.get().create(this.level());
                        if (boss != null && this.getLastAttacker() instanceof Player playerIn && this.level().getGameRules().getBoolean(ModGameRules.RULE_BOSS_HENSHIN_ANNOUNCEMENTS)) {
                            playerIn.sendSystemMessage(Component.translatable("henshin.kamenridercraft.duke"));
                        }
                        break;
                    case 3:
                        boss = MobsCore.SIGURD.get().create(this.level());
                        if (boss != null && this.getLastAttacker() instanceof Player playerIn && this.level().getGameRules().getBoolean(ModGameRules.RULE_BOSS_HENSHIN_ANNOUNCEMENTS)) {
                            playerIn.sendSystemMessage(Component.translatable("henshin.kamenridercraft.sigurd"));
                        }
                        break;
                    default:
                }
                if (boss != null) {
                    boss.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), 0.0F);
                    this.level().addFreshEntity(boss);
                }
            }
        }
        super.remove(p_149847_);
    }


    public static AttributeSupplier.Builder setAttributes() {

        return Monster.createMonsterAttributes()
                .add(Attributes.FOLLOW_RANGE, 35.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.23F)
                .add(Attributes.ATTACK_DAMAGE, 8.0D)
                .add(Attributes.ARMOR, 3.0D)
                .add(Attributes.MAX_HEALTH, 20.0D)
                .add(Attributes.SPAWN_REINFORCEMENTS_CHANCE);
    }
}