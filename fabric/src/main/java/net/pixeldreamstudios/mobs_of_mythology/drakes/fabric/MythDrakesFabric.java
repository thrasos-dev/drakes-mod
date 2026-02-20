package net.pixeldreamstudios.mobs_of_mythology.drakes.fabric;

import net.fabricmc.api.ModInitializer;
import net.pixeldreamstudios.mobs_of_mythology.drakes.MythDrakes;

public final class MythDrakesFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        MythDrakes.init();
    }
}
