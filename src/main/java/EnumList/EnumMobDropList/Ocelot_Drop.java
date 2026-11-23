package EnumList.EnumMobDropList;

import net.minecraft.item.ItemStack;
import util.ItemUtils;

import static gregtech.api.enums.Mods.DraconicEvolution;
import static gregtech.api.enums.Mods.EnderIO;
import static gregtech.api.enums.Mods.EtFuturumRequiem;
import static gregtech.api.enums.Mods.ForbiddenMagic;
import static gregtech.api.enums.Mods.GTPlusPlus;
import static gregtech.api.enums.Mods.Minecraft;
import static gregtech.api.enums.Mods.OpenBlocks;
import static gregtech.api.enums.Mods.Thaumcraft;
import static gregtech.api.util.GTModHandler.getModItem;

public class Ocelot_Drop {
    // Biome: High Rainforest
    // Biome: Jungle
    // Biome: Jungle (RWG)
    // Biome: Jungle Canyon
    // Biome: Jungle Hills
    // Biome: Jungle M
    // Biome: Jungle Mesa
    // Biome: JungleHills
    // Biome: Rainforest
    // Biome: Redwood Jungle
    // Biome: Tropical Rainforest
    // Biome: Wet Ocean
    // Biome: Wet River
    ItemStack[] Mob = new ItemStack[] {
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "blockPoweredSpawner", 1L), "{eio.abstractMachine:1b,mobType:\"Ozelot\"}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemSoulVessel", 1L), "{id:\"Ozelot\",isStub:1b}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemBrokenSpawner", 1L), "{mobType:\"Ozelot\"}", null),
        getModItem(Minecraft.ID, "spawn_egg", 1L, 98),
        getModItem(Minecraft.ID, "mob_spawner", 1L, 98),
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
        ItemUtils.getItemStack(getModItem(DraconicEvolution.ID, "mobSoul", 1L), "{Name:\"Ozelot\"}", null),
        // Normal
        // Chance: 62.50%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 2L), "{Aspects:[{amount:1,key:\"bestia\"}]}", null),
        // Normal
        // Chance: 62.50%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"perditio\"}]}", null),
        // Normal
        // Chance: 31.25%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"desidia\"}]}", null),
        // Normal
        // Chance: Small
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(OpenBlocks.ID, "trophy", 1L), "{entity:\"Ozelot\"}", null),
        // Normal
        // Chance: 26.66%
        // Drops only in Nether dimension
        // Drops only when killed by non player entity
        // Please remember that these are average drops.
        getModItem(ForbiddenMagic.ID, "NetherShard", 1L, 5),
        // Normal
        // Chance: 60.00%
        // Please remember that these are average drops.
        getModItem(GTPlusPlus.ID, "item.BasicMetaFood", 1L, 6),
        // Additional
        // Chance: 100.00%
        // Dropped or placed* only when killed by the Wither
        // *Placed on the ground (in place of the mob) only if it is possible
        // Please remember that these are average drops.
        getModItem(EtFuturumRequiem.ID, "wither_rose", 1L),
    };
}
