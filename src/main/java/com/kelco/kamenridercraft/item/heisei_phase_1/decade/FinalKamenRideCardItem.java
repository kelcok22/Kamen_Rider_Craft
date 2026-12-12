package com.kelco.kamenridercraft.item.heisei_phase_1.decade;

import com.kelco.kamenridercraft.entity.mobs.MobsCore;
import com.kelco.kamenridercraft.entity.mobs.summons.CompleteSummonEntity;
import com.kelco.kamenridercraft.item.base_items.BaseItem;
import com.kelco.kamenridercraft.item.base_items.RiderDriverItem;
import com.kelco.kamenridercraft.item.base_items.RiderFormChangeItem;
import com.kelco.kamenridercraft.item.heisei_phase_1.DecadeRiderItems;
import com.kelco.kamenridercraft.item.heisei_phase_2.FourzeRiderItems;
import com.kelco.kamenridercraft.item.heisei_phase_2.GaimRiderItems;
import com.kelco.kamenridercraft.item.heisei_phase_2.GhostRiderItems;
import com.kelco.kamenridercraft.item.heisei_phase_2.OOORiderItems;
import com.kelco.kamenridercraft.item.reiwa.GotchardRiderItems;
import net.minecraft.network.chat.Component;
import net.minecraft.stats.Stats;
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


public class FinalKamenRideCardItem extends BaseItem {
    private RiderDriverItem summonBelt;
    private RiderFormChangeItem summonForm;
    private Integer summonNeoBelt = null;
    private Integer summonNeoForm = null;
    private Integer summonNeoSlot = null;
    private List<Object> summonWeapons = new ArrayList<>(2);

    public FinalKamenRideCardItem(Properties properties) {
        super(properties);
    }

    public FinalKamenRideCardItem setSummonBelt(RiderDriverItem belt) {
        summonBelt = belt;
        return this;
    }

    public FinalKamenRideCardItem setSummonBelt(int neoBelt) {
        summonNeoBelt = neoBelt;
        return this;
    }

    public FinalKamenRideCardItem setSummonForm(RiderFormChangeItem form) {
        summonForm = form;
        return this;
    }

    public FinalKamenRideCardItem setSummonForm(int neoForm, int neoSlot) {
        summonNeoForm = neoForm;
        summonNeoSlot = neoSlot;
        return this;
    }

    public FinalKamenRideCardItem addSummonWeapon(Item weapon) {
        summonWeapons.add(weapon);
        return this;
    }

    public FinalKamenRideCardItem addSummonWeapon(int neoWeapon) {
        summonWeapons.add(neoWeapon);
        return this;
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand interactionHand) {
        ItemStack BELT = player.getItemBySlot(EquipmentSlot.FEET);
        if (!level.isClientSide() && BELT.getItem() instanceof RiderDriverItem belt && belt.isTransformed(player)) {
            if (this.summonNeoBelt == null && (RiderDriverItem.getFormItem(BELT, 1) == DecadeRiderItems.K_TOUCH.get() ||
                    RiderDriverItem.getFormItem(BELT, 1) == GotchardRiderItems.DECADE_COMPLETE_RIDE_CHEMY_CARD.get()) ||
                    RiderDriverItem.getFormItem(BELT, 1) == DecadeRiderItems.K_TOUCH_STRONGEST.get() ||
                    RiderDriverItem.getFormItem(BELT, 1) == DecadeRiderItems.K_TOUCH_21.get()) {
                if (this.summonNeoBelt != null)
                    summonBelt = (RiderDriverItem) DecadeRiderItems.NEO_DIEND_SUMMON_BELTS.get(summonNeoBelt);

                CompleteSummonEntity summon = MobsCore.COMPLETE_SUMMON.get().create(level);
                if (summon != null) {
                    summon.moveTo(player.getX(), player.getY() + 1, player.getZ(), player.getYRot(), player.getXRot());
                    summon.setItemSlot(EquipmentSlot.HEAD, new ItemStack(summonBelt.helmet));
                    summon.setItemSlot(EquipmentSlot.CHEST, new ItemStack(summonBelt.chestplate));
                    summon.setItemSlot(EquipmentSlot.LEGS, new ItemStack(summonBelt.leggings));
                    summon.setItemSlot(EquipmentSlot.FEET, new ItemStack(summonBelt));
                    if (!summonWeapons.isEmpty())
                        summon.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(summonWeapons.get(0) instanceof Item item ? item : DecadeRiderItems.COMPLETE_21_WEAPONS.get((int) summonWeapons.get(0))));
                    if (summonWeapons.size() == 2)
                        summon.setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(summonWeapons.get(1) instanceof Item item ? item : DecadeRiderItems.COMPLETE_21_WEAPONS.get((int) summonWeapons.get(1))));
                    if (summonNeoBelt == null) {
                        summon.addRequiredForm((RiderFormChangeItem) DecadeRiderItems.K_TOUCH.get(), 1);
                        summon.addRequiredForm((RiderFormChangeItem) DecadeRiderItems.K_TOUCH_STRONGEST.get(), 1);
                        summon.addRequiredForm((RiderFormChangeItem) GotchardRiderItems.DECADE_COMPLETE_RIDE_CHEMY_CARD.get(), 1);
                    }
                    if (summonForm != null)
                        RiderDriverItem.setFormItem(summon.getItemBySlot(EquipmentSlot.FEET), summonForm, 1);
                    else if (summonNeoForm != null) {
                        RiderDriverItem.setFormItem(summon.getItemBySlot(EquipmentSlot.FEET), DecadeRiderItems.COMPLETE_21_FORMS.get(summonNeoForm), summonNeoSlot);
                        switch (summonNeoForm) {
                            case 1:
                                RiderDriverItem.setFormItem(summon.getItemBySlot(EquipmentSlot.FEET), OOORiderItems.TRICERA_MEDAL.get(), 2);
                                RiderDriverItem.setFormItem(summon.getItemBySlot(EquipmentSlot.FEET), OOORiderItems.TYRANNO_MEDAL.get(), 3);
                                break;
                            case 2:
                                RiderDriverItem.setFormItem(summon.getItemBySlot(EquipmentSlot.FEET), FourzeRiderItems.FOURZE_COSMIC_STATES.get(), 5);
                                break;
                            case 4:
                                summon.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(DecadeRiderItems.COMPLETE_21_WEAPONS.get(summon.getRandom().nextInt(5, 15))));
                                break;
                            case 6:
                                RiderDriverItem.setFormItem(summon.getItemBySlot(EquipmentSlot.FEET), GhostRiderItems.MUGEN_GHOST_EYECON.get(), 1);
                                break;
                            case 7:
                                summon.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(DecadeRiderItems.COMPLETE_21_WEAPONS.get(summon.getRandom().nextInt(5, 15))));
                                RiderDriverItem.setFormItem(summon.getItemBySlot(EquipmentSlot.FEET), GaimRiderItems.KIWAMI_LOCKSEED.get(), 1);
                                RiderDriverItem.setFormItem(summon.getItemBySlot(EquipmentSlot.FEET), GaimRiderItems.GAIM_CORE_KIWAMI.get(), 2);
                                break;
                        }
                    }

                    level.addFreshEntity(summon);
                    summon.bindToPlayer(player);
                    player.displayClientMessage(Component.translatable(this + ".name"), true);
                    if (!player.isCreative()) player.getCooldowns().addCooldown(this, 1000);
                    player.awardStat(Stats.ITEM_USED.get(this));
                }
            }
        }
        return InteractionResultHolder.sidedSuccess(player.getItemInHand(interactionHand), level.isClientSide());
    }
}