package com.kelco.kamenridercraft.item.heisei_phase_2.build;

import com.kelco.kamenridercraft.KamenRiderCraftCore;
import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;
import com.kelco.kamenridercraft.client.renderer.armor.render_layer.render_layer_info.custom.heisei_phase_2.build.BuildUpRenderLayerInfo;
import com.kelco.kamenridercraft.item.ModdedItemCore;
import com.kelco.kamenridercraft.item.base_items.RiderArmorItem;
import com.kelco.kamenridercraft.item.base_items.RiderDriverItem;
import com.kelco.kamenridercraft.item.heisei_phase_2.BuildRiderItems;
import com.kelco.kamenridercraft.world.attribute.KRCAttributes;
import com.kelco.kamenridercraft.world.inventory.FullBottleHolderGuiMenu;
import io.netty.buffer.Unpooled;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ItemContainerContents;
import net.neoforged.neoforge.registries.DeferredItem;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Objects;

public class BuildDriverItem extends RiderDriverItem {
    public BuildDriverItem(Holder<ArmorMaterial> material, String rider, DeferredItem<Item> baseFormItem, DeferredItem<Item> head, DeferredItem<Item> torso, DeferredItem<Item> legs, Properties properties) {
        super(material, rider, baseFormItem, head, torso, legs, properties.component(DataComponents.CONTAINER, ItemContainerContents.EMPTY));
        this.hasInventory = true;
    }

    @Override
    public void openInventory(ServerPlayer player, InteractionHand hand, ItemStack itemstack) {
        player.openMenu(new MenuProvider() {
            @Override
            public @NotNull Component getDisplayName() {
                return Component.translatable("fullbottle_holder.text");
            }

            @Override
            public AbstractContainerMenu createMenu(int id, @NotNull Inventory inventory, @NotNull Player player) {
                FriendlyByteBuf packetBuffer = new FriendlyByteBuf(Unpooled.buffer());
                packetBuffer.writeBlockPos(player.blockPosition());
                packetBuffer.writeByte(hand == InteractionHand.MAIN_HAND ? 0 : 1);
                return new FullBottleHolderGuiMenu(id, inventory, packetBuffer, itemstack);
            }
        }, buf -> buf.writeBlockPos(player.blockPosition()));
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        this.hasBasicBeltInfo = false;
        Item formItem = getFormItem(stack, 1);
        Item formItem2 = getFormItem(stack, 2);
        Item formItem3 = getFormItem(stack, 3);

        tooltipComponents.add(Component.translatable("kamenridercraft.name." + riderName));


        if (formItem3 != BuildRiderItems.HAZARD_TRIGGER.get() && formItem3 != BuildRiderItems.FULL_BOTTLE.get()) {
            tooltipComponents.add(Component.translatable(formItem3.toString() + ".form"));
        } else if (isBestMatch(stack, 0)) {
            tooltipComponents.add(Component.literal(
                    (getFormItem(stack, 2) == BuildRiderItems.MEDAL_FULL_BOTTLE.get() || getFormItem(stack, 2) == BuildRiderItems.PARKA_FULL_BOTTLE.get() ? Component.translatable(formItem.toString() + ".form_legend").getString() : Component.translatable(formItem.toString() + ".form_match").getString())
                            + (getFormItem(stack, 3) == BuildRiderItems.HAZARD_TRIGGER.get() ? " " + Component.translatable("kamenridercraft.name.hazard").getString() : "")));
            tooltipComponents.add(formItem3 == BuildRiderItems.HAZARD_TRIGGER.get() ? Component.translatable("kamenridercraft.name.best_match_hazard") : Component.translatable("kamenridercraft.name.best_match"));
        } else {
            tooltipComponents.add(Component.literal(Component.translatable("kamenridercraft.name.form").getString() + " "
                    + Component.translatable(formItem.toString() + ".form").getString()
                    + Component.translatable(formItem2.toString() + ".form").getString()));
        }
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }

    public boolean getGlowForSlot(ItemStack itemstack, EquipmentSlot currentSlot, LivingEntity livingEntity) {
        if (currentSlot == EquipmentSlot.FEET) {
            return getFormItem(itemstack, 1).getIsBeltGlowing();
        }
        return true;
    }

