package com.minty.client;

import com.minty.client.gui.ClickGuiScreen;
import com.minty.client.module.AimAssistModule;
import com.minty.client.module.DiamondVisualsModule;
import com.minty.client.module.ModuleManager;
import com.minty.client.render.DiamondOreRenderer;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public final class MintyClientClient implements ClientModInitializer {
    private static KeyMapping openGuiKey;

    @Override
    public void onInitializeClient() {
        ModuleManager.registerDefaults();
        DiamondOreRenderer.register();

        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath("mintyclient", "general")
        );

        openGuiKey = KeyMappingHelper.registerKeyMapping(
                new KeyMapping(
                        "key.mintyclient.open_gui",
                        InputConstants.Type.KEYBOARD,
                        InputConstants.KEY_J,
                        category
                )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.consumeClick()) {
                if (client.player != null) {
                    Minecraft.getInstance().gui.setScreen(new ClickGuiScreen());
                }
            }

            AimAssistModule.tick(client);
            DiamondVisualsModule.tick(client);
        });
    }
}