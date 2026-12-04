package com.kelco.kamenridercraft.client.gui.overlays;

import com.kelco.kamenridercraft.item.base_items.NewBaseBlasterItem;
import com.kelco.kamenridercraft.item.base_items.RiderDriverItem;
import com.kelco.kamenridercraft.item.extra_riders.ExtraRiderItems;
import com.kelco.kamenridercraft.world.attribute.KRCAttributes;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.LayeredDraw;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib.util.Color;

import static com.kelco.kamenridercraft.KamenRiderCraftCore.MOD_ID;
import static com.kelco.kamenridercraft.abilities.ClientAbilityUtil.clientGetAbility;
import static com.kelco.kamenridercraft.abilities.ClientAbilityUtil.returnAbilityIcon;

public class AbilityHudOverlay implements LayeredDraw.Layer {
    public static final AbilityHudOverlay instance = new AbilityHudOverlay();
    private static final ResourceLocation UNFILLED_ACTION_BAR =
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "textures/gui/hud/action_meter_background.png");
    private static final ResourceLocation FILLED_ACTION_BAR =
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "textures/gui/hud/action_meter_progress.png");
    private static final ResourceLocation ABILITY_HOLDER =
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "textures/gui/hud/ability_overlay.png");
    private static ResourceLocation ABILITY_ONE = null;
    private static ResourceLocation ABILITY_TWO = null;

    public static boolean shouldShowAbilityMeter(Player player) {
        Item driverSlot = player.getItemBySlot(EquipmentSlot.FEET).getItem();
        if (player.isCreative()) {
            return false;
        }
        if (driverSlot instanceof RiderDriverItem && ((RiderDriverItem) driverSlot).isTransformed(player)) {
            return !((RiderDriverItem) driverSlot).riderName.toLowerCase().contains("ohma");
        }
        return true;
    }

    public static boolean shouldShowIcons(Player player) {
        Item driverSlot = player.getItemBySlot(EquipmentSlot.FEET).getItem();
        return driverSlot instanceof RiderDriverItem && ((RiderDriverItem) driverSlot).isTransformed(player) || player.getItemBySlot(EquipmentSlot.HEAD).getItem() == ExtraRiderItems.ICHIGO_MASK.get();
    }

    public void render(@NotNull GuiGraphics guiGraphics, @NotNull DeltaTracker deltaTracker) {
        Player player = Minecraft.getInstance().player;
        int screenXCenter = (int) (guiGraphics.guiWidth() * 0.5);
        int screenYCenter = (int) (guiGraphics.guiHeight() * 0.5);

        if (Minecraft.getInstance().options.hideGui || player.isSpectator()) {
            return;
        }
        RenderSystem.enableBlend();
        if (player.getItemInHand(InteractionHand.MAIN_HAND).getItem() instanceof NewBaseBlasterItem blasterItem &&
                player.getItemInHand(InteractionHand.OFF_HAND).getItem() instanceof NewBaseBlasterItem offHandBlasterItem) {
            guiGraphics.drawString(Minecraft.getInstance().font, blasterItem.getAmmo(false,
                            player.getItemInHand(InteractionHand.MAIN_HAND)) + "/" +
                            blasterItem.getAmmo(true, player.getItemInHand(InteractionHand.MAIN_HAND)),
                    (int) (screenXCenter * 1.75), (int) (screenYCenter * 1.75), Color.WHITE.getColor());
            guiGraphics.drawString(Minecraft.getInstance().font, offHandBlasterItem.getAmmo(false,
                            player.getItemInHand(InteractionHand.OFF_HAND)) + "/" +
                            offHandBlasterItem.getAmmo(true, player.getItemInHand(InteractionHand.OFF_HAND)),
                    (int) (screenXCenter * 1.75), (int) (screenYCenter * 1.85), Color.WHITE.getColor());
        } else if (player.getItemInHand(InteractionHand.MAIN_HAND).getItem() instanceof NewBaseBlasterItem blasterItem) {
            guiGraphics.drawString(Minecraft.getInstance().font, blasterItem.getAmmo(false,
                            player.getItemInHand(InteractionHand.MAIN_HAND)) + "/" +
                            blasterItem.getAmmo(true, player.getItemInHand(InteractionHand.MAIN_HAND)),
                    (int) (screenXCenter * 1.75), (int) (screenYCenter * 1.75), Color.WHITE.getColor());
        } else if (player.getItemInHand(InteractionHand.OFF_HAND).getItem() instanceof NewBaseBlasterItem blasterItem) {
            guiGraphics.drawString(Minecraft.getInstance().font, blasterItem.getAmmo(false,
                            player.getItemInHand(InteractionHand.OFF_HAND)) + "/" +
                            blasterItem.getAmmo(true, player.getItemInHand(InteractionHand.OFF_HAND)),
                    (int) (screenXCenter * 1.75), (int) (screenYCenter * 1.75), Color.WHITE.getColor());
        }

        if (shouldShowAbilityMeter(player)) {
            int maxActionMeter = (int) player.getAttribute(KRCAttributes.MAX_ABILITY_METER).getValue();
            int actionProgress = (int) player.getAttribute(KRCAttributes.ABILITY_METER).getValue();
            int meterDisplay = (int) (49 * Math.min((actionProgress / (double) maxActionMeter), 1));

            guiGraphics.blit(UNFILLED_ACTION_BAR, ((int) (screenXCenter * 0.2)), (screenYCenter + (int) (screenYCenter * .65)), 0, 0, 49, 5, 49, 5);
            if (actionProgress > 0) {
                guiGraphics.blit(FILLED_ACTION_BAR, ((int) (screenXCenter * 0.2)), (screenYCenter + (int) (screenYCenter * .65)), 0, 0, meterDisplay, 5, 49, 5);
            }
        }

        if (shouldShowIcons(player)) {
            if (player.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof RiderDriverItem driverItem) {
                ABILITY_ONE = null;
                ABILITY_TWO = null;
                if (driverItem.isTransformed(player)) {
                    if (!(driverItem.cachedAbilityOne == null)) {
                        ABILITY_ONE = driverItem.cachedAbilityOne;
                    } else {
                        if (!clientGetAbility(1).isEmpty()) {
                            driverItem.cachedAbilityOne = returnAbilityIcon(clientGetAbility(1).getFirst().toLowerCase().substring(1));
                        }
                    }
                    if (!(driverItem.cachedAbilityTwo == null)) {
                        ABILITY_TWO = driverItem.cachedAbilityTwo;
                    } else {
                        if (!clientGetAbility(2).isEmpty()) {
                            driverItem.cachedAbilityTwo = returnAbilityIcon(clientGetAbility(2).getFirst().toLowerCase().substring(1));
                        }
                    }
                }
            }

            if (ABILITY_ONE != null && ABILITY_TWO != null) {
                guiGraphics.blit(ABILITY_HOLDER, ((int) (screenXCenter * 0.2) + 30), (screenYCenter + (int) (screenYCenter * .65) + 10), 0, 0, 18, 18, 18, 18);
                guiGraphics.blit(ABILITY_ONE, ((int) (screenXCenter * 0.2) + 32), (screenYCenter + (int) (screenYCenter * .65) + 12), 0, 0, 14, 14, 14, 14);

                guiGraphics.blit(ABILITY_HOLDER, ((int) (screenXCenter * 0.2)), (screenYCenter + (int) (screenYCenter * .65) + 10), 0, 0, 18, 18, 18, 18);
                guiGraphics.blit(ABILITY_TWO, ((int) (screenXCenter * 0.2) + 2), (screenYCenter + (int) (screenYCenter * .65) + 12), 0, 0, 14, 14, 14, 14);
            } else if (ABILITY_ONE != null || ABILITY_TWO != null) {
                guiGraphics.blit(ABILITY_HOLDER, ((int) (screenXCenter * 0.2) + 15), (screenYCenter + (int) (screenYCenter * .65) + 10), 0, 0, 18, 18, 18, 18);
                if (ABILITY_ONE != null) {
                    guiGraphics.blit(ABILITY_ONE, ((int) (screenXCenter * 0.2) + 17), (screenYCenter + (int) (screenYCenter * .65) + 12), 0, 0, 14, 14, 14, 14);
                } else if (ABILITY_TWO != null) {
                    guiGraphics.blit(ABILITY_TWO, ((int) (screenXCenter * 0.2) + 17), (screenYCenter + (int) (screenYCenter * .65) + 12), 0, 0, 14, 14, 14, 14);
                }
            }
        }
    }
}