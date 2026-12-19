package com.abdo.emerald_forge.client.gui;

import com.abdo.emerald_forge.network.ModPayloads;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class HubGuiScreen extends Screen {
    private static final int PANEL_WIDTH = 304;
    private static final int PANEL_HEIGHT = 228;

    private int activeTab;
    private EditBox targetInput;
    private EditBox coordsInput;

    public HubGuiScreen() {
        this(0);
    }

    public HubGuiScreen(int initialTab) {
        super(Component.translatable("gui.emerald_forge.hub_gui.title"));
        this.activeTab = Math.max(0, Math.min(3, initialTab));
    }

    @Override
    protected void init() {
        super.init();
        this.clearWidgets();

        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        String[] tabKeys = {
                "gui.emerald_forge.tab.control",
                "gui.emerald_forge.tab.warp",
                "gui.emerald_forge.tab.world",
                "gui.emerald_forge.tab.kits"
        };
        int tabW = 66;
        for (int i = 0; i < 4; i++) {
            final int tabIndex = i;
            Button tabBtn = Button.builder(Component.translatable(tabKeys[i]), btn -> {
                this.activeTab = tabIndex;
                this.init();
            }).bounds(left + 12 + i * (tabW + 5), top + 30, tabW, 20).build();
            tabBtn.active = (this.activeTab != i);
            this.addRenderableWidget(tabBtn);
        }

        int contentTop = top + 60;

        if (activeTab == 0) {
            targetInput = new EditBox(this.font, left + 14, contentTop, PANEL_WIDTH - 28, 20, Component.translatable("gui.emerald_forge.target_hint"));
            targetInput.setHint(Component.translatable("gui.emerald_forge.target_hint"));
            this.addRenderableWidget(targetInput);

            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.heal_feed"), btn ->
                    send("heal_feed", targetInput.getValue())).bounds(left + 14, contentTop + 28, 134, 22).build());

            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.toggle_fly"), btn ->
                    send("toggle_fly", targetInput.getValue())).bounds(left + 156, contentTop + 28, 134, 22).build());

            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.super_buff"), btn ->
                    send("super_buff", targetInput.getValue())).bounds(left + 14, contentTop + 56, 134, 22).build());

            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.wand_pulse"), btn ->
                    send("wand_pulse", "")).bounds(left + 156, contentTop + 56, 134, 22).build());
        } else if (activeTab == 1) {
            String[][] warps = {
                    {"warp_spawn", "gui.emerald_forge.warp.spawn"},
                    {"warp_base",  "gui.emerald_forge.warp.base"},
                    {"warp_mine",  "gui.emerald_forge.warp.mine"},
                    {"warp_farm",  "gui.emerald_forge.warp.farm"},
                    {"warp_arena", "gui.emerald_forge.warp.arena"},
                    {"warp_tower", "gui.emerald_forge.warp.tower"}
            };
            for (int i = 0; i < warps.length; i++) {
                int col = i % 2;
                int row = i / 2;
                final String action = warps[i][0];
                this.addRenderableWidget(Button.builder(Component.translatable(warps[i][1]), btn ->
                        send(action, "")).bounds(left + 14 + col * 142, contentTop + row * 26, 134, 22).build());
            }

            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.set_home"), btn ->
                    send("set_home", "")).bounds(left + 14, contentTop + 80, 134, 22).build());

            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.tp_home"), btn ->
                    send("tp_home", "")).bounds(left + 156, contentTop + 80, 134, 22).build());

            coordsInput = new EditBox(this.font, left + 14, contentTop + 108, 204, 20, Component.literal("0, 100, 0"));
            coordsInput.setHint(Component.literal("X, Y, Z"));
            this.addRenderableWidget(coordsInput);

            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.go"), btn ->
                    send("tp_coords", coordsInput.getValue())).bounds(left + 224, contentTop + 107, 66, 22).build());
        } else if (activeTab == 2) {
            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.time_day"), btn ->
                    send("time_day", "")).bounds(left + 14, contentTop, 134, 22).build());

            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.time_night"), btn ->
                    send("time_night", "")).bounds(left + 156, contentTop, 134, 22).build());

            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.weather_clear"), btn ->
                    send("weather_clear", "")).bounds(left + 14, contentTop + 28, 134, 22).build());

            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.weather_storm"), btn ->
                    send("weather_storm", "")).bounds(left + 156, contentTop + 28, 134, 22).build());

            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.clear_items"), btn ->
                    send("clear_items", "")).bounds(left + 14, contentTop + 58, PANEL_WIDTH - 28, 24).build());
        } else {
            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.kit_admin"), btn ->
                    send("give_kit_admin", "")).bounds(left + 14, contentTop, PANEL_WIDTH - 28, 26).build());

            this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.kit_emerald"), btn ->
                    send("give_kit_emerald", "")).bounds(left + 14, contentTop + 34, PANEL_WIDTH - 28, 26).build());
        }

        this.addRenderableWidget(Button.builder(Component.translatable("gui.emerald_forge.close"), btn -> this.onClose())
                .bounds(left + PANEL_WIDTH - 86, top + PANEL_HEIGHT - 32, 72, 22).build());
    }

    private void send(String actionId, String data) {
        ClientPlayNetworking.send(new ModPayloads.RunActionPayload(actionId, data == null ? "" : data));
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        graphics.fill(left - 3, top - 3, left + PANEL_WIDTH + 3, top + PANEL_HEIGHT + 3, 0x9000F5D4);
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xF4090D18);
        graphics.outline(left, top, PANEL_WIDTH, PANEL_HEIGHT, 0xFF10B981);

        graphics.fill(left, top, left + PANEL_WIDTH, top + 25, 0xFF0F172A);
        graphics.fill(left, top + 25, left + PANEL_WIDTH, top + 26, 0xFF10B981);
        graphics.text(this.font, Component.translatable("gui.emerald_forge.hub_gui.title"), left + 14, top + 8, 0xFF34D399, false);
        graphics.text(this.font, Component.translatable("gui.emerald_forge.footer_hint"), left + 14, top + PANEL_HEIGHT - 26, 0xFF94A3B8, false);

        super.extractRenderState(graphics);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
