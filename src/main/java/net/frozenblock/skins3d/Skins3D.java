package net.frozenblock.skins3d;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Path;

public final class Skins3D implements ModInitializer {
    public static final String MOD_ID = "skins3d";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir()
            .resolve("liukrast" + MOD_ID + ".properties");

    public static boolean configRes1 = true;
    public static boolean configRes2 = true;
    public static int configRes3 = 25;

    @Override
    public void onInitialize() {
        Config.reload();
        ModContainer container = FabricLoader.getInstance().getModContainer(MOD_ID).orElseThrow();
        ResourceLoader.registerBuiltinPack(
                Identifier.fromNamespaceAndPath(MOD_ID, "blink"),
                container,
                Component.literal("Blinking Default"),
                PackActivationType.DEFAULT_ENABLED
        );
        LOGGER.info("Skins 3D 26.3 port initialized");
    }
}
