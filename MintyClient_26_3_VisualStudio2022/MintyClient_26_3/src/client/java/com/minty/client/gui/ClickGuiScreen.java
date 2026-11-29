package com.minty.client.gui;

import com.minty.client.module.ModuleManager;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class ClickGuiScreen extends Screen {
    private static final int PANEL_WIDTH = 280;

    public ClickGuiScreen() {
        super(Component.literal("MintyClient"));
    }

    @Override
    protected void init() {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - 190) / 2;
        int buttonX = left + 20;
        int buttonWidth = PANEL_WIDTH - 40;

        this.addRenderableWidget(Button.builder(
                moduleLabel("Entity Visuals", "entity_visuals"),
                button -> {
                    ModuleManager.toggle("entity_visuals");
                    button.setMessage(moduleLabel("Entity Visuals", "entity_visuals"));
                }
        ).bounds(buttonX, top + 48, buttonWidth, 22).build());

        this.addRenderableWidget(Button.builder(
                moduleLabel("Diamond Visuals (single-player)", "diamond_visuals"),
                button -> {
                    ModuleManager.toggle("diamond_visuals");
                    button.setMessage(moduleLabel("Diamond Visuals (single-player)", "diamond_visuals"));
                }
        ).bounds(buttonX, top + 78, buttonWidth, 22).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Save settings"),
                button -> ModuleManager.save()
        ).bounds(buttonX, top + 116, buttonWidth, 22).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Close"),
                button -> this.onClose()
        ).bounds(buttonX, top + 146, buttonWidth, 22).build());
    }

    private static Component moduleLabel(String title, String id) {
        return Component.literal(title + ": " + (ModuleManager.isEnabled(id) ? "ON" : "OFF"));
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);

        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - 190) / 2;

        graphics.text(this.font, "MINTYCLIENT", left + 20, top + 17, 0xFFB995FF, true);
        graphics.text(this.font, "fabric 26.3 | clickgui foundation", left + 20, top + 32, 0xFFB8B8C8, false);
        graphics.text(this.font, "visual module toggles are scaffolding", left + 20, top + 174, 0xFF9999A8, false);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
