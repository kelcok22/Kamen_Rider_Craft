package com.kelco.kamenridercraft.effects.beneficial;


import com.kelco.kamenridercraft.item.extra_riders.ExtraRiderItems;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.Random;


public class ChristmasEffect extends MobEffect {
    public ChristmasEffect(MobEffectCategory mobEffectCategory, int color) {
        super(mobEffectCategory, color);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int tickCount, int amplifier) {
        Random rand = new Random();
        int chance = 1500 - (amplifier * 10);
        if (chance <= 25) {
            chance = 25;
        }
        return rand.nextInt(chance) == 0;
    }

    @Override
    public boolean applyEffectTick(LivingEntity livingEntity, int amplifier) {
        if (!livingEntity.level().isClientSide() && livingEntity instanceof Player player) {
            player.addItem(new ItemStack(ExtraRiderItems.GIFT.get(), 1));
        }
        return true;
    }
}