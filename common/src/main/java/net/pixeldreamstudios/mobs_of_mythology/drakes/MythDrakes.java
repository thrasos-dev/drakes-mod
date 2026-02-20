package net.pixeldreamstudios.mobs_of_mythology.drakes;

import dev.architectury.registry.client.level.entity.EntityRendererRegistry;
import mod.azure.azurelib.common.internal.common.AzureLib;
import mod.azure.azurelib.common.internal.common.AzureLibMod;
import mod.azure.azurelib.common.internal.common.config.format.ConfigFormats;
import net.pixeldreamstudios.mobs_of_mythology.drakes.client.DrakeRenderer;
import net.pixeldreamstudios.mobs_of_mythology.drakes.registry.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MythDrakes {
    public static final String MOD_ID = "myth_drakes";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static MythDrakesConfig config;

    public static void init() {
        AzureLib.initialize();
        config = AzureLibMod.registerConfig(MythDrakesConfig.class, ConfigFormats.properties()).getConfigInstance();
        SoundRegistry.init();
        EntityRegistry.init();
        ItemRegistry.init();
        TabRegistry.init();
    }

    public static void initClient() {
        EntityRendererRegistry.register(EntityRegistry.DRAKE, DrakeRenderer::new);
    }
}
