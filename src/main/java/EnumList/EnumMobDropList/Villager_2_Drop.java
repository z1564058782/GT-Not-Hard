package EnumList.EnumMobDropList;

import net.minecraft.item.ItemStack;
import util.ItemUtils;

import static gregtech.api.enums.Mods.BloodArsenal;
import static gregtech.api.enums.Mods.BloodMagic;
import static gregtech.api.enums.Mods.DraconicEvolution;
import static gregtech.api.enums.Mods.EnderIO;
import static gregtech.api.enums.Mods.EtFuturumRequiem;
import static gregtech.api.enums.Mods.ForbiddenMagic;
import static gregtech.api.enums.Mods.Minecraft;
import static gregtech.api.enums.Mods.Thaumcraft;
import static gregtech.api.enums.Mods.Witchery;
import static gregtech.api.util.GTModHandler.getModItem;

public class Villager_2_Drop {
    ItemStack[] Mob = new ItemStack[] {
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "blockPoweredSpawner", 1L), "{eio.abstractMachine:1b,mobType:\"witchery.werevillager\"}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemSoulVessel", 1L), "{id:\"witchery.werevillager\",isStub:1b}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemBrokenSpawner", 1L), "{mobType:\"witchery.werevillager\"}", null),
    };

    ItemStack[] Drop = new ItemStack[] {
        // Normal
        // Variable chance:
        // BASED ON REAPER ENCHANT LEVEL - AND WEAPON |
        // LEVEL | NONE | I | II | III | IV | V
        // Any/None | 0.00% | 0.10% | 0.20% | 0.30% | 0.40% | 0.50%
        // Wyvern Sword/Bow | 0.10% | 0.20% | 0.30% | 0.40% | 0.50% | 0.60%
        // Draconic Sword/Bow | 0.20% | 0.30% | 0.40% | 0.50% | 0.60% | 0.70%
        // Draconic Staff of Power | 0.30% | 0.40% | 0.50% | 0.60% | 0.70% | 0.80%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(DraconicEvolution.ID, "mobSoul", 1L), "{Name:\"witchery.werevillager\"}", null),
        // Normal
        // Chance: 10.00%
        // Drops only when player has Vampire book
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 160),
        // Normal
        // Chance: 25.00%
        // Drops only when the mob has weakness potion effect applied
        // Please remember that these are average drops.
        getModItem(BloodArsenal.ID, "heart", 1L),
        // Normal
        // Chance: 50.00%
        // Drops only when the mob has weakness potion effect applied (III or higher)
        // Please remember that these are average drops.
        getModItem(BloodMagic.ID, "weakBloodShard", 1L),
        // Normal
        // Chance: 100.00%
        // Drops only when Capitalist enchantment is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "emerald", 1L),
        // Normal
        // Chance: 26.66%
        // Drops only in Nether dimension
        // Drops only when killed by non player entity
        // Please remember that these are average drops.
        getModItem(ForbiddenMagic.ID, "NetherShard", 1L, 5),
        // Normal
        // Chance: 10.00%
        // Please remember that these are average drops.
        getModItem(Thaumcraft.ID, "ItemResource", 1L, 18),
        // Additional
        // Chance: 100.00%
        // Dropped or placed* only when killed by the Wither
        // *Placed on the ground (in place of the mob) only if it is possible
        // Please remember that these are average drops.
        getModItem(EtFuturumRequiem.ID, "wither_rose", 1L),
    };
}
