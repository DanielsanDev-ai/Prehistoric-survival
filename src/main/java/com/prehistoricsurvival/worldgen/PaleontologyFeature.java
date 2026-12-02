package com.prehistoricsurvival.worldgen;

import com.prehistoricsurvival.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/** Tres generadores pequeños para yacimientos, campamentos y cámaras fósiles subterráneas. */
public class PaleontologyFeature extends Feature<NoneFeatureConfiguration> {
    public enum Kind { SITE, CAMP, CAVE }
    private final Kind kind;

    public PaleontologyFeature(Kind kind) {
        super(NoneFeatureConfiguration.CODEC);
        this.kind = kind;
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        return switch (kind) {
            case SITE -> placeSite(context.level(), context.origin(), context.random());
            case CAMP -> placeCamp(context.level(), context.origin(), context.random());
            case CAVE -> placeCave(context.level(), context.origin(), context.random());
        };
    }

    private boolean placeSite(WorldGenLevel level, BlockPos origin, RandomSource random) {
        BlockPos ground = origin.below();
        if (!validSurface(level, origin, ground)) return false;
        // Excavacion ovalada poco profunda: sedimento removido en el borde y una veta central.
        int placed = 0;
        for (int x = -3; x <= 3; x++) {
            for (int z = -3; z <= 3; z++) {
                double d = (x * x) / 9.0 + (z * z) / 9.0;
                if (d > 1.0) continue;
                BlockPos p = ground.offset(x, 0, z);
                if (!isNaturalGround(level.getBlockState(p))) continue;
                if (d < 0.42 && random.nextFloat() < 0.52f) {
                    level.setBlock(p, ModBlocks.FOSSIL_DEPOSIT.get().defaultBlockState(), 2);
                } else if (random.nextFloat() < 0.68f) {
                    level.setBlock(p, random.nextBoolean() ? Blocks.COARSE_DIRT.defaultBlockState()
                            : Blocks.GRAVEL.defaultBlockState(), 2);
                }
                placed++;
            }
        }
        // Restos expuestos: una columna vertebral fragmentada y una costilla parcialmente enterrada.
        level.setBlock(origin.offset(-1, 0, 0), Blocks.BONE_BLOCK.defaultBlockState(), 2);
        level.setBlock(origin.offset(0, 0, 1), Blocks.BONE_BLOCK.defaultBlockState(), 2);
        if (random.nextFloat() < 0.65f) {
            level.setBlock(origin.offset(2, 0, -1), ModBlocks.FOSSIL_DEPOSIT.get().defaultBlockState(), 2);
        }
        return placed >= 12;
    }

    private boolean placeCamp(WorldGenLevel level, BlockPos origin, RandomSource random) {
        BlockPos ground = origin.below();
        if (!validSurface(level, origin, ground)) return false;
        for (int x = -4; x <= 4; x++) {
            for (int z = -4; z <= 4; z++) {
                if (Math.abs(x) > 3 || Math.abs(z) > 3) continue;
                BlockPos p = ground.offset(x, 0, z);
                if (!isNaturalGround(level.getBlockState(p))) return false;
            }
        }

        // Suelo pisoteado y un pequeño sendero de grava hacia la zona de trabajo.
        for (int x = -3; x <= 3; x++) {
            for (int z = -3; z <= 3; z++) {
                if (random.nextFloat() < 0.38f) {
                    level.setBlock(ground.offset(x, 0, z), Blocks.COARSE_DIRT.defaultBlockState(), 2);
                }
            }
        }
        for (int z = 3; z <= 4; z++) {
            level.setBlock(ground.offset(0, 0, z), Blocks.GRAVEL.defaultBlockState(), 2);
        }

        // Tienda de campaña con postes, travesaños y lona; no es una caja de lana maciza.
        for (int x : new int[]{-2, 0}) {
            for (int z : new int[]{-1, 1}) {
                level.setBlock(origin.offset(x, 0, z), Blocks.OAK_FENCE.defaultBlockState(), 2);
                level.setBlock(origin.offset(x, 1, z), Blocks.OAK_FENCE.defaultBlockState(), 2);
            }
        }
        for (int x = -2; x <= 0; x++) {
            level.setBlock(origin.offset(x, 2, -1), Blocks.OAK_LOG.defaultBlockState(), 2);
            level.setBlock(origin.offset(x, 2, 1), Blocks.OAK_LOG.defaultBlockState(), 2);
            for (int z = -1; z <= 1; z++) {
                if (x == -1 && z == 0) continue;
                level.setBlock(origin.offset(x, 3, z), Blocks.WHITE_CARPET.defaultBlockState(), 2);
            }
        }
        // Travesaños centrales: sostienen la lona del techo y el farol colgante.
        level.setBlock(origin.offset(-2, 2, 0), Blocks.WHITE_WOOL.defaultBlockState(), 2);
        level.setBlock(origin.offset(-1, 2, 0), Blocks.OAK_LOG.defaultBlockState(), 2);
        level.setBlock(origin.offset(0, 2, 0), Blocks.WHITE_WOOL.defaultBlockState(), 2);
        level.setBlock(origin.offset(-2, 1, 0), Blocks.WHITE_WOOL.defaultBlockState(), 2);
        level.setBlock(origin.offset(0, 1, 0), Blocks.WHITE_WOOL.defaultBlockState(), 2);
        level.setBlock(origin.offset(-1, 3, 0), Blocks.LANTERN.defaultBlockState(), 2);

        // Zona científica: mesa de trabajo, cuaderno de campo, cajas y muestras.
        level.setBlock(origin.offset(2, 0, -2), ModBlocks.RESEARCH_TABLE.get().defaultBlockState(), 2);
        level.setBlock(origin.offset(2, 0, 2), Blocks.LECTERN.defaultBlockState(), 2);
        level.setBlock(origin.offset(-3, 0, 2), Blocks.BARREL.defaultBlockState(), 2);
        BlockPos barrelPos = origin.offset(-3, 0, 2);
        if (level.getBlockEntity(barrelPos) instanceof RandomizableContainerBlockEntity barrel) {
            barrel.setLootTable(new ResourceLocation("prehistoricsurvival", "chests/paleontologist_camp"), random.nextLong());
        }
        level.setBlock(origin.offset(3, 0, 2), Blocks.CRAFTING_TABLE.defaultBlockState(), 2);
        level.setBlock(origin.offset(0, 0, 3), Blocks.CAMPFIRE.defaultBlockState(), 2);
        level.setBlock(origin.offset(-3, 0, -2), Blocks.BONE_BLOCK.defaultBlockState(), 2);
        level.setBlock(origin.offset(3, 0, -2), ModBlocks.FOSSIL_DEPOSIT.get().defaultBlockState(), 2);
        level.setBlock(origin.offset(1, 1, -2), Blocks.LANTERN.defaultBlockState(), 2);
        return true;
    }

