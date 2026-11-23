package EnumList.EnumMobDropList;

import net.minecraft.item.ItemStack;
import util.ItemUtils;

import static gregtech.api.enums.Mods.BloodMagic;
import static gregtech.api.enums.Mods.DraconicEvolution;
import static gregtech.api.enums.Mods.EnderIO;
import static gregtech.api.enums.Mods.EtFuturumRequiem;
import static gregtech.api.enums.Mods.ExtraUtilities;
import static gregtech.api.enums.Mods.ForbiddenMagic;
import static gregtech.api.enums.Mods.Minecraft;
import static gregtech.api.enums.Mods.Thaumcraft;
import static gregtech.api.enums.Mods.TinkerConstruct;
import static gregtech.api.enums.Mods.Witchery;
import static gregtech.api.util.GTModHandler.getModItem;

public class Wither_Skeleton_Drop {
    // Biome: Alps
    // Biome: Alps Forest
    // Biome: Arctic
    // Biome: Bamboo Forest
    // Biome: Bayou
    // Biome: Beach
    // Biome: Birch Forest
    // Biome: Birch Forest Hills
    // Biome: Birch Forest Hills M
    // Biome: Birch Forest M
    // Biome: Bog
    // Biome: Boreal Forest
    // Biome: Brushland
    // Biome: Canyon
    // Biome: Canyon Ravine
    // Biome: Chaparral
    // Biome: Cherry Blossom Grove
    // Biome: Cold Beach
    // Biome: Cold Forest
    // Biome: Cold Ocean
    // Biome: Cold Plains
    // Biome: Cold River
    // Biome: Cold Taiga
    // Biome: Cold Taiga Hills
    // Biome: Cold Taiga M
    // Biome: Coniferous Forest
    // Biome: Coral Reef
    // Biome: Crag
    // Biome: Dead Forest
    // Biome: Dead Swamp
    // Biome: Deciduous Forest
    // Biome: Deep Ocean
    // Biome: Dense Forest
    // Biome: Desert
    // Biome: Desert M
    // Biome: Desert Oil Field
    // Biome: DesertHills
    // Biome: Dry River
    // Biome: Eerie
    // Biome: Eucalyptus Forest
    // Biome: Extreme Hills
    // Biome: Extreme Hills Edge
    // Biome: Extreme Hills M
    // Biome: Extreme Hills+
    // Biome: Extreme Hills+ M
    // Biome: Fen
    // Biome: Flower Field
    // Biome: Flower Forest
    // Biome: Forest
    // Biome: ForestHills
    // Biome: Frost Forest
    // Biome: FrozenOcean
    // Biome: FrozenRiver
    // Biome: Fungi Forest
    // Biome: Garden
    // Biome: Glacier
    // Biome: Grassland
    // Biome: Grove
    // Biome: Heathland
    // Biome: High Rainforest
    // Biome: Highland
    // Biome: Hot Desert
    // Biome: Hot Forest
    // Biome: Hot Ocean
    // Biome: Hot Plains
    // Biome: Hot River
    // Biome: Ice Mountains
    // Biome: Ice Ocean
    // Biome: Ice Plains
    // Biome: Ice Plains Spikes
    // Biome: Ice River
    // Biome: Jade Cliffs
    // Biome: Jungle
    // Biome: Jungle (RWG)
    // Biome: Jungle Canyon
    // Biome: Jungle Hills
    // Biome: Jungle M
    // Biome: Jungle Mesa
    // Biome: JungleEdge
    // Biome: JungleEdge M
    // Biome: JungleHills
    // Biome: Kelp Forest
    // Biome: Land of Lakes
    // Biome: Land of Lakes Marsh
    // Biome: Lavender Fields
    // Biome: Lush Desert
    // Biome: Lush River
    // Biome: Lush Swamp
    // Biome: Magical Forest
    // Biome: Mangrove
    // Biome: Maple Woods
    // Biome: Marsh
    // Biome: Meadow
    // Biome: Meadow Forest
    // Biome: Mega Spruce Taiga
    // Biome: Mega Taiga
    // Biome: Mega Taiga Hills
    // Biome: Mesa
    // Biome: Mesa (Bryce)
    // Biome: Mesa Plateau
    // Biome: Mesa Plateau F
    // Biome: Mesa Plateau F M
    // Biome: Mesa Plateau M
    // Biome: Moor
    // Biome: Mountain
    // Biome: Oasis
    // Biome: Ocean
    // Biome: Ocean Oasis
    // Biome: Ocean Oil Field
    // Biome: Orchard
    // Biome: Origin Valley
    // Biome: Outback
    // Biome: Plains
    // Biome: Plains (RWG)
    // Biome: Prairie
    // Biome: Quagmire
    // Biome: Rainforest
    // Biome: Redwood
    // Biome: Redwood Forest
    // Biome: Redwood Jungle
    // Biome: River
    // Biome: River Oasis
    // Biome: Roofed Forest
    // Biome: Roofed Forest M
    // Biome: Sacred Springs
    // Biome: Savanna
    // Biome: Savanna M
    // Biome: Savanna Plateau
    // Biome: Savanna Plateau M
    // Biome: Scrubland
    // Biome: Seasonal Forest
    // Biome: Seasonal Forest Clearing
    // Biome: Shield
    // Biome: Shrubland
    // Biome: Silkglades
    // Biome: Sludgepit
    // Biome: Snow Desert
    // Biome: Snow Forest
    // Biome: Snowy Coniferous Forest
    // Biome: Spruce Woods
    // Biome: Steppe
    // Biome: Stone Beach
    // Biome: Sunflower Plains
    // Biome: Swampland
    // Biome: Swampland M
    // Biome: Taiga
    // Biome: Taiga M
    // Biome: TaigaHills
    // Biome: Temperate Forest
    // Biome: Temperate Ocean
    // Biome: Temperate Rainforest
    // Biome: Temperate River
    // Biome: Thicket
    // Biome: Tropical Island
    // Biome: Tropical Rainforest
    // Biome: Tropics
    // Biome: Tundra
    // Biome: Volcano
    // Biome: Wasteland
    // Biome: Wet Ocean
    // Biome: Wet River
    // Biome: Wetland
    // Biome: Woodland
    // Biome: Xeric Shrubland
    ItemStack[] Mob = new ItemStack[] {
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "blockPoweredSpawner", 1L), "{eio.abstractMachine:1b,mobType:\"Skeleton\"}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemSoulVessel", 1L), "{id:\"Skeleton\",isStub:1b}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemBrokenSpawner", 1L), "{mobType:\"Skeleton\"}", null),
        getModItem(Minecraft.ID, "spawn_egg", 1L, 51),
        getModItem(Minecraft.ID, "mob_spawner", 1L, 51),
    };

    ItemStack[] Drop = new ItemStack[] {
        // Normal
        // Chance: 33.33%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "coal", 1L),
        // Normal
        // Chance: 100.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "bone", 1L),
        // Normal
        // Variable chance:
        // BASED ON REAPER ENCHANT LEVEL - AND WEAPON |
        // LEVEL | NONE | I | II | III | IV | V
        // Any/None | 0.00% | 0.10% | 0.20% | 0.30% | 0.40% | 0.50%
        // Wyvern Sword/Bow | 0.10% | 0.20% | 0.30% | 0.40% | 0.50% | 0.60%
        // Draconic Sword/Bow | 0.20% | 0.30% | 0.40% | 0.50% | 0.60% | 0.70%
        // Draconic Staff of Power | 0.30% | 0.40% | 0.50% | 0.60% | 0.70% | 0.80%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(DraconicEvolution.ID, "mobSoul", 1L), "{Name:\"Skeleton\",SkeletonType:1}", null),
        // Normal
        // Chance: 2.00%
        // Drops only when player has Vampire book
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 160),
        // Normal
        // Chance: 4.00%
        // Drops only when killed using Arthana
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 66),
        // Normal
        // Chance: 75.00%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 2L), "{Aspects:[{amount:1,key:\"exanimis\"}]}", null),
        // Normal
        // Chance: 37.50%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"humanus\"}]}", null),
        // Normal
        // Chance: 25.00%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"ignis\"}]}", null),
        // Normal
        // Chance: 15.62%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"infernus\"}]}", null),
        // Normal
        // Chance: 15.38%
        // Drops only when killed using Elementium Axe
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "skull", 1L, 1),
        // Normal
        // Chance: 50.00%
        // Drops only when the mob has weakness potion effect applied (III or higher)
        // Please remember that these are average drops.
        getModItem(BloodMagic.ID, "weakBloodShard", 1L),
        // Normal
        // Chance: 100.00%
        // Drops only when killed using Skull Sword and no other skulls were dropped
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "skull", 1L, 1),
        // Normal
        // Chance: 8.57%
        // Drops only when Capitalist enchantment is applied
        // Please remember that these are average drops.
        getModItem(ForbiddenMagic.ID, "FMResource", 1L),
        // Normal
        // Chance: 15.38%
        // Drops only when killed using Axe of the Skulltaker
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "skull", 1L, 1),
        // Normal
        // Chance: 26.66%
        // Drops only in Nether dimension
        // Drops only when killed by non player entity
        // Please remember that these are average drops.
        getModItem(ForbiddenMagic.ID, "NetherShard", 1L, 5),
        // Normal
        // Chance: 3.28%
        // Please remember that these are average drops.
        getModItem(ForbiddenMagic.ID, "NetherShard", 1L),
        // Normal
        // Chance: 0.00%
        // Each level of Looting gives 5.0%
        // Each level of treasure focus on wand gives 5.0%
        // Please remember that these are average drops.
        getModItem(ForbiddenMagic.ID, "NetherShard", 1L, 6),
        // Normal
        // Chance: 0.00000232%
        // or 0.00002323% when killed using Kikoku
        // Please remember that these are average drops.
        getModItem(ExtraUtilities.ID, "mini-soul", 1L, 3),
        // Normal
        // Base chance: 0.00%
        // Each level of beheading on your weapon gives additional 10%
        // If you are using a Cleaver, it gives another 20%
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "skull", 1L, 1),
        // Normal
        // Chance: 20.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(TinkerConstruct.ID, "materials", 1L, 8),
        // Normal
        // Chance: 0.50%
        // Please remember that these are average drops.
        getModItem(TinkerConstruct.ID, "heartCanister", 1L, 1),
        // Rare
        // Chance: 2.50%
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "skull", 1L, 1),
        // Additional
        // Chance: 8.50%
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "stone_sword", 1L, 26),
        getModItem(Minecraft.ID, "stone_sword", 1L, 27),
        getModItem(Minecraft.ID, "stone_sword", 1L, 28),
        getModItem(Minecraft.ID, "stone_sword", 1L, 29),
        getModItem(Minecraft.ID, "stone_sword", 1L, 30),
        getModItem(Minecraft.ID, "stone_sword", 1L, 31),
        getModItem(Minecraft.ID, "stone_sword", 1L, 32),
        getModItem(Minecraft.ID, "stone_sword", 1L, 33),
        getModItem(Minecraft.ID, "stone_sword", 1L, 34),
        getModItem(Minecraft.ID, "stone_sword", 1L, 35),
        getModItem(Minecraft.ID, "stone_sword", 1L, 36),
        getModItem(Minecraft.ID, "stone_sword", 1L, 37),
        getModItem(Minecraft.ID, "stone_sword", 1L, 38),
        getModItem(Minecraft.ID, "stone_sword", 1L, 39),
        getModItem(Minecraft.ID, "stone_sword", 1L, 40),
        getModItem(Minecraft.ID, "stone_sword", 1L, 41),
        getModItem(Minecraft.ID, "stone_sword", 1L, 42),
        getModItem(Minecraft.ID, "stone_sword", 1L, 43),
        getModItem(Minecraft.ID, "stone_sword", 1L, 44),
        getModItem(Minecraft.ID, "stone_sword", 1L, 45),
        getModItem(Minecraft.ID, "stone_sword", 1L, 46),
        getModItem(Minecraft.ID, "stone_sword", 1L, 47),
        getModItem(Minecraft.ID, "stone_sword", 1L, 48),
        getModItem(Minecraft.ID, "stone_sword", 1L, 49),
        getModItem(Minecraft.ID, "stone_sword", 1L, 50),
        getModItem(Minecraft.ID, "stone_sword", 1L, 51),
        getModItem(Minecraft.ID, "stone_sword", 1L, 52),
        getModItem(Minecraft.ID, "stone_sword", 1L, 53),
        getModItem(Minecraft.ID, "stone_sword", 1L, 54),
        getModItem(Minecraft.ID, "stone_sword", 1L, 55),
        getModItem(Minecraft.ID, "stone_sword", 1L, 56),
        getModItem(Minecraft.ID, "stone_sword", 1L, 57),
        getModItem(Minecraft.ID, "stone_sword", 1L, 58),
        getModItem(Minecraft.ID, "stone_sword", 1L, 59),
        getModItem(Minecraft.ID, "stone_sword", 1L, 60),
        getModItem(Minecraft.ID, "stone_sword", 1L, 61),
        getModItem(Minecraft.ID, "stone_sword", 1L, 62),
        getModItem(Minecraft.ID, "stone_sword", 1L, 63),
        getModItem(Minecraft.ID, "stone_sword", 1L, 64),
        getModItem(Minecraft.ID, "stone_sword", 1L, 65),
        getModItem(Minecraft.ID, "stone_sword", 1L, 66),
        getModItem(Minecraft.ID, "stone_sword", 1L, 67),
        getModItem(Minecraft.ID, "stone_sword", 1L, 68),
        getModItem(Minecraft.ID, "stone_sword", 1L, 69),
        getModItem(Minecraft.ID, "stone_sword", 1L, 70),
        getModItem(Minecraft.ID, "stone_sword", 1L, 71),
        getModItem(Minecraft.ID, "stone_sword", 1L, 72),
        getModItem(Minecraft.ID, "stone_sword", 1L, 73),
        getModItem(Minecraft.ID, "stone_sword", 1L, 74),
        getModItem(Minecraft.ID, "stone_sword", 1L, 75),
        getModItem(Minecraft.ID, "stone_sword", 1L, 76),
        getModItem(Minecraft.ID, "stone_sword", 1L, 77),
        getModItem(Minecraft.ID, "stone_sword", 1L, 78),
        getModItem(Minecraft.ID, "stone_sword", 1L, 79),
        getModItem(Minecraft.ID, "stone_sword", 1L, 80),
        getModItem(Minecraft.ID, "stone_sword", 1L, 81),
        getModItem(Minecraft.ID, "stone_sword", 1L, 82),
        getModItem(Minecraft.ID, "stone_sword", 1L, 83),
        getModItem(Minecraft.ID, "stone_sword", 1L, 84),
        getModItem(Minecraft.ID, "stone_sword", 1L, 85),
        getModItem(Minecraft.ID, "stone_sword", 1L, 86),
        getModItem(Minecraft.ID, "stone_sword", 1L, 87),
        getModItem(Minecraft.ID, "stone_sword", 1L, 88),
        getModItem(Minecraft.ID, "stone_sword", 1L, 89),
        getModItem(Minecraft.ID, "stone_sword", 1L, 90),
        getModItem(Minecraft.ID, "stone_sword", 1L, 91),
        getModItem(Minecraft.ID, "stone_sword", 1L, 92),
        getModItem(Minecraft.ID, "stone_sword", 1L, 93),
        getModItem(Minecraft.ID, "stone_sword", 1L, 94),
        getModItem(Minecraft.ID, "stone_sword", 1L, 95),
        getModItem(Minecraft.ID, "stone_sword", 1L, 96),
        getModItem(Minecraft.ID, "stone_sword", 1L, 97),
        getModItem(Minecraft.ID, "stone_sword", 1L, 98),
        getModItem(Minecraft.ID, "stone_sword", 1L, 99),
        getModItem(Minecraft.ID, "stone_sword", 1L, 100),
        getModItem(Minecraft.ID, "stone_sword", 1L, 101),
        getModItem(Minecraft.ID, "stone_sword", 1L, 102),
        getModItem(Minecraft.ID, "stone_sword", 1L, 103),
        getModItem(Minecraft.ID, "stone_sword", 1L, 104),
        getModItem(Minecraft.ID, "stone_sword", 1L, 105),
        getModItem(Minecraft.ID, "stone_sword", 1L, 106),
        // Additional
        // Chance: 100.00%
        // Dropped or placed* only when killed by the Wither
        // *Placed on the ground (in place of the mob) only if it is possible
        // Please remember that these are average drops.
        getModItem(EtFuturumRequiem.ID, "wither_rose", 1L),
    };
}
