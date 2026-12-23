package com.abdo.emerald_forge.client.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ShopGui3Screen extends Screen {
    private static final int W=270,H=210;
    public ShopGui3Screen(){super(Component.literal("Emerald Forge - Rewards & Gifts"));}
    private void run(String command){if(minecraft!=null&&minecraft.player!=null&&minecraft.player.connection!=null)minecraft.player.connection.sendCommand(command);}
    private void add(String label,int x,int y,String command){addRenderableWidget(Button.builder(Component.literal(label),b->run(command)).bounds(x,y,112,22).build());}
    @Override protected void init(){super.init();int x=(width-W)/2,y=(height-H)/2;
        add("16 ألماس",x+16,y+50,"give @s minecraft:diamond 16"); add("32 زمرد",x+140,y+50,"give @s minecraft:emerald 32");
        add("Pickaxe III",x+16,y+80,"give @s emerald_forge:pickaxe_3 1"); add("Warp Scroll",x+140,y+80,"give @s emerald_forge:warp_scroll 1");
        add("Wand IV",x+16,y+110,"give @s emerald_forge:wand_4 1"); add("Axe V",x+140,y+110,"give @s emerald_forge:axe_5 1");
        addRenderableWidget(Button.builder(Component.literal("رجوع للأدمن"),b->{if(minecraft!=null)minecraft.setScreen(new AdminGui1Screen());}).bounds(x+16,y+164,112,22).build());
        addRenderableWidget(Button.builder(Component.literal("إغلاق"),b->onClose()).bounds(x+140,y+164,112,22).build());
    }
    @Override public void extractRenderState(GuiGraphicsExtractor g){int x=(width-W)/2,y=(height-H)/2;g.fill(0,0,width,height,0x99000000);g.fill(x,y,x+W,y+H,0xE80F172A);g.outline(x,y,W,H,0xFF14B8A6);g.fill(x+1,y+1,x+W-1,y+28,0xFF17283D);g.text(font,Component.literal("EMERALD FORGE"),x+12,y+10,0xFF00F5D4,true);g.text(font,Component.literal("المتجر والهدايا"),x+16,y+34,0xFFFFFFFF,true);super.extractRenderState(g);}
    @Override public boolean isPauseScreen(){return false;}
}
