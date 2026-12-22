package com.kelco.kamenridercraft.entity.mobs.bosses;

import com.kelco.kamenridercraft.effects.EffectCore;
import com.kelco.kamenridercraft.entity.mobs.foot_soldiers.BaseHenchmenEntity;
import com.kelco.kamenridercraft.item.base_items.RiderDriverItem;
import com.kelco.kamenridercraft.item.heisei_phase_2.ExAidRiderItems;
import com.kelco.kamenridercraft.world.attribute.KRCAttributes;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.time.LocalDate;

public class PoppyRedEntity extends BaseHenchmenEntity {
    public PoppyRedEntity(EntityType<? extends BaseHenchmenEntity> type, Level level) {
        super(type, level);
        NAME = "poppy";
        setItemSlot(EquipmentSlot.HEAD, new ItemStack(ExAidRiderItems.EX_AIDHELMET.get()));
        setItemSlot(EquipmentSlot.CHEST, new ItemStack(ExAidRiderItems.EX_AIDCHESTPLATE.get()));
        setItemSlot(EquipmentSlot.LEGS, new ItemStack(ExAidRiderItems.EX_AIDLEGGINGS.get()));

        ItemStack belt = new ItemStack(ExAidRiderItems.GASHACON_BUGVISOR_II_POPPY.get());
        RiderDriverItem.setUpdateForm(belt);

        LocalDate localdate = LocalDate.now();
        int day = localdate.getDayOfMonth();

        if (localdate.getMonthValue() == 12 && day >= 22 && day <= 28) {
            RiderDriverItem.setFormItem(belt, ExAidRiderItems.POPPY_DOREMIFA_BEAT_GASHAT_GASHAT.get(), 1);
            addEffect(new MobEffectInstance(EffectCore.CHRISTMAS, MobEffectInstance.INFINITE_DURATION, 0, false, false));
            getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(0F);
            getAttribute(KRCAttributes.HAS_CHRISTMAS).setBaseValue(1F);
        } else {
            RiderDriverItem.setFormItem(belt, ExAidRiderItems.TOKI_MEKI_CRISIS_GASHAT_RED_EYES.get(), 1);
        }
        setItemSlot(EquipmentSlot.FEET, belt);

    }

    @Override
    public void actuallyHurt(DamageSource source, float amount) {
        super.actuallyHurt(source, amount);
        if (!level().isClientSide() && source.getEntity() instanceof ServerPlayer
                && getHealth() < 20 && getItemInHand(InteractionHand.MAIN_HAND).isEmpty()) {
            setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(ExAidRiderItems.GASHACON_BUGVISOR_II.get()));
        }
    }

    public static AttributeSupplier.Builder setAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.FOLLOW_RANGE, 135.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.23F)
                .add(Attributes.ATTACK_DAMAGE, 6.0D)
                .add(Attributes.ARMOR, 3.0D)
                .add(Attributes.MAX_HEALTH, 45.0D);
    }
}