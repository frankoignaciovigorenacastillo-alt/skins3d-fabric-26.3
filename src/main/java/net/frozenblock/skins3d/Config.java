package net.frozenblock.skins3d;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.util.Properties;

public final class Config {
    private Config() {}

    public static synchronized void reload() {
        Properties p = new Properties();
        if (Files.exists(Skins3D.CONFIG_PATH)) {
            try (InputStream in = Files.newInputStream(Skins3D.CONFIG_PATH)) {
                p.load(in);
            } catch (IOException e) {
                Skins3D.LOGGER.error("Could not read Skins3D config", e);
            }
        } else {
            p.setProperty("player", "true");
            p.setProperty("player.heads", "true");
            p.setProperty("resolution", "25");
            try {
                Files.createDirectories(Skins3D.CONFIG_PATH.getParent());
                try (OutputStream out = Files.newOutputStream(Skins3D.CONFIG_PATH)) {
                    p.store(out, "Skins 3D configuration");
                }
            } catch (IOException e) {
                Skins3D.LOGGER.error("Could not create Skins3D config", e);
            }
        }
        Skins3D.configRes1 = Boolean.parseBoolean(p.getProperty("player", "true"));
        Skins3D.configRes2 = Boolean.parseBoolean(p.getProperty("player.heads", "true"));
        try {
            Skins3D.configRes3 = Integer.parseInt(p.getProperty("resolution", "25"));
        } catch (NumberFormatException e) {
            Skins3D.configRes3 = 25;
        }
        Skins3D.configRes3 = Math.max(1, Math.min(100, Skins3D.configRes3));
    }
}