    public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
        super.SetUnlimitedModels(layerInfo, itemStack, rider, slot);
        double henshin = getHenshinTick(itemStack, rider);
        if (slot == EquipmentSlot.FEET) {
            String texture = "belts/parts/build_driver_belt" + getFormItem(itemStack, 2).getFormName(false);
            if (henshin < 40) {
                layerInfo.add(new RenderLayerInfo(texture, null));
            }
            String texture2 = "belts/parts/build_driver_belt" + getFormItem(itemStack, 1).getFormName(false);
            if (henshin < 47) {
                layerInfo.add(new RenderLayerInfo(texture2, null));
            }
        }
        if (slot == EquipmentSlot.HEAD) {


            if (RiderDriverItem.isTransforming(rider) && henshin < 10) {
                String modelname = getFormItem(itemStack, 1).getModel(this.riderName);
                String modelname2 = getFormItem(itemStack, 2).getModel(this.riderName);
                if (Objects.equals(modelname, "default.geo.json")) {
                    modelname = "build.geo.json";
                }
                if (Objects.equals(modelname2, "default.geo.json")) {
                    modelname2 = "build.geo.json";
                }
                layerInfo.add(new BuildUpRenderLayerInfo(getFormItem(itemStack, 1).getRiderName(riderName) + getFormItem(itemStack, 1).getFormName(false), modelname, 1));
                layerInfo.add(new BuildUpRenderLayerInfo(getFormItem(itemStack, 2).getRiderName(riderName) + getFormItem(itemStack, 2).getFormName(false), modelname2, 2));
            }
        }
    }

    @Override
    public String getText(ItemStack itemstack, EquipmentSlot equipmentSlot, LivingEntity rider, String riderName) {
        double henshinTick = getHenshinTick(itemstack, rider);
        boolean fly = Objects.requireNonNull(rider.getAttribute(KRCAttributes.WINGS_OUT)).getBaseValue() == 1;
        if (equipmentSlot == EquipmentSlot.FEET) {
            return "belts/" + getFormItem(itemstack, 3).getBeltTex();
        } else if (isTransformingFromBlank(itemstack, rider)) {
            return "blank";
        } else if (isLegendMatch(itemstack, henshinTick) != 0) {
            return ((FullBottleItem) getFormItem(itemstack, isLegendMatch(itemstack, henshinTick), henshinTick)).getIsLegendName();
        } else if (equipmentSlot == EquipmentSlot.HEAD) {
            return riderName + getFormItem(itemstack, 1, henshinTick).getFormName(fly) + getFormItem(itemstack, 3, henshinTick).getFormName(fly);
        } else {
            return riderName + getFormItem(itemstack, 2, henshinTick).getFormName(fly) + getFormItem(itemstack, 3, henshinTick).getFormName(fly);
        }
    }


    public int isLegendMatch(ItemStack itemstack, double henshinTick) {
        if (getFormItem(itemstack, 1, henshinTick) instanceof FullBottleItem form) {
            if (form.getIsLegend()) {
                if (form.getBestMatch() == getFormItem(itemstack, 2, henshinTick)) {
                    return 1;
                }
            }
        }
        if (getFormItem(itemstack, 2, henshinTick) instanceof FullBottleItem form) {
            if (form.getIsLegend()) {
                if (form.getBestMatch() == getFormItem(itemstack, 1, henshinTick)) {
                    return 2;
                }
            }
        }
        return 0;
    }

    public static boolean isBestMatch(ItemStack itemstack, double henshinTick) {
        if (getFormItem(itemstack, 1, henshinTick) instanceof FullBottleItem form) {
            if (form.getIsLegend()) {
                return form.getBestMatch() == getFormItem(itemstack, 2, henshinTick);
            }
        }
        if (getFormItem(itemstack, 2, henshinTick) instanceof FullBottleItem form) {
            return form.getBestMatch() == getFormItem(itemstack, 1, henshinTick);
        }
        return false;
    }

    public static boolean CanHazard(ItemStack itemstack, double henshinTick) {
        if (getFormItem(itemstack, 1) instanceof FullBottleItem form) {
            if (form.getIsLegend()) {
                return false;
            }
        }
        if (isBestMatch(itemstack, henshinTick)) {
            if (getFormItem(itemstack, 2) instanceof FullBottleItem form) {
                return !form.getIsLegend();
            }
        }
        return false;
    }

    public ResourceLocation getModelResource(ItemStack itemstack, RiderArmorItem animatable, EquipmentSlot slot, LivingEntity rider) {
        int num = 1;
        double henshinTick = getHenshinTick(itemstack, rider);
        if (slot == EquipmentSlot.LEGS) {
            num = 2;
        }
        if (isLegendMatch(itemstack, henshinTick) != 0) {
            return ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID, "geo/armor/" + ((FullBottleItem) getFormItem(itemstack, isLegendMatch(itemstack, henshinTick), henshinTick)).getIsLegendName() + ".geo.json");
        } else if (Objects.equals(getFormItem(itemstack, num, henshinTick).getModel(this.riderName), "default.geo.json")) {
            return ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID, "geo/armor/build.geo.json");
        }
        return ResourceLocation.fromNamespaceAndPath(KamenRiderCraftCore.MOD_ID, "geo/armor/" + getFormItem(itemstack, num, henshinTick).getModel(this.riderName));
    }

    public double getBaseHenshinTick(ItemStack stack, LivingEntity rider) {
        if (getFormItem(stack, 1, 60) == ModdedItemCore.BLANK_FORM.asItem()) {
            return 60;
        }
        return 30;
    }


    @Override
    public boolean getPartsForSlot(ItemStack itemstack, EquipmentSlot currentSlot, String part) {
        switch (currentSlot) {
            case HEAD, LEGS -> {
                return true;
            }
        }
        return false;
    }
}