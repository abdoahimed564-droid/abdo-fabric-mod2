package com.abdo.server_master.item;

import com.abdo.server_master.network.ModPayloads;
import com.abdo.server_master.registry.ModProcedures;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class BuildToolItem extends Item {
    public BuildToolItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return true;
    }
}
