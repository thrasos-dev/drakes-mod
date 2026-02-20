package net.pixeldreamstudios.mobs_of_mythology.drakes;

import mod.azure.azurelib.common.api.common.config.Config;
import mod.azure.azurelib.common.internal.common.config.Configurable;

@Config(id = MythDrakes.MOD_ID)
public class MythDrakesConfig {
    @Configurable
    @Configurable.Synchronized
    @Configurable.DecimalRange(min = 1)
    public double drakeHealth = 30.0;

    @Configurable
    @Configurable.Synchronized
    @Configurable.DecimalRange(min = 1)
    public double drakeAttackDamage = 5.0;

    @Configurable @Configurable.Synchronized public int drakeSpawnWeight = 10;
}
