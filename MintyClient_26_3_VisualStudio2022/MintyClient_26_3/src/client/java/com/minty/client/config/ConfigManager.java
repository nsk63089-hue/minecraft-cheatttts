package com.minty.client.config;

import net.fabricmc.loader.api.FabricLoader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.Properties;

public final class ConfigManager {
    private static final Path CONFIG_PATH = FabricLoader.getInstance()
            .getConfigDir()
            .resolve("mintyclient.properties");

    private ConfigManager() {
    }

    public static void loadInto(Map<String, Boolean> modules) {
        if (!Files.exists(CONFIG_PATH)) {
            return;
        }

        Properties properties = new Properties();

        try (InputStream input = Files.newInputStream(CONFIG_PATH)) {
            properties.load(input);
        } catch (IOException exception) {
            throw new IllegalStateException("Could not load MintyClient settings", exception);
        }

        for (String key : modules.keySet()) {
            modules.put(key, Boolean.parseBoolean(properties.getProperty(key, "false")));
        }
    }

    public static void save(Map<String, Boolean> modules) {
        Properties properties = new Properties();
        modules.forEach((key, value) -> properties.setProperty(key, Boolean.toString(value)));

        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            try (OutputStream output = Files.newOutputStream(CONFIG_PATH)) {
                properties.store(output, "MintyClient settings");
            }
        } catch (IOException exception) {
            throw new IllegalStateException("Could not save MintyClient settings", exception);
        }
    }
}
