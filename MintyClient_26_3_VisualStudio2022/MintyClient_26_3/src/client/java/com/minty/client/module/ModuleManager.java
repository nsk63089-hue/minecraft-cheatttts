package com.minty.client.module;

import com.minty.client.config.ConfigManager;
import java.util.LinkedHashMap;
import java.util.Map;

public final class ModuleManager {
    private static final Map<String, Boolean> MODULES = new LinkedHashMap<>();

    private ModuleManager() {
    }

    public static void registerDefaults() {
        MODULES.putIfAbsent("entity_visuals", false);
        MODULES.putIfAbsent("diamond_visuals", false);
        ConfigManager.loadInto(MODULES);
    }

    public static boolean isEnabled(String id) {
        return MODULES.getOrDefault(id, false);
    }

    public static boolean toggle(String id) {
        boolean next = !isEnabled(id);
        MODULES.put(id, next);
        ConfigManager.save(MODULES);
        return next;
    }

    public static void save() {
        ConfigManager.save(MODULES);
    }
}
