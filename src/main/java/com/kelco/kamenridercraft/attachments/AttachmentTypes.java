package com.kelco.kamenridercraft.attachments;

import com.mojang.serialization.Codec;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

import static com.kelco.kamenridercraft.KamenRiderCraftCore.MOD_ID;

public class AttachmentTypes {
    public static final DeferredRegister<AttachmentType<?>> REGISTRY = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, MOD_ID);

    public static final Supplier<AttachmentType<Boolean>> IS_POSING = REGISTRY.register(
            "is_posing", () -> AttachmentType.builder(() -> false).serialize(Codec.BOOL).sync(ByteBufCodecs.BOOL).build()
    );

    public static final Supplier<AttachmentType<List<String>>> RENDER_LAYERS = REGISTRY.register(
            "render_layers", () -> AttachmentType.<List<String>>builder(() -> new ArrayList<>())
                    .serialize(Codec.STRING.listOf()).sync(ByteBufCodecs.fromCodec(Codec.STRING.listOf())).build()
    );

    public static final Supplier<AttachmentType<Integer>> POSE_COOLDOWN = REGISTRY.register(
            "pose_cooldown", () -> AttachmentType.builder(() -> 0).serialize(Codec.INT).build()
    );

    public static final Supplier<AttachmentType<Integer>> ABILITY_COOLDOWN = REGISTRY.register(
            "ability_cooldown", () -> AttachmentType.builder(() -> 0).sync(ByteBufCodecs.INT).serialize(Codec.INT).build()
    );

    public static final Supplier<AttachmentType<Integer>> ABILITY_TICK = REGISTRY.register(
            "ability_tick", () -> AttachmentType.builder(() -> 0).serialize(Codec.INT).build()
    );

    public static final Supplier<AttachmentType<String>> USED_ABILITY = REGISTRY.register(
            "used_ability", () -> AttachmentType.builder(() -> "").sync(ByteBufCodecs.STRING_UTF8).serialize(Codec.STRING).build()
    );

    public static final Supplier<AttachmentType<String>> MOB_STATE = REGISTRY.register(
            "mob_state", () -> AttachmentType.builder(() -> "").sync(ByteBufCodecs.STRING_UTF8).serialize(Codec.STRING).build()
    );

    public static final Supplier<AttachmentType<String>> UUID_STORE = REGISTRY.register(
            "uuid_store", () -> AttachmentType.builder(() -> "").serialize(Codec.STRING).build()
    );

    public static final Supplier<AttachmentType<Boolean>> WINGS_OUT = REGISTRY.register(
            "wings_out", () -> AttachmentType.builder(() -> false).sync(ByteBufCodecs.BOOL).serialize(Codec.BOOL).build()
    );

    public static final Supplier<AttachmentType<Integer>> TOJIMA_TRAINING = REGISTRY.register(
            "tojima_training", () -> AttachmentType.builder(() -> 0).serialize(Codec.INT).build()
    );

    public static final Supplier<AttachmentType<Boolean>> DELAY_ANIMATION_END = REGISTRY.register(
            "delay_animation_end", () -> AttachmentType.builder(() -> false).serialize(Codec.BOOL).build()
    );

    public static final Supplier<AttachmentType<Integer>> DELAY_ANIMATION_END_TICKS = REGISTRY.register(
            "delay_animation_end_ticks", () -> AttachmentType.builder(() -> 0).serialize(Codec.INT).build()
    );
}