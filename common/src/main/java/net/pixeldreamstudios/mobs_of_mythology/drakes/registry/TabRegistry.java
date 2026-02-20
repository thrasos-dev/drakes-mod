package net.pixeldreamstudios.mobs_of_mythology.drakes.registry;

import dev.architectury.registry.CreativeTabRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.pixeldreamstudios.mobs_of_mythology.drakes.MythDrakes;

public class TabRegistry {
    public static final DeferredRegister<CreativeModeTab> TABS =
        DeferredRegister.create(MythDrakes.MOD_ID, Registries.CREATIVE_MODE_TAB);

    public static final RegistrySupplier<CreativeModeTab> TAB =
        TABS.register("myth_drakes_tab", () ->
            CreativeTabRegistry.create(
                Component.translatable("category.myth_drakes"),
                () -> new ItemStack(ItemRegistry.DRAKE_SPAWN_EGG.get())));

    public static void init() {
        TABS.register();
    }
}
