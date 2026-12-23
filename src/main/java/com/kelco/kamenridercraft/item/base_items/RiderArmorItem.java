package com.kelco.kamenridercraft.item.base_items;


import com.kelco.kamenridercraft.client.renderer.armor.RiderArmorRenderer;
import com.kelco.kamenridercraft.data.ModItemModelProvider;
import com.kelco.kamenridercraft.effects.EffectCore;
import com.kelco.kamenridercraft.item.ModdedItemCore;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

import javax.annotation.Nullable;
import java.util.List;
import java.util.function.Consumer;

import static com.kelco.kamenridercraft.KamenRiderCraftCore.MOD_ID;

public class RiderArmorItem extends ArmorItem  implements GeoItem {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private Item changedRepairItem = ModdedItemCore.RIDER_CIRCUIT.get();
    TagKey<Item> changedRepairItemTag;
    public RiderArmorItem(Holder<ArmorMaterial> armorMaterial, Type type, Properties properties) {
        super(armorMaterial, type, properties.stacksTo(1).durability(type ==Type.BOOTS?600:500));
    }

    @Override
    public boolean canElytraFly(@NotNull ItemStack itemStack, net.minecraft.world.entity.LivingEntity entity) {
        return entity.hasEffect(EffectCore.GLIDE);
    }

    @Override
    public boolean elytraFlightTick(@NotNull ItemStack itemStack, net.minecraft.world.entity.LivingEntity entity, int flightTicks) {
        if (!entity.level().isClientSide) {
            int nextFlightTick = flightTicks + 1;
            if (nextFlightTick % 10 == 0) {
                entity.gameEvent(net.minecraft.world.level.gameevent.GameEvent.ELYTRA_GLIDE);
            }
        }
        return true;
    }

    @Override
    public void createGeoRenderer(Consumer<GeoRenderProvider> consumer) {
        consumer.accept(new GeoRenderProvider() {
            private RiderArmorRenderer renderer;
            @Override
            public <T extends LivingEntity> HumanoidModel<?> getGeoArmorRenderer(@Nullable T livingEntity, ItemStack itemStack, @Nullable EquipmentSlot equipmentSlot, @Nullable HumanoidModel<T> original) {
                if (this.renderer == null){
                    this.renderer = new RiderArmorRenderer(equipmentSlot);
                }
                final Minecraft mc = Minecraft.getInstance();
                this.renderer.prepForRender(livingEntity, itemStack, equipmentSlot, original, mc.renderBuffers().bufferSource(), mc.getTimer().getGameTimeDeltaPartialTick(true), 0, 0, 0, 0);

                return this.renderer;
            }
        });
    }


    public RiderArmorItem addToList(List<Item> TabList, int num) {
        for (int i = 0; i < num; ++i) {
            TabList.add(this);
        }
        return this;
    }

    public RiderArmorItem addToList(List<Item> TabList) {
        TabList.add(this);
        return this;
    }


    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllerRegistrar) {
        RawAnimation IDLE = RawAnimation.begin().thenLoop("idle");
        controllerRegistrar.add(new AnimationController<>(this, "riderAnim", 20, state -> {
           state.setAndContinue(IDLE);
           return PlayState.CONTINUE;
        }));
    }


    public RiderArmorItem changeRepairItem(Item item) {
        changedRepairItem = item;
        return this;
    }
    public RiderArmorItem changeRepairItem(String item) {
        changedRepairItemTag = ItemTags.create(ResourceLocation.fromNamespaceAndPath(MOD_ID, item));
        return this;
    }

    public boolean isValidRepairItem(@NotNull ItemStack itemStackOne, ItemStack repairItem) {
        if (changedRepairItemTag !=null) return repairItem.is(changedRepairItemTag);
        return repairItem.getItem() == changedRepairItem;
    }


    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }


    public RiderArmorItem useBasicModel() {
        ModItemModelProvider.BASIC_ITEM_MODEL2.add(this);
        return this;
    }
}