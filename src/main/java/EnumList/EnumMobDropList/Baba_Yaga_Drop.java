package EnumList.EnumMobDropList;

import net.minecraft.item.ItemStack;
import util.ItemUtils;

import static gregtech.api.enums.Mods.BloodMagic;
import static gregtech.api.enums.Mods.EnderIO;
import static gregtech.api.enums.Mods.EtFuturumRequiem;
import static gregtech.api.enums.Mods.ExtraUtilities;
import static gregtech.api.enums.Mods.ForbiddenMagic;
import static gregtech.api.enums.Mods.Minecraft;
import static gregtech.api.enums.Mods.Thaumcraft;
import static gregtech.api.enums.Mods.TinkerConstruct;
import static gregtech.api.enums.Mods.Witchery;
import static gregtech.api.util.GTModHandler.getModItem;

public class Baba_Yaga_Drop {
    ItemStack[] Mob = new ItemStack[] {
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "blockPoweredSpawner", 1L), "{eio.abstractMachine:1b,mobType:\"witchery.babayaga\"}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemSoulVessel", 1L), "{id:\"witchery.babayaga\",isStub:1b}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemBrokenSpawner", 1L), "{mobType:\"witchery.babayaga\"}", null),
    };

    ItemStack[] Drop = new ItemStack[] {
        // Normal
        // Chance: 70.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 2L, 66),
        // Normal
        // Chance: 100.00%
        // Please remember that these are average drops.
        // 随机附魔等级 1
        getModItem(Minecraft.ID, "book", 1L),
        // Normal
        // Chance: 100.00%
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "babashat", 1L),
        // Normal
        // Chance: 40.00%
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 24),
        // Normal
        // Chance: 40.00%
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 90),
        // Normal
        // Chance: 40.00%
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 89),
        // Normal
        // Chance: 40.00%
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 25),
        // Normal
        // Chance: 40.00%
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 57),
        // Normal
        // Chance: 40.00%
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 61),
        // Normal
        // Chance: 40.00%
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 87),
        // Normal
        // Chance: 40.00%
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 86),
        // Normal
        // Chance: 40.00%
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 85),
        // Normal
        // Chance: 100.00%
        // Drops only when player has Vampire book
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 160),
        // Normal
        // Chance: 100.00%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"humanus\"}]}", null),
        // Normal
        // Chance: 100.00%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"praecantatio\"}]}", null),
        // Normal
        // Chance: 25.00%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"motus\"}]}", null),
        // Normal
        // Chance: 18.75%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"cognitio\"}]}", null),
        // Normal
        // Chance: 15.62%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"spiritus\"}]}", null),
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
        // Additional
        // Chance: 100.00%
        // Dropped or placed* only when killed by the Wither
        // *Placed on the ground (in place of the mob) only if it is possible
        // Please remember that these are average drops.
        getModItem(EtFuturumRequiem.ID, "wither_rose", 1L),
    };
}
