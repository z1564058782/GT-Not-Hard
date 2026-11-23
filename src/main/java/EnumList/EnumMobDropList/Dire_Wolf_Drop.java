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

public class Dire_Wolf_Drop {
    // Biome: Alps
    // Biome: Alps Forest
    // Biome: Arctic
    // Biome: Cold Beach
    // Biome: Cold Taiga
    // Biome: Cold Taiga Hills
    // Biome: Cold Taiga M
    // Biome: Frost Forest
    // Biome: FrozenOcean
    // Biome: FrozenRiver
    // Biome: Glacier
    // Biome: Ice Mountains
    // Biome: Ice Ocean
    // Biome: Ice Plains
    // Biome: Ice Plains Spikes
    // Biome: Ice River
    // Biome: Snow Desert
    // Biome: Snow Forest
    // Biome: Snowy Coniferous Forest
    // Biome: Snowy Forest
    // Biome: Twilight Glacier
    ItemStack[] Mob = new ItemStack[] {
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "blockPoweredSpawner", 1L), "{eio.abstractMachine:1b,mobType:\"enderzoo.DireWolf\"}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemSoulVessel", 1L), "{id:\"enderzoo.DireWolf\",isStub:1b}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemBrokenSpawner", 1L), "{mobType:\"enderzoo.DireWolf\"}", null),
        getModItem(Minecraft.ID, "spawn_egg", 1L, 26),
        getModItem(Minecraft.ID, "mob_spawner", 1L, 26),
    };

    ItemStack[] Drop = new ItemStack[] {
        // Normal
        // Chance: 33.33%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "bone", 1L),
        // Normal
        // Variable chance:
        // BASED ON REAPER ENCHANT LEVEL - AND WEAPON |
        // LEVEL | NONE | I | II | III | IV | V
        // Any/None | 0.00% | 0.10% | 0.20% | 0.30% | 0.40% | 0.50%
        // Wyvern Sword/Bow | 0.10% | 0.20% | 0.30% | 0.40% | 0.50% | 0.60%
        // Draconic Sword/Bow | 0.20% | 0.30% | 0.40% | 0.50% | 0.60% | 0.70%
        // Draconic Staff of Power | 0.30% | 0.40% | 0.50% | 0.60% | 0.70% | 0.80%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(DraconicEvolution.ID, "mobSoul", 1L), "{Name:\"enderzoo.DireWolf\"}", null),
        // Normal
        // Chance: 33.00%
        // or 75.00% when killed using Arthana
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 25),
        // Normal
        // Chance: 25.00%
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 25),
        // Normal
        // Chance: 62.50%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 2L), "{Aspects:[{amount:1,key:\"terra\"}]}", null),
        // Normal
        // Chance: 37.50%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"ira\"}]}", null),
        // Normal
        // Chance: 31.25%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"bestia\"}]}", null),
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
        // Chance: 0.14%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "name_tag", 1L), "{display:{Name:\"Bolt，一只急速的狗\"}}", null),
        // Rare
        // Chance: 0.14%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "name_tag", 1L), "{display:{Name:\"Lady，一只漂亮的狗\"}}", null),
        // Rare
        // Chance: 0.14%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "name_tag", 1L), "{display:{Name:\"Tramp，一只肮脏的狗\"}}", null),
        // Rare
        // Chance: 0.14%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "name_tag", 1L), "{display:{Name:\"Old Yeller，一只无畏的狗\"}}", null),
        // Rare
        // Chance: 0.14%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "name_tag", 1L), "{display:{Name:\"Buck，一只野狗\"}}", null),
        // Rare
        // Chance: 0.14%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "name_tag", 1L), "{display:{Name:\"Rover，一只愤怒的狗\"}}", null),
        // Rare
        // Chance: 0.14%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "name_tag", 1L), "{display:{Name:\"Piky，一只毛茸茸的狗\"}}", null),
        // Rare
        // Chance: 0.14%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "name_tag", 1L), "{display:{Name:\"0lafe，一只莽撞的狗\"}}", null),
        // Rare
        // Chance: 0.14%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "name_tag", 1L), "{display:{Name:\"Bread，一坨狗\"}}", null),
        // Rare
        // Chance: 0.14%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "name_tag", 1L), "{display:{Name:\"Jazz，一只奔跑的狗\"}}", null),
        // Rare
        // Chance: 0.14%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "name_tag", 1L), "{display:{Name:\"Soska，一只大狗\"}}", null),
        // Rare
        // Chance: 0.14%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "name_tag", 1L), "{display:{Name:\"Jasmine，一只不错的狗\"}}", null),
        // Rare
        // Chance: 0.14%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "name_tag", 1L), "{display:{Name:\"Wiley，一只聪明的狗\"}}", null),
        // Rare
        // Chance: 0.14%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "name_tag", 1L), "{display:{Name:\"Tater，一只小狗\"}}", null),
        // Rare
        // Chance: 0.14%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "name_tag", 1L), "{display:{Name:\"Bacon，一只美味的狗\"}}", null),
        // Rare
        // Chance: 0.14%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "name_tag", 1L), "{display:{Name:\"Twinkie，一只腊肠犬\"}}", null),
        // Rare
        // Chance: 0.14%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "name_tag", 1L), "{display:{Name:\"Bumper，一只好狗\"}}", null),
        // Additional
        // Chance: 100.00%
        // Dropped or placed* only when killed by the Wither
        // *Placed on the ground (in place of the mob) only if it is possible
        // Please remember that these are average drops.
        getModItem(EtFuturumRequiem.ID, "wither_rose", 1L),
    };
}
