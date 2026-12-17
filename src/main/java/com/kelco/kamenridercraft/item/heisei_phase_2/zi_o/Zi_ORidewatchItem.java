package com.kelco.kamenridercraft.item.heisei_phase_2.zi_o;

import com.kelco.kamenridercraft.entity.mobs.MobsCore;
import com.kelco.kamenridercraft.entity.mobs.summons.GrandSummonEntity;
import com.kelco.kamenridercraft.item.base_items.RiderDriverItem;
import com.kelco.kamenridercraft.item.base_items.RiderFormChangeItem;
import com.kelco.kamenridercraft.item.heisei_phase_2.ExAidRiderItems;
import com.kelco.kamenridercraft.item.heisei_phase_2.ZiORiderItems;
import com.kelco.kamenridercraft.item.reiwa.GotchardRiderItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class Zi_ORidewatchItem extends RiderFormChangeItem {
    private Map<String, String[]> summonAltForms = new HashMap<>();
    private Map<String, String[]> summonAltWeapons = new HashMap<>();
    private List<String> summonWeapons = new ArrayList<>(2);

    public Zi_ORidewatchItem(Properties properties, String formName, String riderName, String beltTex, MobEffectInstance... effects) {
        super(properties, formName, riderName, beltTex, effects);
    }

    public Zi_ORidewatchItem addAltForm(String item, String... forms) {
        this.summonAltForms.put(item, forms);
        return this;
    }

    public Zi_ORidewatchItem addAltWeapon(String item, String... weapons) {
        this.summonAltWeapons.put(item, weapons);
        return this;
    }

    public Zi_ORidewatchItem addSummonWeapon(String weapon) {
        this.summonWeapons.add(weapon);
        return this;
    }

    public void summon(Level level, Player player) {
        GrandSummonEntity summon = MobsCore.GRAND_SUMMON.get().create(level);
        if (summon != null) {
            summon.allowFormChanges(true);
            summon.moveTo(player.getX(), player.getY() + 1, player.getZ(), player.getYRot(), player.getXRot());
            summon.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ZiORiderItems.ZI_O_HELMET.get()));
            summon.setItemSlot(EquipmentSlot.CHEST, new ItemStack(ZiORiderItems.ZI_O_CHESTPLATE.get()));
            summon.setItemSlot(EquipmentSlot.LEGS, new ItemStack(ZiORiderItems.ZI_O_LEGGINGS.get()));
            summon.setItemSlot(EquipmentSlot.FEET, new ItemStack(ZiORiderItems.ZIKU_DRIVER_ZI_O.get()));
            Item key = player.getOffhandItem().getItem();

            if (this.summonAltWeapons.containsKey(key.toString())) {
                summon.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse(this.summonAltWeapons.get(key.toString())[0]))));
                if (this.summonAltWeapons.get(key.toString()).length > 1)
                    summon.setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse(this.summonAltWeapons.get(key.toString())[1]))));
            } else if (!this.summonWeapons.isEmpty()) {
                summon.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse(this.summonWeapons.get(0)))));
                if (this.summonWeapons.size() == 2)
                    summon.setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse(this.summonWeapons.get(1)))));
            }

            if (key instanceof RiderFormChangeItem formItem && formItem != ZiORiderItems.OHMA_ZI_O_RIDEWATCH.get() && formItem != ZiORiderItems.WOZ_RIDEWATCH.get()
                    && formItem != ZiORiderItems.SABER_RIDEWATCH.get() && (formItem != ZiORiderItems.GRAND_ZI_O_RIDEWATCH.get() || player.getItemBySlot(EquipmentSlot.FEET).getItem() == ZiORiderItems.OHMA_ZI_O_DRIVER.get())) {
                formItem.interactLivingEntity(player.getOffhandItem(), player, summon, InteractionHand.OFF_HAND);
                if (formItem == ZiORiderItems.GRAND_ZI_O_RIDEWATCH.get())
                    summon.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(ZiORiderItems.SAIKYO_ZIKAN_GIRADE.get()));
            }
            if (this.summonAltForms.containsKey(key.toString())) {
                for (String str : this.summonAltForms.get(key.toString())) {
                    RiderDriverItem.setFormItem(summon.getItemBySlot(EquipmentSlot.FEET), BuiltInRegistries.ITEM.get(ResourceLocation.parse(str)), 1);
                }
            }

            level.addFreshEntity(summon);
            summon.bindToPlayer(player);
            if (key == ExAidRiderItems.MIGHTY_BROTHERS_XX_GASHAT.get()) {
                GrandSummonEntity summon2 = MobsCore.GRAND_SUMMON.get().create(level);
                if (summon2 != null) {
                    summon2.moveTo(player.getX(), player.getY() + 1, player.getZ(), player.getYRot(), player.getXRot());
                    summon2.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ZiORiderItems.ZI_O_HELMET.get()));
                    summon2.setItemSlot(EquipmentSlot.CHEST, new ItemStack(ZiORiderItems.ZI_O_CHESTPLATE.get()));
                    summon2.setItemSlot(EquipmentSlot.LEGS, new ItemStack(ZiORiderItems.ZI_O_LEGGINGS.get()));
                    summon2.setItemSlot(EquipmentSlot.FEET, new ItemStack(ZiORiderItems.ZIKU_DRIVER_ZI_O.get()));
                    summon2.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(ZiORiderItems.ZIKAN_GIRADE.get()));
                    RiderDriverItem.setFormItem(summon2.getItemBySlot(EquipmentSlot.FEET), ZiORiderItems.DECADE_EX_AID_RIDEWATCH_L.get(), 1);
                    level.addFreshEntity(summon2);
                    summon2.bindToPlayer(player);
                }
            }
            summon.allowFormChanges(false);
            if (!player.isCreative()) player.getCooldowns().addCooldown(this, 400);
            player.awardStat(Stats.ITEM_USED.get(this));
        }
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand interactionHand) {
        ItemStack itemstack = player.getItemInHand(interactionHand);
        ItemStack BELT = player.getItemBySlot(EquipmentSlot.FEET);

        if (!level.isClientSide() && player.isShiftKeyDown() && BELT.getItem() instanceof RiderDriverItem driver && driver.isTransformed(player)
                && (RiderDriverItem.getFormItem(BELT, 1) == ZiORiderItems.GRAND_ZI_O_RIDEWATCH.get()
                || RiderDriverItem.getFormItem(BELT, 1) == ZiORiderItems.UNFINISHED_OHMA_ZI_O_DRIVER_L.get()
                || RiderDriverItem.getFormItem(BELT, 1) == ZiORiderItems.OHMA_ZI_O_RIDEWATCH.get()
                || RiderDriverItem.getFormItem(BELT, 1) == GotchardRiderItems.GRAND_ZI_O_RIDE_CHEMY_CARD.get())) {
            summon(level, player);
            return InteractionResultHolder.sidedSuccess(itemstack, level.isClientSide());
        }
        return super.use(level, player, interactionHand);
    }
}
