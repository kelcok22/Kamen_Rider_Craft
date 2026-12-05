package com.kelco.kamenridercraft.item.heisei_phase_2.Fourze;

import com.kelco.kamenridercraft.item.base_items.BaseItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;


public class IncompleteSwitchItem extends BaseItem {
    public IncompleteSwitchItem(Properties properties) {
        super(properties);
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        if (player instanceof ServerPlayer) {
            player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.UI_BUTTON_CLICK, SoundSource.PLAYERS, 1.0F, 8F);
            player.getCooldowns().addCooldown(this, 10);
            if (getDanger(player.getItemInHand(usedHand)) > 8) {
                setDanger(0, player.getItemInHand(usedHand));
                player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.GENERIC_EXPLODE, SoundSource.PLAYERS, 1.0F, 1F);
                ((ServerLevel) player.level()).sendParticles(ParticleTypes.EXPLOSION_EMITTER,
                        player.getX(), player.getY() + 1,
                        player.getZ(), 10, 0, 0, 0, 0.05);
                player.displayClientMessage(Component.literal("§l§4GOODBYE!"), true);
            } else if (getDanger(player.getItemInHand(usedHand)) > 7) {
                player.displayClientMessage(Component.literal("§l§4D-D-D-D-DANGER!"), true);
                setDanger(getDanger(player.getItemInHand(usedHand)) + 1, player.getItemInHand(usedHand));
            } else {
                setDanger(getDanger(player.getItemInHand(usedHand)) + 1, player.getItemInHand(usedHand));
                player.displayClientMessage(Component.literal("§l§4DANGER!"), true);
            }
        }
        return super.use(level, player, usedHand);
    }

    private static int getDanger(ItemStack itemStack) {
        if (itemStack.has(DataComponents.CUSTOM_DATA)) {
            return itemStack.get(DataComponents.CUSTOM_DATA).getUnsafe().getInt("danger");
        }
        return 0;
    }

    private static void setDanger(int amount, ItemStack itemStack) {
        Consumer<CompoundTag> data = change -> {
            change.putInt("danger", Math.max(amount, 0));
        };
        CustomData.update(DataComponents.CUSTOM_DATA, itemStack, data);
    }

    @Override
    public void inventoryTick(@NotNull ItemStack itemStack, @NotNull Level level, @NotNull Entity entity, int slotId, boolean isSelected) {
        if (!itemStack.has(DataComponents.CUSTOM_DATA)) {
            itemStack.set(DataComponents.CUSTOM_DATA, CustomData.EMPTY);
            Consumer<CompoundTag> data = change -> {
                change.putInt("danger", 0);
            };
            CustomData.update(DataComponents.CUSTOM_DATA, itemStack, data);
        } else {
            if (itemStack.get(DataComponents.CUSTOM_DATA).getUnsafe().get("danger") == null) {
                Consumer<CompoundTag> data = change -> {
                    change.putInt("danger", 0);
                };
                CustomData.update(DataComponents.CUSTOM_DATA, itemStack, data);
            }
        }
        super.inventoryTick(itemStack, level, entity, slotId, isSelected);
    }
}