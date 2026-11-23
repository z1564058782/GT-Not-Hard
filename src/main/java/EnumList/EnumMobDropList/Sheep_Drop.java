package EnumList.EnumMobDropList;

import net.minecraft.item.ItemStack;
import util.ItemUtils;

import static gregtech.api.enums.Mods.DraconicEvolution;
import static gregtech.api.enums.Mods.EnderIO;
import static gregtech.api.enums.Mods.EtFuturumRequiem;
import static gregtech.api.enums.Mods.ForbiddenMagic;
import static gregtech.api.enums.Mods.Minecraft;
import static gregtech.api.enums.Mods.OpenBlocks;
import static gregtech.api.enums.Mods.PamsHarvestCraft;
import static gregtech.api.enums.Mods.Thaumcraft;
import static gregtech.api.enums.Mods.Witchery;
import static gregtech.api.util.GTModHandler.getModItem;

public class Sheep_Drop {
    // Biome: Alps
    // Biome: Alps Forest
    // Biome: Bamboo Forest
    // Biome: Bayou
    // Biome: Birch Forest
    // Biome: Birch Forest Hills
    // Biome: Birch Forest Hills M
    // Biome: Birch Forest M
    // Biome: Boreal Forest
    // Biome: Brushland
    // Biome: Cherry Blossom Grove
    // Biome: Cold Forest
    // Biome: Cold Ocean
    // Biome: Cold Plains
    // Biome: Cold River
    // Biome: Cold Taiga
    // Biome: Cold Taiga Hills
    // Biome: Cold Taiga M
    // Biome: Coniferous Forest
    // Biome: Dead Forest
    // Biome: Deciduous Forest
    // Biome: Dense Forest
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
    // Biome: Grassland
    // Biome: Grove
    // Biome: High Rainforest
    // Biome: Highland
    // Biome: Hot Forest
    // Biome: Hot Ocean
    // Biome: Hot Plains
    // Biome: Hot River
    // Biome: Ice Ocean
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
    // Biome: Lavender Fields
    // Biome: Lush Desert
    // Biome: Lush Swamp
    // Biome: Magical Forest
    // Biome: Maple Woods
    // Biome: Meadow
    // Biome: Meadow Forest
    // Biome: Mega Spruce Taiga
    // Biome: Mega Taiga
    // Biome: Mega Taiga Hills
    // Biome: Mountain
    // Biome: Oasis
    // Biome: Ocean Oasis
    // Biome: Orchard
    // Biome: Origin Valley
    // Biome: Plains
    // Biome: Plains (RWG)
    // Biome: Prairie
    // Biome: Rainforest
    // Biome: Redwood
    // Biome: Redwood Forest
    // Biome: Redwood Jungle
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
    // Biome: Snow Forest
    // Biome: Spruce Woods
    // Biome: Steppe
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
    // Biome: Wet Ocean
    // Biome: Wet River
    // Biome: Woodland
    ItemStack[] Mob = new ItemStack[] {
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "blockPoweredSpawner", 1L), "{eio.abstractMachine:1b,mobType:\"Sheep\"}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemSoulVessel", 1L), "{id:\"Sheep\",isStub:1b}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemBrokenSpawner", 1L), "{mobType:\"Sheep\"}", null),
        getModItem(Minecraft.ID, "spawn_egg", 1L, 91),
        getModItem(Minecraft.ID, "mob_spawner", 1L, 91),
    };

    ItemStack[] Drop = new ItemStack[] {
        // Normal
        // Chance: 100.00%
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "wool", 1L),
        // Normal
        // Variable chance:
        // BASED ON REAPER ENCHANT LEVEL - AND WEAPON |
        // LEVEL | NONE | I | II | III | IV | V
        // Any/None | 0.00% | 0.13% | 0.25% | 0.38% | 0.50% | 0.63%
        // Wyvern Sword/Bow | 0.13% | 0.25% | 0.38% | 0.50% | 0.63% | 0.75%
        // Draconic Sword/Bow | 0.25% | 0.38% | 0.50% | 0.63% | 0.75% | 0.88%
        // Draconic Staff of Power | 0.38% | 0.50% | 0.63% | 0.75% | 0.88% | 1.00%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(DraconicEvolution.ID, "mobSoul", 1L), "{Name:\"Sheep\"}", null),
        // Normal
        // Chance: 75.00%
        // Only when killer is a Warewolf
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 158),
        // Normal
        // Chance: 100.00%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"bestia\"}]}", null),
        // Normal
        // Chance: 50.00%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"terra\"}]}", null),
        // Normal
        // Chance: 83.33%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(PamsHarvestCraft.ID, "muttonrawItem", 3L),
        // Normal
        // Chance: Small
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(OpenBlocks.ID, "trophy", 1L), "{entity:\"Sheep\"}", null),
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
