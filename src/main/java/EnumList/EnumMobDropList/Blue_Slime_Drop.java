package EnumList.EnumMobDropList;

import net.minecraft.item.ItemStack;
import util.ItemUtils;

import static gregtech.api.enums.Mods.BloodMagic;
import static gregtech.api.enums.Mods.DraconicEvolution;
import static gregtech.api.enums.Mods.EnderIO;
import static gregtech.api.enums.Mods.EtFuturumRequiem;
import static gregtech.api.enums.Mods.ForbiddenMagic;
import static gregtech.api.enums.Mods.TinkerConstruct;
import static gregtech.api.util.GTModHandler.getModItem;

public class Blue_Slime_Drop {
    // Biome: Alps
    // Biome: Alps Forest
    // Biome: Arctic
    // Biome: Bamboo Forest
    // Biome: Bayou
    // Biome: Birch Forest
    // Biome: Birch Forest Hills
    // Biome: Bog
    // Biome: Boneyard
    // Biome: Boreal Forest
    // Biome: Brushland
    // Biome: Canyon
    // Biome: Canyon Ravine
    // Biome: Chaparral
    // Biome: Cherry Blossom Grove
    // Biome: Cold Forest
    // Biome: Cold Ocean
    // Biome: Cold Plains
    // Biome: Cold River
    // Biome: Cold Taiga
    // Biome: Cold Taiga Hills
    // Biome: Coniferous Forest
    // Biome: Crag
    // Biome: Dead Forest
    // Biome: Dead Swamp
    // Biome: Deciduous Forest
    // Biome: DesertHills
    // Biome: Extreme Hills
    // Biome: Extreme Hills Edge
    // Biome: Extreme Hills+
    // Biome: Fen
    // Biome: Flower Field
    // Biome: Forest
    // Biome: ForestHills
    // Biome: Frost Forest
    // Biome: Fungi Forest
    // Biome: Garden
    // Biome: Glacier
    // Biome: Grassland
    // Biome: Grove
    // Biome: Heathland
    // Biome: High Rainforest
    // Biome: Highland
    // Biome: Hot Forest
    // Biome: Hot Plains
    // Biome: Ice Mountains
    // Biome: Ice Plains
    // Biome: Jade Cliffs
    // Biome: Jungle
    // Biome: Jungle (RWG)
    // Biome: Jungle Canyon
    // Biome: Jungle Hills
    // Biome: Jungle Mesa
    // Biome: JungleEdge
    // Biome: JungleHills
    // Biome: Kelp Forest
    // Biome: Lavender Fields
    // Biome: Lush Swamp
    // Biome: Magical Forest
    // Biome: Mangrove
    // Biome: Maple Woods
    // Biome: Marsh
    // Biome: Meadow
    // Biome: Meadow Forest
    // Biome: Mega Taiga
    // Biome: Mega Taiga Hills
    // Biome: Moor
    // Biome: Mountain
    // Biome: Mystic Grove
    // Biome: Oasis
    // Biome: Ocean Oasis
    // Biome: Ominous Woods
    // Biome: Orchard
    // Biome: Outback
    // Biome: Plains
    // Biome: Plains (RWG)
    // Biome: Prairie
    // Biome: Quagmire
    // Biome: Rainforest
    // Biome: Redwood
    // Biome: Redwood Forest
    // Biome: Redwood Jungle
    // Biome: River Oasis
    // Biome: Roofed Forest
    // Biome: Sacred Springs
    // Biome: Savanna
    // Biome: Savanna Plateau
    // Biome: Scrubland
    // Biome: Seasonal Forest
    // Biome: Shield
    // Biome: Shrubland
    // Biome: Silkglades
    // Biome: Sludgepit
    // Biome: Snow Desert
    // Biome: Snow Forest
    // Biome: Snowy Coniferous Forest
    // Biome: Spruce Woods
    // Biome: Steppe
    // Biome: Swampland
    // Biome: Taiga
    // Biome: TaigaHills
    // Biome: Tainted Land
    // Biome: Temperate Ocean
    // Biome: Temperate Rainforest
    // Biome: Temperate River
    // Biome: Thicket
    // Biome: Tropical Island
    // Biome: Tropical Rainforest
    // Biome: Tropics
    // Biome: Tundra
    // Biome: Undergarden
    // Biome: Volcano
    // Biome: Wasteland
    // Biome: Wet Ocean
    // Biome: Wet River
    // Biome: Wetland
    // Biome: Woodland
    ItemStack[] Mob = new ItemStack[] {
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "blockPoweredSpawner", 1L), "{eio.abstractMachine:1b,mobType:\"TConstruct.EdibleSlime\"}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemSoulVessel", 1L), "{id:\"TConstruct.EdibleSlime\",isStub:1b}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemBrokenSpawner", 1L), "{mobType:\"TConstruct.EdibleSlime\"}", null),
    };

    ItemStack[] Drop = new ItemStack[] {
        // Normal
        // Chance: 75.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(TinkerConstruct.ID, "strangeFood", 3L),
        // Normal
        // Variable chance:
        // BASED ON REAPER ENCHANT LEVEL - AND WEAPON |
        // LEVEL | NONE | I | II | III | IV | V
        // Any/None | 0.00% | 0.10% | 0.20% | 0.30% | 0.40% | 0.50%
        // Wyvern Sword/Bow | 0.10% | 0.20% | 0.30% | 0.40% | 0.50% | 0.60%
        // Draconic Sword/Bow | 0.20% | 0.30% | 0.40% | 0.50% | 0.60% | 0.70%
        // Draconic Staff of Power | 0.30% | 0.40% | 0.50% | 0.60% | 0.70% | 0.80%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(DraconicEvolution.ID, "mobSoul", 1L), "{Name:\"TConstruct.EdibleSlime\"}", null),
        // Normal
        // Chance: 50.00%
        // Drops only when the mob has weakness potion effect applied (III or higher)
        // Please remember that these are average drops.
        getModItem(BloodMagic.ID, "weakBloodShard", 1L),
        // Normal
        // Chance: 8.57%
        // Drops only when Capitalist enchantment is applied
        // Please remember that these are average drops.
        getModItem(ForbiddenMagic.ID, "FMResource", 1L),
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
        // Chance: 0.50%
        // Please remember that these are average drops.
        getModItem(TinkerConstruct.ID, "heartCanister", 1L, 1),
        // Additional
        // Chance: 100.00%
        // Dropped or placed* only when killed by the Wither
        // *Placed on the ground (in place of the mob) only if it is possible
        // Please remember that these are average drops.
        getModItem(EtFuturumRequiem.ID, "wither_rose", 1L),
    };
}
