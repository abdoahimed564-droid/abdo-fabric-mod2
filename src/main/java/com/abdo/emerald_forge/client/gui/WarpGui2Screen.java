package com.abdo.emerald_forge.client.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class WarpGui2Screen extends Screen {
    private static final int W = 250, H = 190;
    public WarpGui2Screen() { super(Component.literal("Emerald Forge - Fast Teleport")); }
    private void run(String command) {
        if (minecraft != null && minecraft.player != null && minecraft.player.connection != null)
            minecraft.player.connection.sendCommand(command);
    }
    private void add(String label, int x, int y, String command) {
        addRenderableWidget(Button.builder(Component.literal(label), b -> run(command)).bounds(x,y,104,22).build());
    }
    @Override protected void init() {
        super.init(); int x=(width-W)/2, y=(height-H)/2;
        add("السباون",x+16,y+48,"tp @s 0 100 0");
        add("أعلى السماء",x+130,y+48,"tp @s ~ 200 ~");
        add("العالم العادي",x+16,y+78,"execute in minecraft:overworld run tp @s 0 100 0");
        add("عالم النذر",x+130,y+78,"execute in minecraft:the_nether run tp @s 0 80 0");
        add("عالم الإند",x+16,y+108,"execute in minecraft:the_end run tp @s 0 80 0");
        addRenderableWidget(Button.builder(Component.literal("رجوع للأدمن"),b->{if(minecraft!=null)minecraft.setScreen(new AdminGui1Screen());}).bounds(x+16,y+148,104,22).build());
        addRenderableWidget(Button.builder(Component.literal("إغلاق"),b->onClose()).bounds(x+130,y+148,104,22).build());
    }
    @Override public void extractRenderState(GuiGraphicsExtractor g) {
        int x=(width-W)/2,y=(height-H)/2; g.fill(0,0,width,height,0x99000000); g.fill(x,y,x+W,y+H,0xE80F172A);
        g.outline(x,y,W,H,0xFF14B8A6); g.fill(x+1,y+1,x+W-1,y+28,0xFF17283D);
        g.text(font,Component.literal("EMERALD FORGE"),x+12,y+10,0xFF00F5D4,true);
        g.text(font,Component.literal("الانتقال السريع"),x+16,y+34,0xFFFFFFFF,true); super.extractRenderState(g);
    }
    @Override public boolean isPauseScreen(){return false;}
}
