package com.abdo.bot_commander.client.gui;

import com.abdo.bot_commander.network.ModPayloads;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class BotHubGuiArScreen extends Screen {
    private static final int PANEL_WIDTH = 220;
    private static final int PANEL_HEIGHT = 196;

    public BotHubGuiArScreen() {
        super(Component.literal("لوحة تحكم البوتات"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("بوت هجومي"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("spawn_attack_bot_proc")); }).bounds(left + 14, top + 46, 102, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("بوت دفاعي"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("spawn_defense_bot_proc")); }).bounds(left + 110, top + 46, 102, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("بوت متحالف"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("spawn_ally_bot_proc")); }).bounds(left + 14, top + 76, 102, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("بوت بناء"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("spawn_builder_bot_proc")); }).bounds(left + 110, top + 76, 102, 24).build());
        this.addRenderableWidget(Button.builder(Component.literal("قائمة الأبراج"), button -> { if (this.minecraft != null && this.minecraft.gui != null) { this.minecraft.gui.setScreen(new BuilderGuiArScreen()); } }).bounds(left + 14, top + 112, 102, 22).build());
        this.addRenderableWidget(Button.builder(Component.literal("عمليات الفرقة"), button -> { if (this.minecraft != null && this.minecraft.gui != null) { this.minecraft.gui.setScreen(new SquadOpsGuiArScreen()); } }).bounds(left + 110, top + 112, 102, 22).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface (ARGB colors)
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE80F172A);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF38BDF8);


        graphics.text(this.font, Component.literal("مركز قيادة البوتات"), left + 12, top + 10, 0xFF38BDF8, false);
        graphics.text(this.font, Component.literal("اختر نوع البوت لإنشائه فوراً"), left + 12, top + 26, 0xFFE2E8F0, false);

        super.extractRenderState(graphics, mouseX, mouseY, a);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
