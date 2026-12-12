package com.kelco.kamenridercraft.entity.mobs.foot_soldiers;

import com.kelco.kamenridercraft.entity.mobs.MobsCore;
import com.kelco.kamenridercraft.item.extra_riders.CrossSeriesRiderItems;
import com.kelco.kamenridercraft.item.heisei_phase_1.FaizRiderItems;
import com.kelco.kamenridercraft.item.showa.IchigoRiderItems;
import com.kelco.kamenridercraft.item.showa.ZXRiderItems;
import com.kelco.kamenridercraft.level.ModGameRules;
import com.kelco.kamenridercraft.world.attribute.KRCAttributes;
import net.minecraft.network.chat.Component;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.time.LocalDate;
import java.util.List;

import static com.kelco.kamenridercraft.util.MiscUtil.canSpawnBoss;

public class CombatRoidEntity extends BaseHenchmenEntity {
	
    public CombatRoidEntity(EntityType<? extends BaseHenchmenEntity > type, Level level) {
        super(type, level);
        NAME="combatroid";
        getAttribute(KRCAttributes.REINFORCEMENT_CHANCE).setBaseValue(12D);
    }

    @Override
    public void actuallyHurt(DamageSource source, float amount) {
        if (!this.level().isClientSide() && source.getEntity() instanceof Player playerIn
                && playerIn.getInventory().countItem(CrossSeriesRiderItems.KAMEN_RIDER_SPIRITS_MANGA.get()) > 0
                && !this.getItemBySlot(EquipmentSlot.FEET).is(ZXRiderItems.COMMANDOROID_BELT.get())) {
            List<LivingEntity> nearbyAllies = this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(8), entity ->
                    (entity instanceof CombatRoidEntity));
            for (LivingEntity ally : nearbyAllies)
                ally.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ZXRiderItems.ZXHELMET.get()));
            for (LivingEntity ally : nearbyAllies)
                ally.setItemSlot(EquipmentSlot.CHEST, new ItemStack(ZXRiderItems.ZXCHESTPLATE.get()));
            for (LivingEntity ally : nearbyAllies)
                ally.setItemSlot(EquipmentSlot.LEGS, new ItemStack(ZXRiderItems.ZXLEGGINGS.get()));
            for (LivingEntity ally : nearbyAllies)
                ally.setItemSlot(EquipmentSlot.FEET, new ItemStack(ZXRiderItems.COMMANDOROID_BELT.get()));
        }
        super.actuallyHurt(source, amount);
    }

    public void remove(RemovalReason reason) {
        if (reason == RemovalReason.KILLED) {
            double chance = this.random.nextDouble();
            int gamerule = this.level().getGameRules().getInt(ModGameRules.RULE_BOSS_SPAWN_PERCENTAGE);

            if (chance * 100.0 <= gamerule && (this.lastHurtByPlayer != null && canSpawnBoss(this.lastHurtByPlayer) || !(this.getLastAttacker() instanceof Player) && chance * 200.0 <= gamerule)) {
                BaseHenchmenEntity boss = MobsCore.FIFTEEN.get().create(this.level());
                if (boss != null) {
                    boss.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), 0.0F);
                    this.level().addFreshEntity(boss);

                    if (this.getLastAttacker() instanceof Player playerIn && this.level().getGameRules().getBoolean(ModGameRules.RULE_BOSS_HENSHIN_ANNOUNCEMENTS)) {
                        LocalDate localdate = LocalDate.now();
                        playerIn.sendSystemMessage(Component.translatable("henshin.kamenridercraft.fifteen"));
                    }
                }
            }
        }
        super.remove(reason);
    }

}