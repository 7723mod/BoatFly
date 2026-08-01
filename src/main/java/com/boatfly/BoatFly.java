package com.boatfly;



import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;

public class BoatFly implements ModInitializer {
    public static final String MOD_ID = "boatfly";

    @Override
    public void onInitialize() {
        PayloadTypeRegistry.clientboundPlay().register(BoatSpeedPayload.TYPE, BoatSpeedPayload.CODEC);
    }
}
