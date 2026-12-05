package com.kelco.kamenridercraft.item.heisei_phase_2.gaim;

import com.kelco.kamenridercraft.item.base_items.BaseItem;
import com.kelco.kamenridercraft.item.base_items.RiderDriverItem;
import com.kelco.kamenridercraft.item.base_items.RiderFormChangeItem;
import com.kelco.kamenridercraft.item.heisei_phase_2.GaimRiderItems;
import com.kelco.kamenridercraft.item.reiwa.GeatsRiderItems;
import com.kelco.kamenridercraft.item.reiwa.geats.DesireDriverItem;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class Heisei15RiderLockseedItem extends BaseItem {
    public static List<Item> LOCKSEED= new ArrayList<>();


    public Heisei15RiderLockseedItem(Properties properties) {
        super(properties);
    }

    private RiderFormChangeItem RandomForm() {
        Random generator = new Random();
        int rand = generator.nextInt(LOCKSEED.size());
        return (RiderFormChangeItem) LOCKSEED.get(rand);
    }

    public @NotNull InteractionResultHolder<ItemStack> use(Level world, Player player, InteractionHand interactionHand) {
        ItemStack itemstack = player.getItemInHand(interactionHand);
        String[] slotUsers = GaimRiderItems.canUseLegendLockseed;
        if (player.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof SengokuDriverItem) {
            for (String slotUser : slotUsers) {
                if ((slotUser.equals(((RiderDriverItem) player.getItemBySlot(EquipmentSlot.FEET).getItem()).riderName))) {
                    if (!world.isClientSide()) {
                        RandomForm().use(world, player, interactionHand);
                        player.getCooldowns().addCooldown(this, 50);
                    }
                }
            }
        }
        return InteractionResultHolder.sidedSuccess(itemstack, world.isClientSide());
    }
}