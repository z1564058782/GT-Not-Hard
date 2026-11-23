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

public class Fallen_Knight_Drop {
    // Biome: Brushland
    // Biome: Chaparral
    // Biome: Dense Forest
    // Biome: Desert M
    // Biome: Dry River
    // Biome: Eucalyptus Forest
    // Biome: Flower Field
    // Biome: Garden
    // Biome: Grassland
    // Biome: Grove
    // Biome: Heathland
    // Biome: Hot Forest
    // Biome: Hot Plains
    // Biome: Land of Lakes
    // Biome: Lavender Fields
    // Biome: Lush River
    // Biome: Meadow
    // Biome: Meadow Forest
    // Biome: Mesa (Bryce)
    // Biome: Mesa Plateau M
    // Biome: Oasis
    // Biome: Orchard
    // Biome: Origin Valley
    // Biome: Outback
    // Biome: Plains
    // Biome: Plains (RWG)
    // Biome: Polar Chasm
    // Biome: Prairie
    // Biome: Savanna
    // Biome: Savanna Plateau
    // Biome: Scrubland
    // Biome: Seasonal Forest Clearing
    // Biome: Shrubland
    // Biome: Spectral Garden
    // Biome: Steppe
    // Biome: Storage Cell
    // Biome: Sunflower Plains
    // Biome: Temperate Forest
    // Biome: Thicket
    // Biome: Twilight Clearing
    // Biome: Xeric Shrubland
    // Biome: space
    ItemStack[] Mob = new ItemStack[] {
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "blockPoweredSpawner", 1L), "{eio.abstractMachine:1b,mobType:\"enderzoo.FallenKnight\"}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemSoulVessel", 1L), "{id:\"enderzoo.FallenKnight\",isStub:1b}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemBrokenSpawner", 1L), "{mobType:\"enderzoo.FallenKnight\"}", null),
        getModItem(Minecraft.ID, "spawn_egg", 1L, 7),
        getModItem(Minecraft.ID, "mob_spawner", 1L, 7),
    };

    ItemStack[] Drop = new ItemStack[] {
        // Normal
        // Chance: 50.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "bone", 1L),
        // Normal
        // Chance: 50.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "rotten_flesh", 1L),
        // Normal
        // Variable chance:
        // BASED ON REAPER ENCHANT LEVEL - AND WEAPON |
        // LEVEL | NONE | I | II | III | IV | V
        // Any/None | 0.00% | 0.10% | 0.20% | 0.30% | 0.40% | 0.50%
        // Wyvern Sword/Bow | 0.10% | 0.20% | 0.30% | 0.40% | 0.50% | 0.60%
        // Draconic Sword/Bow | 0.20% | 0.30% | 0.40% | 0.50% | 0.60% | 0.70%
        // Draconic Staff of Power | 0.30% | 0.40% | 0.50% | 0.60% | 0.70% | 0.80%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(DraconicEvolution.ID, "mobSoul", 1L), "{Name:\"enderzoo.FallenKnight\",SkeletonType:0}", null),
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
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"tutamen\"}]}", null),
        // Normal
        // Chance: 50.00%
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
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"custom5\"}]}", null),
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
        // Additional
        // Chance: 0.68%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "leather_boots", 1L), "{display:{color:0}}", null),
        // Additional
        // Chance: 0.68%
        // Please remember that these are average drops.
        // 随机附魔等级 14
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "leather_boots", 1L), "{display:{color:0}}", null),
        // Additional
        // Chance: 2.83%
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "chainmail_boots", 1L),
        // Additional
        // Chance: 2.83%
        // Please remember that these are average drops.
        // 随机附魔等级 14
        getModItem(Minecraft.ID, "chainmail_boots", 1L),
        // Additional
        // Chance: 0.30%
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "iron_boots", 1L),
        // Additional
        // Chance: 0.30%
        // Please remember that these are average drops.
        // 随机附魔等级 14
        getModItem(Minecraft.ID, "iron_boots", 1L),
        // Additional
        // Chance: 0.68%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "leather_leggings", 1L), "{display:{color:0}}", null),
        // Additional
        // Chance: 0.68%
        // Please remember that these are average drops.
        // 随机附魔等级 14
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "leather_leggings", 1L), "{display:{color:0}}", null),
        // Additional
        // Chance: 2.83%
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "chainmail_leggings", 1L),
        // Additional
        // Chance: 2.83%
        // Please remember that these are average drops.
        // 随机附魔等级 14
        getModItem(Minecraft.ID, "chainmail_leggings", 1L),
        // Additional
        // Chance: 0.30%
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "iron_leggings", 1L),
        // Additional
        // Chance: 0.30%
        // Please remember that these are average drops.
        // 随机附魔等级 14
        getModItem(Minecraft.ID, "iron_leggings", 1L),
        // Additional
        // Chance: 0.68%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "leather_chestplate", 1L), "{display:{color:0}}", null),
        // Additional
        // Chance: 0.68%
        // Please remember that these are average drops.
        // 随机附魔等级 14
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "leather_chestplate", 1L), "{display:{color:0}}", null),
        // Additional
        // Chance: 2.83%
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "chainmail_chestplate", 1L),
        // Additional
        // Chance: 2.83%
        // Please remember that these are average drops.
        // 随机附魔等级 14
        getModItem(Minecraft.ID, "chainmail_chestplate", 1L),
        // Additional
        // Chance: 0.30%
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "iron_chestplate", 1L),
        // Additional
        // Chance: 0.30%
        // Please remember that these are average drops.
        // 随机附魔等级 14
        getModItem(Minecraft.ID, "iron_chestplate", 1L),
        // Additional
        // Chance: 0.68%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "leather_helmet", 1L), "{display:{color:0}}", null),
        // Additional
        // Chance: 0.68%
        // Please remember that these are average drops.
        // 随机附魔等级 14
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "leather_helmet", 1L), "{display:{color:0}}", null),
        // Additional
        // Chance: 2.83%
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "chainmail_helmet", 1L),
        // Additional
        // Chance: 2.83%
        // Please remember that these are average drops.
        // 随机附魔等级 14
        getModItem(Minecraft.ID, "chainmail_helmet", 1L),
        // Additional
        // Chance: 0.30%
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "iron_helmet", 1L),
        // Additional
        // Chance: 0.30%
        // Please remember that these are average drops.
        // 随机附魔等级 14
        getModItem(Minecraft.ID, "iron_helmet", 1L),
        // Additional
        // Chance: 0.86%
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "wooden_sword", 1L),
        // Additional
        // Chance: 0.28%
        // Please remember that these are average drops.
        // 随机附魔等级 14
        getModItem(Minecraft.ID, "wooden_sword", 1L),
        // Additional
        // Chance: 2.00%
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "stone_sword", 1L),
        // Additional
        // Chance: 0.66%
        // Please remember that these are average drops.
        // 随机附魔等级 14
        getModItem(Minecraft.ID, "stone_sword", 1L),
        // Additional
        // Chance: 1.91%
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "iron_sword", 1L),
        // Additional
        // Chance: 0.63%
        // Please remember that these are average drops.
        // 随机附魔等级 14
        getModItem(Minecraft.ID, "iron_sword", 1L),
        // Additional
        // Chance: 1.59%
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "bow", 1L),
        // Additional
        // Chance: 0.53%
        // Please remember that these are average drops.
        // 随机附魔等级 14
        getModItem(Minecraft.ID, "bow", 1L),
        // Additional
        // Chance: 100.00%
        // Dropped or placed* only when killed by the Wither
        // *Placed on the ground (in place of the mob) only if it is possible
        // Please remember that these are average drops.
        getModItem(EtFuturumRequiem.ID, "wither_rose", 1L),
    };
}
