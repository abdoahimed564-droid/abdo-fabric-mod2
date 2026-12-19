package com.abdo.emerald_forge.client.gui;

import com.abdo.emerald_forge.network.ModPayloads;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class HubGuiScreen extends Screen {
    private static final int PANEL_WIDTH = 176;
    private static final int PANEL_HEIGHT = 166;

    public HubGuiScreen() {
        super(Component.literal("Emerald Forge Hub"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        EditBox input1 = new EditBox(this.font, left + 16, top + 34, 144, 20, Component.literal("Enter target player..."));
        input1.setHint(Component.literal("Enter target player..."));
        this.addRenderableWidget(input1);

        this.addRenderableWidget(Button.builder(Component.literal("Heal & Feed Player"), button -> {
            if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) {
                this.minecraft.player.connection.sendCommand("effect give @p minecraft:instant_health 1 1");
            }
        }).bounds(left + 16, top + 62, 144, 22).build());

        this.addRenderableWidget(Button.builder(Component.literal("Run Proc"), button ->
                ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("on_wand_use"))
        ).bounds(left + 16, top + 90, 68, 22).build());

        this.addRenderableWidget(Button.builder(Component.literal("سرعه+"), button -> {
            if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) {
                this.minecraft.player.connection.sendCommand("effect give @s minecraft:speed 999999 255 true");
            }
        }).bounds(left + 92, top + 90, 68, 22).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE8004CFF);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF00F5D4);

        graphics.fill(left + 80, top + 124, left + 98, top + 142, 0xAA0B0F19);
        graphics.outline(left + 80, top + 124, 18, 18, 0xFF00F5D4);
        graphics.text(this.font, Component.literal("Emerald Forge Control"), left + 16, top + 12, 0xFF00F5D4, false);

        super.extractRenderState(graphics);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
