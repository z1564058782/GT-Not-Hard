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
import static gregtech.api.enums.Mods.TwilightForest;
import static gregtech.api.enums.Mods.Witchery;
import static gregtech.api.util.GTModHandler.getModItem;

public class Skeleton_Druid_Drop {
    ItemStack[] Mob = new ItemStack[] {
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "blockPoweredSpawner", 1L), "{eio.abstractMachine:1b,mobType:\"TwilightForest.Skeleton Druid\"}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemSoulVessel", 1L), "{id:\"TwilightForest.Skeleton Druid\",isStub:1b}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemBrokenSpawner", 1L), "{mobType:\"TwilightForest.Skeleton Druid\"}", null),
    };

    ItemStack[] Drop = new ItemStack[] {
        // Normal
        // Chance: 100.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "bone", 1L),
        // Normal
        // Chance: 100.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(TwilightForest.ID, "item.torchberries", 1L),
        // Normal
        // Variable chance:
        // BASED ON REAPER ENCHANT LEVEL - AND WEAPON |
        // LEVEL | NONE | I | II | III | IV | V
        // Any/None | 0.00% | 0.10% | 0.20% | 0.30% | 0.40% | 0.50%
        // Wyvern Sword/Bow | 0.10% | 0.20% | 0.30% | 0.40% | 0.50% | 0.60%
        // Draconic Sword/Bow | 0.20% | 0.30% | 0.40% | 0.50% | 0.60% | 0.70%
        // Draconic Staff of Power | 0.30% | 0.40% | 0.50% | 0.60% | 0.70% | 0.80%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(DraconicEvolution.ID, "mobSoul", 1L), "{Name:\"TwilightForest.Skeleton Druid\"}", null),
        // Normal
        // Chance: 2.00%
        // Drops only when player has Vampire book
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 160),
        // Normal
        // Chance: 75.00%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"terra\"}]}", null),
        // Normal
        // Chance: 62.50%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"exanimis\"}]}", null),
        // Normal
        // Chance: 18.75%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"venenum\"}]}", null),
        // Normal
        // Chance: 12.50%
        // Drops only when Vaporising enchantment is applied
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemCrystalEssence", 1L), "{Aspects:[{amount:1,key:\"humanus\"}]}", null),
        // Normal
        // Chance: 4.68%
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
        // Normal
        // Chance: 15.00%
        // Hard player-only
        // Chance to drop in EEC: 1.5%
        // Please remember that these are average drops.
        // 流体 FluidRegistry.getFluidStack("potion.regen", 250)
        getModItem(Minecraft.ID, "potion", 1L, 8193),
        // Normal
        // Chance: 15.00%
        // Hard player-only
        // Chance to drop in EEC: 1.5%
        // Please remember that these are average drops.
        // 流体 FluidRegistry.getFluidStack("potion.speed", 250)
        getModItem(Minecraft.ID, "potion", 1L, 8194),
        // Normal
        // Chance: 15.00%
        // Hard player-only
        // Chance to drop in EEC: 1.5%
        // Please remember that these are average drops.
        // 流体 FluidRegistry.getFluidStack("potion.fireresistance", 250)
        getModItem(Minecraft.ID, "potion", 1L, 8195),
        // Normal
        // Chance: 10.00%
        // Hard player-only
        // Chance to drop in EEC: 1%
        // Please remember that these are average drops.
        // 流体 FluidRegistry.getFluidStack("potion.health", 250)
        getModItem(Minecraft.ID, "potion", 1L, 8197),
        // Normal
        // Chance: 10.00%
        // Hard player-only
        // Chance to drop in EEC: 1%
        // Please remember that these are average drops.
        // 流体 FluidRegistry.getFluidStack("potion.nightvision", 250)
        getModItem(Minecraft.ID, "potion", 1L, 8198),
        // Normal
        // Chance: 10.00%
        // Hard player-only
        // Chance to drop in EEC: 1%
        // Please remember that these are average drops.
        // 流体 FluidRegistry.getFluidStack("potion.strength", 250)
        getModItem(Minecraft.ID, "potion", 1L, 8201),
        // Normal
        // Chance: 5.00%
        // Hard player-only
        // Chance to drop in EEC: 0.5%
        // Please remember that these are average drops.
        // 流体 FluidRegistry.getFluidStack("potion.waterbreathing", 250)
        getModItem(Minecraft.ID, "potion", 1L, 8205),
        // Normal
        // Chance: 10.00%
        // Hard player-only
        // Chance to drop in EEC: 1%
        // Please remember that these are average drops.
        // 流体 FluidRegistry.getFluidStack("potion.waterbreathing", 250)
        getModItem(Minecraft.ID, "potion", 1L, 8205),
        // Normal
        // Chance: 5.00%
        // Hard player-only
        // Chance to drop in EEC: 0.5%
        // Please remember that these are average drops.
        // 流体 FluidRegistry.getFluidStack("potion.regen.strong", 250)
        getModItem(Minecraft.ID, "potion", 1L, 8225),
        // Normal
        // Chance: 5.00%
        // Hard player-only
        // Chance to drop in EEC: 0.5%
        // Please remember that these are average drops.
        // 流体 FluidRegistry.getFluidStack("potion.speed.strong", 250)
        getModItem(Minecraft.ID, "potion", 1L, 8226),
        // Normal
        // Chance: 3.00%
        // Hard player-only
        // Chance to drop in EEC: 0.3%
        // Please remember that these are average drops.
        // 流体 FluidRegistry.getFluidStack("potion.health.strong", 250)
        getModItem(Minecraft.ID, "potion", 1L, 8229),
        // Normal
        // Chance: 5.00%
        // Hard player-only
        // Chance to drop in EEC: 0.5%
        // Please remember that these are average drops.
        // 流体 FluidRegistry.getFluidStack("potion.strength.strong", 250)
        getModItem(Minecraft.ID, "potion", 1L, 8233),
        // Normal
        // Chance: 3.00%
        // Hard player-only
        // Chance to drop in EEC: 0.3%
        // Please remember that these are average drops.
        // 流体 FluidRegistry.getFluidStack("potion.regen.long", 250)
        getModItem(Minecraft.ID, "potion", 1L, 8257),
        // Normal
        // Chance: 3.00%
        // Hard player-only
        // Chance to drop in EEC: 0.3%
        // Please remember that these are average drops.
        // 流体 FluidRegistry.getFluidStack("potion.speed.long", 250)
        getModItem(Minecraft.ID, "potion", 1L, 8258),
        // Normal
        // Chance: 3.00%
        // Hard player-only
        // Chance to drop in EEC: 0.3%
        // Please remember that these are average drops.
        // 流体 FluidRegistry.getFluidStack("potion.fireresistance.long", 250)
        getModItem(Minecraft.ID, "potion", 1L, 8259),
        // Normal
        // Chance: 2.00%
        // Hard player-only
        // Chance to drop in EEC: 0.2%
        // Please remember that these are average drops.
        // 流体 FluidRegistry.getFluidStack("potion.nightvision.long", 250)
        getModItem(Minecraft.ID, "potion", 1L, 8262),
        // Normal
        // Chance: 2.00%
        // Hard player-only
        // Chance to drop in EEC: 0.2%
        // Please remember that these are average drops.
        // 流体 FluidRegistry.getFluidStack("potion.strength.long", 250)
        getModItem(Minecraft.ID, "potion", 1L, 8265),
        // Normal
        // Chance: 2.00%
        // Hard player-only
        // Chance to drop in EEC: 0.2%
        // Please remember that these are average drops.
        // 流体 FluidRegistry.getFluidStack("potion.waterbreathing.long", 250)
        getModItem(Minecraft.ID, "potion", 1L, 8269),
        // Normal
        // Chance: 3.00%
        // Hard player-only
        // Chance to drop in EEC: 0.3%
        // Please remember that these are average drops.
        // 流体 FluidRegistry.getFluidStack("potion.invisibility.long", 250)
        getModItem(Minecraft.ID, "potion", 1L, 8270),
        // Additional
        // Chance: 1.59%
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "golden_hoe", 1L, 7),
        // Additional
        // Chance: 0.53%
        // Please remember that these are average drops.
        // 随机附魔等级 14
        ItemUtils.getItemStack(getModItem(Minecraft.ID, "golden_hoe", 1L, 7), "{}", null),
        // Additional
        // Chance: 100.00%
        // Dropped or placed* only when killed by the Wither
        // *Placed on the ground (in place of the mob) only if it is possible
        // Please remember that these are average drops.
        getModItem(EtFuturumRequiem.ID, "wither_rose", 1L),
    };
}
