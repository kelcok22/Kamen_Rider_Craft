package com.kelco.kamenridercraft.network.payload;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public record ReloadPayload(int hand) implements CustomPacketPayload {
    public static final Type<ReloadPayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath("kamenridercraft", "reload_key"));

    public static final StreamCodec<ByteBuf, ReloadPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, ReloadPayload::hand,
            ReloadPayload::new
    );

    @Override
    public @NotNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}