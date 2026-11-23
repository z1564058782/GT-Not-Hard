package EnumList.EnumMobDropList;

import net.minecraft.item.ItemStack;
import util.ItemUtils;

import static gregtech.api.enums.Mods.BloodMagic;
import static gregtech.api.enums.Mods.DraconicEvolution;
import static gregtech.api.enums.Mods.EnderIO;
import static gregtech.api.enums.Mods.EtFuturumRequiem;
import static gregtech.api.enums.Mods.ForbiddenMagic;
import static gregtech.api.util.GTModHandler.getModItem;

public class Earth_Demon_Grunt_Guardian_Drop {
    ItemStack[] Mob = new ItemStack[] {
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "blockPoweredSpawner", 1L), "{eio.abstractMachine:1b,mobType:\"AWWayofTime.MinorDemonGruntGuardianEarth\"}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemSoulVessel", 1L), "{id:\"AWWayofTime.MinorDemonGruntGuardianEarth\",isStub:1b}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemBrokenSpawner", 1L), "{mobType:\"AWWayofTime.MinorDemonGruntGuardianEarth\"}", null),
    };

    ItemStack[] Drop = new ItemStack[] {
        // Normal
        // Chance: 100.00%
        // Drops only when NOT spawned using Demon Portal and NOT hit with dagger of sacrifice
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(BloodMagic.ID, "demonPlacer", 1L), "{demonName:\"AW024\"}", null),
        // Normal
        // Variable chance:
        // BASED ON REAPER ENCHANT LEVEL - AND WEAPON |
        // LEVEL | NONE | I | II | III | IV | V
        // Any/None | 0.00% | 0.13% | 0.25% | 0.38% | 0.50% | 0.63%
        // Wyvern Sword/Bow | 0.13% | 0.25% | 0.38% | 0.50% | 0.63% | 0.75%
        // Draconic Sword/Bow | 0.25% | 0.38% | 0.50% | 0.63% | 0.75% | 0.88%
        // Draconic Staff of Power | 0.38% | 0.50% | 0.63% | 0.75% | 0.88% | 1.00%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(DraconicEvolution.ID, "mobSoul", 1L), "{Name:\"AWWayofTime.MinorDemonGruntGuardianEarth\"}", null),
        // Normal
        // Chance: 30.00%
        // Drops only when spawned using Demon Portal or hit with dagger of sacrifice
        // Looting is applied
        // Please remember that these are average drops.
        // 随机附魔等级 0
        getModItem(BloodMagic.ID, "bloodMagicBaseItems", 1L, 28),
        // Normal
        // Chance: 30.00%
        // Drops only when spawned using Demon Portal or hit with dagger of sacrifice
        // Looting is applied
        // Please remember that these are average drops.
        // 随机附魔等级 0
        getModItem(BloodMagic.ID, "bloodMagicBaseItems", 1L, 29),
        // Normal
        // Chance: 26.66%
        // Drops only in Nether dimension
        // Drops only when killed by non player entity
        // Please remember that these are average drops.
        getModItem(ForbiddenMagic.ID, "NetherShard", 1L, 5),
        // Additional
        // Chance: 100.00%
        // Dropped or placed* only when killed by the Wither
        // *Placed on the ground (in place of the mob) only if it is possible
        // Please remember that these are average drops.
        getModItem(EtFuturumRequiem.ID, "wither_rose", 1L),
    };
}
