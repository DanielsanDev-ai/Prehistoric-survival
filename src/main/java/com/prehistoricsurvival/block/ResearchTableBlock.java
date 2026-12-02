package com.prehistoricsurvival.block;

import com.prehistoricsurvival.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.nbt.CompoundTag;

/**
 * Banco funcional de catalogacion. El jugador entrega muestras y el banco registra
 * que tipos de restos ya ha identificado en sus datos persistentes.
 */
public class ResearchTableBlock extends Block {
    private static final String ROOT = "prehistoricsurvival_paleontology";

    public ResearchTableBlock(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                 InteractionHand hand, BlockHitResult hit) {
        ItemStack held = player.getItemInHand(hand);
        if (level.isClientSide) return InteractionResult.SUCCESS;

        String sample = sampleId(held);
        CompoundTag data = player.getPersistentData();
        CompoundTag research = data.getCompound(ROOT);

        boolean wasUnidentified = held.is(ModItems.UNIDENTIFIED_FOSSIL.get());
        if (wasUnidentified) {
            Item[] identified = {
                    ModItems.FOSSIL_SKULL.get(), ModItems.FOSSIL_VERTEBRA.get(),
                    ModItems.FOSSIL_RIB.get(), ModItems.FOSSIL_TOOTH.get(),
                    ModItems.FOSSIL_LIMB_BONE.get()
            };
            Item result = identified[player.getRandom().nextInt(identified.length)];
            held.shrink(1);
            player.getInventory().placeItemBackInInventory(new ItemStack(result));
            sample = sampleId(new ItemStack(result));
            player.displayClientMessage(Component.translatable("message.prehistoricsurvival.fossil_identified",
                    result.getDescription()), false);
        }

        if (sample != null) {
            if (!wasUnidentified) held.shrink(1);
            research.putBoolean(sample, true);
            data.put(ROOT, research);

            int found = 0;
            for (String key : new String[]{"skull", "vertebra", "rib", "tooth", "limb"}) {
                if (research.getBoolean(key)) found++;
            }
            String itemName = sample.equals("limb") ? "fossil_limb_bone" : "fossil_" + sample;
            player.displayClientMessage(Component.translatable("message.prehistoricsurvival.sample_registered",
                    Component.translatable("item.prehistoricsurvival." + itemName), found), true);
            if (found >= 5 && !research.getBoolean("complete")) {
                research.putBoolean("complete", true);
                data.put(ROOT, research);
                player.displayClientMessage(Component.translatable("message.prehistoricsurvival.collection_complete"),
                        false);
            }
            return InteractionResult.CONSUME;
        }

        int found = 0;
        for (String key : new String[]{"skull", "vertebra", "rib", "tooth", "limb"}) {
            if (research.getBoolean(key)) found++;
        }
        player.displayClientMessage(Component.translatable("message.prehistoricsurvival.research_status", found), false);
        return InteractionResult.CONSUME;
    }

    private static String sampleId(ItemStack stack) {
        if (stack.is(ModItems.FOSSIL_SKULL.get())) return "skull";
        if (stack.is(ModItems.FOSSIL_VERTEBRA.get())) return "vertebra";
        if (stack.is(ModItems.FOSSIL_RIB.get())) return "rib";
        if (stack.is(ModItems.FOSSIL_TOOTH.get())) return "tooth";
        if (stack.is(ModItems.FOSSIL_LIMB_BONE.get())) return "limb";
        if (stack.is(ModItems.FOSSIL_FRAGMENT.get())) return "fragment";
        return null;
    }
}
