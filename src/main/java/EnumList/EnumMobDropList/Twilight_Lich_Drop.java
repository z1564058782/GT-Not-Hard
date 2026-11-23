package EnumList.EnumMobDropList;

import net.minecraft.item.ItemStack;
import util.ItemUtils;

import static gregtech.api.enums.Mods.BloodMagic;
import static gregtech.api.enums.Mods.EnderIO;
import static gregtech.api.enums.Mods.EtFuturumRequiem;
import static gregtech.api.enums.Mods.ExtraUtilities;
import static gregtech.api.enums.Mods.ForbiddenMagic;
import static gregtech.api.enums.Mods.Minecraft;
import static gregtech.api.enums.Mods.NewHorizonsCoreMod;
import static gregtech.api.enums.Mods.Thaumcraft;
import static gregtech.api.enums.Mods.TinkerConstruct;
import static gregtech.api.enums.Mods.TwilightForest;
import static gregtech.api.enums.Mods.Witchery;
import static gregtech.api.enums.Mods.ZTones;
import static gregtech.api.util.GTModHandler.getModItem;

public class Twilight_Lich_Drop {
    ItemStack[] Mob = new ItemStack[] {
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "blockPoweredSpawner", 1L), "{eio.abstractMachine:1b,mobType:\"TwilightForest.Twilight Lich\"}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemSoulVessel", 1L), "{id:\"TwilightForest.Twilight Lich\",isStub:1b}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemBrokenSpawner", 1L), "{mobType:\"TwilightForest.Twilight Lich\"}", null),
    };

    ItemStack[] Drop = new ItemStack[] {
        // Normal
        // Chance: 33.33%
        // Please remember that these are average drops.
        getModItem(TwilightForest.ID, "item.scepterZombie", 1L),
        // Normal
        // Chance: 33.33%
        // Please remember that these are average drops.
        getModItem(TwilightForest.ID, "item.scepterLifeDrain", 1L),
        // Normal
        // Chance: 33.33%
        // Please remember that these are average drops.
        getModItem(TwilightForest.ID, "item.scepterTwilight", 1L),
        // Normal
        // Chance: 60.00%
        // Looting is applied
        // Please remember that these are average drops.
        // 随机附魔等级 25
        getModItem(Minecraft.ID, "golden_sword", 1L),
        // Normal
        // Chance: 60.00%
        // Looting is applied
        // Please remember that these are average drops.
        // 随机附魔等级 25
        getModItem(Minecraft.ID, "golden_helmet", 1L),
        // Normal
        // Chance: 60.00%
        // Looting is applied
        // Please remember that these are average drops.
        // 随机附魔等级 25
        getModItem(Minecraft.ID, "golden_chestplate", 1L),
        // Normal
        // Chance: 60.00%
        // Looting is applied
        // Please remember that these are average drops.
        // 随机附魔等级 25
        getModItem(Minecraft.ID, "golden_leggings", 1L),
        // Normal
        // Chance: 60.00%
        // Looting is applied
        // Please remember that these are average drops.
        // 随机附魔等级 25
        getModItem(Minecraft.ID, "golden_boots", 1L),
        // Normal
        // Chance: 83.33%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "ender_pearl", 3L),
        // Normal
        // Chance: 100.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "bone", 7L),
        // Normal
        // Chance: 100.00%
        // Please remember that these are average drops.
        getModItem(TwilightForest.ID, "item.trophy", 1L, 2),
        // Normal
        // Chance: 100.00%
        // Drops only when player has Vampire book
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 160),
        // Normal
        // Chance: 100.00%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 3L), "{Aspects:[{amount:1,key:\"aqua\"}]}", null),
        // Normal
        // Chance: 75.00%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 2L), "{Aspects:[{amount:1,key:\"terra\"}]}", null),
        // Normal
        // Chance: 75.00%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"ignis\"}]}", null),
        // Normal
        // Chance: 37.50%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"exanimis\"}]}", null),
        // Normal
        // Chance: 18.75%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"ordo\"}]}", null),
        // Normal
        // Chance: 9.37%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"praecantatio\"}]}", null),
        // Normal
        // Chance: 4.68%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"perditio\"}]}", null),
        // Normal
        // Chance: 2.34%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"cognitio\"}]}", null),
        // Normal
        // Chance: 1.17%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"aer\"}]}", null),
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
        // Chance: 100.00%
        // Please remember that these are average drops.
        getModItem(ForbiddenMagic.ID, "NetherShard", 2L, 3),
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
        // Chance: 100.00%
        // Please remember that these are average drops.
        getModItem(TinkerConstruct.ID, "heartCanister", 1L, 3),
        // Normal
        // Chance: 87.50%
        // Drops only 50 times per person
        // Hard player-only
        // Please remember that these are average drops.
        getModItem(NewHorizonsCoreMod.ID, "LichBone", 4L),
        // Normal
        // Chance: 100.00%
        // Hard player-only
        // Please remember that these are average drops.
        getModItem(ZTones.ID, "ofanix", 1L),
        // Additional
        // Chance: 100.00%
        // Dropped or placed* only when killed by the Wither
        // *Placed on the ground (in place of the mob) only if it is possible
        // Please remember that these are average drops.
        getModItem(EtFuturumRequiem.ID, "wither_rose", 1L),
    };
}
