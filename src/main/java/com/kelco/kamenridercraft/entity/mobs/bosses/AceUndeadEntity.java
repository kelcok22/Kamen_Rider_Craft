package com.kelco.kamenridercraft.entity.mobs.bosses;

import com.kelco.kamenridercraft.effects.EffectCore;
import com.kelco.kamenridercraft.entity.mobs.foot_soldiers.BaseHenchmenEntity;
import com.kelco.kamenridercraft.entity.mobs.foot_soldiers.UndeadEntity;
import com.kelco.kamenridercraft.item.base_items.RiderDriverItem;
import com.kelco.kamenridercraft.item.heisei_phase_1.BladeRiderItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LeapAtTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;

import static com.kelco.kamenridercraft.attachments.AttachmentTypes.MOB_STATE;

public class AceUndeadEntity extends UndeadEntity {
    HolderLookup.RegistryLookup<Enchantment> enchantmentRegistryLookup = level().registryAccess().lookupOrThrow(Registries.ENCHANTMENT);

    public AceUndeadEntity(EntityType<? extends BaseHenchmenEntity> type, Level level) {
        super(type, level);
    }

    @Override
    protected void addBehaviourGoals() {
        super.addBehaviourGoals();
        if (getData(MOB_STATE).contains("spider")) {
            goalSelector.addGoal(3, new LeapAtTargetGoal(this, 0.6F));
        }
    }

    @Override
    public void setSealable() {
        if (isSealable()) {
            giveSealableStats();
            switch (getData(MOB_STATE)) {
                case "beetle_sealable":
                    RiderDriverItem.setFormItem(getItemBySlot(EquipmentSlot.FEET), BladeRiderItems.SEALABLE_CHANGE_BEETLE.get(), 1);
                    break;
                case "stag_sealable":
                    RiderDriverItem.setFormItem(getItemBySlot(EquipmentSlot.FEET), BladeRiderItems.SEALABLE_CHANGE_STAG.get(), 1);
                    break;
                case "mantis_sealable":
                    RiderDriverItem.setFormItem(getItemBySlot(EquipmentSlot.FEET), BladeRiderItems.SEALABLE_CHANGE_MANTIS.get(), 1);
                    break;
                case "spider_sealable":
                    RiderDriverItem.setFormItem(getItemBySlot(EquipmentSlot.FEET), BladeRiderItems.SEALABLE_CHANGE_SPIDER.get(), 1);
                    break;
            }
        }
    }

    public void setSpider() {
        setData(MOB_STATE, "spider");
        RiderDriverItem.setFormItem(getItemBySlot(EquipmentSlot.FEET), BladeRiderItems.CHANGE_SPIDER_UNDEAD.get(), 1);
        getItemInHand(InteractionHand.MAIN_HAND).shrink(1);
        goalSelector.addGoal(3, new LeapAtTargetGoal(this, 0.6F));
        addEffect(new MobEffectInstance(EffectCore.CLIMBING, MobEffectInstance.INFINITE_DURATION, 4, true, false));
    }

