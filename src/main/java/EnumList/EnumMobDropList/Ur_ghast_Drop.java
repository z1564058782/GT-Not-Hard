package EnumList.EnumMobDropList;

import net.minecraft.item.ItemStack;
import util.ItemUtils;

import static gregtech.api.enums.Mods.BloodMagic;
import static gregtech.api.enums.Mods.EnderIO;
import static gregtech.api.enums.Mods.EtFuturumRequiem;
import static gregtech.api.enums.Mods.ForbiddenMagic;
import static gregtech.api.enums.Mods.Minecraft;
import static gregtech.api.enums.Mods.Thaumcraft;
import static gregtech.api.enums.Mods.TinkerConstruct;
import static gregtech.api.enums.Mods.Witchery;
import static gregtech.api.util.GTModHandler.getModItem;

public class Ur_ghast_Drop {
    ItemStack[] Mob = new ItemStack[] {
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "blockPoweredSpawner", 1L), "{eio.abstractMachine:1b,mobType:\"TwilightForest.Tower Boss\"}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemSoulVessel", 1L), "{id:\"TwilightForest.Tower Boss\",isStub:1b}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemBrokenSpawner", 1L), "{mobType:\"TwilightForest.Tower Boss\"}", null),
    };

    ItemStack[] Drop = new ItemStack[] {
        // Normal
        // Chance: 100.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "gunpowder", 1L),
        // Normal
        // Chance: 50.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "ghast_tear", 1L),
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
        // Chance: 17.18%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"perditio\"}]}", null),
        // Normal
        // Chance: 4.68%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"volatus\"}]}", null),
        // Normal
        // Chance: 2.34%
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
