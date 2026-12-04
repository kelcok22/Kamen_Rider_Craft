package com.kelco.kamenridercraft.client;


import com.kelco.kamenridercraft.KamenRiderCraftCore;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.neoforge.client.settings.KeyConflictContext;


public class KeyBindings {
    public static final KeyBindings INSTANCE = new KeyBindings();

    private static final String CATEGORY = "key.categories." + KamenRiderCraftCore.MOD_ID;

    public final KeyMapping BeltKey = new KeyMapping(
            "key." + KamenRiderCraftCore.MOD_ID + ".belt",
            KeyConflictContext.IN_GAME,
            InputConstants.getKey(InputConstants.KEY_B, -1),
            CATEGORY
    );

    public final KeyMapping AbilityKeyOne = new KeyMapping(
            "key." + KamenRiderCraftCore.MOD_ID + ".ability_one",
            KeyConflictContext.IN_GAME,
            InputConstants.getKey(InputConstants.KEY_C, -1),
            CATEGORY
    );

    public final KeyMapping AbilityKeyTwo = new KeyMapping(
            "key." + KamenRiderCraftCore.MOD_ID + ".ability_two",
            KeyConflictContext.IN_GAME,
            InputConstants.getKey(InputConstants.KEY_V, -1),
            CATEGORY
    );

    public final KeyMapping AbilityModifierKey = new KeyMapping(
            "key." + KamenRiderCraftCore.MOD_ID + ".ability_modifier",
            KeyConflictContext.IN_GAME,
            InputConstants.getKey(InputConstants.KEY_B, -1),
            CATEGORY
    );

    public final KeyMapping PoseKey = new KeyMapping(
            "key." + KamenRiderCraftCore.MOD_ID + ".pose",
            KeyConflictContext.IN_GAME,
            InputConstants.getKey(InputConstants.KEY_G, -1),
            CATEGORY
    );

    public final KeyMapping ReloadKey = new KeyMapping(
            "key." + KamenRiderCraftCore.MOD_ID + ".reload",
            KeyConflictContext.IN_GAME,
            InputConstants.getKey(InputConstants.KEY_R, -1),
            CATEGORY
    );
}


