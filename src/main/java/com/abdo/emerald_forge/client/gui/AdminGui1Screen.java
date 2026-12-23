
package com.abdo.emerald_forge.client.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class AdminGui1Screen extends Screen {

    private static final int PANEL_WIDTH = 360;
    private static final int PANEL_HEIGHT = 270;

    private static final int BG = 0xE80F172A;
    private static final int BORDER = 0xFF14B8A6;
    private static final int ACCENT = 0xFF00F5D4;
    private static final int WHITE = 0xFFFFFFFF;
    private static final int MUTED = 0xFF94A3B8;

    private enum Page {
        HOME,
        SERVER,
        PLAYERS,
        WORLD,
        GAMEMODE,
        INVENTORY,
        TELEPORT,
        EFFECTS,
        TOOLS
    }

    private Page currentPage = Page.HOME;

    public AdminGui1Screen() {
        super(Component.literal("لوحة تحكم إميرالد فورج"));
    }

    private void addButton(
            String name,
            int x,
            int y,
            int w,
            int h,
            Runnable action
    ) {
        this.addRenderableWidget(
                Button.builder(
                        Component.literal(name),
                        button -> action.run()
                ).bounds(x, y, w, h).build()
        );
    }

    private void command(String command) {
        if (this.minecraft != null
                && this.minecraft.player != null
                && this.minecraft.player.connection != null) {

            this.minecraft.player.connection.sendCommand(command);
        }
    }

    private void actionButton(
            String name,
            String cmd,
            int left,
            int top,
            int col,
            int row
    ) {
        int x = left + 116 + col * 113;
        int y = top + 51 + row * 29;

        addButton(
                name,
                x,
                y,
                108,
                23,
                () -> command(cmd)
        );
    }

    private void openPage(Page page) {
        currentPage = page;
        this.init();
    }

    private void pageButton(
            String name,
            Page page,
            int left,
            int top,
            int col,
            int row
    ) {
        int x = left + 16 + col * 165;
        int y = top + 48 + row * 36;

        addButton(
                name,
                x,
                y,
                155,
                29,
                () -> openPage(page)
        );
    }

    @Override
    protected void init() {
        super.init();

        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        switch (currentPage) {

            case HOME -> {
                pageButton("إدارة السيرفر", Page.SERVER, left, top, 0, 0);
                pageButton("إدارة اللاعبين", Page.PLAYERS, left, top, 1, 0);

                pageButton("التحكم بالعالم", Page.WORLD, left, top, 0, 1);
                pageButton("أوضاع اللعب", Page.GAMEMODE, left, top, 1, 1);

                pageButton("إدارة المخزون", Page.INVENTORY, left, top, 0, 2);
                pageButton("إدارة الانتقال", Page.TELEPORT, left, top, 1, 2);

                pageButton("التأثيرات والقدرات", Page.EFFECTS, left, top, 0, 3);
                pageButton("أدوات الأدمن", Page.TOOLS, left, top, 1, 3);

                addButton(
                        "إغلاق القائمة",
                        left + 132,
                        top + 215,
                        96,
                        22,
                        this::onClose
                );
            }

            case SERVER -> {
                actionButton("عرض اللاعبين", "list", left, top, 0, 0);
                actionButton("حفظ العالم", "save-all", left, top, 1, 0);

                actionButton("سلمي", "difficulty peaceful", left, top, 0, 1);
                actionButton("سهل", "difficulty easy", left, top, 1, 1);

                actionButton("عادي", "difficulty normal", left, top, 0, 2);
                actionButton("صعب", "difficulty hard", left, top, 1, 2);

                actionButton("القائمة البيضاء تشغيل", "whitelist on", left, top, 0, 3);
                actionButton("القائمة البيضاء إيقاف", "whitelist off", left, top, 1, 3);

                actionButton("عرض القائمة البيضاء", "whitelist list", left, top, 0, 4);
                actionButton("مساعدة الأوامر", "help", left, top, 1, 4);

                actionButton("تحديد نقطة العالم", "setworldspawn ~ ~ ~", left, top, 0, 5);
                actionButton("حفظ كامل", "save-all flush", left, top, 1, 5);
            }

            case PLAYERS -> {
                actionButton("علاج الجميع", "effect give @a minecraft:instant_health 1 2", left, top, 0, 0);
                actionButton("إطعام الجميع", "effect give @a minecraft:saturation 10 2", left, top, 1, 0);

                actionButton("إزالة التأثيرات", "effect clear @a", left, top, 0, 1);
                actionButton("النجاة للجميع", "gamemode survival @a", left, top, 1, 1);

                actionButton("الإبداع للجميع", "gamemode creative @a", left, top, 0, 2);
                actionButton("المغامرة للجميع", "gamemode adventure @a", left, top, 1, 2);

                actionButton("المشاهد للجميع", "gamemode spectator @a", left, top, 0, 3);
                actionButton("ألماس للجميع", "give @a minecraft:diamond 16", left, top, 1, 3);

                actionButton("رؤية ليلية للجميع", "effect give @a minecraft:night_vision 120 0", left, top, 0, 4);
                actionButton("سرعة للجميع", "effect give @a minecraft:speed 60 1", left, top, 1, 4);

                actionButton("مسح مخزون الجميع", "clear @a", left, top, 0, 5);
                actionButton("إزالة التأثيرات", "effect clear @a", left, top, 1, 5);
            }

            case WORLD -> {
                actionButton("النهار", "time set day", left, top, 0, 0);
                actionButton("الليل", "time set night", left, top, 1, 0);

                actionButton("الظهيرة", "time set noon", left, top, 0, 1);
                actionButton("منتصف الليل", "time set midnight", left, top, 1, 1);

                actionButton("طقس صافٍ", "weather clear", left, top, 0, 2);
                actionButton("أمطار", "weather rain", left, top, 1, 2);

                actionButton("عاصفة رعدية", "weather thunder", left, top, 0, 3);
                actionButton("تجميد الوقت", "gamerule doDaylightCycle false", left, top, 1, 3);

                actionButton("تشغيل الوقت", "gamerule doDaylightCycle true", left, top, 0, 4);
                actionButton("تجميد الطقس", "gamerule doWeatherCycle false", left, top, 1, 4);

                actionButton("تشغيل الطقس", "gamerule doWeatherCycle true", left, top, 0, 5);
                actionButton("تحديد نقطة العالم", "setworldspawn ~ ~ ~", left, top, 1, 5);
            }

            case GAMEMODE -> {
                actionButton("الوضع الإبداعي", "gamemode creative @s", left, top, 0, 0);
                actionButton("وضع النجاة", "gamemode survival @s", left, top, 1, 0);

                actionButton("وضع المغامرة", "gamemode adventure @s", left, top, 0, 1);
                actionButton("وضع المشاهد", "gamemode spectator @s", left, top, 1, 1);

                actionButton("إبداع للجميع", "gamemode creative @a", left, top, 0, 2);
                actionButton("نجاة للجميع", "gamemode survival @a", left, top, 1, 2);

                actionButton("مغامرة للجميع", "gamemode adventure @a", left, top, 0, 3);
                actionButton("مشاهد للجميع", "gamemode spectator @a", left, top, 1, 3);
            }

            case INVENTORY -> {
                actionButton("إعطاء ألماس", "give @s minecraft:diamond 64", left, top, 0, 0);
                actionButton("إعطاء زمرد", "give @s minecraft:emerald 64", left, top, 1, 0);

                actionButton("سبائك نيثرايت", "give @s minecraft:netherite_ingot 32", left, top, 0, 1);
                actionButton("سبائك ذهب", "give @s minecraft:gold_ingot 64", left, top, 1, 1);

                actionButton("سبائك حديد", "give @s minecraft:iron_ingot 64", left, top, 0, 2);
                actionButton("إعطاء خبرة", "experience add @s 100 levels", left, top, 1, 2);

                actionButton("تفاح ذهبي", "give @s minecraft:golden_apple 32", left, top, 0, 3);
                actionButton("تفاح مسحور", "give @s minecraft:enchanted_golden_apple 16", left, top, 1, 3);

                actionButton("سيف ألماس", "give @s minecraft:diamond_sword", left, top, 0, 4);
                actionButton("سيف نيثرايت", "give @s minecraft:netherite_sword", left, top, 1, 4);

                actionButton("مسح مخزوني", "clear @s", left, top, 0, 5);
                actionButton("مسح مخزون الجميع", "clear @a", left, top, 1, 5);
            }

            case TELEPORT -> {
                actionButton("الانتقال للسباون", "tp @s 0 100 0", left, top, 0, 0);
                actionButton("أعلى السماء", "tp @s ~ 200 ~", left, top, 1, 0);

                actionButton("تحت الأرض", "tp @s ~ -20 ~", left, top, 0, 1);
                actionButton("عالم النذر", "execute in minecraft:the_nether run tp @s 0 80 0", left, top, 1, 1);

                actionButton("عالم الإند", "execute in minecraft:the_end run tp @s 0 80 0", left, top, 0, 2);
                actionButton("نقل الجميع للسباون", "tp @a 0 100 0", left, top, 1, 2);

                actionButton("تحديد سباوني", "spawnpoint @s", left, top, 0, 3);
                actionButton("تحديد سباون العالم", "setworldspawn ~ ~ ~", left, top, 1, 3);

                actionButton("إحضار الجميع", "tp @a @s", left, top, 0, 4);
                actionButton("العودة للعالم العادي", "execute in minecraft:overworld run tp @s 0 100 0", left, top, 1, 4);
            }

            case EFFECTS -> {
                actionButton("رؤية ليلية", "effect give @s minecraft:night_vision 999999 0", left, top, 0, 0);
                actionButton("سرعة", "effect give @s minecraft:speed 120 3", left, top, 1, 0);

                actionButton("قفز عالي", "effect give @s minecraft:jump_boost 120 4", left, top, 0, 1);
                actionButton("قوة", "effect give @s minecraft:strength 120 3", left, top, 1, 1);

                actionButton("مقاومة", "effect give @s minecraft:resistance 120 3", left, top, 0, 2);
                actionButton("تعدين سريع", "effect give @s minecraft:haste 120 3", left, top, 1, 2);

                actionButton("مقاومة النار", "effect give @s minecraft:fire_resistance 120 0", left, top, 0, 3);
                actionButton("تنفس تحت الماء", "effect give @s minecraft:water_breathing 120 0", left, top, 1, 3);

                actionButton("سقوط بطيء", "effect give @s minecraft:slow_falling 120 0", left, top, 0, 4);
                actionButton("اختفاء", "effect give @s minecraft:invisibility 120 0", left, top, 1, 4);

                actionButton("علاج فوري", "effect give @s minecraft:instant_health 1 5", left, top, 0, 5);
                actionButton("إزالة الكل", "effect clear @s", left, top, 1, 5);
            }

            case TOOLS -> {
                actionButton("حفظ الأدوات عند الموت", "gamerule keepInventory true", left, top, 0, 0);
                actionButton("إلغاء حفظ الأدوات", "gamerule keepInventory false", left, top, 1, 0);

                actionButton("تشغيل ظهور الوحوش", "gamerule doMobSpawning true", left, top, 0, 1);
                actionButton("إيقاف ظهور الوحوش", "gamerule doMobSpawning false", left, top, 1, 1);

                actionButton("تشغيل انتشار النار", "gamerule doFireTick true", left, top, 0, 2);
                actionButton("إيقاف انتشار النار", "gamerule doFireTick false", left, top, 1, 2);

                actionButton("إظهار معلومات التصحيح", "gamerule reducedDebugInfo false", left, top, 0, 3);
                actionButton("إخفاء معلومات التصحيح", "gamerule reducedDebugInfo true", left, top, 1, 3);

                actionButton("تحديد السباون", "setworldspawn ~ ~ ~", left, top, 0, 4);
                actionButton("إيقاف المطر", "weather clear", left, top, 1, 4);

                addButton(
                        "قائمة السرعة",
                        left + 116,
                        top + 225,
                        108,
                        23,
                        () -> {
                            if (this.minecraft != null) {
                                this.minecraft.gui.setScreen(new WarpGui2Screen());
                            }
                        }
                );

                addButton(
                        "حفظ العالم",
                        left + 230,
                        top + 225,
                        108,
                        23,
                        () -> command("save-all")
                );
            }
        }

        if (currentPage != Page.HOME) {
            addButton(
                    "رجوع للقائمة الرئيسية",
                    left + 16,
                    top + 225,
                    90,
                    23,
                    () -> openPage(Page.HOME)
            );
        }
    }

    private String getPageTitle() {
        return switch (currentPage) {
            case HOME -> "لوحة الإدارة الرئيسية";
            case SERVER -> "إدارة السيرفر";
            case PLAYERS -> "إدارة اللاعبين";
            case WORLD -> "التحكم بالعالم";
            case GAMEMODE -> "أوضاع اللعب";
            case INVENTORY -> "إدارة المخزون";
            case TELEPORT -> "إدارة الانتقال";
            case EFFECTS -> "التأثيرات والقدرات";
            case TOOLS -> "أدوات الأدمن";
        };
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {

        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        graphics.fill(
                0,
                0,
                this.width,
                this.height,
                0x99000000
        );

        graphics.fill(
                left,
                top,
                left + PANEL_WIDTH,
                top + PANEL_HEIGHT,
                BG
        );

        graphics.outline(
                left,
                top,
                PANEL_WIDTH,
                PANEL_HEIGHT,
                BORDER
        );

        graphics.fill(
                left + 1,
                top + 1,
                left + PANEL_WIDTH - 1,
                top + 27,
                0xFF17283D
        );

        graphics.text(
                this.font,
                Component.literal("إميرالد فورج"),
                left + 12,
                top + 9,
                ACCENT,
                true
        );

        graphics.text(
                this.font,
                Component.literal("لوحة الأدمن"),
                left + PANEL_WIDTH - 85,
                top + 9,
                WHITE,
                false
        );

        graphics.text(
                this.font,
                Component.literal(getPageTitle()),
                left + 16,
                top + 34,
                ACCENT,
                true
        );

        graphics.fill(
                left + 12,
                top + 44,
                left + PANEL_WIDTH - 12,
                top + 45,
                BORDER
        );

        graphics.fill(
                left + 1,
                top + PANEL_HEIGHT - 17,
                left + PANEL_WIDTH - 1,
                top + PANEL_HEIGHT - 1,
                0xFF14243A
        );

        graphics.text(
                this.font,
                Component.literal("إميرالد فورج | نظام الإدارة"),
                left + 12,
                top + PANEL_HEIGHT - 12,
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
