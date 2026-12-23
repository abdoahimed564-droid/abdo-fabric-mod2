package com.abdo.emerald_forge.client.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class WarpGui1Screen extends Screen {

    private static final int PANEL_WIDTH = 450;
    private static final int PANEL_HEIGHT = 310;

    private static final int BG = 0xF00B1220;
    private static final int PANEL = 0xFF111C2E;
    private static final int BORDER = 0xFF14B8A6;
    private static final int ACCENT = 0xFF2DD4BF;
    private static final int WHITE = 0xFFF1F5F9;
    private static final int MUTED = 0xFF94A3B8;

    private enum Page {
        HOME,
        TELEPORT,
        PLAYER,
        WORLD,
        EFFECTS,
        ADMIN
    }

    private Page currentPage = Page.HOME;
    private String status = "Emerald Forge Admin Panel Ready";

    public WarpGui1Screen() {
        super(Component.literal("Emerald Forge Admin"));
    }

    @Override
    protected void init() {
        super.init();

        int left = (width - PANEL_WIDTH) / 2;
        int top = (height - PANEL_HEIGHT) / 2;

        // Sidebar
        addNav("Dashboard", Page.HOME, left, top, 0);
        addNav("Teleport", Page.TELEPORT, left, top, 1);
        addNav("Player Control", Page.PLAYER, left, top, 2);
        addNav("World Control", Page.WORLD, left, top, 3);
        addNav("Effects", Page.EFFECTS, left, top, 4);
        addNav("Admin Tools", Page.ADMIN, left, top, 5);

        // Main content
        buildPage(left, top);
    }

    private void addNav(String name, Page page, int left, int top, int index) {

        Button button = Button.builder(
                Component.literal(name),
                b -> {
                    currentPage = page;
                    rebuildWidgets();
                }
        ).bounds(
                left + 12,
                top + 49 + index * 34,
                112,
                27
        ).build();

        addRenderableWidget(button);
    }

    private void addAction(
            String name,
            String command,
            int left,
            int top,
            int column,
            int row
    ) {
        int x = left + 137 + column * 151;
        int y = top + 55 + row * 32;

        Button button = Button.builder(
                Component.literal(name),
                b -> executeCommand(command)
        ).bounds(x, y, 143, 25).build();

        addRenderableWidget(button);
    }

    private void executeCommand(String command) {

        if (minecraft == null ||
                minecraft.player == null ||
                minecraft.player.connection == null) {
            status = "Player connection unavailable";
            return;
        }

        minecraft.player.connection.sendCommand(command);
        status = "Executed: " + command;
    }

    private void buildPage(int left, int top) {

        switch (currentPage) {

            case HOME -> {

                addAction("Set World Spawn",
                        "setworldspawn ~ ~ ~", left, top, 0, 0);

                addAction("Teleport To Spawn",
                        "tp @s 0 100 0", left, top, 1, 0);

                addAction("Creative Mode",
                        "gamemode creative @s", left, top, 0, 1);

                addAction("Survival Mode",
                        "gamemode survival @s", left, top, 1, 1);

                addAction("Heal Player",
                        "effect give @s minecraft:instant_health 1 10", left, top, 0, 2);

                addAction("Clear Effects",
                        "effect clear @s", left, top, 1, 2);

                addAction("Day Time",
                        "time set day", left, top, 0, 3);

                addAction("Clear Weather",
                        "weather clear", left, top, 1, 3);
            }

            case TELEPORT -> {

                addAction("Spawn Point",
                        "tp @s 0 100 0", left, top, 0, 0);

                addAction("High Altitude",
                        "tp @s ~ 200 ~", left, top, 1, 0);

                addAction("Underground",
                        "tp @s ~ 20 ~", left, top, 0, 1);

                addAction("Ocean",
                        "tp @s 0 65 500", left, top, 1, 1);

                addAction("Desert",
                        "tp @s 500 100 0", left, top, 0, 2);

                addAction("Mountain",
                        "tp @s 500 150 500", left, top, 1, 2);

                addAction("Nether",
                        "execute in minecraft:the_nether run tp @s 0 80 0", left, top, 0, 3);

                addAction("End",
                        "execute in minecraft:the_end run tp @s 0 80 0", left, top, 1, 3);

                addAction("Set Personal Spawn",
                        "spawnpoint @s", left, top, 0, 4);

                addAction("Return To Overworld",
                        "execute in minecraft:overworld run tp @s 0 100 0", left, top, 1, 4);
            }

            case PLAYER -> {

                addAction("Creative",
                        "gamemode creative @s", left, top, 0, 0);

                addAction("Survival",
                        "gamemode survival @s", left, top, 1, 0);

                addAction("Adventure",
                        "gamemode adventure @s", left, top, 0, 1);

                addAction("Spectator",
                        "gamemode spectator @s", left, top, 1, 1);

                addAction("Full Heal",
                        "effect give @s minecraft:instant_health 1 10", left, top, 0, 2);

                addAction("Feed Player",
                        "effect give @s minecraft:saturation 10 2", left, top, 1, 2);

                addAction("Clear Inventory",
                        "clear @s", left, top, 0, 3);

                addAction("Remove Effects",
                        "effect clear @s", left, top, 1, 3);

                addAction("Give Diamonds",
                        "give @s minecraft:diamond 64", left, top, 0, 4);

                addAction("Give Emeralds",
                        "give @s minecraft:emerald 64", left, top, 1, 4);

                addAction("Give Netherite",
                        "give @s minecraft:netherite_ingot 16", left, top, 0, 5);

                addAction("Give Golden Apples",
                        "give @s minecraft:golden_apple 16", left, top, 1, 5);
            }

            case WORLD -> {

                addAction("Morning",
                        "time set 0", left, top, 0, 0);

                addAction("Noon",
                        "time set noon", left, top, 1, 0);

                addAction("Sunset",
                        "time set 12000", left, top, 0, 1);

                addAction("Midnight",
                        "time set midnight", left, top, 1, 1);

                addAction("Clear Weather",
                        "weather clear", left, top, 0, 2);

                addAction("Rain",
                        "weather rain", left, top, 1, 2);

                addAction("Thunder",
                        "weather thunder", left, top, 0, 3);

                addAction("Freeze Day Cycle",
                        "gamerule doDaylightCycle false", left, top, 1, 3);

                addAction("Enable Day Cycle",
                        "gamerule doDaylightCycle true", left, top, 0, 4);

                addAction("Freeze Weather",
                        "gamerule doWeatherCycle false", left, top, 1, 4);

                addAction("Enable Weather Cycle",
                        "gamerule doWeatherCycle true", left, top, 0, 5);

                addAction("Set World Spawn",
                        "setworldspawn ~ ~ ~", left, top, 1, 5);
            }

            case EFFECTS -> {

                addAction("Night Vision",
                        "effect give @s minecraft:night_vision 999999 0 true", left, top, 0, 0);

                addAction("Speed III",
                        "effect give @s minecraft:speed 120 2", left, top, 1, 0);

                addAction("Jump Boost",
                        "effect give @s minecraft:jump_boost 120 4", left, top, 0, 1);

                addAction("Water Breathing",
                        "effect give @s minecraft:water_breathing 120 0", left, top, 1, 1);

                addAction("Fire Resistance",
                        "effect give @s minecraft:fire_resistance 120 0", left, top, 0, 2);

                addAction("Slow Falling",
                        "effect give @s minecraft:slow_falling 120 0", left, top, 1, 2);

                addAction("Strength",
                        "effect give @s minecraft:strength 120 2", left, top, 0, 3);

                addAction("Resistance",
                        "effect give @s minecraft:resistance 120 3", left, top, 1, 3);

                addAction("Haste",
                        "effect give @s minecraft:haste 120 3", left, top, 0, 4);

                addAction("Invisibility",
                        "effect give @s minecraft:invisibility 120 0", left, top, 1, 4);

                addAction("Remove All",
                        "effect clear @s", left, top, 0, 5);
            }

            case ADMIN -> {

                addAction("Peaceful",
                        "difficulty peaceful", left, top, 0, 0);

                addAction("Easy",
                        "difficulty easy", left, top, 1, 0);

                addAction("Normal",
                        "difficulty normal", left, top, 0, 1);

                addAction("Hard",
                        "difficulty hard", left, top, 1, 1);

                addAction("Set Spawn",
                        "setworldspawn ~ ~ ~", left, top, 0, 2);

                addAction("Keep Inventory ON",
                        "gamerule keepInventory true", left, top, 1, 2);

                addAction("Keep Inventory OFF",
                        "gamerule keepInventory false", left, top, 0, 3);

                addAction("Mob Spawning OFF",
                        "gamerule doMobSpawning false", left, top, 1, 3);

                addAction("Mob Spawning ON",
                        "gamerule doMobSpawning true", left, top, 0, 4);

                addAction("Fire Spread OFF",
                        "gamerule doFireTick false", left, top, 1, 4);

                addAction("Fire Spread ON",
                        "gamerule doFireTick true", left, top, 0, 5);

                addAction("Show Coordinates",
                        "gamerule reducedDebugInfo false", left, top, 1, 5);
            }
        }
    }

    private String getPageTitle() {
        return switch (currentPage) {
            case HOME -> "ADMIN DASHBOARD";
            case TELEPORT -> "TELEPORT MANAGER";
            case PLAYER -> "PLAYER CONTROL";
            case WORLD -> "WORLD MANAGER";
            case EFFECTS -> "EFFECTS & POWERS";
            case ADMIN -> "ADMINISTRATION";
        };
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {

        int left = (width - PANEL_WIDTH) / 2;
        int top = (height - PANEL_HEIGHT) / 2;

        // Main background
        graphics.fill(0, 0, width, height, 0x99000000);

        // Main panel
        graphics.fill(
                left, top,
                left + PANEL_WIDTH, top + PANEL_HEIGHT,
                BG
        );

        graphics.outline(
                left, top,
                PANEL_WIDTH, PANEL_HEIGHT,
                BORDER
        );

        // Header
        graphics.fill(
                left + 1, top + 1,
                left + PANEL_WIDTH - 1, top + 39,
                0xFF14243A
        );

        graphics.text(
                font,
                Component.literal("EMERALD FORGE"),
                left + 13, top + 9,
                ACCENT,
                true
        );

        graphics.text(
                font,
                Component.literal("ADMIN PANEL"),
                left + 153, top + 9,
                WHITE,
                true
        );

        graphics.text(
                font,
                Component.literal("v2.0"),
                left + PANEL_WIDTH - 39,
                top + 12,
                MUTED,
                false
        );

        // Sidebar
        graphics.fill(
                left + 1, top + 40,
                left + 130, top + PANEL_HEIGHT - 1,
                PANEL
        );

        graphics.fill(
                left + 130, top + 40,
                left + 131, top + PANEL_HEIGHT - 1,
                BORDER
        );

        graphics.text(
                font,
                Component.literal("NAVIGATION"),
                left + 16,
                top + 29,
                MUTED,
                false
        );

        // Active page indicator
        int activeIndex = currentPage.ordinal();

        graphics.fill(
                left + 5,
                top + 54 + activeIndex * 34,
                left + 8,
                top + 70 + activeIndex * 34,
                ACCENT
        );

        // Content title
        graphics.text(
                font,
                Component.literal(getPageTitle()),
                left + 142,
                top + 30,
                ACCENT,
                true
        );

        // Footer
        graphics.fill(
                left + 131,
                top + PANEL_HEIGHT - 29,
                left + PANEL_WIDTH - 1,
                top + PANEL_HEIGHT - 28,
                0xFF26364A
        );

        graphics.text(
                font,
                Component.literal(status),
                left + 139,
                top + PANEL_HEIGHT - 19,
                MUTED,
                false
        );

        super.extractRenderState(graphics);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
