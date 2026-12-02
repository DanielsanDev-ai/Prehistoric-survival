package com.prehistoricsurvival.item;

import com.prehistoricsurvival.registry.ModBlocks;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

/** Herramienta de excavacion: trabaja mucho mas rapido sobre los depositos fosiles. */
public class FossilBrushItem extends Item {
    public FossilBrushItem(Properties properties) {
        super(properties);
    }

    @Override
    public float getDestroySpeed(ItemStack stack, BlockState state) {
        return state.is(ModBlocks.FOSSIL_DEPOSIT.get()) ? 5.0f : 1.0f;
    }

    @Override
    public boolean mineBlock(ItemStack stack, Level level, BlockState state, BlockPos pos, LivingEntity entity) {
        if (!level.isClientSide && state.is(ModBlocks.FOSSIL_DEPOSIT.get())) {
            stack.hurtAndBreak(1, entity, user -> user.broadcastBreakEvent(EquipmentSlot.MAINHAND));
        }
        return true;
    }
}
