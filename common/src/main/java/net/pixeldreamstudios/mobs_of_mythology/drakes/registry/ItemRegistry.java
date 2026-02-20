package net.pixeldreamstudios.mobs_of_mythology.drakes.registry;

import dev.architectury.core.item.ArchitecturySpawnEggItem;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.pixeldreamstudios.mobs_of_mythology.drakes.MythDrakes;

public class ItemRegistry {
    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(MythDrakes.MOD_ID, Registries.ITEM);

    public static final RegistrySupplier<Item> DRAKE_SPAWN_EGG =
        ITEMS.register(
            "drake_spawn_egg",
            () ->
                new ArchitecturySpawnEggItem(
                    EntityRegistry.DRAKE,
                    0xFE6F42,
                    0xE54B1A,
                    new Item.Properties().arch$tab(TabRegistry.TAB)));

    public static void init() {
        ITEMS.register();
    }
}
