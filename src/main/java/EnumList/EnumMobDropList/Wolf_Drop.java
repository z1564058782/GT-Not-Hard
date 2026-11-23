package EnumList.EnumMobDropList;

import net.minecraft.item.ItemStack;
import util.ItemUtils;

import static gregtech.api.enums.Mods.BloodArsenal;
import static gregtech.api.enums.Mods.DraconicEvolution;
import static gregtech.api.enums.Mods.EnderIO;
import static gregtech.api.enums.Mods.EtFuturumRequiem;
import static gregtech.api.enums.Mods.ForbiddenMagic;
import static gregtech.api.enums.Mods.GTPlusPlus;
import static gregtech.api.enums.Mods.Minecraft;
import static gregtech.api.enums.Mods.OpenBlocks;
import static gregtech.api.enums.Mods.Thaumcraft;
import static gregtech.api.enums.Mods.Witchery;
import static gregtech.api.enums.Mods.WitchingGadgets;
import static gregtech.api.util.GTModHandler.getModItem;

public class Wolf_Drop {
    // Biome: Boreal Forest
    // Biome: Cold Forest
    // Biome: Cold Ocean
    // Biome: Cold Plains
    // Biome: Cold River
    // Biome: Cold Taiga
    // Biome: Cold Taiga Hills
    // Biome: Cold Taiga M
    // Biome: Coniferous Forest
    // Biome: Dark Forest
    // Biome: Dark Forest Center
    // Biome: Deep Mushroom Forest
    // Biome: Dense Twilight Forest
    // Biome: Enchanted Forest
    // Biome: Fire Swamp
    // Biome: Firefly Forest
    // Biome: Forest
    // Biome: ForestHills
    // Biome: Ice Ocean
    // Biome: Ice River
    // Biome: Magical Forest
    // Biome: Mega Spruce Taiga
    // Biome: Mega Taiga
    // Biome: Mega Taiga Hills
    // Biome: Mushroom Forest
    // Biome: Oak Savanna
    // Biome: Redwood
    // Biome: Seasonal Forest
    // Biome: Seasonal Forest Clearing
    // Biome: Snow Forest
    // Biome: Snowy Forest
    // Biome: Spruce Woods
    // Biome: Taiga
    // Biome: Taiga M
    // Biome: TaigaHills
    // Biome: Temperate Forest
    // Biome: Twilight Clearing
    // Biome: Twilight Forest
    // Biome: Twilight Glacier
    // Biome: Twilight Highlands
    // Biome: Twilight Lake
    // Biome: Twilight Swamp
    ItemStack[] Mob = new ItemStack[] {
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "blockPoweredSpawner", 1L), "{eio.abstractMachine:1b,mobType:\"Wolf\"}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemSoulVessel", 1L), "{id:\"Wolf\",isStub:1b}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemBrokenSpawner", 1L), "{mobType:\"Wolf\"}", null),
        getModItem(Minecraft.ID, "spawn_egg", 1L, 95),
        getModItem(Minecraft.ID, "mob_spawner", 1L, 95),
    };

    ItemStack[] Drop = new ItemStack[] {
        // Normal
        // Variable chance:
        // BASED ON REAPER ENCHANT LEVEL - AND WEAPON |
        // LEVEL | NONE | I | II | III | IV | V
        // Any/None | 0.00% | 0.13% | 0.25% | 0.38% | 0.50% | 0.63%
        // Wyvern Sword/Bow | 0.13% | 0.25% | 0.38% | 0.50% | 0.63% | 0.75%
        // Draconic Sword/Bow | 0.25% | 0.38% | 0.50% | 0.63% | 0.75% | 0.88%
        // Draconic Staff of Power | 0.38% | 0.50% | 0.63% | 0.75% | 0.88% | 1.00%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(DraconicEvolution.ID, "mobSoul", 1L), "{Name:\"Wolf\"}", null),
        // Normal
        // Chance: 33.00%
        // or 75.00% when killed using Arthana
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 25),
        // Normal
        // Chance: 25.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "wolfhead", 1L),
        // Normal
        // Chance: 62.50%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 2L), "{Aspects:[{amount:1,key:\"bestia\"}]}", null),
        // Normal
        // Chance: 62.50%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"terra\"}]}", null),
        // Normal
        // Chance: Small
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(OpenBlocks.ID, "trophy", 1L), "{entity:\"Wolf\"}", null),
        // Normal
        // Chance: 40.00%
        // Please remember that these are average drops.
        getModItem(BloodArsenal.ID, "wolf_hide", 1L),
        // Normal
        // Chance: 26.66%
        // Drops only in Nether dimension
        // Drops only when killed by non player entity
        // Please remember that these are average drops.
        getModItem(ForbiddenMagic.ID, "NetherShard", 1L, 5),
        // Normal
        // Chance: 66.67%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(WitchingGadgets.ID, "item.WG_Material", 1L, 6),
        // Normal
        // Chance: 60.00%
        // Please remember that these are average drops.
        getModItem(GTPlusPlus.ID, "item.BasicMetaFood", 1L, 4),
        // Additional
        // Chance: 100.00%
        // Dropped or placed* only when killed by the Wither
        // *Placed on the ground (in place of the mob) only if it is possible
        // Please remember that these are average drops.
        getModItem(EtFuturumRequiem.ID, "wither_rose", 1L),
    };
}
