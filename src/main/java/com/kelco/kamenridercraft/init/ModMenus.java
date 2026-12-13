package com.kelco.kamenridercraft.init;

import com.kelco.kamenridercraft.KamenRiderCraftCore;
import com.kelco.kamenridercraft.world.inventory.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModMenus {
    public static final DeferredRegister<MenuType<?>> REGISTRY = DeferredRegister.create(Registries.MENU, KamenRiderCraftCore.MOD_ID);

    public static final DeferredHolder<MenuType<?>, MenuType<RiderCaseGuiMenu>> RIDER_CASE_GUI = REGISTRY.register("rider_case_gui", () -> IMenuTypeExtension.create(RiderCaseGuiMenu::new));
    public static final Supplier<MenuType<AdventDeckGuiMenu>> ADVENT_DECK_GUI = REGISTRY.register("advent_deck_gui", () -> IMenuTypeExtension.create(AdventDeckGuiMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<FueslotGuiMenu>> FUESLOT_GUI = REGISTRY.register("fueslot_gui", () -> IMenuTypeExtension.create(FueslotGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<RideBookerGuiMenu>> RIDE_BOOKER_GUI = REGISTRY.register("ride_booker_gui", () -> IMenuTypeExtension.create(RideBookerGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<DiendriverGuiMenu>> DIENDRIVER_GUI = REGISTRY.register("diendriver_gui", () -> IMenuTypeExtension.create(DiendriverGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<NeoDiendriverGuiMenu>> NEO_DIENDRIVER_GUI = REGISTRY.register("neo_diendriver_gui", () -> IMenuTypeExtension.create(NeoDiendriverGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<T2MemoryCaseGuiMenu>> T2_MEMORY_CASE_GUI = REGISTRY.register("t2_memory_case_gui", () -> IMenuTypeExtension.create(T2MemoryCaseGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<OMedalHolderGuiMenu>> O_MEDAL_HOLDER_GUI = REGISTRY.register("o_medal_holder_gui", () -> IMenuTypeExtension.create(OMedalHolderGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<OMedalNestGuiMenu>> O_MEDAL_NEST_GUI = REGISTRY.register("o_medal_nest_gui", () -> IMenuTypeExtension.create(OMedalNestGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<AstroswitchCaseGuiMenu>> ASTROSWITCH_CASE_GUI = REGISTRY.register("astroswitch_case_gui", () -> IMenuTypeExtension.create(AstroswitchCaseGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<RingHolderGuiMenu>> RING_HOLDER_GUI = REGISTRY.register("ring_holder_gui", () -> IMenuTypeExtension.create(RingHolderGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<RingHolderGuiMenuBeast>> RING_HOLDER_GUI_BEAST = REGISTRY.register("ring_holder_gui_beast", () -> IMenuTypeExtension.create(RingHolderGuiMenuBeast::new));
    public static final DeferredHolder<MenuType<?>, MenuType<LockseedHolderGuiMenu>> LOCKSEED_HOLDER_GUI = REGISTRY.register("lockseed_holder_gui", () -> IMenuTypeExtension.create(LockseedHolderGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<ShiftCarHolderGuiMenu>> SHIFT_CAR_HOLDER_GUI = REGISTRY.register("shift_car_holder_gui", () -> IMenuTypeExtension.create(ShiftCarHolderGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<RiderGashatCaseGuiMenu>> RIDER_GASHAT_CASE_GUI = REGISTRY.register("rider_gashat_case_gui", () -> IMenuTypeExtension.create(RiderGashatCaseGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<EnergyItemHolderGuiMenu>> ENERGY_ITEM_HOLDER_GUI = REGISTRY.register("energy_item_holder_gui", () -> IMenuTypeExtension.create(EnergyItemHolderGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<FullBottleHolderGuiMenu>> FULL_BOTTLE_HOLDER_GUI = REGISTRY.register("full_bottle_holder_gui", () -> IMenuTypeExtension.create(FullBottleHolderGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<PandoraPanelGuiMenu>> PANDORA_PANEL_GUI = REGISTRY.register("pandora_panel_gui", () -> IMenuTypeExtension.create(PandoraPanelGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<RidewatchHolderGuiMenu>> RIDEWATCH_HOLDER_GUI = REGISTRY.register("ridewatch_holder_gui", () -> IMenuTypeExtension.create(RidewatchHolderGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<MiridewatchHolderGuiMenu>> MIRIDEWATCH_HOLDER_GUI = REGISTRY.register("miridewatch_holder_gui", () -> IMenuTypeExtension.create(MiridewatchHolderGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<ProgriseHolderGuiMenu>> PROGRISE_HOLDER_GUI = REGISTRY.register("progrise_holder_gui", () -> IMenuTypeExtension.create(ProgriseHolderGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<HissatsuHolderGuiMenu>> HISSATSU_HOLDER_GUI = REGISTRY.register("hissatsu_holder_gui", () -> IMenuTypeExtension.create(HissatsuHolderGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<RoyalSwordOfLogosHolderGuiMenu>> ROYAL_SWORD_OF_LOGOS_HOLDER_GUI = REGISTRY.register("royal_sword_of_logos_holder_gui", () -> IMenuTypeExtension.create(RoyalSwordOfLogosHolderGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<VistampHolderGuiMenu>> VISTAMP_HOLDER_GUI = REGISTRY.register("vistamp_holder_gui", () -> IMenuTypeExtension.create(VistampHolderGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<RaiseBuckleHolderGuiMenu>> RAISE_BUCKLE_HOLDER_GUI = REGISTRY.register("raise_buckle_holder_gui", () -> IMenuTypeExtension.create(RaiseBuckleHolderGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<GotchandrawHolderGuiMenu>> GOTCHANDRAW_HOLDER_GUI = REGISTRY.register("gotchandraw_holder_gui", () -> IMenuTypeExtension.create(GotchandrawHolderGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<GotchancollectionPanelGuiMenu>> GOTCHANCOLLECTION_PANEL_GUI = REGISTRY.register("gotchancollection_panel_gui", () -> IMenuTypeExtension.create(GotchancollectionPanelGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<ChemyRiserGuiMenu>> CHEMY_RISER_GUI = REGISTRY.register("chemy_riser_gui", () -> IMenuTypeExtension.create(ChemyRiserGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<LegendRideMagnumGuiMenu>> LEGEND_RIDE_MAGNUM_GUI = REGISTRY.register("legend_ride_magnum_gui", () -> IMenuTypeExtension.create(LegendRideMagnumGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<CapsemCylinderGuiMenu>> CAPSEM_CYLINDER_GUI = REGISTRY.register("capsem_cylinder_gui", () -> IMenuTypeExtension.create(CapsemCylinderGuiMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<AmazonCellExtractorGuiMenu>> DNA_EXTRACTOR_GUI = REGISTRY.register("amazon_cell_extractor_gui", () -> IMenuTypeExtension.create(AmazonCellExtractorGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<GChipProgrammerGuiMenu>> G_CHIP_PROGRAMMER_GUI = REGISTRY.register("g_chip_programmer_gui", () -> IMenuTypeExtension.create(GChipProgrammerGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<IxaMachineBlockGuiMenu>> IXA_MACHINE_BLOCK_GUI = REGISTRY.register("ixa_machine_block_gui", () -> IMenuTypeExtension.create(IxaMachineBlockGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<CellMedalProgrammerGuiMenu>> CELL_MEDAL_PROGRAMMER_GUI = REGISTRY.register("cell_medal_programmer_gui", () -> IMenuTypeExtension.create(CellMedalProgrammerGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<GameCreatorGuiMenu>> GAME_CREATOR_GUI = REGISTRY.register("game_creator_gui", () -> IMenuTypeExtension.create(GameCreatorGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<AstroswitchProgrammerGuiMenu>> ASTROSWITCH_PROGRAMMER_GUI = REGISTRY.register("astroswitch_programmer_gui", () -> IMenuTypeExtension.create(AstroswitchProgrammerGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<ShiftChassisAssemblerGuiMenu>> SHIFT_CHASSIS_ASSEMBLER_GUI = REGISTRY.register("shift_chassis_assembler_gui", () -> IMenuTypeExtension.create(ShiftChassisAssemblerGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<Hiden3dPrinterGuiMenu>> HIDEN_3D_PRINTER_GUI = REGISTRY.register("hiden_3d_printer_gui", () -> IMenuTypeExtension.create(Hiden3dPrinterGuiMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<Zaia3dPrinterGuiMenu>> ZAIA_3D_PRINTER_GUI = REGISTRY.register("zaia_3d_printer_gui", () -> IMenuTypeExtension.create(Zaia3dPrinterGuiMenu::new));

//	public static final DeferredHolder<MenuType<?>, MenuType<AstroswitchRackGuiMenu>> ASTROSWITCH_RACK_GUI = REGISTRY.register("astroswitch_rack_gui", () -> IMenuTypeExtension.create(AstroswitchRackGuiMenu::new));

    public static void register(IEventBus eventBus) {
        REGISTRY.register(eventBus);
    }

    public static AbstractContainerMenu ASTROSWITCH_PANEL_DOUBLE_GUI(int p51622, Inventory p51623) {
        return null;
    }
}