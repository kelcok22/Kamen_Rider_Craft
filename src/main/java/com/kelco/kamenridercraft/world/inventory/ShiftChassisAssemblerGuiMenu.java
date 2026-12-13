package com.kelco.kamenridercraft.world.inventory;

import com.kelco.kamenridercraft.block.RiderBlocks;
import com.kelco.kamenridercraft.blockentity.AstroswitchProgrammerEntity;
import com.kelco.kamenridercraft.blockentity.ShiftChassisAssemblerEntity;
import com.kelco.kamenridercraft.init.ModMenus;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.NotNull;

public class ShiftChassisAssemblerGuiMenu extends AbstractContainerMenu {
    private final ShiftChassisAssemblerEntity bEntity;
    private final Level level;
    private final ContainerData data;

    public ShiftChassisAssemblerGuiMenu(int containerId, Inventory playerInventory, FriendlyByteBuf extraData) {
        this(containerId, playerInventory,
                playerInventory.player.level().getBlockEntity(extraData.readBlockPos()),
                new SimpleContainerData(2));
    }

    public ShiftChassisAssemblerGuiMenu(int containerId, Inventory playerInventory, BlockEntity blockEntity, ContainerData data) {
        super(ModMenus.SHIFT_CHASSIS_ASSEMBLER_GUI.get(), containerId);
        checkContainerDataCount(data, 2);
        bEntity = (ShiftChassisAssemblerEntity) blockEntity;
        level = playerInventory.player.level();
        this.data = data;

        addDataSlots(data);

        addSlot(new Slot((Container) blockEntity, 0, 36, 24));
        addSlot(new Slot((Container) blockEntity, 1, 36, 49));

        int slotIndex = 2;
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                addSlot(new Slot((Container) blockEntity, slotIndex, 95 + (col * 18), 17 + (row * 18)) {
                    public boolean mayPlace(ItemStack stack) {
                        return false;
                    }
                });
                slotIndex++;
            }
        }

        addPlayerInventory(playerInventory);
        addPlayerHotbar(playerInventory);
    }

    @Override
    public @NotNull ItemStack quickMoveStack(@NotNull Player player, int index) {
        Slot sourceSlot = slots.get(index);
        if (!sourceSlot.hasItem()) {
            return ItemStack.EMPTY;
        }

        ItemStack sourceStack = sourceSlot.getItem();
        ItemStack copyStack = sourceStack.copy();

        if (index < 11) {
            if (!moveItemStackTo(sourceStack, 14, 47, true)) {
                return ItemStack.EMPTY;
            }
        } else {
            if (!moveItemStackTo(sourceStack, 0, 1, false)) {
                return ItemStack.EMPTY;
            }
        }

        if (sourceStack.isEmpty()) {
            sourceSlot.setByPlayer(ItemStack.EMPTY);
        } else {
            sourceSlot.setChanged();
        }

        if (sourceStack.getCount() == copyStack.getCount()) {
            return ItemStack.EMPTY;
        }

        sourceSlot.onTake(player, sourceStack);
        return copyStack;
    }

    @Override
    public boolean stillValid(@NotNull Player player) {
        return stillValid(ContainerLevelAccess.create(level, bEntity.getBlockPos()), player, RiderBlocks.SHIFT_CHASSIS_ASSEMBLER.get());
    }

    public boolean isCrafting() {
        return data.get(0) > 0;
    }

    public int getScaledArrowProgress() {
        int progress = data.get(0);
        int maxProgress = data.get(1);
        int arrowPixelSize = 24;

        return maxProgress != 0 && progress != 0 ? progress * arrowPixelSize / maxProgress : 0;
    }

    private void addPlayerInventory(Inventory playerInventory) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 9; j++) {
                addSlot(new Slot(playerInventory, j + i * 9 + 9, 8 + j * 18, 84 + i * 18));
            }
        }
    }

    private void addPlayerHotbar(Inventory playerInventory) {
        for (int i = 0; i < 9; i++) {
            addSlot(new Slot(playerInventory, i, 8 + i * 18, 142));
        }
    }
}