package EnumList.EnumMobDropList;

import net.minecraft.item.ItemStack;
import util.ItemUtils;

import static gregtech.api.enums.Mods.BloodMagic;
import static gregtech.api.enums.Mods.DraconicEvolution;
import static gregtech.api.enums.Mods.EnderIO;
import static gregtech.api.enums.Mods.EnderZoo;
import static gregtech.api.enums.Mods.EtFuturumRequiem;
import static gregtech.api.enums.Mods.ExtraUtilities;
import static gregtech.api.enums.Mods.ForbiddenMagic;
import static gregtech.api.enums.Mods.Minecraft;
import static gregtech.api.enums.Mods.Thaumcraft;
import static gregtech.api.enums.Mods.TinkerConstruct;
import static gregtech.api.util.GTModHandler.getModItem;

public class Wither_Witch_Drop {
    // Biome: Alps
    // Biome: Alps Forest
    // Biome: Bamboo Forest
    // Biome: Bayou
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
    // Biome: Cold Forest
    // Biome: Cold Ocean
    // Biome: Cold River
    // Biome: Cold Taiga
    // Biome: Cold Taiga Hills
    // Biome: Cold Taiga M
    // Biome: Coniferous Forest
    // Biome: Crag
    // Biome: Dark Forest Center
    // Biome: Dead Forest
    // Biome: Dead Swamp
    // Biome: Deciduous Forest
    // Biome: Deep Mushroom Forest
    // Biome: Dense Forest
    // Biome: Dense Twilight Forest
    // Biome: Desert M
    // Biome: DesertHills
    // Biome: Dry River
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
    // Biome: Ice Plains Spikes
    // Biome: Jade Cliffs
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
    // Biome: Mesa (Bryce)
    // Biome: Mesa Plateau F M
    // Biome: Mesa Plateau M
    // Biome: Moor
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
    // Biome: Quagmire
    // Biome: Rainforest
    // Biome: Redwood
    // Biome: Redwood Forest
    // Biome: Redwood Jungle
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
    // Biome: Snow Forest
    // Biome: Snowy Coniferous Forest
    // Biome: Snowy Forest
    // Biome: Spectral Garden
    // Biome: Spruce Woods
    // Biome: Steppe
    // Biome: Storage Cell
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
    // Biome: Thornlands
    // Biome: Toxic Everglades
    // Biome: Twilight Clearing
    // Biome: Twilight Forest
    // Biome: Twilight Highlands
    // Biome: Twilight Swamp
    // Biome: Volcano
    // Biome: Wetland
    // Biome: Woodland
    // Biome: Xeric Shrubland
    // Biome: space
    ItemStack[] Mob = new ItemStack[] {
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "blockPoweredSpawner", 1L), "{eio.abstractMachine:1b,mobType:\"enderzoo.WitherWitch\"}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemSoulVessel", 1L), "{id:\"enderzoo.WitherWitch\",isStub:1b}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemBrokenSpawner", 1L), "{mobType:\"enderzoo.WitherWitch\"}", null),
        getModItem(Minecraft.ID, "spawn_egg", 1L, 24),
        getModItem(Minecraft.ID, "mob_spawner", 1L, 24),
    };

    ItemStack[] Drop = new ItemStack[] {
        // Normal
        // Chance: 42.85%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(EnderZoo.ID, "witheringDust", 1L),
        // Normal
        // Chance: 14.28%
        // Looting is applied
        // Please remember that these are average drops.
        // 流体 FluidRegistry.getFluidStack("potion.health.splash", 250)
        getModItem(Minecraft.ID, "potion", 1L, 16389),
        // Normal
        // Chance: 28.57%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "potion", 1L, 16395),
        // Normal
        // Chance: 14.28%
        // Looting is applied
        // Please remember that these are average drops.
        // 流体 FluidRegistry.getFluidStack("potion.regen.splash", 250)
        getModItem(Minecraft.ID, "potion", 1L, 16385),
        // Normal
        // Variable chance:
        // BASED ON REAPER ENCHANT LEVEL - AND WEAPON |
        // LEVEL | NONE | I | II | III | IV | V
        // Any/None | 0.00% | 0.10% | 0.20% | 0.30% | 0.40% | 0.50%
        // Wyvern Sword/Bow | 0.10% | 0.20% | 0.30% | 0.40% | 0.50% | 0.60%
        // Draconic Sword/Bow | 0.20% | 0.30% | 0.40% | 0.50% | 0.60% | 0.70%
        // Draconic Staff of Power | 0.30% | 0.40% | 0.50% | 0.60% | 0.70% | 0.80%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(DraconicEvolution.ID, "mobSoul", 1L), "{Name:\"enderzoo.WitherWitch\"}", null),
        // Normal
        // Chance: 75.00%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"mortuus\"}]}", null),
        // Normal
        // Chance: 37.50%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"venenum\"}]}", null),
        // Normal
        // Chance: 31.25%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"humanus\"}]}", null),
        // Normal
        // Chance: 12.50%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"praecantatio\"}]}", null),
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
        // Chance: 0.00000232%
        // or 0.00002323% when killed using Kikoku
        // Please remember that these are average drops.
        getModItem(ExtraUtilities.ID, "mini-soul", 1L, 3),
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
