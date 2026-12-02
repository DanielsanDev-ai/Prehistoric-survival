package com.prehistoricsurvival.registry;

import com.prehistoricsurvival.PrehistoricSurvival;
import com.prehistoricsurvival.worldgen.PaleontologyFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(ForgeRegistries.FEATURES, PrehistoricSurvival.MOD_ID);

    public static final RegistryObject<Feature<?>> FOSSIL_SITE = FEATURES.register("fossil_site",
            () -> new PaleontologyFeature(PaleontologyFeature.Kind.SITE));
    public static final RegistryObject<Feature<?>> PALEONTOLOGIST_CAMP = FEATURES.register("paleontologist_camp",
            () -> new PaleontologyFeature(PaleontologyFeature.Kind.CAMP));
    public static final RegistryObject<Feature<?>> FOSSIL_CAVE = FEATURES.register("fossil_cave",
            () -> new PaleontologyFeature(PaleontologyFeature.Kind.CAVE));

    private ModFeatures() {}
}
