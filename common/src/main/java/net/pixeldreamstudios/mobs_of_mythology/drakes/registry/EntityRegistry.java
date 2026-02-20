package net.pixeldreamstudios.mobs_of_mythology.drakes.registry;

import dev.architectury.registry.level.biome.BiomeModifications;
import dev.architectury.registry.level.entity.EntityAttributeRegistry;
import dev.architectury.registry.level.entity.SpawnPlacementsRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.Heightmap;
import net.pixeldreamstudios.mobs_of_mythology.drakes.MythDrakes;
import net.pixeldreamstudios.mobs_of_mythology.drakes.entity.DrakeEntity;

public class EntityRegistry {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
        DeferredRegister.create(MythDrakes.MOD_ID, Registries.ENTITY_TYPE);

    public static final RegistrySupplier<EntityType<DrakeEntity>> DRAKE =
        ENTITIES.register(
            "drake",
            () ->
                EntityType.Builder.of(DrakeEntity::new, MobCategory.MONSTER)
                    .sized(1.25f, 1.0f)
                    .build(
                        ResourceLocation.fromNamespaceAndPath(MythDrakes.MOD_ID, "drake")
                            .toString()));

    private static void initSpawns() {
        SpawnPlacementsRegistry.register(
            EntityRegistry.DRAKE,
            SpawnPlacementTypes.ON_GROUND,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
            Animal::checkAnimalSpawnRules);
        BiomeModifications.addProperties(
            b -> b.hasTag(TagRegistry.DRAKE_BIOMES),
            (ctx, b) ->
                b.getSpawnProperties()
                    .addSpawn(
                        MobCategory.MONSTER,
                        new MobSpawnSettings.SpawnerData(
                            DRAKE.get(), MythDrakes.config.drakeSpawnWeight, 1, 1)));
    }

    private static void initAttributes() {
        EntityAttributeRegistry.register(DRAKE, DrakeEntity::createAttributes);
    }

    public static void init() {
        ENTITIES.register();
        initAttributes();
        initSpawns();
    }
}
