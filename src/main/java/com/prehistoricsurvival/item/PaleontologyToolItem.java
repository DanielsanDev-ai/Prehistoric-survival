package com.prehistoricsurvival.item;

import com.prehistoricsurvival.registry.ModBlocks;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;

/** Herramienta robusta para abrir depósitos fosiles; el pincel se reserva para el trabajo fino. */
public class PaleontologyToolItem extends FossilBrushItem {
    public PaleontologyToolItem(Properties properties) {
        super(properties);
    }

    @Override
    public float getDestroySpeed(ItemStack stack, BlockState state) {
        return state.is(ModBlocks.FOSSIL_DEPOSIT.get()) ? 8.0f : 1.0f;
    }
}
