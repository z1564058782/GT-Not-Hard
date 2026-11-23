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

public class Witch_of_Rage_Drop {
    ItemStack[] Mob = new ItemStack[] {
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "blockPoweredSpawner", 1L), "{eio.abstractMachine:1b,mobType:\"SpecialMobs.RageWitch\"}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemSoulVessel", 1L), "{id:\"SpecialMobs.RageWitch\",isStub:1b}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemBrokenSpawner", 1L), "{mobType:\"SpecialMobs.RageWitch\"}", null),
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
        // Chance: 33.33%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "blaze_powder", 1L),
        // Normal
        // Variable chance:
        // BASED ON REAPER ENCHANT LEVEL - AND WEAPON |
        // LEVEL | NONE | I | II | III | IV | V
        // Any/None | 0.00% | 0.10% | 0.20% | 0.30% | 0.40% | 0.50%
        // Wyvern Sword/Bow | 0.10% | 0.20% | 0.30% | 0.40% | 0.50% | 0.60%
        // Draconic Sword/Bow | 0.20% | 0.30% | 0.40% | 0.50% | 0.60% | 0.70%
        // Draconic Staff of Power | 0.30% | 0.40% | 0.50% | 0.60% | 0.70% | 0.80%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(DraconicEvolution.ID, "mobSoul", 1L), "{Name:\"SpecialMobs.RageWitch\"}", null),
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
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"venenum\"}]}", null),
        // Normal
        // Chance: 62.50%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"humanus\"}]}", null),
        // Normal
        // Chance: 18.75%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"ira\"}]}", null),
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
        // Chance: 2.50%
        // Please remember that these are average drops.
        // 流体 FluidRegistry.getFluidStack("potion.strength", 250)
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "potion", 1L, 8201), "{CustomPotionEffects:[{Ambient:0b,Amplifier:0b,Duration:300,Id:5b},{Ambient:0b,Amplifier:0b,Duration:1500,Id:11b}],display:{Name:\"§fPotion of Rage\"}}", null),
        // Additional
        // Chance: 2.12%
        // Please remember that these are average drops.
        // 随机附魔等级 14
        getModItem(Minecraft.ID, "golden_sword", 1L, 7),
        // Additional
        // Chance: 100.00%
        // Dropped or placed* only when killed by the Wither
        // *Placed on the ground (in place of the mob) only if it is possible
        // Please remember that these are average drops.
        getModItem(EtFuturumRequiem.ID, "wither_rose", 1L),
    };
}
