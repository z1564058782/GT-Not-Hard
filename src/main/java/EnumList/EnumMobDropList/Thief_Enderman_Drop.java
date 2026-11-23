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
import static gregtech.api.enums.Mods.ThaumicTinkerer;
import static gregtech.api.enums.Mods.TinkerConstruct;
import static gregtech.api.enums.Mods.Witchery;
import static gregtech.api.util.GTModHandler.getModItem;

public class Thief_Enderman_Drop {
    ItemStack[] Mob = new ItemStack[] {
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "blockPoweredSpawner", 1L), "{eio.abstractMachine:1b,mobType:\"SpecialMobs.ThiefEnderman\"}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemSoulVessel", 1L), "{id:\"SpecialMobs.ThiefEnderman\",isStub:1b}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemBrokenSpawner", 1L), "{mobType:\"SpecialMobs.ThiefEnderman\"}", null),
    };

    ItemStack[] Drop = new ItemStack[] {
        // Normal
        // Chance: 75.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "ender_pearl", 2L),
        // Normal
        // Variable chance:
        // BASED ON REAPER ENCHANT LEVEL - AND WEAPON |
        // LEVEL | NONE | I | II | III | IV | V
        // Any/None | 0.00% | 0.10% | 0.20% | 0.30% | 0.40% | 0.50%
        // Wyvern Sword/Bow | 0.10% | 0.20% | 0.30% | 0.40% | 0.50% | 0.60%
        // Draconic Sword/Bow | 0.20% | 0.30% | 0.40% | 0.50% | 0.60% | 0.70%
        // Draconic Staff of Power | 0.30% | 0.40% | 0.50% | 0.60% | 0.70% | 0.80%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(DraconicEvolution.ID, "mobSoul", 1L), "{Name:\"SpecialMobs.ThiefEnderman\"}", null),
        // Normal
        // Chance: 9.00%
        // Drops only when player has Vampire book
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 160),
        // Normal
        // Chance: 100.00%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"iter\"}]}", null),
        // Normal
        // Chance: 37.50%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"lucrum\"}]}", null),
        // Normal
        // Chance: 37.50%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"alienis\"}]}", null),
        // Normal
        // Chance: 12.50%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"aer\"}]}", null),
        // Normal
        // Chance: 50.00%
        // Drops only when the mob has weakness potion effect applied (III or higher)
        // Please remember that these are average drops.
        getModItem(BloodMagic.ID, "weakBloodShard", 1L),
        // Normal
        // Chance: 3.12%
        // Drops only in The End dimension
        // Please remember that these are average drops.
        getModItem(ThaumicTinkerer.ID, "kamiResource", 1L, 7),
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
        // Rare
        // Chance: 0.62%
        // Please remember that these are average drops.
        // 随机附魔等级 30
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "leather_helmet", 1L), "{display:{Lore:[\"§7§oSeems to distort reality\",\"§7§o... or something\"],Name:\"§dEnder Helmet\",color:0}}", null),
        // Rare
        // Chance: 0.62%
        // Please remember that these are average drops.
        // 随机附魔等级 30
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "leather_chestplate", 1L), "{display:{Lore:[\"§7§oSeems to distort reality\",\"§7§o... or something\"],Name:\"§dEnder Chestplate\",color:0}}", null),
        // Rare
        // Chance: 0.62%
        // Please remember that these are average drops.
        // 随机附魔等级 30
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "leather_leggings", 1L), "{display:{Lore:[\"§7§oSeems to distort reality\",\"§7§o... or something\"],Name:\"§dEnder Leggings\",color:0}}", null),
        // Rare
        // Chance: 0.62%
        // Please remember that these are average drops.
        // 随机附魔等级 30
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "leather_boots", 1L), "{display:{Lore:[\"§7§oSeems to distort reality\",\"§7§o... or something\"],Name:\"§dEnder Boots\",color:0}}", null),
        // Rare
        // Chance: 0.12%
        // Please remember that these are average drops.
        // 随机附魔等级 30
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "leather_helmet", 1L), "{display:{Lore:[\"§7§oSeems to distort reality\",\"§7§o... or something\"],Name:\"§dEnder Helmet\",color:0}}", null),
        // Rare
        // Chance: 0.12%
        // Please remember that these are average drops.
        // 随机附魔等级 30
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "leather_chestplate", 1L), "{display:{Lore:[\"§7§oSeems to distort reality\",\"§7§o... or something\"],Name:\"§dEnder Chestplate\",color:0}}", null),
        // Rare
        // Chance: 0.12%
        // Please remember that these are average drops.
        // 随机附魔等级 30
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "leather_leggings", 1L), "{display:{Lore:[\"§7§oSeems to distort reality\",\"§7§o... or something\"],Name:\"§dEnder Leggings\",color:0}}", null),
        // Rare
        // Chance: 0.12%
        // Please remember that these are average drops.
        // 随机附魔等级 30
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "leather_boots", 1L), "{display:{Lore:[\"§7§oSeems to distort reality\",\"§7§o... or something\"],Name:\"§dEnder Boots\",color:0}}", null),
        // Additional
        // Chance: 100.00%
        // Dropped or placed* only when killed by the Wither
        // *Placed on the ground (in place of the mob) only if it is possible
        // Please remember that these are average drops.
        getModItem(EtFuturumRequiem.ID, "wither_rose", 1L),
    };
}
