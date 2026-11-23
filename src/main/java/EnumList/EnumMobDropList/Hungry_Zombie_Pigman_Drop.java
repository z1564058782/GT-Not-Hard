package EnumList.EnumMobDropList;

import net.minecraft.item.ItemStack;
import util.ItemUtils;

import static gregtech.api.enums.Mods.BloodArsenal;
import static gregtech.api.enums.Mods.BloodMagic;
import static gregtech.api.enums.Mods.DraconicEvolution;
import static gregtech.api.enums.Mods.EnderIO;
import static gregtech.api.enums.Mods.EtFuturumRequiem;
import static gregtech.api.enums.Mods.ExtraUtilities;
import static gregtech.api.enums.Mods.ForbiddenMagic;
import static gregtech.api.enums.Mods.Minecraft;
import static gregtech.api.enums.Mods.Thaumcraft;
import static gregtech.api.enums.Mods.ThaumicTinkerer;
import static gregtech.api.enums.Mods.TinkerConstruct;
import static gregtech.api.enums.Mods.Witchery;
import static gregtech.api.util.GTModHandler.getModItem;

public class Hungry_Zombie_Pigman_Drop {
    ItemStack[] Mob = new ItemStack[] {
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "blockPoweredSpawner", 1L), "{eio.abstractMachine:1b,mobType:\"SpecialMobs.HungryPigZombie\"}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemSoulVessel", 1L), "{id:\"SpecialMobs.HungryPigZombie\",isStub:1b}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemBrokenSpawner", 1L), "{mobType:\"SpecialMobs.HungryPigZombie\"}", null),
    };

    ItemStack[] Drop = new ItemStack[] {
        // Normal
        // Chance: 33.33%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "apple", 1L),
        // Normal
        // Chance: 50.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "gold_nugget", 1L),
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
        ItemUtils.getItemStack(getModItem(DraconicEvolution.ID, "mobSoul", 1L), "{Name:\"SpecialMobs.HungryPigZombie\"}", null),
        // Normal
        // Chance: 9.00%
        // Drops only when player has Vampire book
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 160),
        // Normal
        // Chance: 2.00%
        // Drops only when killed using Arthana
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "skull", 1L, 2),
        // Normal
        // Chance: 3.00%
        // Drops only when killed using Arthana
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 66),
        // Normal
        // Chance: 100.00%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"ignis\"}]}", null),
        // Normal
        // Chance: 75.00%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"exanimis\"}]}", null),
        // Normal
        // Chance: 18.75%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"fames\"}]}", null),
        // Normal
        // Chance: 1.00%
        // Drops only when the mob has weakness potion effect applied
        // Please remember that these are average drops.
        getModItem(BloodArsenal.ID, "heart", 1L),
        // Normal
        // Chance: 50.00%
        // Drops only when the mob has weakness potion effect applied (III or higher)
        // Please remember that these are average drops.
        getModItem(BloodMagic.ID, "weakBloodShard", 1L),
        // Normal
        // Chance: 6.25%
        // Drops only in Nether dimension
        // Please remember that these are average drops.
        getModItem(ThaumicTinkerer.ID, "kamiResource", 1L, 6),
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
        // Chance: 10.00%
        // Please remember that these are average drops.
        getModItem(Thaumcraft.ID, "ItemZombieBrain", 1L),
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
        // Chance: 1.25%
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "golden_apple", 1L),
        // Rare
        // Chance: 1.25%
        // Please remember that these are average drops.
        // 流体 FluidRegistry.getFluidStack("potion.poison", 250)
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "potion", 1L, 8196), "{CustomPotionEffects:[{Ambient:0b,Amplifier:0b,Duration:1200,Id:5b},{Ambient:0b,Amplifier:0b,Duration:1200,Id:10b},{Ambient:0b,Amplifier:1b,Duration:600,Id:17b}],display:{Name:\"§fPotion of Hunger\"}}", null),
        // Additional
        // Chance: 6.37%
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "golden_sword", 1L, 7),
        // Additional
        // Chance: 2.12%
        // Please remember that these are average drops.
        // 随机附魔等级 14
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_sword", 1L, 7), "{}", null),
        // Additional
        // Chance: 100.00%
        // Dropped or placed* only when killed by the Wither
        // *Placed on the ground (in place of the mob) only if it is possible
        // Please remember that these are average drops.
        getModItem(EtFuturumRequiem.ID, "wither_rose", 1L),
    };
}
