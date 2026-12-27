package com.abdo.server_master.item;

import com.abdo.server_master.network.ModPayloads;
import com.abdo.server_master.registry.ModProcedures;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class Food4Item extends Item {
    public Food4Item(Item.Properties properties) {
        super(properties);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        ItemStack result = super.finishUsingItem(stack, level, entity);
        if (!level.isClientSide() && entity instanceof ServerPlayer serverPlayer) {
            Holder<MobEffect> eff0 = BuiltInRegistries.MOB_EFFECT.get(Identifier.parse("minecraft:regeneration")).orElse(null);
            if (eff0 != null) {
                serverPlayer.addEffect(new MobEffectInstance(eff0, 200, 1));
            }


        }
        return result;
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return super.isFoil(stack);
    }
}
