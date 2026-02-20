package net.pixeldreamstudios.mobs_of_mythology.drakes.fabric.client;

import net.fabricmc.api.ClientModInitializer;
import net.pixeldreamstudios.mobs_of_mythology.drakes.MythDrakes;

public final class MythDrakesFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MythDrakes.initClient();
    }
}
