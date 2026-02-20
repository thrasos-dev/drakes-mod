package net.pixeldreamstudios.mobs_of_mythology.drakes.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.pixeldreamstudios.mobs_of_mythology.drakes.MythDrakes;

public record TagRegistry() {
    public static TagKey<Biome> DRAKE_BIOMES =
        TagKey.create(
            Registries.BIOME,
            ResourceLocation.fromNamespaceAndPath(MythDrakes.MOD_ID, "drakes_spawn_in"));
}
