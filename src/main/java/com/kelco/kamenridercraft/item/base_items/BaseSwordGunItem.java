package com.kelco.kamenridercraft.item.base_items;

import com.kelco.kamenridercraft.KamenRiderCraftCore;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public class BaseSwordGunItem extends NewBaseBlasterItem {
    public BaseSwordGunItem(Properties prop) {
        super(prop);
        KamenRiderCraftCore.SWORD_GUN_ITEM.add(this);
    }

    public BaseSwordGunItem(Tier toolTier, int Atk, float Spd, Properties prop) {
        super(prop.attributes(SwordItem.createAttributes(Tiers.DIAMOND, Atk, Spd)));
    }

    @Override
    public boolean canAttackBlock(@NotNull BlockState state, @NotNull Level level, @NotNull BlockPos pos, Player player) {
        return !player.isCreative();
    }
}