    public static AttributeSupplier.Builder setAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.FOLLOW_RANGE, 128.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.30F)
                .add(Attributes.ATTACK_DAMAGE, 5.0D)
                .add(Attributes.MAX_HEALTH, 75.0D);
    }

    @Override
    public void reroll() {
        setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.AIR, 1));

        switch (getRandom().nextInt(4)) {
            case 0:
                if (getData(MOB_STATE).equals("beetle")) {
                    reroll();
                    break;
                }
                setData(MOB_STATE, "beetle");
                RiderDriverItem.setFormItem(getItemBySlot(EquipmentSlot.FEET), BladeRiderItems.CHANGE_BEETLE_UNDEAD.get(), 1);
                setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(BladeRiderItems.CAUCASUS_ALL_OVER.get(), 1));
                break;
            case 1:
                if (getData(MOB_STATE).equals("stag")) {
                    reroll();
                    break;
                }
                setData(MOB_STATE, "stag");
                RiderDriverItem.setFormItem(getItemBySlot(EquipmentSlot.FEET), BladeRiderItems.CHANGE_STAG_UNDEAD.get(), 1);
                break;
            case 2:
                if (getData(MOB_STATE).equals("mantis")) {
                    reroll();
                    break;
                }
                setData(MOB_STATE, "mantis");
                RiderDriverItem.setFormItem(getItemBySlot(EquipmentSlot.FEET), BladeRiderItems.CHANGE_MANTIS_UNDEAD.get(), 1);
                break;
            case 3:
                if (getData(MOB_STATE).equals("spider")) {
                    reroll();
                    break;
                }
                setSpider();
                break;
        }
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, @Nullable SpawnGroupData spawnGroupData) {
        if (getData(MOB_STATE).isEmpty() && !level().isClientSide()) {
            setItemSlot(EquipmentSlot.HEAD, new ItemStack(BladeRiderItems.BLADEHELMET.get()));
            getItemBySlot(EquipmentSlot.HEAD).enchant(enchantmentRegistryLookup.get(Enchantments.UNBREAKING).get(), 255);
            setItemSlot(EquipmentSlot.CHEST, new ItemStack(BladeRiderItems.BLADECHESTPLATE.get()));
            getItemBySlot(EquipmentSlot.CHEST).enchant(enchantmentRegistryLookup.get(Enchantments.UNBREAKING).get(), 255);
            setItemSlot(EquipmentSlot.LEGS, new ItemStack(BladeRiderItems.BLADELEGGINGS.get()));
            getItemBySlot(EquipmentSlot.LEGS).enchant(enchantmentRegistryLookup.get(Enchantments.UNBREAKING).get(), 255);
            setItemSlot(EquipmentSlot.FEET, new ItemStack(BladeRiderItems.UNDEAD_BUCKLE.get()));
            getItemBySlot(EquipmentSlot.FEET).enchant(enchantmentRegistryLookup.get(Enchantments.UNBREAKING).get(), 255);

            setDropChance(EquipmentSlot.HEAD, 0.0f);
            setDropChance(EquipmentSlot.CHEST, 0.0f);
            setDropChance(EquipmentSlot.LEGS, 0.0f);
            setDropChance(EquipmentSlot.FEET, 0.0f);

            switch (getRandom().nextInt(8)) {
                case 0, 1, 2:
                    setData(MOB_STATE, "beetle");
                    RiderDriverItem.setFormItem(getItemBySlot(EquipmentSlot.FEET), BladeRiderItems.CHANGE_BEETLE_UNDEAD.get(), 1);
                    setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(BladeRiderItems.CAUCASUS_ALL_OVER.get(), 1));
                    break;
                case 3, 4:
                    setData(MOB_STATE, "stag");
                    RiderDriverItem.setFormItem(getItemBySlot(EquipmentSlot.FEET), BladeRiderItems.CHANGE_STAG_UNDEAD.get(), 1);
                    break;
                case 5, 6:
                    setData(MOB_STATE, "mantis");
                    RiderDriverItem.setFormItem(getItemBySlot(EquipmentSlot.FEET), BladeRiderItems.CHANGE_MANTIS_UNDEAD.get(), 1);
                    break;
                case 7:
                    setSpider();
                    break;
            }

            List<UndeadEntity> nearbyUndeads = this.level().getEntitiesOfClass(UndeadEntity.class, getBoundingBox().inflate(15), Objects::nonNull);
            for (UndeadEntity undead : nearbyUndeads) {
                if (undead.getData(MOB_STATE).equals(getData(MOB_STATE))) {
                    reroll();
                    break;
                }
            }

            RiderDriverItem.setUpdateForm(getItemBySlot(EquipmentSlot.FEET));
        }
        return super.finalizeSpawn(level, difficulty, spawnType, spawnGroupData);
    }
}