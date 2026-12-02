package com.prehistoricsurvival.registry;

import com.prehistoricsurvival.PrehistoricSurvival;
import com.prehistoricsurvival.block.DinoEggItem;
import com.prehistoricsurvival.item.ExplorerGuideItem;
import com.prehistoricsurvival.item.FossilBrushItem;
import com.prehistoricsurvival.item.PaleontologyToolItem;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, PrehistoricSurvival.MOD_ID);

    // ---- libro-enciclopedia
    public static final RegistryObject<Item> EXPLORER_GUIDE = ITEMS.register("explorer_guide",
            () -> new ExplorerGuideItem(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));

    // ---- paleontologia
    public static final RegistryObject<Item> FOSSIL_DEPOSIT = ITEMS.register("fossil_deposit",
            () -> new BlockItem(ModBlocks.FOSSIL_DEPOSIT.get(), new Item.Properties()));
    public static final RegistryObject<Item> FOSSIL_BRUSH = ITEMS.register("fossil_brush",
            () -> new FossilBrushItem(new Item.Properties().durability(160)));
    public static final RegistryObject<Item> PALEONTOLOGY_TOOL = ITEMS.register("paleontology_tool",
            () -> new PaleontologyToolItem(new Item.Properties().durability(220)));
    public static final RegistryObject<Item> UNIDENTIFIED_FOSSIL = ITEMS.register("unidentified_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> FOSSIL_FRAGMENT = ITEMS.register("fossil_fragment",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> FOSSIL_SKULL = ITEMS.register("fossil_skull",
            () -> new Item(new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> FOSSIL_VERTEBRA = ITEMS.register("fossil_vertebra",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> FOSSIL_RIB = ITEMS.register("fossil_rib",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> FOSSIL_TOOTH = ITEMS.register("fossil_tooth",
            () -> new Item(new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> FOSSIL_LIMB_BONE = ITEMS.register("fossil_limb_bone",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RESEARCH_TABLE = ITEMS.register("research_table",
            () -> new BlockItem(ModBlocks.RESEARCH_TABLE.get(), new Item.Properties()));
    public static final RegistryObject<Item> TRICERATOPS_SKELETON = ITEMS.register("triceratops_skeleton",
            () -> new BlockItem(ModBlocks.TRICERATOPS_SKELETON.get(), new Item.Properties().rarity(Rarity.UNCOMMON)));

    // ---- carne
    public static final RegistryObject<Item> RAW_DINO_MEAT = ITEMS.register("raw_dino_meat",
            () -> new Item(new Item.Properties().food(
                    new FoodProperties.Builder().nutrition(3).saturationMod(0.3f).meat().build())));
    public static final RegistryObject<Item> COOKED_DINO_MEAT = ITEMS.register("cooked_dino_meat",
            () -> new Item(new Item.Properties().food(
                    new FoodProperties.Builder().nutrition(8).saturationMod(0.8f).meat().build())));
    /** Mezcla sedante: se le da a un T. rex para dormirlo y poder domesticarlo. No es comestible. */
    public static final RegistryObject<Item> SEDATIVE_MEAT = ITEMS.register("sedative_meat",
            () -> new Item(new Item.Properties()));

    // ---- recursos unicos de cada especie
    public static final RegistryObject<Item> DODO_FEATHER = ITEMS.register("dodo_feather",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RAPTOR_CLAW = ITEMS.register("raptor_claw",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> REX_TOOTH = ITEMS.register("rex_tooth",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> VENOM_GLAND = ITEMS.register("venom_gland",
            () -> new Item(new Item.Properties()));
    /** Recurso especial que sueltan los alfas de cualquier especie. */
    public static final RegistryObject<Item> ALPHA_ESSENCE = ITEMS.register("alpha_essence",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    /** Aspecto del proyectil de veneno del dilophosaurus. */
    public static final RegistryObject<Item> VENOM_GLOB = ITEMS.register("venom_glob",
            () -> new Item(new Item.Properties()));

    // ---- nidos y huevos
    public static final RegistryObject<Item> NEST = ITEMS.register("nest",
            () -> new BlockItem(ModBlocks.NEST.get(), new Item.Properties()));
    public static final RegistryObject<Item> MUD_NEST = ITEMS.register("mud_nest",
            () -> new BlockItem(ModBlocks.MUD_NEST.get(), new Item.Properties()));
    public static final RegistryObject<Item> MOUND_NEST = ITEMS.register("mound_nest",
            () -> new BlockItem(ModBlocks.MOUND_NEST.get(), new Item.Properties()));

    public static final RegistryObject<Item> DODO_EGG = ITEMS.register("dodo_egg",
            () -> new DinoEggItem(ModBlocks.DINO_EGG.get(), new Item.Properties().stacksTo(8),
                    "prehistoricsurvival:dodo", 9000));
    public static final RegistryObject<Item> VELOCIRAPTOR_EGG = ITEMS.register("velociraptor_egg",
            () -> new DinoEggItem(ModBlocks.DINO_EGG.get(), new Item.Properties().stacksTo(8),
                    "prehistoricsurvival:velociraptor", 12000));
    public static final RegistryObject<Item> DILOPHOSAURUS_EGG = ITEMS.register("dilophosaurus_egg",
            () -> new DinoEggItem(ModBlocks.DINO_EGG.get(), new Item.Properties().stacksTo(8),
                    "prehistoricsurvival:dilophosaurus", 12000));
    public static final RegistryObject<Item> TRICERATOPS_EGG = ITEMS.register("triceratops_egg",
            () -> new DinoEggItem(ModBlocks.DINO_EGG.get(), new Item.Properties().stacksTo(8),
                    "prehistoricsurvival:triceratops", 15000));
    public static final RegistryObject<Item> TYRANNOSAURUS_EGG = ITEMS.register("tyrannosaurus_egg",
            () -> new DinoEggItem(ModBlocks.DINO_EGG.get(), new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON),
                    "prehistoricsurvival:tyrannosaurus", 18000));

    // ---- huevos generadores
    public static final RegistryObject<Item> DODO_SPAWN_EGG = ITEMS.register("dodo_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.DODO, 0x7d6a55, 0xd8c26a, new Item.Properties()));
    public static final RegistryObject<Item> VELOCIRAPTOR_SPAWN_EGG = ITEMS.register("velociraptor_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.VELOCIRAPTOR, 0x5f6e40, 0xc8552f, new Item.Properties()));
    public static final RegistryObject<Item> DILOPHOSAURUS_SPAWN_EGG = ITEMS.register("dilophosaurus_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.DILOPHOSAURUS, 0x3d7a54, 0xe8842a, new Item.Properties()));
    public static final RegistryObject<Item> TRICERATOPS_SPAWN_EGG = ITEMS.register("triceratops_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.TRICERATOPS, 0x65794b, 0xd8c58a, new Item.Properties()));
    public static final RegistryObject<Item> TYRANNOSAURUS_SPAWN_EGG = ITEMS.register("tyrannosaurus_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.TYRANNOSAURUS, 0x4b5a3a, 0x9a8a6a, new Item.Properties()));

    /** Objeto huevo correspondiente a una especie (para conservar el huevo al recogerlo). */
    public static Item eggFor(String speciesId) {
        if (speciesId.endsWith("velociraptor")) return VELOCIRAPTOR_EGG.get();
        if (speciesId.endsWith("tyrannosaurus")) return TYRANNOSAURUS_EGG.get();
        if (speciesId.endsWith("dilophosaurus")) return DILOPHOSAURUS_EGG.get();
        if (speciesId.endsWith("triceratops")) return TRICERATOPS_EGG.get();
        return DODO_EGG.get();
    }

    private ModItems() {}
}
