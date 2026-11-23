package EnumList.EnumMobDropList;

import net.minecraft.item.ItemStack;
import util.ItemUtils;

import static gregtech.api.enums.Mods.BloodMagic;
import static gregtech.api.enums.Mods.DraconicEvolution;
import static gregtech.api.enums.Mods.EnderIO;
import static gregtech.api.enums.Mods.EtFuturumRequiem;
import static gregtech.api.enums.Mods.ExtraUtilities;
import static gregtech.api.enums.Mods.ForbiddenMagic;
import static gregtech.api.enums.Mods.GregTech;
import static gregtech.api.enums.Mods.Minecraft;
import static gregtech.api.enums.Mods.Thaumcraft;
import static gregtech.api.enums.Mods.TinkerConstruct;
import static gregtech.api.util.GTModHandler.getModItem;

public class Redcap_Sapper_Drop {
    ItemStack[] Mob = new ItemStack[] {
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "blockPoweredSpawner", 1L), "{eio.abstractMachine:1b,mobType:\"TwilightForest.Redcap Sapper\"}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemSoulVessel", 1L), "{id:\"TwilightForest.Redcap Sapper\",isStub:1b}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemBrokenSpawner", 1L), "{mobType:\"TwilightForest.Redcap Sapper\"}", null),
    };

    ItemStack[] Drop = new ItemStack[] {
        // Normal
        // Chance: 100.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "coal", 1L),
        // Normal
        // Variable chance:
        // BASED ON REAPER ENCHANT LEVEL - AND WEAPON |
        // LEVEL | NONE | I | II | III | IV | V
        // Any/None | 0.00% | 0.10% | 0.20% | 0.30% | 0.40% | 0.50%
        // Wyvern Sword/Bow | 0.10% | 0.20% | 0.30% | 0.40% | 0.50% | 0.60%
        // Draconic Sword/Bow | 0.20% | 0.30% | 0.40% | 0.50% | 0.60% | 0.70%
        // Draconic Staff of Power | 0.30% | 0.40% | 0.50% | 0.60% | 0.70% | 0.80%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(DraconicEvolution.ID, "mobSoul", 1L), "{Name:\"TwilightForest.Redcap Sapper\"}", null),
        // Normal
        // Chance: 100.00%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"terra\"}]}", null),
        // Normal
        // Chance: 50.00%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"bestia\"}]}", null),
        // Normal
        // Chance: 18.75%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"metallum\"}]}", null),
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
        // Normal
        // Chance: 15.00%
        // Hard player-only
        // Chance to drop in EEC: 1.5%
        // Please remember that these are average drops.
        getModItem(GregTech.ID, "gt.metaitem.02", 1L, 29500),
        // Normal
        // Chance: 2.00%
        // Hard player-only
        // Chance to drop in EEC: 0.2%
        // Please remember that these are average drops.
        getModItem(GregTech.ID, "gt.metaitem.02", 1L, 30500),
        // Normal
        // Chance: 10.00%
        // Hard player-only
        // Chance to drop in EEC: 1%
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "diamond", 1L),
        // Normal
        // Chance: 75.00%
        // Hard player-only
        // Chance to drop in EEC: 7.5%
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "gold_nugget", 2L),
        // Normal
        // Chance: 8.00%
        // Hard player-only
        // Chance to drop in EEC: 0.8%
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "golden_apple", 1L),
        // Normal
        // Chance: 1.00%
        // Hard player-only
        // Chance to drop in EEC: 0.1%
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "golden_apple", 1L, 1),
        // Normal
        // Chance: 22.50%
        // Hard player-only
        // Chance to drop in EEC: 2.25%
        // Please remember that these are average drops.
        getModItem(GregTech.ID, "gt.metaitem.01", 1L, 1037),
        // Normal
        // Chance: 70.00%
        // Hard player-only
        // Chance to drop in EEC: 7%
        // Please remember that these are average drops.
        getModItem(GregTech.ID, "gt.metaitem.01", 1L, 37),
        // Normal
        // Chance: 37.50%
        // Hard player-only
        // Chance to drop in EEC: 3.75%
        // Please remember that these are average drops.
        getModItem(Thaumcraft.ID, "ItemShard", 1L),
        // Normal
        // Chance: 22.50%
        // Hard player-only
        // Chance to drop in EEC: 2.25%
        // Please remember that these are average drops.
        getModItem(Thaumcraft.ID, "ItemShard", 1L, 1),
        // Normal
        // Chance: 22.50%
        // Hard player-only
        // Chance to drop in EEC: 2.25%
        // Please remember that these are average drops.
        getModItem(Thaumcraft.ID, "ItemShard", 1L, 2),
        // Normal
        // Chance: 22.50%
        // Hard player-only
        // Chance to drop in EEC: 2.25%
        // Please remember that these are average drops.
        getModItem(Thaumcraft.ID, "ItemShard", 1L, 3),
        // Normal
        // Chance: 22.50%
        // Hard player-only
        // Chance to drop in EEC: 2.25%
        // Please remember that these are average drops.
        getModItem(Thaumcraft.ID, "ItemShard", 1L, 4),
        // Normal
        // Chance: 22.50%
        // Hard player-only
        // Chance to drop in EEC: 2.25%
        // Please remember that these are average drops.
        getModItem(Thaumcraft.ID, "ItemShard", 1L, 5),
        // Normal
        // Chance: 5.00%
        // Hard player-only
        // Chance to drop in EEC: 0.5%
        // Please remember that these are average drops.
        getModItem(Thaumcraft.ID, "ItemShard", 1L, 6),
        // Additional
        // Chance: 100.00%
        // Dropped or placed* only when killed by the Wither
        // *Placed on the ground (in place of the mob) only if it is possible
        // Please remember that these are average drops.
        getModItem(EtFuturumRequiem.ID, "wither_rose", 1L),
    };
}