    private boolean placeCave(WorldGenLevel level, BlockPos origin, RandomSource random) {
        if (!isStoneBlock(level.getBlockState(origin))) return false;
        int radius = 4 + random.nextInt(3);
        int carved = 0;
        for (int x = -radius; x <= radius; x++) {
            for (int y = -3; y <= 3; y++) {
                for (int z = -radius; z <= radius; z++) {
                    double distance = (x * x) / (double)(radius * radius)
                            + (y * y) / 10.0 + (z * z) / (double)(radius * radius);
                    BlockPos p = origin.offset(x, y, z);
                    // Cámara principal irregular, con una pequeña ampliación lateral.
                    boolean mainRoom = distance <= 1.0 + (random.nextFloat() - 0.5f) * 0.10f;
                    double sideDistance = ((x - radius / 2.0) * (x - radius / 2.0)) / 7.0
                            + (y * y) / 7.0 + (z * z) / 8.0;
                    boolean sideRoom = sideDistance <= 1.0;
                    if ((mainRoom || sideRoom) && isStoneBlock(level.getBlockState(p))) {
                        level.setBlock(p, Blocks.CAVE_AIR.defaultBlockState(), 2);
                        carved++;
                    } else if ((distance > 0.76 && distance < 1.35 || sideDistance > 0.78 && sideDistance < 1.3)
                            && isStoneBlock(level.getBlockState(p)) && random.nextFloat() < 0.28f) {
                        // Los depósitos quedan incrustados en la pared, no flotando en el aire.
                        level.setBlock(p, ModBlocks.FOSSIL_DEPOSIT.get().defaultBlockState(), 2);
                    }
                }
            }
        }
        if (carved >= 30) {
            // Restos expuestos sobre el suelo de la cámara.
            for (BlockPos bone : new BlockPos[]{origin.offset(-2, -2, 0), origin.offset(0, -2, 1),
                    origin.offset(2, -2, -1), origin.offset(1, -2, 2)}) {
                if (level.isEmptyBlock(bone) && level.getBlockState(bone.below()).isFaceSturdy(level, bone.below(), Direction.UP)) {
                    level.setBlock(bone, Blocks.BONE_BLOCK.defaultBlockState(), 2);
                }
            }
        }
        return carved >= 30;
    }

    private static boolean validSurface(WorldGenLevel level, BlockPos air, BlockPos ground) {
        return level.isEmptyBlock(air) && level.getBlockState(ground).isFaceSturdy(level, ground, Direction.UP)
                && level.getFluidState(air).isEmpty() && level.getFluidState(ground).isEmpty()
                && isNaturalGround(level.getBlockState(ground));
    }

    private static boolean isNaturalGround(BlockState state) {
        return state.is(Blocks.GRASS_BLOCK) || state.is(Blocks.DIRT) || state.is(Blocks.COARSE_DIRT)
                || state.is(Blocks.PODZOL) || state.is(Blocks.MYCELIUM) || state.is(Blocks.STONE)
                || state.is(Blocks.SAND) || state.is(Blocks.GRAVEL);
    }

    private static boolean isStoneBlock(BlockState state) {
        return state.is(Blocks.STONE) || state.is(Blocks.DEEPSLATE) || state.is(Blocks.ANDESITE)
                || state.is(Blocks.DIORITE) || state.is(Blocks.GRANITE) || state.is(Blocks.TUFF)
                || state.is(Blocks.CALCITE);
    }
}
