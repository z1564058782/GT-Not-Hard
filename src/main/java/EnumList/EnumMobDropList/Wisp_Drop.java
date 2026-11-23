package EnumList.EnumMobDropList;

import net.minecraft.item.ItemStack;
import util.ItemUtils;

import static gregtech.api.enums.Mods.BloodMagic;
import static gregtech.api.enums.Mods.DraconicEvolution;
import static gregtech.api.enums.Mods.EnderIO;
import static gregtech.api.enums.Mods.EtFuturumRequiem;
import static gregtech.api.enums.Mods.ForbiddenMagic;
import static gregtech.api.enums.Mods.Thaumcraft;
import static gregtech.api.enums.Mods.TinkerConstruct;
import static gregtech.api.util.GTModHandler.getModItem;

public class Wisp_Drop {
    // Biome: Boneyard
    // Biome: Corrupted Sands
    // Biome: Eerie
    // Biome: Hell
    // Biome: Magical Forest
    // Biome: Phantasmagoric Inferno
    // Biome: Undergarden
    // Biome: Visceral Heap
    ItemStack[] Mob = new ItemStack[] {
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "blockPoweredSpawner", 1L), "{eio.abstractMachine:1b,mobType:\"Thaumcraft.Wisp\"}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemSoulVessel", 1L), "{id:\"Thaumcraft.Wisp\",isStub:1b}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemBrokenSpawner", 1L), "{mobType:\"Thaumcraft.Wisp\"}", null),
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
        ItemUtils.getItemStack(getModItem(DraconicEvolution.ID, "mobSoul", 1L), "{Name:\"Thaumcraft.Wisp\"}", null),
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
        // Chance: 15.00%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"aer\"}]}", null),
        // Normal
        // Chance: 15.00%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"terra\"}]}", null),
        // Normal
        // Chance: 15.00%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"ignis\"}]}", null),
        // Normal
        // Chance: 15.00%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"aqua\"}]}", null),
        // Normal
        // Chance: 15.00%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"ordo\"}]}", null),
        // Normal
        // Chance: 15.00%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"perditio\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"vacuos\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"lux\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"tempestas\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"motus\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"gelum\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"vitreus\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"victus\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"venenum\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"potentia\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"permutatio\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"metallum\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"mortuus\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"volatus\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"tenebrae\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"spiritus\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"sano\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"iter\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"alienis\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"praecantatio\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"auram\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"vitium\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"limus\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"herba\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"arbor\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"bestia\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"corpus\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"exanimis\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"cognitio\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"sensus\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"humanus\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"messis\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"perfodio\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"instrumentum\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"meto\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"telum\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"tutamen\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"fames\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"lucrum\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"fabrico\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"pannus\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"machina\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"vinculum\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"terminus\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"luxuria\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"infernus\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"superbia\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"gula\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"invidia\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"desidia\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"ira\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"tempus\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"strontio\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"nebrisum\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"electrum\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"magneto\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"radio\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"custom1\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"custom2\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"custom3\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"custom4\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"custom5\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"caelum\"}]}", null),
        // Normal
        // Chance: 0.15%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(Thaumcraft.ID, "ItemWispEssence", 1L), "{Aspects:[{amount:2,key:\"tabernus\"}]}", null),
        // Normal
        // Chance: 0.50%
        // Please remember that these are average drops.
        getModItem(TinkerConstruct.ID, "heartCanister", 1L, 1),
        // Additional
        // Chance: 100.00%
        // Dropped or placed* only when killed by the Wither
        // *Placed on the ground (in place of the mob) only if it is possible
        // Please remember that these are average drops.
        getModItem(EtFuturumRequiem.ID, "wither_rose", 1L),
    };
}
