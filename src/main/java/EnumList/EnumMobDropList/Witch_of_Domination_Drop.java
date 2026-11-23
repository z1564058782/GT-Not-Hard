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

public class Witch_of_Domination_Drop {
    ItemStack[] Mob = new ItemStack[] {
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "blockPoweredSpawner", 1L), "{eio.abstractMachine:1b,mobType:\"SpecialMobs.DominationWitch\"}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemSoulVessel", 1L), "{id:\"SpecialMobs.DominationWitch\",isStub:1b}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemBrokenSpawner", 1L), "{mobType:\"SpecialMobs.DominationWitch\"}", null),
    };

    ItemStack[] Drop = new ItemStack[] {
        // Normal
        // Chance: 25.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "glowstone_dust", 1L),
        // Normal
        // Chance: 25.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "sugar", 1L),
        // Normal
        // Chance: 25.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "redstone", 1L),
        // Normal
        // Chance: 25.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "spider_eye", 1L),
        // Normal
        // Chance: 25.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "glass_bottle", 1L),
        // Normal
        // Chance: 25.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "gunpowder", 1L),
        // Normal
        // Chance: 50.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "stick", 1L),
        // Normal
        // Chance: 100.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "experience_bottle", 1L),
        // Normal
        // Variable chance:
        // BASED ON REAPER ENCHANT LEVEL - AND WEAPON |
        // LEVEL | NONE | I | II | III | IV | V
        // Any/None | 0.00% | 0.10% | 0.20% | 0.30% | 0.40% | 0.50%
        // Wyvern Sword/Bow | 0.10% | 0.20% | 0.30% | 0.40% | 0.50% | 0.60%
        // Draconic Sword/Bow | 0.20% | 0.30% | 0.40% | 0.50% | 0.60% | 0.70%
        // Draconic Staff of Power | 0.30% | 0.40% | 0.50% | 0.60% | 0.70% | 0.80%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(DraconicEvolution.ID, "mobSoul", 1L), "{Name:\"SpecialMobs.DominationWitch\"}", null),
        // Normal
        // Chance: 33.00%
        // or 50.00% when killed using Arthana
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "witchhand", 1L),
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
        // Rare
        // Chance: 0.16%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:1s}]}", null),
        // Rare
        // Chance: 0.66%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 46), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:1s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 47), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:1s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 48), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:1s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 49), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:1s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 50), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:1s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 51), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:1s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 52), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:1s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 53), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:1s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 54), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:1s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 55), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:1s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 56), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:1s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 57), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:1s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 58), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:1s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 59), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:1s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 60), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:1s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 61), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:1s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 62), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:1s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 63), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:1s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 64), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:1s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 65), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:1s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 66), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:1s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 67), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:1s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 68), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:1s}]}", null),
        // Rare
        // Chance: 0.16%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:2s}]}", null),
        // Rare
        // Chance: 0.66%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 46), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:2s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 47), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:2s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 48), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:2s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 49), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:2s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 50), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:2s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 51), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:2s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 52), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:2s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 53), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:2s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 54), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:2s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 55), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:2s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 56), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:2s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 57), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:2s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 58), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:2s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 59), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:2s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 60), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:2s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 61), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:2s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 62), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:2s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 63), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:2s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 64), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:2s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 65), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:2s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 66), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:2s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 67), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:2s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 68), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:2s}]}", null),
        // Rare
        // Chance: 0.16%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:3s}]}", null),
        // Rare
        // Chance: 0.66%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 46), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:3s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 47), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:3s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 48), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:3s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 49), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:3s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 50), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:3s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 51), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:3s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 52), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:3s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 53), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:3s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 54), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:3s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 55), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:3s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 56), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:3s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 57), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:3s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 58), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:3s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 59), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:3s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 60), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:3s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 61), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:3s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 62), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:3s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 63), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:3s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 64), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:3s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 65), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:3s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 66), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:3s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 67), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:3s}]}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_helmet", 1L, 68), "{SM|MindProtect:1b,display:{Lore:[\"§7Protects against\",\"§7domination witches\"],Name:\"§dHelmet of Mind Protection\"},ench:[{id:34s,lvl:3s}]}", null),
        // Additional
        // Chance: 100.00%
        // Dropped or placed* only when killed by the Wither
        // *Placed on the ground (in place of the mob) only if it is possible
        // Please remember that these are average drops.
        getModItem(EtFuturumRequiem.ID, "wither_rose", 1L),
    };
}
