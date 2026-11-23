package EnumList.EnumMobDropList;

import net.minecraft.item.ItemStack;
import util.ItemUtils;

import static gregtech.api.enums.Mods.DraconicEvolution;
import static gregtech.api.enums.Mods.EnderIO;
import static gregtech.api.enums.Mods.EtFuturumRequiem;
import static gregtech.api.enums.Mods.ForbiddenMagic;
import static gregtech.api.enums.Mods.Thaumcraft;
import static gregtech.api.enums.Mods.Witchery;
import static gregtech.api.util.GTModHandler.getModItem;

public class Spirit_2_Drop {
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
    // Biome: Cold Beach
    // Biome: Cold Taiga
    // Biome: Cold Taiga Hills
    // Biome: Coniferous Forest
    // Biome: Corrupted Sands
    // Biome: Crag
    // Biome: Dead Forest
    // Biome: Dead Swamp
    // Biome: Deciduous Forest
    // Biome: Desert
    // Biome: Desert Oil Field
    // Biome: DesertHills
    // Biome: Extreme Hills
    // Biome: Extreme Hills Edge
    // Biome: Extreme Hills+
    // Biome: Fen
    // Biome: Flower Field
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
    // Biome: Highland
    // Biome: Ice Mountains
    // Biome: Ice Plains
    // Biome: Jade Cliffs
    // Biome: JungleEdge
    // Biome: JungleHills
    // Biome: Kelp Forest
    // Biome: Lavender Fields
    // Biome: Lush Desert
    // Biome: Lush Swamp
    // Biome: Magical Forest
    // Biome: Mangrove
    // Biome: Maple Woods
    // Biome: Marsh
    // Biome: Meadow
    // Biome: Meadow Forest
    // Biome: Mega Taiga
    // Biome: Mega Taiga Hills
    // Biome: Mesa
    // Biome: Mesa Plateau
    // Biome: Mesa Plateau F
    // Biome: Moor
    // Biome: Mountain
    // Biome: Mystic Grove
    // Biome: Oasis
    // Biome: Ominous Woods
    // Biome: Orchard
    // Biome: Outback
    // Biome: Plains
    // Biome: Prairie
    // Biome: Quagmire
    // Biome: Rainforest
    // Biome: Redwood Forest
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
    // Biome: Snowy Coniferous Forest
    // Biome: Spruce Woods
    // Biome: Steppe
    // Biome: Swampland
    // Biome: Taiga
    // Biome: TaigaHills
    // Biome: Tainted Land
    // Biome: Temperate Rainforest
    // Biome: Thicket
    // Biome: Tundra
    // Biome: Volcano
    // Biome: Wasteland
    // Biome: Wetland
    // Biome: Woodland
    // Biome: marsFlat
    ItemStack[] Mob = new ItemStack[] {
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "blockPoweredSpawner", 1L), "{eio.abstractMachine:1b,mobType:\"witchery.spirit\"}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemSoulVessel", 1L), "{id:\"witchery.spirit\",isStub:1b}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemBrokenSpawner", 1L), "{mobType:\"witchery.spirit\"}", null),
    };

    ItemStack[] Drop = new ItemStack[] {
        // Normal
        // Chance: 100.00%
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 112),
        // Normal
        // Variable chance:
        // BASED ON REAPER ENCHANT LEVEL - AND WEAPON |
        // LEVEL | NONE | I | II | III | IV | V
        // Any/None | 0.00% | 0.13% | 0.25% | 0.38% | 0.50% | 0.63%
        // Wyvern Sword/Bow | 0.13% | 0.25% | 0.38% | 0.50% | 0.63% | 0.75%
        // Draconic Sword/Bow | 0.25% | 0.38% | 0.50% | 0.63% | 0.75% | 0.88%
        // Draconic Staff of Power | 0.38% | 0.50% | 0.63% | 0.75% | 0.88% | 1.00%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(DraconicEvolution.ID, "mobSoul", 1L), "{Name:\"witchery.spirit\"}", null),
        // Normal
        // Chance: 62.50%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 2L), "{Aspects:[{amount:1,key:\"spiritus\"}]}", null),
        // Normal
        // Chance: 37.50%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"aer\"}]}", null),
        // Normal
        // Chance: 26.66%
        // Drops only in Nether dimension
        // Drops only when killed by non player entity
        // Please remember that these are average drops.
        getModItem(ForbiddenMagic.ID, "NetherShard", 1L, 5),
        // Additional
        // Chance: 100.00%
        // Dropped or placed* only when killed by the Wither
        // *Placed on the ground (in place of the mob) only if it is possible
        // Please remember that these are average drops.
        getModItem(EtFuturumRequiem.ID, "wither_rose", 1L),
    };
}
