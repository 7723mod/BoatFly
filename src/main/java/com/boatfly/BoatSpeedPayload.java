package com.boatfly;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

/** NyaEaMc 伺服器用來強制設定 BoatFly 速度的 clientbound payload。 */
public record BoatSpeedPayload(double speed) implements CustomPacketPayload {

    public static final Type<BoatSpeedPayload> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath(BoatFly.MOD_ID, "speed"));
    public static final StreamCodec<RegistryFriendlyByteBuf, BoatSpeedPayload> CODEC =
            StreamCodec.composite(ByteBufCodecs.DOUBLE, BoatSpeedPayload::speed, BoatSpeedPayload::new);

    @Override
    public Type<BoatSpeedPayload> type() {
        return TYPE;
    }
}
