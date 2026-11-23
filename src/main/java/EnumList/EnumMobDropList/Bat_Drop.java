package EnumList.EnumMobDropList;

import net.minecraft.item.ItemStack;
import util.ItemUtils;

import static gregtech.api.enums.Mods.BloodMagic;
import static gregtech.api.enums.Mods.DraconicEvolution;
import static gregtech.api.enums.Mods.EnderIO;
import static gregtech.api.enums.Mods.EtFuturumRequiem;
import static gregtech.api.enums.Mods.ForbiddenMagic;
import static gregtech.api.enums.Mods.Minecraft;
import static gregtech.api.enums.Mods.OpenBlocks;
import static gregtech.api.enums.Mods.Thaumcraft;
import static gregtech.api.enums.Mods.Witchery;
import static gregtech.api.util.GTModHandler.getModItem;

public class Bat_Drop {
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
    // Biome: Dark Forest
    // Biome: Dark Forest Center
    // Biome: Dead Forest
    // Biome: Dead Swamp
    // Biome: Deciduous Forest
    // Biome: Deep Mushroom Forest
    // Biome: Deep Ocean
    // Biome: Dense Forest
    // Biome: Dense Twilight Forest
    // Biome: Desert
    // Biome: Desert M
    // Biome: Desert Oil Field
    // Biome: DesertHills
    // Biome: Dry River
    // Biome: Eerie
    // Biome: Enchanted Forest
    // Biome: Eucalyptus Forest
    // Biome: Extreme Hills
    // Biome: Extreme Hills Edge
    // Biome: Extreme Hills M
    // Biome: Extreme Hills+
    // Biome: Extreme Hills+ M
    // Biome: Fen
    // Biome: Fire Swamp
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
    // Biome: Highland
    // Biome: Highlands Center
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
    // Biome: Kuiper Belt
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
    // Biome: Mushroom Forest
    // Biome: MushroomIsland
    // Biome: MushroomIslandShore
    // Biome: Mystic Grove
    // Biome: Oak Savanna
    // Biome: Oasis
    // Biome: Ocean
    // Biome: Ocean Oasis
    // Biome: Ocean Oil Field
    // Biome: Ominous Woods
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
    // Biome: Snowy Forest
    // Biome: Spruce Woods
    // Biome: Steppe
    // Biome: Stone Beach
    // Biome: Sunflower Plains
    // Biome: Swampland
    // Biome: Swampland M
    // Biome: Taiga
    // Biome: Taiga M
    // Biome: TaigaHills
    // Biome: Tainted Land
    // Biome: Temperate Forest
    // Biome: Temperate Ocean
    // Biome: Temperate Rainforest
    // Biome: Temperate River
    // Biome: Thicket
    // Biome: Thornlands
    // Biome: Toxic Everglades
    // Biome: Tropical Island
    // Biome: Tropical Rainforest
    // Biome: Tropics
    // Biome: Tundra
    // Biome: Twilight Clearing
    // Biome: Twilight Forest
    // Biome: Twilight Glacier
    // Biome: Twilight Highlands
    // Biome: Twilight Lake
    // Biome: Twilight Stream
    // Biome: Twilight Swamp
    // Biome: Volcano
    // Biome: Wasteland
    // Biome: Wet Ocean
    // Biome: Wet River
    // Biome: Wetland
    // Biome: Woodland
    // Biome: Xeric Shrubland
    // Biome: asteroids
    // Biome: marsFlat
    // Biome: moon
    // Biome: space
    ItemStack[] Mob = new ItemStack[] {
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "blockPoweredSpawner", 1L), "{eio.abstractMachine:1b,mobType:\"Bat\"}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemSoulVessel", 1L), "{id:\"Bat\",isStub:1b}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemBrokenSpawner", 1L), "{mobType:\"Bat\"}", null),
        getModItem(Minecraft.ID, "spawn_egg", 1L, 65),
        getModItem(Minecraft.ID, "mob_spawner", 1L, 65),
    };

    ItemStack[] Drop = new ItemStack[] {
        // Normal
        // Variable chance:
        // BASED ON REAPER ENCHANT LEVEL - AND WEAPON |
        // LEVEL | NONE | I | II | III | IV | V
        // Any/None | 0.00% | 0.10% | 0.20% | 0.30% | 0.40% | 0.50%
        // Wyvern Sword/Bow | 0.10% | 0.20% | 0.30% | 0.40% | 0.50% | 0.60%
        // Draconic Sword/Bow | 0.20% | 0.30% | 0.40% | 0.50% | 0.60% | 0.70%
        // Draconic Staff of Power | 0.30% | 0.40% | 0.50% | 0.60% | 0.70% | 0.80%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(DraconicEvolution.ID, "mobSoul", 1L), "{Name:\"Bat\"}", null),
        // Normal
        // Chance: 33.00%
        // or 75.00% when killed using Arthana
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 24),
        // Normal
        // Chance: 75.00%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"bestia\"}]}", null),
        // Normal
        // Chance: 37.50%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"volatus\"}]}", null),
        // Normal
        // Chance: 18.75%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"aer\"}]}", null),
        // Normal
        // Chance: Small
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(OpenBlocks.ID, "trophy", 1L), "{entity:\"Bat\"}", null),
        // Normal
        // Chance: 50.00%
        // Drops only when the mob has weakness potion effect applied (III or higher)
        // Please remember that these are average drops.
        getModItem(BloodMagic.ID, "weakBloodShard", 1L),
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
