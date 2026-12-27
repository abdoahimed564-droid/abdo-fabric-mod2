package com.abdo.server_master.client.gui;

import com.abdo.server_master.network.ModPayloads;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class PlayerMenuScreen extends Screen {
    private static final int PANEL_WIDTH = 220;
    private static final int PANEL_HEIGHT = 200;

    public PlayerMenuScreen() {
        super(Component.literal("أدوات وإدارة اللاعبين"));
    }

    @Override
    protected void init() {
        super.init();
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        this.addRenderableWidget(Button.builder(Component.literal("شفاء كامل"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("proc_full_heal")); }).bounds(left + 14, top + 38, 112, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("شفاء الجميع"), button -> { ClientPlayNetworking.send(new ModPayloads.RunProcedurePayload("proc_heal_all")); }).bounds(left + 100, top + 38, 112, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("إشباع كامل"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("effect give @s minecraft:saturation 5 10 true"); } }).bounds(left + 14, top + 64, 112, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("مسح التأثيرات"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("effect clear @s"); } }).bounds(left + 100, top + 64, 112, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("جمع الكل إلي"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("tp @a @s"); } }).bounds(left + 14, top + 90, 112, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("تنظيف الوحوش"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("kill @e[type=!player,type=!item,type=!armor_stand]"); } }).bounds(left + 100, top + 90, 112, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("سباون للجميع"), button -> { if (this.minecraft != null && this.minecraft.player != null && this.minecraft.player.connection != null) { this.minecraft.player.connection.sendCommand("spawnpoint @a ~ ~ ~"); } }).bounds(left + 14, top + 116, 112, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        // Main panel surface (ARGB colors)
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE80F172A);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF10B981);


        graphics.text(this.font, Component.literal("إدارة صحة اللاعبين والمكافآت"), left + 12, top + 18, 0xFF6EE7B7, false);

        super.extractRenderState(graphics, mouseX, mouseY, a);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
