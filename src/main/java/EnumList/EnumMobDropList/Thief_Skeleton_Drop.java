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

public class Thief_Skeleton_Drop {
    ItemStack[] Mob = new ItemStack[] {
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "blockPoweredSpawner", 1L), "{eio.abstractMachine:1b,mobType:\"SpecialMobs.ThiefSkeleton\"}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemSoulVessel", 1L), "{id:\"SpecialMobs.ThiefSkeleton\",isStub:1b}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemBrokenSpawner", 1L), "{mobType:\"SpecialMobs.ThiefSkeleton\"}", null),
    };

    ItemStack[] Drop = new ItemStack[] {
        // Normal
        // Chance: 33.33%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "gold_nugget", 1L),
        // Normal
        // Chance: 100.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "bone", 1L),
        // Normal
        // Chance: 100.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "arrow", 1L),
        // Normal
        // Variable chance:
        // BASED ON REAPER ENCHANT LEVEL - AND WEAPON |
        // LEVEL | NONE | I | II | III | IV | V
        // Any/None | 0.00% | 0.10% | 0.20% | 0.30% | 0.40% | 0.50%
        // Wyvern Sword/Bow | 0.10% | 0.20% | 0.30% | 0.40% | 0.50% | 0.60%
        // Draconic Sword/Bow | 0.20% | 0.30% | 0.40% | 0.50% | 0.60% | 0.70%
        // Draconic Staff of Power | 0.30% | 0.40% | 0.50% | 0.60% | 0.70% | 0.80%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(DraconicEvolution.ID, "mobSoul", 1L), "{Name:\"SpecialMobs.ThiefSkeleton\",SkeletonType:0}", null),
        // Normal
        // Chance: 2.00%
        // Drops only when player has Vampire book
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 160),
        // Normal
        // Chance: 5.00%
        // Drops only when killed using Arthana
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "skull", 1L),
        // Normal
        // Chance: 4.00%
        // Drops only when killed using Arthana
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 66),
        // Normal
        // Chance: 75.00%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"terra\"}]}", null),
        // Normal
        // Chance: 62.50%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"exanimis\"}]}", null),
        // Normal
        // Chance: 18.75%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"humanus\"}]}", null),
        // Normal
        // Chance: 9.37%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"lucrum\"}]}", null),
        // Normal
        // Chance: 15.38%
        // Drops only when killed using Elementium Axe
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "skull", 1L),
        // Normal
        // Chance: 50.00%
        // Drops only when the mob has weakness potion effect applied (III or higher)
        // Please remember that these are average drops.
        getModItem(BloodMagic.ID, "weakBloodShard", 1L),
        // Normal
        // Chance: 100.00%
        // Drops only when killed using Skull Sword and no other skulls were dropped
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "skull", 1L, 1),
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
        // Base chance: 0.00%
        // Each level of beheading on your weapon gives additional 10%
        // If you are using a Cleaver, it gives another 20%
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "skull", 1L),
        // Normal
        // Chance: 0.50%
        // Please remember that these are average drops.
        getModItem(TinkerConstruct.ID, "heartCanister", 1L, 1),
        // Rare
        // Chance: 0.20%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_sword", 1L), "{display:{Lore:[0:\"§7§o\\\"Finders keepers\\\"\"],Name:\"§eThief's Knife\"},ench:[0:{id:21s,lvl:5s},1:{id:35s,lvl:5s},2:{id:34s,lvl:3s}]}", null),
        // Rare
        // Chance: 0.20%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L), "{display:{Lore:[0:\"§7§o\\\"Finders keepers\\\"\"],Name:\"§eThief's Bow\"},ench:[0:{id:21s,lvl:5s},1:{id:34s,lvl:3s}]}", null),
        // Rare
        // Chance: 0.20%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "fishing_rod", 1L), "{display:{Lore:[0:\"§7§o\\\"Finders keepers\\\"\"],Name:\"§eThief's Fishing Rod\"},ench:[0:{id:61s,lvl:5s},1:{id:34s,lvl:3s}]}", null),
        // Rare
        // Chance: 0.20%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_pickaxe", 1L), "{display:{Lore:[0:\"§7§o\\\"Finders keepers\\\"\"],Name:\"§eThief's Pickaxe\"},ench:[0:{id:21s,lvl:5s},1:{id:35s,lvl:5s},2:{id:34s,lvl:3s}]}", null),
        // Rare
        // Chance: 0.20%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_axe", 1L), "{display:{Lore:[0:\"§7§o\\\"Finders keepers\\\"\"],Name:\"§eThief's Axe\"},ench:[0:{id:21s,lvl:5s},1:{id:35s,lvl:5s},2:{id:34s,lvl:3s}]}", null),
        // Rare
        // Chance: 0.20%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_shovel", 1L), "{display:{Lore:[0:\"§7§o\\\"Finders keepers\\\"\"],Name:\"§eThief's Shovel\"},ench:[0:{id:21s,lvl:5s},1:{id:35s,lvl:5s},2:{id:34s,lvl:3s}]}", null),
        // Rare
        // Chance: 0.31%
        // Please remember that these are average drops.
        // 随机附魔等级 30
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "leather_helmet", 1L), "{display:{Lore:[\"§7§oGuaranteed 22% sneakier than\",\"§7§othe next leading brand!\"],Name:\"§eThief's Cap\",color:660511}}", null),
        // Rare
        // Chance: 0.31%
        // Please remember that these are average drops.
        // 随机附魔等级 30
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "leather_chestplate", 1L), "{display:{Lore:[\"§7§oGuaranteed 22% sneakier than\",\"§7§othe next leading brand!\"],Name:\"§eThief's Tunic\",color:660511}}", null),
        // Rare
        // Chance: 0.31%
        // Please remember that these are average drops.
        // 随机附魔等级 30
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "leather_leggings", 1L), "{display:{Lore:[\"§7§oGuaranteed 22% sneakier than\",\"§7§othe next leading brand!\"],Name:\"§eThief's Pants\",color:660511}}", null),
        // Rare
        // Chance: 0.31%
        // Please remember that these are average drops.
        // 随机附魔等级 30
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "leather_boots", 1L), "{display:{Lore:[\"§7§oGuaranteed 22% sneakier than\",\"§7§othe next leading brand!\"],Name:\"§eThief's Boots\",color:660511}}", null),
        // Rare
        // Chance: 0.06%
        // Please remember that these are average drops.
        // 随机附魔等级 30
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "leather_helmet", 1L), "{display:{Lore:[\"§7§oGuaranteed 22% sneakier than\",\"§7§othe next leading brand!\"],Name:\"§eThief's Cap\",color:660511}}", null),
        // Rare
        // Chance: 0.06%
        // Please remember that these are average drops.
        // 随机附魔等级 30
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "leather_chestplate", 1L), "{display:{Lore:[\"§7§oGuaranteed 22% sneakier than\",\"§7§othe next leading brand!\"],Name:\"§eThief's Tunic\",color:660511}}", null),
        // Rare
        // Chance: 0.06%
        // Please remember that these are average drops.
        // 随机附魔等级 30
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "leather_leggings", 1L), "{display:{Lore:[\"§7§oGuaranteed 22% sneakier than\",\"§7§othe next leading brand!\"],Name:\"§eThief's Pants\",color:660511}}", null),
        // Rare
        // Chance: 0.06%
        // Please remember that these are average drops.
        // 随机附魔等级 30
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "leather_boots", 1L), "{display:{Lore:[\"§7§oGuaranteed 22% sneakier than\",\"§7§othe next leading brand!\"],Name:\"§eThief's Boots\",color:660511}}", null),
        // Additional
        // Chance: 6.37%
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "bow", 1L, 25),
        getModItem(Minecraft.ID, "bow", 1L, 26),
        getModItem(Minecraft.ID, "bow", 1L, 27),
        getModItem(Minecraft.ID, "bow", 1L, 28),
        getModItem(Minecraft.ID, "bow", 1L, 29),
        getModItem(Minecraft.ID, "bow", 1L, 30),
        getModItem(Minecraft.ID, "bow", 1L, 31),
        getModItem(Minecraft.ID, "bow", 1L, 32),
        getModItem(Minecraft.ID, "bow", 1L, 33),
        getModItem(Minecraft.ID, "bow", 1L, 34),
        getModItem(Minecraft.ID, "bow", 1L, 35),
        getModItem(Minecraft.ID, "bow", 1L, 36),
        getModItem(Minecraft.ID, "bow", 1L, 37),
        getModItem(Minecraft.ID, "bow", 1L, 38),
        getModItem(Minecraft.ID, "bow", 1L, 39),
        getModItem(Minecraft.ID, "bow", 1L, 40),
        getModItem(Minecraft.ID, "bow", 1L, 41),
        getModItem(Minecraft.ID, "bow", 1L, 42),
        getModItem(Minecraft.ID, "bow", 1L, 43),
        getModItem(Minecraft.ID, "bow", 1L, 44),
        getModItem(Minecraft.ID, "bow", 1L, 45),
        getModItem(Minecraft.ID, "bow", 1L, 46),
        getModItem(Minecraft.ID, "bow", 1L, 47),
        getModItem(Minecraft.ID, "bow", 1L, 48),
        getModItem(Minecraft.ID, "bow", 1L, 49),
        getModItem(Minecraft.ID, "bow", 1L, 50),
        getModItem(Minecraft.ID, "bow", 1L, 51),
        getModItem(Minecraft.ID, "bow", 1L, 52),
        getModItem(Minecraft.ID, "bow", 1L, 53),
        getModItem(Minecraft.ID, "bow", 1L, 54),
        getModItem(Minecraft.ID, "bow", 1L, 55),
        getModItem(Minecraft.ID, "bow", 1L, 56),
        getModItem(Minecraft.ID, "bow", 1L, 57),
        getModItem(Minecraft.ID, "bow", 1L, 58),
        getModItem(Minecraft.ID, "bow", 1L, 59),
        getModItem(Minecraft.ID, "bow", 1L, 60),
        getModItem(Minecraft.ID, "bow", 1L, 61),
        getModItem(Minecraft.ID, "bow", 1L, 62),
        getModItem(Minecraft.ID, "bow", 1L, 63),
        getModItem(Minecraft.ID, "bow", 1L, 64),
        getModItem(Minecraft.ID, "bow", 1L, 65),
        getModItem(Minecraft.ID, "bow", 1L, 66),
        getModItem(Minecraft.ID, "bow", 1L, 67),
        getModItem(Minecraft.ID, "bow", 1L, 68),
        getModItem(Minecraft.ID, "bow", 1L, 69),
        getModItem(Minecraft.ID, "bow", 1L, 70),
        getModItem(Minecraft.ID, "bow", 1L, 71),
        getModItem(Minecraft.ID, "bow", 1L, 72),
        getModItem(Minecraft.ID, "bow", 1L, 73),
        getModItem(Minecraft.ID, "bow", 1L, 74),
        getModItem(Minecraft.ID, "bow", 1L, 75),
        getModItem(Minecraft.ID, "bow", 1L, 76),
        getModItem(Minecraft.ID, "bow", 1L, 77),
        getModItem(Minecraft.ID, "bow", 1L, 78),
        getModItem(Minecraft.ID, "bow", 1L, 79),
        getModItem(Minecraft.ID, "bow", 1L, 80),
        getModItem(Minecraft.ID, "bow", 1L, 81),
        getModItem(Minecraft.ID, "bow", 1L, 82),
        getModItem(Minecraft.ID, "bow", 1L, 83),
        getModItem(Minecraft.ID, "bow", 1L, 84),
        getModItem(Minecraft.ID, "bow", 1L, 85),
        getModItem(Minecraft.ID, "bow", 1L, 86),
        getModItem(Minecraft.ID, "bow", 1L, 87),
        getModItem(Minecraft.ID, "bow", 1L, 88),
        getModItem(Minecraft.ID, "bow", 1L, 89),
        getModItem(Minecraft.ID, "bow", 1L, 90),
        getModItem(Minecraft.ID, "bow", 1L, 91),
        getModItem(Minecraft.ID, "bow", 1L, 92),
        getModItem(Minecraft.ID, "bow", 1L, 93),
        getModItem(Minecraft.ID, "bow", 1L, 94),
        getModItem(Minecraft.ID, "bow", 1L, 95),
        getModItem(Minecraft.ID, "bow", 1L, 96),
        getModItem(Minecraft.ID, "bow", 1L, 97),
        getModItem(Minecraft.ID, "bow", 1L, 98),
        getModItem(Minecraft.ID, "bow", 1L, 99),
        getModItem(Minecraft.ID, "bow", 1L, 100),
        getModItem(Minecraft.ID, "bow", 1L, 101),
        getModItem(Minecraft.ID, "bow", 1L, 102),
        getModItem(Minecraft.ID, "bow", 1L, 103),
        getModItem(Minecraft.ID, "bow", 1L, 104),
        getModItem(Minecraft.ID, "bow", 1L, 105),
        getModItem(Minecraft.ID, "bow", 1L, 106),
        getModItem(Minecraft.ID, "bow", 1L, 107),
        getModItem(Minecraft.ID, "bow", 1L, 108),
        getModItem(Minecraft.ID, "bow", 1L, 109),
        getModItem(Minecraft.ID, "bow", 1L, 110),
        getModItem(Minecraft.ID, "bow", 1L, 111),
        getModItem(Minecraft.ID, "bow", 1L, 112),
        getModItem(Minecraft.ID, "bow", 1L, 113),
        getModItem(Minecraft.ID, "bow", 1L, 114),
        getModItem(Minecraft.ID, "bow", 1L, 115),
        getModItem(Minecraft.ID, "bow", 1L, 116),
        getModItem(Minecraft.ID, "bow", 1L, 117),
        getModItem(Minecraft.ID, "bow", 1L, 118),
        getModItem(Minecraft.ID, "bow", 1L, 119),
        getModItem(Minecraft.ID, "bow", 1L, 120),
        getModItem(Minecraft.ID, "bow", 1L, 121),
        getModItem(Minecraft.ID, "bow", 1L, 122),
        getModItem(Minecraft.ID, "bow", 1L, 123),
        getModItem(Minecraft.ID, "bow", 1L, 124),
        getModItem(Minecraft.ID, "bow", 1L, 125),
        getModItem(Minecraft.ID, "bow", 1L, 126),
        getModItem(Minecraft.ID, "bow", 1L, 127),
        getModItem(Minecraft.ID, "bow", 1L, 128),
        getModItem(Minecraft.ID, "bow", 1L, 129),
        getModItem(Minecraft.ID, "bow", 1L, 130),
        getModItem(Minecraft.ID, "bow", 1L, 131),
        getModItem(Minecraft.ID, "bow", 1L, 132),
        getModItem(Minecraft.ID, "bow", 1L, 133),
        getModItem(Minecraft.ID, "bow", 1L, 134),
        getModItem(Minecraft.ID, "bow", 1L, 135),
        getModItem(Minecraft.ID, "bow", 1L, 136),
        getModItem(Minecraft.ID, "bow", 1L, 137),
        getModItem(Minecraft.ID, "bow", 1L, 138),
        getModItem(Minecraft.ID, "bow", 1L, 139),
        getModItem(Minecraft.ID, "bow", 1L, 140),
        getModItem(Minecraft.ID, "bow", 1L, 141),
        getModItem(Minecraft.ID, "bow", 1L, 142),
        getModItem(Minecraft.ID, "bow", 1L, 143),
        getModItem(Minecraft.ID, "bow", 1L, 144),
        getModItem(Minecraft.ID, "bow", 1L, 145),
        getModItem(Minecraft.ID, "bow", 1L, 146),
        getModItem(Minecraft.ID, "bow", 1L, 147),
        getModItem(Minecraft.ID, "bow", 1L, 148),
        getModItem(Minecraft.ID, "bow", 1L, 149),
        getModItem(Minecraft.ID, "bow", 1L, 150),
        getModItem(Minecraft.ID, "bow", 1L, 151),
        getModItem(Minecraft.ID, "bow", 1L, 152),
        getModItem(Minecraft.ID, "bow", 1L, 153),
        getModItem(Minecraft.ID, "bow", 1L, 154),
        getModItem(Minecraft.ID, "bow", 1L, 155),
        getModItem(Minecraft.ID, "bow", 1L, 156),
        getModItem(Minecraft.ID, "bow", 1L, 157),
        getModItem(Minecraft.ID, "bow", 1L, 158),
        getModItem(Minecraft.ID, "bow", 1L, 159),
        getModItem(Minecraft.ID, "bow", 1L, 160),
        getModItem(Minecraft.ID, "bow", 1L, 161),
        getModItem(Minecraft.ID, "bow", 1L, 162),
        getModItem(Minecraft.ID, "bow", 1L, 163),
        getModItem(Minecraft.ID, "bow", 1L, 164),
        getModItem(Minecraft.ID, "bow", 1L, 165),
        getModItem(Minecraft.ID, "bow", 1L, 166),
        getModItem(Minecraft.ID, "bow", 1L, 167),
        getModItem(Minecraft.ID, "bow", 1L, 168),
        getModItem(Minecraft.ID, "bow", 1L, 169),
        getModItem(Minecraft.ID, "bow", 1L, 170),
        getModItem(Minecraft.ID, "bow", 1L, 171),
        getModItem(Minecraft.ID, "bow", 1L, 172),
        getModItem(Minecraft.ID, "bow", 1L, 173),
        getModItem(Minecraft.ID, "bow", 1L, 174),
        getModItem(Minecraft.ID, "bow", 1L, 175),
        getModItem(Minecraft.ID, "bow", 1L, 176),
        getModItem(Minecraft.ID, "bow", 1L, 177),
        getModItem(Minecraft.ID, "bow", 1L, 178),
        getModItem(Minecraft.ID, "bow", 1L, 179),
        getModItem(Minecraft.ID, "bow", 1L, 180),
        getModItem(Minecraft.ID, "bow", 1L, 181),
        getModItem(Minecraft.ID, "bow", 1L, 182),
        getModItem(Minecraft.ID, "bow", 1L, 183),
        getModItem(Minecraft.ID, "bow", 1L, 184),
        getModItem(Minecraft.ID, "bow", 1L, 185),
        getModItem(Minecraft.ID, "bow", 1L, 186),
        getModItem(Minecraft.ID, "bow", 1L, 187),
        getModItem(Minecraft.ID, "bow", 1L, 188),
        getModItem(Minecraft.ID, "bow", 1L, 189),
        getModItem(Minecraft.ID, "bow", 1L, 190),
        getModItem(Minecraft.ID, "bow", 1L, 191),
        getModItem(Minecraft.ID, "bow", 1L, 192),
        getModItem(Minecraft.ID, "bow", 1L, 193),
        getModItem(Minecraft.ID, "bow", 1L, 194),
        getModItem(Minecraft.ID, "bow", 1L, 195),
        getModItem(Minecraft.ID, "bow", 1L, 196),
        getModItem(Minecraft.ID, "bow", 1L, 197),
        getModItem(Minecraft.ID, "bow", 1L, 198),
        getModItem(Minecraft.ID, "bow", 1L, 199),
        getModItem(Minecraft.ID, "bow", 1L, 200),
        getModItem(Minecraft.ID, "bow", 1L, 201),
        getModItem(Minecraft.ID, "bow", 1L, 202),
        getModItem(Minecraft.ID, "bow", 1L, 203),
        getModItem(Minecraft.ID, "bow", 1L, 204),
        getModItem(Minecraft.ID, "bow", 1L, 205),
        getModItem(Minecraft.ID, "bow", 1L, 206),
        getModItem(Minecraft.ID, "bow", 1L, 207),
        getModItem(Minecraft.ID, "bow", 1L, 208),
        getModItem(Minecraft.ID, "bow", 1L, 209),
        getModItem(Minecraft.ID, "bow", 1L, 210),
        getModItem(Minecraft.ID, "bow", 1L, 211),
        getModItem(Minecraft.ID, "bow", 1L, 212),
        getModItem(Minecraft.ID, "bow", 1L, 213),
        getModItem(Minecraft.ID, "bow", 1L, 214),
        getModItem(Minecraft.ID, "bow", 1L, 215),
        getModItem(Minecraft.ID, "bow", 1L, 216),
        getModItem(Minecraft.ID, "bow", 1L, 217),
        getModItem(Minecraft.ID, "bow", 1L, 218),
        getModItem(Minecraft.ID, "bow", 1L, 219),
        getModItem(Minecraft.ID, "bow", 1L, 220),
        getModItem(Minecraft.ID, "bow", 1L, 221),
        getModItem(Minecraft.ID, "bow", 1L, 222),
        getModItem(Minecraft.ID, "bow", 1L, 223),
        getModItem(Minecraft.ID, "bow", 1L, 224),
        getModItem(Minecraft.ID, "bow", 1L, 225),
        getModItem(Minecraft.ID, "bow", 1L, 226),
        getModItem(Minecraft.ID, "bow", 1L, 227),
        getModItem(Minecraft.ID, "bow", 1L, 228),
        getModItem(Minecraft.ID, "bow", 1L, 229),
        getModItem(Minecraft.ID, "bow", 1L, 230),
        getModItem(Minecraft.ID, "bow", 1L, 231),
        getModItem(Minecraft.ID, "bow", 1L, 232),
        getModItem(Minecraft.ID, "bow", 1L, 233),
        getModItem(Minecraft.ID, "bow", 1L, 234),
        getModItem(Minecraft.ID, "bow", 1L, 235),
        getModItem(Minecraft.ID, "bow", 1L, 236),
        getModItem(Minecraft.ID, "bow", 1L, 237),
        getModItem(Minecraft.ID, "bow", 1L, 238),
        getModItem(Minecraft.ID, "bow", 1L, 239),
        getModItem(Minecraft.ID, "bow", 1L, 240),
        getModItem(Minecraft.ID, "bow", 1L, 241),
        getModItem(Minecraft.ID, "bow", 1L, 242),
        getModItem(Minecraft.ID, "bow", 1L, 243),
        getModItem(Minecraft.ID, "bow", 1L, 244),
        getModItem(Minecraft.ID, "bow", 1L, 245),
        getModItem(Minecraft.ID, "bow", 1L, 246),
        getModItem(Minecraft.ID, "bow", 1L, 247),
        getModItem(Minecraft.ID, "bow", 1L, 248),
        getModItem(Minecraft.ID, "bow", 1L, 249),
        getModItem(Minecraft.ID, "bow", 1L, 250),
        getModItem(Minecraft.ID, "bow", 1L, 251),
        getModItem(Minecraft.ID, "bow", 1L, 252),
        getModItem(Minecraft.ID, "bow", 1L, 253),
        getModItem(Minecraft.ID, "bow", 1L, 254),
        getModItem(Minecraft.ID, "bow", 1L, 255),
        getModItem(Minecraft.ID, "bow", 1L, 256),
        getModItem(Minecraft.ID, "bow", 1L, 257),
        getModItem(Minecraft.ID, "bow", 1L, 258),
        getModItem(Minecraft.ID, "bow", 1L, 259),
        getModItem(Minecraft.ID, "bow", 1L, 260),
        getModItem(Minecraft.ID, "bow", 1L, 261),
        getModItem(Minecraft.ID, "bow", 1L, 262),
        getModItem(Minecraft.ID, "bow", 1L, 263),
        getModItem(Minecraft.ID, "bow", 1L, 264),
        getModItem(Minecraft.ID, "bow", 1L, 265),
        getModItem(Minecraft.ID, "bow", 1L, 266),
        getModItem(Minecraft.ID, "bow", 1L, 267),
        getModItem(Minecraft.ID, "bow", 1L, 268),
        getModItem(Minecraft.ID, "bow", 1L, 269),
        getModItem(Minecraft.ID, "bow", 1L, 270),
        getModItem(Minecraft.ID, "bow", 1L, 271),
        getModItem(Minecraft.ID, "bow", 1L, 272),
        getModItem(Minecraft.ID, "bow", 1L, 273),
        getModItem(Minecraft.ID, "bow", 1L, 274),
        getModItem(Minecraft.ID, "bow", 1L, 275),
        getModItem(Minecraft.ID, "bow", 1L, 276),
        getModItem(Minecraft.ID, "bow", 1L, 277),
        getModItem(Minecraft.ID, "bow", 1L, 278),
        getModItem(Minecraft.ID, "bow", 1L, 279),
        getModItem(Minecraft.ID, "bow", 1L, 280),
        getModItem(Minecraft.ID, "bow", 1L, 281),
        getModItem(Minecraft.ID, "bow", 1L, 282),
        getModItem(Minecraft.ID, "bow", 1L, 283),
        getModItem(Minecraft.ID, "bow", 1L, 284),
        getModItem(Minecraft.ID, "bow", 1L, 285),
        getModItem(Minecraft.ID, "bow", 1L, 286),
        getModItem(Minecraft.ID, "bow", 1L, 287),
        getModItem(Minecraft.ID, "bow", 1L, 288),
        getModItem(Minecraft.ID, "bow", 1L, 289),
        getModItem(Minecraft.ID, "bow", 1L, 290),
        getModItem(Minecraft.ID, "bow", 1L, 291),
        getModItem(Minecraft.ID, "bow", 1L, 292),
        getModItem(Minecraft.ID, "bow", 1L, 293),
        getModItem(Minecraft.ID, "bow", 1L, 294),
        getModItem(Minecraft.ID, "bow", 1L, 295),
        getModItem(Minecraft.ID, "bow", 1L, 296),
        getModItem(Minecraft.ID, "bow", 1L, 297),
        getModItem(Minecraft.ID, "bow", 1L, 298),
        getModItem(Minecraft.ID, "bow", 1L, 299),
        getModItem(Minecraft.ID, "bow", 1L, 300),
        getModItem(Minecraft.ID, "bow", 1L, 301),
        getModItem(Minecraft.ID, "bow", 1L, 302),
        getModItem(Minecraft.ID, "bow", 1L, 303),
        getModItem(Minecraft.ID, "bow", 1L, 304),
        getModItem(Minecraft.ID, "bow", 1L, 305),
        getModItem(Minecraft.ID, "bow", 1L, 306),
        getModItem(Minecraft.ID, "bow", 1L, 307),
        getModItem(Minecraft.ID, "bow", 1L, 308),
        getModItem(Minecraft.ID, "bow", 1L, 309),
        getModItem(Minecraft.ID, "bow", 1L, 310),
        getModItem(Minecraft.ID, "bow", 1L, 311),
        getModItem(Minecraft.ID, "bow", 1L, 312),
        getModItem(Minecraft.ID, "bow", 1L, 313),
        getModItem(Minecraft.ID, "bow", 1L, 314),
        getModItem(Minecraft.ID, "bow", 1L, 315),
        getModItem(Minecraft.ID, "bow", 1L, 316),
        getModItem(Minecraft.ID, "bow", 1L, 317),
        getModItem(Minecraft.ID, "bow", 1L, 318),
        getModItem(Minecraft.ID, "bow", 1L, 319),
        getModItem(Minecraft.ID, "bow", 1L, 320),
        getModItem(Minecraft.ID, "bow", 1L, 321),
        getModItem(Minecraft.ID, "bow", 1L, 322),
        getModItem(Minecraft.ID, "bow", 1L, 323),
        getModItem(Minecraft.ID, "bow", 1L, 324),
        getModItem(Minecraft.ID, "bow", 1L, 325),
        getModItem(Minecraft.ID, "bow", 1L, 326),
        getModItem(Minecraft.ID, "bow", 1L, 327),
        getModItem(Minecraft.ID, "bow", 1L, 328),
        getModItem(Minecraft.ID, "bow", 1L, 329),
        getModItem(Minecraft.ID, "bow", 1L, 330),
        getModItem(Minecraft.ID, "bow", 1L, 331),
        getModItem(Minecraft.ID, "bow", 1L, 332),
        getModItem(Minecraft.ID, "bow", 1L, 333),
        getModItem(Minecraft.ID, "bow", 1L, 334),
        getModItem(Minecraft.ID, "bow", 1L, 335),
        getModItem(Minecraft.ID, "bow", 1L, 336),
        getModItem(Minecraft.ID, "bow", 1L, 337),
        getModItem(Minecraft.ID, "bow", 1L, 338),
        getModItem(Minecraft.ID, "bow", 1L, 339),
        getModItem(Minecraft.ID, "bow", 1L, 340),
        getModItem(Minecraft.ID, "bow", 1L, 341),
        getModItem(Minecraft.ID, "bow", 1L, 342),
        getModItem(Minecraft.ID, "bow", 1L, 343),
        getModItem(Minecraft.ID, "bow", 1L, 344),
        getModItem(Minecraft.ID, "bow", 1L, 345),
        getModItem(Minecraft.ID, "bow", 1L, 346),
        getModItem(Minecraft.ID, "bow", 1L, 347),
        getModItem(Minecraft.ID, "bow", 1L, 348),
        getModItem(Minecraft.ID, "bow", 1L, 349),
        getModItem(Minecraft.ID, "bow", 1L, 350),
        getModItem(Minecraft.ID, "bow", 1L, 351),
        getModItem(Minecraft.ID, "bow", 1L, 352),
        getModItem(Minecraft.ID, "bow", 1L, 353),
        getModItem(Minecraft.ID, "bow", 1L, 354),
        getModItem(Minecraft.ID, "bow", 1L, 355),
        getModItem(Minecraft.ID, "bow", 1L, 356),
        getModItem(Minecraft.ID, "bow", 1L, 357),
        getModItem(Minecraft.ID, "bow", 1L, 358),
        getModItem(Minecraft.ID, "bow", 1L, 359),
        // Additional
        // Chance: 2.12%
        // Please remember that these are average drops.
        // 随机附魔等级 14
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 25), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 26), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 27), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 28), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 29), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 30), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 31), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 32), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 33), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 34), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 35), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 36), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 37), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 38), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 39), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 40), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 41), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 42), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 43), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 44), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 45), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 46), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 47), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 48), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 49), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 50), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 51), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 52), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 53), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 54), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 55), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 56), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 57), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 58), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 59), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 60), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 61), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 62), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 63), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 64), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 65), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 66), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 67), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 68), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 69), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 70), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 71), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 72), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 73), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 74), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 75), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 76), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 77), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 78), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 79), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 80), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 81), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 82), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 83), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 84), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 85), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 86), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 87), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 88), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 89), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 90), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 91), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 92), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 93), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 94), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 95), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 96), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 97), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 98), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 99), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 100), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 101), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 102), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 103), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 104), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 105), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 106), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 107), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 108), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 109), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 110), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 111), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 112), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 113), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 114), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 115), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 116), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 117), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 118), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 119), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 120), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 121), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 122), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 123), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 124), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 125), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 126), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 127), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 128), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 129), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 130), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 131), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 132), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 133), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 134), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 135), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 136), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 137), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 138), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 139), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 140), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 141), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 142), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 143), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 144), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 145), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 146), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 147), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 148), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 149), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 150), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 151), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 152), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 153), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 154), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 155), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 156), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 157), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 158), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 159), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 160), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 161), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 162), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 163), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 164), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 165), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 166), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 167), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 168), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 169), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 170), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 171), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 172), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 173), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 174), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 175), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 176), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 177), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 178), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 179), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 180), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 181), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 182), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 183), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 184), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 185), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 186), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 187), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 188), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 189), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 190), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 191), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 192), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 193), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 194), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 195), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 196), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 197), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 198), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 199), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 200), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 201), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 202), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 203), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 204), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 205), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 206), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 207), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 208), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 209), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 210), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 211), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 212), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 213), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 214), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 215), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 216), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 217), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 218), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 219), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 220), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 221), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 222), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 223), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 224), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 225), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 226), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 227), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 228), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 229), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 230), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 231), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 232), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 233), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 234), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 235), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 236), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 237), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 238), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 239), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 240), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 241), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 242), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 243), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 244), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 245), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 246), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 247), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 248), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 249), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 250), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 251), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 252), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 253), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 254), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 255), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 256), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 257), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 258), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 259), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 260), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 261), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 262), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 263), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 264), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 265), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 266), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 267), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 268), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 269), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 270), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 271), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 272), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 273), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 274), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 275), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 276), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 277), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 278), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 279), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 280), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 281), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 282), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 283), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 284), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 285), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 286), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 287), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 288), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 289), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 290), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 291), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 292), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 293), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 294), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 295), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 296), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 297), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 298), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 299), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 300), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 301), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 302), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 303), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 304), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 305), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 306), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 307), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 308), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 309), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 310), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 311), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 312), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 313), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 314), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 315), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 316), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 317), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 318), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 319), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 320), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 321), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 322), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 323), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 324), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 325), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 326), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 327), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 328), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 329), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 330), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 331), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 332), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 333), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 334), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 335), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 336), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 337), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 338), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 339), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 340), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 341), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 342), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 343), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 344), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 345), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 346), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 347), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 348), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 349), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 350), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 351), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 352), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 353), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 354), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 355), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 356), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 357), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 358), "{}", null),
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "bow", 1L, 359), "{}", null),
        // Additional
        // Chance: 100.00%
        // Dropped or placed* only when killed by the Wither
        // *Placed on the ground (in place of the mob) only if it is possible
        // Please remember that these are average drops.
        getModItem(EtFuturumRequiem.ID, "wither_rose", 1L),
    };
}
