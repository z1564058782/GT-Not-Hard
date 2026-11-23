package EnumList.EnumMobDropList;

import net.minecraft.item.ItemStack;
import util.ItemUtils;

import static gregtech.api.enums.Mods.DraconicEvolution;
import static gregtech.api.enums.Mods.EnderIO;
import static gregtech.api.enums.Mods.EtFuturumRequiem;
import static gregtech.api.enums.Mods.ForbiddenMagic;
import static gregtech.api.enums.Mods.Thaumcraft;
import static gregtech.api.util.GTModHandler.getModItem;

public class Rabbit_Drop {
    // Biome: Alps
    // Biome: Alps Forest
    // Biome: Arctic
    // Biome: Bamboo Forest
    // Biome: Birch Forest
    // Biome: Birch Forest Hills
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
    // Biome: Cold River
    // Biome: Cold Taiga
    // Biome: Cold Taiga Hills
    // Biome: Cold Taiga M
    // Biome: Coniferous Forest
    // Biome: Corrupted Sands
    // Biome: Dark Forest
    // Biome: Dark Forest Center
    // Biome: Dead Forest
    // Biome: Deciduous Forest
    // Biome: Deep Mushroom Forest
    // Biome: Dense Forest
    // Biome: Dense Twilight Forest
    // Biome: Desert
    // Biome: Desert M
    // Biome: Desert Oil Field
    // Biome: DesertHills
    // Biome: Dry River
    // Biome: Enchanted Forest
    // Biome: Eucalyptus Forest
    // Biome: Extreme Hills+
    // Biome: Fen
    // Biome: Firefly Forest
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
    // Biome: Jungle Canyon
    // Biome: Jungle Hills
    // Biome: Jungle Mesa
    // Biome: JungleEdge
    // Biome: Kelp Forest
    // Biome: Land of Lakes
    // Biome: Lavender Fields
    // Biome: Lush Desert
    // Biome: Lush River
    // Biome: Magical Forest
    // Biome: Mangrove
    // Biome: Maple Woods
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
    // Biome: Mountain
    // Biome: Mushroom Forest
    // Biome: Mystic Grove
    // Biome: Oak Savanna
    // Biome: Oasis
    // Biome: Ominous Woods
    // Biome: Orchard
    // Biome: Origin Valley
    // Biome: Outback
    // Biome: Plains
    // Biome: Plains (RWG)
    // Biome: Polar Chasm
    // Biome: Prairie
    // Biome: Rainforest
    // Biome: Redwood
    // Biome: Redwood Forest
    // Biome: Redwood Jungle
    // Biome: Roofed Forest
    // Biome: Sacred Springs
    // Biome: Savanna
    // Biome: Savanna Plateau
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
    // Biome: Snowy Forest
    // Biome: Spectral Garden
    // Biome: Spruce Woods
    // Biome: Steppe
    // Biome: Storage Cell
    // Biome: Sunflower Plains
    // Biome: Taiga
    // Biome: TaigaHills
    // Biome: Temperate Forest
    // Biome: Temperate Ocean
    // Biome: Temperate Rainforest
    // Biome: Temperate River
    // Biome: Thicket
    // Biome: Toxic Everglades
    // Biome: Twilight Clearing
    // Biome: Twilight Forest
    // Biome: Twilight Glacier
    // Biome: Twilight Highlands
    // Biome: Wetland
    // Biome: Woodland
    // Biome: Xeric Shrubland
    // Biome: marsFlat
    // Biome: space
    ItemStack[] Mob = new ItemStack[] {
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "blockPoweredSpawner", 1L), "{eio.abstractMachine:1b,mobType:\"etfuturum.rabbit\"}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemSoulVessel", 1L), "{id:\"etfuturum.rabbit\",isStub:1b}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemBrokenSpawner", 1L), "{mobType:\"etfuturum.rabbit\"}", null),
    };

    ItemStack[] Drop = new ItemStack[] {
        // Normal
        // Chance: 11.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(EtFuturumRequiem.ID, "rabbit_foot", 1L),
        // Normal
        // Chance: 50.00%
        // Please remember that these are average drops.
        getModItem(EtFuturumRequiem.ID, "rabbit_raw", 1L),
        // Normal
        // Chance: 50.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(EtFuturumRequiem.ID, "rabbit_hide", 1L),
        // Normal
        // Variable chance:
        // BASED ON REAPER ENCHANT LEVEL - AND WEAPON |
        // LEVEL | NONE | I | II | III | IV | V
        // Any/None | 0.00% | 0.13% | 0.25% | 0.38% | 0.50% | 0.63%
        // Wyvern Sword/Bow | 0.13% | 0.25% | 0.38% | 0.50% | 0.63% | 0.75%
        // Draconic Sword/Bow | 0.25% | 0.38% | 0.50% | 0.63% | 0.75% | 0.88%
        // Draconic Staff of Power | 0.38% | 0.50% | 0.63% | 0.75% | 0.88% | 1.00%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(DraconicEvolution.ID, "mobSoul", 1L), "{Name:\"etfuturum.rabbit\"}", null),
        // Normal
        // Chance: 75.00%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"bestia\"}]}", null),
        // Normal
        // Chance: 37.50%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"terra\"}]}", null),
        // Normal
        // Chance: 18.75%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"motus\"}]}", null),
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
