package net.pixeldreamstudios.mobs_of_mythology.drakes.neoforge;

import dev.architectury.utils.EnvExecutor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.pixeldreamstudios.mobs_of_mythology.drakes.MythDrakes;

@Mod(MythDrakes.MOD_ID)
public final class MythDrakesNeoForge {
    public MythDrakesNeoForge() {
        MythDrakes.init();
        EnvExecutor.runInEnv(Dist.CLIENT, () -> MythDrakes::initClient);
    }
}
