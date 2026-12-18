package com.abdo.emerald_forge.client.gui;

import com.abdo.emerald_forge.network.ModPayloads;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class HubGuiScreen extends Screen {
    private static final int PANEL_WIDTH = 176;
    private static final int PANEL_HEIGHT = 166;

    public HubGuiScreen() {
        super(Text.literal("Emerald Forge Hub"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        TextFieldWidget input1 = new TextFieldWidget(this.textRenderer, left + 16, top + 34, 144, 20, Text.literal("Enter target player..."));
        input1.setPlaceholder(Text.literal("Enter target player..."));
        this.addDrawableChild(input1);
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Heal & Feed Player"), button -> { if (this.client != null && this.client.player != null) { this.client.player.networkHandler.sendChatCommand("effect give @p minecraft:instant_health 1 1"); } }).dimensions(left + 16, top + 62, 144, 22).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Run Proc"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("on_wand_use")); }).dimensions(left + 16, top + 90, 68, 22).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Close"), button -> { this.close(); }).dimensions(left + 92, top + 90, 68, 22).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface
        context.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE80F172A);
        context.drawBorder(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF00F5D4);

        context.fill(left + 80, top + 124, left + 98, top + 142, 0xAA0B0F19);
        context.drawBorder(left + 80, top + 124, 18, 18, 0xFF00F5D4);
        context.drawText(this.textRenderer, Text.literal("Emerald Forge Control"), left + 16, top + 12, 0x00F5D4, false);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
