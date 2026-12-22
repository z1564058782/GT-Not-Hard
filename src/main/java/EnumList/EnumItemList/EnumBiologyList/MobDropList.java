package EnumList.EnumItemList.EnumBiologyList;

import static util.ChaosAssemblyRecipeBuilder.itemOutput;
import static util.Utils.setStackSize;

import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

import EnumList.EnumFluidList.FluidList;
import EnumList.EnumItemList.EcosystemList.PamsHarvestCraftList;
import EnumList.EnumItemList.EnumGTList.GTPPList;
import EnumList.EnumItemList.EnumMagicList.EssenceList;
import EnumList.EnumItemList.EnumModList.AmunRaList;
import EnumList.EnumItemList.EnumModList.BiomesOPlentList;
import EnumList.EnumItemList.EnumModList.BloodMagicList;
import EnumList.EnumItemList.EnumModList.BotaniaList;
import EnumList.EnumItemList.EnumModList.DraconicEvolutionList;
import EnumList.EnumItemList.EnumModList.ElectroMagicToolsList;
import EnumList.EnumItemList.EnumModList.EnderZooList;
import EnumList.EnumItemList.EnumModList.EtFuturumRequiemList;
import EnumList.EnumItemList.EnumModList.ExtraUtilitieList;
import EnumList.EnumItemList.EnumModList.ForbiddenMagicList;
import EnumList.EnumItemList.EnumModList.GTPlusPlusList;
import EnumList.EnumItemList.EnumModList.GalacticraftList;
import EnumList.EnumItemList.EnumModList.HardcoreEnderExpansionList;
import EnumList.EnumItemList.EnumModList.MinecraftList;
import EnumList.EnumItemList.EnumModList.NaturaList;
import EnumList.EnumItemList.EnumModList.NewHorizonsCoreModList;
import EnumList.EnumItemList.EnumModList.RandomThingsList;
import EnumList.EnumItemList.EnumModList.ThaumcraftList;
import EnumList.EnumItemList.EnumModList.ThaumicTinkererList;
import EnumList.EnumItemList.EnumModList.TwilightForestList;
import EnumList.EnumItemList.EnumModList.WitcheryList;
import EnumList.EnumItemList.EnumOreProductList.DustList;
import EnumList.EnumItemList.EnumOreProductList.GemList;
import EnumList.EnumItemList.EnumOreProductList.IngotList;
import EnumList.EnumItemList.EnumTinkerConstructList.TinkerConstructList;

public class MobDropList {

    private static FluidStack[] createMobDropFluids(int Health) {
        if (FluidList.Liquid_XP == null || FluidList.fluid_LifeEssence == null) {
            return new FluidStack[0];
        }

        FluidStack Liquid_XP_Drop = FluidList.Liquid_XP.copy();
        FluidStack fluid_LifeEssence_Drop = FluidList.fluid_LifeEssence.copy();
        Liquid_XP_Drop.amount = 1000 * Health;
        fluid_LifeEssence_Drop.amount = 2000 * Health;
        return new FluidStack[] { Liquid_XP_Drop, fluid_LifeEssence_Drop };
    }

    public static final ItemStack[] Air_Elemental_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Air_Elemental,
        itemOutput(BloodMagicList.Demon_Blood_Shard, 40), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Air_Elemental_Drop_Fluid = createMobDropFluids(100);

    public static final ItemStack[] Alien_Villager_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Alien_Villager,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Alien_Villager_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Alpha_Yeti_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Alpha_Yeti,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TwilightForestList.Alpha_Yeti_Fur, 94), itemOutput(TwilightForestList.Alpha_Yeti_Trophy, 100),
        itemOutput(TwilightForestList.Ice_Bomb, 94) };
    public static final FluidStack[] Alpha_Yeti_Drop_Fluid = createMobDropFluids(200);

    public static final ItemStack[] Angry_Enderman_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Angry_Enderman,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aer, 100),
        itemOutput(EssenceList.Crystallized_Essence_Alienis, 18), itemOutput(EssenceList.Crystallized_Essence_Iter, 4),
        itemOutput(EssenceList.Crystallized_Essence_Mortuus, 18),
        itemOutput(EssenceList.Crystallized_Essence_Tenebrae, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Ender_Pearl, 50), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Angry_Enderman_Drop_Fluid = createMobDropFluids(40);

    public static final ItemStack[] Angry_Zombie_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Angry_Zombie,
        itemOutput(BloodMagicList.Heart, 1), itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Cognitio, 18),
        itemOutput(EssenceList.Crystallized_Essence_Exanimis, 62),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 37), itemOutput(EssenceList.Crystallized_Essence_Terra, 9),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(IngotList.Iron_Ingot, 1),
        itemOutput(MinecraftList.Carrot, 1), itemOutput(MinecraftList.Potato, 1),
        itemOutput(MinecraftList.Rotten_Flesh, 75), itemOutput(MinecraftList.Zombie_Head, 2),
        itemOutput(ThaumcraftList.Zombie_Brain, 50), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Spectral_Dust, 3), itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Angry_Zombie_Drop_Fluid = createMobDropFluids(25);

    public static final ItemStack[] Armor_Creeper_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Armor_Creeper,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(ElectroMagicToolsList.Lightning_Summoner, 100),
        itemOutput(EssenceList.Crystallized_Essence_Herba, 25), itemOutput(EssenceList.Crystallized_Essence_Ignis, 100),
        itemOutput(EssenceList.Crystallized_Essence_Tutamen, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Creeper_Head, 1), itemOutput(MinecraftList.Gunpowder, 100),
        itemOutput(MinecraftList.Leather, 50), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Creeper_Heart, 1) };
    public static final FluidStack[] Armor_Creeper_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Armor_Stand_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Armor_Stand,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Arbor, 75),
        itemOutput(EssenceList.Crystallized_Essence_Tutamen, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Armor_Stand_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Armored_Giant_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Armored_Giant,
        setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(ForbiddenMagicList.Emerald_Fragment.copy(), 8),
        setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26), setStackSize(ForbiddenMagicList.Wrath_Shard.copy(), 3),
        setStackSize(ForbiddenMagicList.Greed_Shard.copy(), 5),
        setStackSize(TinkerConstructList.Miniature_Red_Heart.copy(), 1),
        setStackSize(TwilightForestList.Giants_Sword.copy(), 100) };
    public static final FluidStack[] Armored_Giant_Drop_Fluid = createMobDropFluids(80);

    public static final ItemStack[] Attack_Bat_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Attack_Bat,
        setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26), setStackSize(WitcheryList.Wool_of_Bat.copy(), 33) };
    public static final FluidStack[] Attack_Bat_Drop_Fluid = createMobDropFluids(6);

    public static final ItemStack[] Baba_Yaga_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Baba_Yaga,
        setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(EssenceList.Crystallized_Essence_Cognitio.copy(), 18),
        setStackSize(EssenceList.Crystallized_Essence_Humanus.copy(), 100),
        setStackSize(EssenceList.Crystallized_Essence_Motus.copy(), 25),
        setStackSize(EssenceList.Crystallized_Essence_Praecantatio.copy(), 100),
        setStackSize(EssenceList.Crystallized_Essence_Spiritus.copy(), 15),
        setStackSize(ForbiddenMagicList.Emerald_Fragment.copy(), 8),
        setStackSize(ForbiddenMagicList.Greed_Shard.copy(), 5),
        setStackSize(ForbiddenMagicList.Pride_Shard.copy(), 100),
        setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26), setStackSize(ForbiddenMagicList.Wrath_Shard.copy(), 3),
        setStackSize(TinkerConstructList.Miniature_Red_Heart.copy(), 1),
        setStackSize(TinkerConstructList.Miniature_Yellow_Heart.copy(), 100),
        setStackSize(WitcheryList.Baba_Yagas_Hat.copy(), 100), setStackSize(WitcheryList.Owlets_Wing.copy(), 40),
        setStackSize(WitcheryList.Spectral_Dust.copy(), 70), setStackSize(WitcheryList.Toe_of_Frog.copy(), 40),
        setStackSize(WitcheryList.Tongue_of_Dog.copy(), 40), setStackSize(WitcheryList.Torn_Page.copy(), 100),
        setStackSize(WitcheryList.Wool_of_Bat.copy(), 40) };
    public static final FluidStack[] Baba_Yaga_Drop_Fluid = createMobDropFluids(500);

    public static final ItemStack[] Baby_Cave_Spider_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Baby_Cave_Spider,
        setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(EssenceList.Crystallized_Essence_Bestia.copy(), 50),
        setStackSize(EssenceList.Crystallized_Essence_Perditio.copy(), 18),
        setStackSize(EssenceList.Crystallized_Essence_Venenum.copy(), 75),
        setStackSize(ForbiddenMagicList.Emerald_Fragment.copy(), 8),
        setStackSize(ForbiddenMagicList.Greed_Shard.copy(), 5), setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26),
        setStackSize(ForbiddenMagicList.Wrath_Shard.copy(), 3), setStackSize(MinecraftList.String.copy(), 1),
        setStackSize(TinkerConstructList.Miniature_Red_Heart.copy(), 1) };
    public static final FluidStack[] Baby_Cave_Spider_Drop_Fluid = createMobDropFluids(12);

    public static final ItemStack[] Baby_Enderman_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Baby_Enderman,
        setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(EssenceList.Crystallized_Essence_Alienis.copy(), 62),
        setStackSize(EssenceList.Crystallized_Essence_Aer.copy(), 72),
        setStackSize(EssenceList.Crystallized_Essence_Permutatio.copy(), 18),
        setStackSize(ForbiddenMagicList.Emerald_Fragment.copy(), 8),
        setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26), setStackSize(ForbiddenMagicList.Wrath_Shard.copy(), 3),
        setStackSize(ForbiddenMagicList.Greed_Shard.copy(), 5),
        setStackSize(TinkerConstructList.Miniature_Red_Heart.copy(), 1) };
    public static final FluidStack[] Baby_Enderman_Drop_Fluid = createMobDropFluids(15);

    public static final ItemStack[] Baby_Ghast_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Baby_Ghast,
        setStackSize(EssenceList.Crystallized_Essence_Ignis.copy(), 75),
        setStackSize(EssenceList.Crystallized_Essence_Spiritus.copy(), 37),
        setStackSize(MinecraftList.Gunpowder.copy(), 50), setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(ForbiddenMagicList.Emerald_Fragment.copy(), 8),
        setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26), setStackSize(ForbiddenMagicList.Wrath_Shard.copy(), 3),
        setStackSize(ForbiddenMagicList.Greed_Shard.copy(), 5),
        setStackSize(TinkerConstructList.Miniature_Red_Heart.copy(), 1) };
    public static final FluidStack[] Baby_Ghast_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Baby_Heatscar_Spider_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Baby_Heatscar_Spider, setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(EssenceList.Crystallized_Essence_Bestia.copy(), 75),
        setStackSize(EssenceList.Crystallized_Essence_Ignis.copy(), 50),
        setStackSize(EssenceList.Crystallized_Essence_Infernus.copy(), 18),
        setStackSize(EtFuturumRequiemList.Wither_Rose.copy(), 100),
        setStackSize(ForbiddenMagicList.Emerald_Fragment.copy(), 8),
        setStackSize(ForbiddenMagicList.Greed_Shard.copy(), 5), setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26),
        setStackSize(ForbiddenMagicList.Wrath_Shard.copy(), 3), setStackSize(NaturaList.Flamestring.copy(), 100),
        setStackSize(TinkerConstructList.Miniature_Red_Heart.copy(), 1) };
    public static final FluidStack[] Baby_Heatscar_Spider_Drop_Fluid = createMobDropFluids(16);

    public static final ItemStack[] Baby_Spider_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Baby_Spider,
        setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(EssenceList.Crystallized_Essence_Bestia.copy(), 75),
        setStackSize(EssenceList.Crystallized_Essence_Perditio.copy(), 37),
        setStackSize(EtFuturumRequiemList.Wither_Rose.copy(), 100),
        setStackSize(ForbiddenMagicList.Emerald_Fragment.copy(), 8),
        setStackSize(ForbiddenMagicList.Greed_Shard.copy(), 5), setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26),
        setStackSize(ForbiddenMagicList.Wrath_Shard.copy(), 3), setStackSize(MinecraftList.String.copy(), 50),
        setStackSize(TinkerConstructList.Miniature_Red_Heart.copy(), 1) };
    public static final FluidStack[] Baby_Spider_Drop_Fluid = createMobDropFluids(16);

    public static final ItemStack[] Banshee_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Banshee,
        setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(EssenceList.Crystallized_Essence_Exanimis.copy(), 37),
        setStackSize(EssenceList.Crystallized_Essence_Mortuus.copy(), 100),
        setStackSize(EssenceList.Crystallized_Essence_Sensus.copy(), 25),
        setStackSize(EtFuturumRequiemList.Wither_Rose.copy(), 100),
        setStackSize(ForbiddenMagicList.Emerald_Fragment.copy(), 8),
        setStackSize(ForbiddenMagicList.Greed_Shard.copy(), 5), setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26),
        setStackSize(ForbiddenMagicList.Wrath_Shard.copy(), 3),
        setStackSize(TinkerConstructList.Miniature_Red_Heart.copy(), 1),
        setStackSize(WitcheryList.Spectral_Dust.copy(), 25), setStackSize(WitcheryList.Torn_Page.copy(), 2) };
    public static final FluidStack[] Banshee_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Bat_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Bat,
        setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(EssenceList.Crystallized_Essence_Aer.copy(), 18),
        setStackSize(EssenceList.Crystallized_Essence_Bestia.copy(), 75),
        setStackSize(EssenceList.Crystallized_Essence_Volatus.copy(), 37),
        setStackSize(EtFuturumRequiemList.Wither_Rose.copy(), 100),
        setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26), setStackSize(WitcheryList.Wool_of_Bat.copy(), 33) };
    public static final FluidStack[] Bat_Drop_Fluid = createMobDropFluids(6);

    public static final ItemStack[] Bighorn_Sheep_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Bighorn_Sheep,
        setStackSize(EssenceList.Crystallized_Essence_Bestia.copy(), 50),
        setStackSize(EssenceList.Crystallized_Essence_Terra.copy(), 100),
        setStackSize(EtFuturumRequiemList.Wither_Rose.copy(), 100),
        setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26), setStackSize(MinecraftList.Wool.copy(), 100),
        setStackSize(PamsHarvestCraftList.Raw_Mutton.copy(), 83), setStackSize(WitcheryList.Raw_Lambchop.copy(), 75) };
    public static final FluidStack[] Bighorn_Sheep_Drop_Fluid = createMobDropFluids(8);

    public static final ItemStack[] Bile_Demon_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Bile_Demon,
        setStackSize(EtFuturumRequiemList.Wither_Rose.copy(), 100),
        setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26) };
    public static final FluidStack[] Bile_Demon_Drop_Fluid = createMobDropFluids(200);

    public static final ItemStack[] Bird_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Bird,
        setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(EssenceList.Crystallized_Essence_Bestia.copy(), 37),
        setStackSize(EssenceList.Crystallized_Essence_Sensus.copy(), 75),
        setStackSize(EssenceList.Crystallized_Essence_Volatus.copy(), 18),
        setStackSize(EtFuturumRequiemList.Wither_Rose.copy(), 100),
        setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26), setStackSize(MinecraftList.Feather, 100) };
    public static final FluidStack[] Bird_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Blackberry_Slime_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Blackberry_Slime,
        setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(EssenceList.Crystallized_Essence_Aqua.copy(), 100),
        setStackSize(EssenceList.Crystallized_Essence_Limus.copy(), 25),
        setStackSize(EssenceList.Crystallized_Essence_Potentia.copy(), 37),
        setStackSize(EtFuturumRequiemList.Wither_Rose.copy(), 100),
        setStackSize(ForbiddenMagicList.Emerald_Fragment.copy(), 8),
        setStackSize(ForbiddenMagicList.Greed_Shard.copy(), 5), setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26),
        setStackSize(ForbiddenMagicList.Wrath_Shard.copy(), 3), setStackSize(MinecraftList.Gunpowder.copy(), 100),
        setStackSize(MinecraftList.Ink_Sac.copy(), 33), setStackSize(MinecraftList.Slimeball.copy(), 100),
        setStackSize(TinkerConstructList.Miniature_Red_Heart.copy(), 1) };
    public static final FluidStack[] Blackberry_Slime_Drop_Fluid = createMobDropFluids(7);

    public static final ItemStack[] Blaze_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Blaze,
        setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50), setStackSize(DustList.Pyrotheum_Dust.copy(), 2),
        setStackSize(EssenceList.Crystallized_Essence_Alienis.copy(), 75),
        setStackSize(EssenceList.Crystallized_Essence_Ignis.copy(), 37),
        setStackSize(EtFuturumRequiemList.Wither_Rose.copy(), 100),
        setStackSize(ForbiddenMagicList.Emerald_Fragment.copy(), 8),
        setStackSize(ForbiddenMagicList.Greed_Shard.copy(), 5), setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26),
        setStackSize(ForbiddenMagicList.Wrath_Shard.copy(), 3), setStackSize(MinecraftList.Blaze_Rod.copy(), 50),
        setStackSize(TinkerConstructList.Miniature_Red_Heart.copy(), 1) };
    public static final FluidStack[] Blaze_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Blinding_Enderman_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Blinding_Enderman, setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(EssenceList.Crystallized_Essence_Aer.copy(), 12),
        setStackSize(EssenceList.Crystallized_Essence_Alienis.copy(), 37),
        setStackSize(EssenceList.Crystallized_Essence_Iter.copy(), 100),
        setStackSize(EssenceList.Crystallized_Essence_Tenebrae.copy(), 37),
        setStackSize(EtFuturumRequiemList.Wither_Rose.copy(), 100),
        setStackSize(ForbiddenMagicList.Emerald_Fragment.copy(), 8),
        setStackSize(ForbiddenMagicList.Greed_Shard.copy(), 5), setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26),
        setStackSize(ForbiddenMagicList.Wrath_Shard.copy(), 3), setStackSize(MinecraftList.Ender_Pearl.copy(), 50),
        setStackSize(MinecraftList.Ink_Sac.copy(), 50), setStackSize(ThaumicTinkererList.Ender_Shard.copy(), 3),
        setStackSize(TinkerConstructList.Miniature_Red_Heart.copy(), 1),
        setStackSize(WitcheryList.Torn_Page.copy(), 9) };
    public static final FluidStack[] Blinding_Enderman_Drop_Fluid = createMobDropFluids(40);

    public static final ItemStack[] Blinding_Silverfish_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Blinding_Silverfish, setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(EssenceList.Crystallized_Essence_Aqua.copy(), 100),
        setStackSize(EssenceList.Crystallized_Essence_Bestia.copy(), 50),
        setStackSize(EssenceList.Crystallized_Essence_Tenebrae.copy(), 18),
        setStackSize(EtFuturumRequiemList.Wither_Rose.copy(), 100),
        setStackSize(ForbiddenMagicList.Emerald_Fragment.copy(), 4),
        setStackSize(ForbiddenMagicList.Greed_Shard.copy(), 5), setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26),
        setStackSize(ForbiddenMagicList.Wrath_Shard.copy(), 3), setStackSize(MinecraftList.Ink_Sac.copy(), 33),
        setStackSize(ThaumcraftList.Silver_Nugget.copy(), 20),
        setStackSize(TinkerConstructList.Miniature_Red_Heart.copy(), 1) };
    public static final FluidStack[] Blinding_Silverfish_Drop_Fluid = createMobDropFluids(8);

    public static final ItemStack[] Block_and_Chain_Goblin_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Block_and_Chain_Goblin, setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(EssenceList.Crystallized_Essence_Bestia.copy(), 12),
        setStackSize(EssenceList.Crystallized_Essence_Telum.copy(), 75),
        setStackSize(EssenceList.Crystallized_Essence_Terra.copy(), 50),
        setStackSize(EssenceList.Crystallized_Essence_Tutamen.copy(), 18),
        setStackSize(EtFuturumRequiemList.Wither_Rose.copy(), 100),
        setStackSize(ForbiddenMagicList.Emerald_Fragment.copy(), 8),
        setStackSize(ForbiddenMagicList.Greed_Shard.copy(), 5), setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26),
        setStackSize(ForbiddenMagicList.Wrath_Shard.copy(), 3),
        setStackSize(TinkerConstructList.Miniature_Red_Heart.copy(), 1) };
    public static final FluidStack[] Block_and_Chain_Goblin_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Blue_Slime_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Blue_Slime,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Gelatinous_Slime, 75), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Blue_Slime_Drop_Fluid = createMobDropFluids(4);

    public static final ItemStack[] Blueberry_Slime_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Blueberry_Slime,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aqua, 62),
        itemOutput(EssenceList.Crystallized_Essence_Limus, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Slimeball, 100), itemOutput(MinecraftList.Light_Blue_Dye, 33),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Blueberry_Slime_Drop_Fluid = createMobDropFluids(1);

    public static final ItemStack[] Boulder_Fist_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Boulder_Fist,
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Boulder_Fist_Drop_Fluid = createMobDropFluids(50);

    public static final ItemStack[] Brown_Mooshroom_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Brown_Mooshroom,
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(MinecraftList.Leather, 100), itemOutput(MinecraftList.Raw_Beef, 100) };
    public static final FluidStack[] Brown_Mooshroom_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Brutish_Skeleton_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Brutish_Skeleton,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Exanimis, 31),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 9),
        itemOutput(EssenceList.Crystallized_Essence_Potentia, 37),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(IngotList.Iron_Ingot, 2), itemOutput(MinecraftList.Arrow, 100), itemOutput(MinecraftList.Bone, 100),
        itemOutput(MinecraftList.Flint, 50), itemOutput(MinecraftList.Skeleton_Skull, 15),
        itemOutput(MinecraftList.Wither_Skeleton_Skull, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Spectral_Dust, 4), itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Brutish_Skeleton_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Brutish_Zombie_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Brutish_Zombie,
        itemOutput(BloodMagicList.Heart, 1), itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Exanimis, 25),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 9),
        itemOutput(EssenceList.Crystallized_Essence_Potentia, 37),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(IngotList.Iron_Ingot, 2), itemOutput(MinecraftList.Flint, 50),
        itemOutput(MinecraftList.Rotten_Flesh, 100), itemOutput(MinecraftList.Zombie_Head, 4),
        itemOutput(ThaumcraftList.Zombie_Brain, 10), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Spectral_Dust, 3), itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Brutish_Zombie_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Brutish_Zombie_Pigman_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Brutish_Zombie_Pigman,
        // Drops only when the mob has weakness potion effect applied
        itemOutput(BloodMagicList.Heart, 1),
        // Drops only when the mob has weakness potion effect applied (III or higher)
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Exanimis, 37),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 100),
        itemOutput(EssenceList.Crystallized_Essence_Potentia, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(IngotList.Iron_Ingot, 2), itemOutput(MinecraftList.Flint, 50),
        itemOutput(MinecraftList.Gold_Nugget, 50), itemOutput(MinecraftList.Rotten_Flesh, 50),
        itemOutput(MinecraftList.Zombie_Head, 2), itemOutput(ThaumcraftList.Zombie_Brain, 10),
        itemOutput(ThaumicTinkererList.Nether_Shard, 6), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Spectral_Dust, 3), itemOutput(WitcheryList.Torn_Page, 9) };
    public static final FluidStack[] Brutish_Zombie_Pigman_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Butterfly_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Butterfly,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Butterfly_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Caramel_Slime_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Caramel_Slime,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aqua, 100),
        itemOutput(EssenceList.Crystallized_Essence_Limus, 25),
        itemOutput(EssenceList.Crystallized_Essence_Magneto, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Orange_Dye, 33), itemOutput(MinecraftList.Slimeball, 100),
        itemOutput(MinecraftList.Sugar, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Caramel_Slime_Drop_Fluid = createMobDropFluids(5);

    public static final ItemStack[] Carminite_Broodling_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Carminite_Broodling, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 75),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Spider_Eye, 33), itemOutput(MinecraftList.String, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Carminite_Broodling_Drop_Fluid = createMobDropFluids(7);

    public static final ItemStack[] Carminite_Ghastguard_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Carminite_Ghastguard, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Exanimis, 62),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Ghast_Tear, 50), itemOutput(MinecraftList.Gunpowder, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Carminite_Ghastguard_Drop_Fluid = createMobDropFluids(30);

    public static final ItemStack[] Carminite_Ghastling_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Carminite_Ghastling, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Exanimis, 50),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Ghast_Tear, 50), itemOutput(MinecraftList.Gunpowder, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Carminite_Ghastling_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Carminite_Golem_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Carminite_Golem,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Metallum, 75),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 62), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(IngotList.Iron_Ingot, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TwilightForestList.Towerwood_Planks, 100) };
    public static final FluidStack[] Carminite_Golem_Drop_Fluid = createMobDropFluids(40);

    public static final ItemStack[] Cat_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Cat,
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 9),
        itemOutput(EssenceList.Crystallized_Essence_Cognitio, 37),
        itemOutput(EssenceList.Crystallized_Essence_Motus, 25),
        itemOutput(EssenceList.Crystallized_Essence_Sensus, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Cat_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Cave_Spider_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Cave_Spider,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 100),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 18),
        itemOutput(EssenceList.Crystallized_Essence_Venenum, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Spider_Eye, 33), itemOutput(MinecraftList.String, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Cave_Spider_Drop_Fluid = createMobDropFluids(12);

    public static final ItemStack[] Cave_Troll_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Cave_Troll,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(TwilightForestList.Magic_Beans, 2) };
    public static final FluidStack[] Cave_Troll_Drop_Fluid = createMobDropFluids(30);

    public static final ItemStack[] Chaos_Guardian_Drop_Item = new ItemStack[] {
        // Drops only when the mob has weakness potion effect applied (III or higher)
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(DraconicEvolutionList.Draconium_Dust, 98),
        itemOutput(DraconicEvolutionList.Dragon_Heart, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(GTPlusPlusList.Dragonblood_Nugget, 207),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Chaos_Guardian_Drop_Fluid = createMobDropFluids(2000);

    public static final ItemStack[] Chicken_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Chicken,
        itemOutput(EssenceList.Crystallized_Essence_Aer, 18), itemOutput(EssenceList.Crystallized_Essence_Bestia, 100),
        itemOutput(EssenceList.Crystallized_Essence_Volatus, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(MinecraftList.Feather, 100),
        itemOutput(MinecraftList.Raw_Chicken, 100) };
    public static final FluidStack[] Chicken_Drop_Fluid = createMobDropFluids(4);

    public static final ItemStack[] Chocolate_Cow_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Chocolate_Cow,
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 62),
        itemOutput(EssenceList.Crystallized_Essence_Sensus, 31), itemOutput(EssenceList.Crystallized_Essence_Terra, 62),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(MinecraftList.Leather, 100), itemOutput(MinecraftList.Raw_Beef, 100) };
    public static final FluidStack[] Chocolate_Cow_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Chromatic_Sheep_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Chromatic_Sheep,
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 100),
        itemOutput(EssenceList.Crystallized_Essence_Permutatio, 12),
        itemOutput(EssenceList.Crystallized_Essence_Sensus, 25), itemOutput(EssenceList.Crystallized_Essence_Terra, 50),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(MinecraftList.Wool, 100), itemOutput(PamsHarvestCraftList.Raw_Mutton, 83),
        itemOutput(WitcheryList.Raw_Lambchop, 75) };
    public static final FluidStack[] Chromatic_Sheep_Drop_Fluid = createMobDropFluids(8);

    public static final ItemStack[] Cinder_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Cinder,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Alienis, 50),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Blaze_Rod, 50), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Cinder_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Concussion_Creeper_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Concussion_Creeper, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(DustList.Confusing_Powder, 33), itemOutput(ElectroMagicToolsList.Lightning_Summoner, 100),
        itemOutput(EnderZooList.Ender_Fragment, 33), itemOutput(EnderZooList.Confusing_Powder, 33),
        itemOutput(EssenceList.Crystallized_Essence_Herba, 12), itemOutput(EssenceList.Crystallized_Essence_Ignis, 100),
        itemOutput(EssenceList.Crystallized_Essence_Iter, 50),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 25), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Creeper_Head, 2), itemOutput(MinecraftList.Gunpowder, 33),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Creeper_Heart, 2) };
    public static final FluidStack[] Concussion_Creeper_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Conflagration_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Conflagration,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Alienis, 37),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 75),
        itemOutput(EssenceList.Crystallized_Essence_Infernus, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Blaze_Rod, 50), itemOutput(MinecraftList.Fire_Charge, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Conflagration_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Coven_Witch_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Coven_Witch,
        itemOutput(EssenceList.Crystallized_Essence_Cognitio, 25),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 100),
        itemOutput(EssenceList.Crystallized_Essence_Motus, 6),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 62),
        itemOutput(EssenceList.Crystallized_Essence_Spiritus, 9), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(MinecraftList.Glass_Bottle, 25),
        itemOutput(MinecraftList.Glowstone_Dust, 25), itemOutput(MinecraftList.Gunpowder, 25),
        itemOutput(MinecraftList.Redstone_Dust, 25), itemOutput(MinecraftList.Spider_Eye, 25),
        itemOutput(MinecraftList.Stick, 50), itemOutput(MinecraftList.Sugar, 25) };
    public static final FluidStack[] Coven_Witch_Drop_Fluid = createMobDropFluids(30);

    public static final ItemStack[] Cow_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Cow,
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 62), itemOutput(EssenceList.Crystallized_Essence_Terra, 62),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(MinecraftList.Leather, 100), itemOutput(MinecraftList.Raw_Beef, 100) };
    public static final FluidStack[] Cow_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Crawler_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Crawler,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Crawler_Drop_Fluid = createMobDropFluids(75);

    public static final ItemStack[] Creeper_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Creeper,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(ElectroMagicToolsList.Lightning_Summoner, 100),
        itemOutput(EssenceList.Crystallized_Essence_Herba, 100), itemOutput(EssenceList.Crystallized_Essence_Ignis, 50),
        itemOutput(EssenceList.Crystallized_Essence_Ira, 25), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Creeper_Head, 5), itemOutput(MinecraftList.Gunpowder, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Creeper_Heart, 2) };
    public static final FluidStack[] Creeper_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Crimson_Cleric_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Crimson_Cleric,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Alienis, 75),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 50),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 18), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(ThaumcraftList.Crimson_Rites, 2), itemOutput(ThaumcraftList.Gold_Coin, 20),
        itemOutput(ThaumcraftList.Knowledge_Fragment, 10), itemOutput(ThaumcraftList.Void_Seed, 10),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Crimson_Cleric_Drop_Fluid = createMobDropFluids(30);

    public static final ItemStack[] Crimson_Knight_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Crimson_Knight,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Alienis, 75),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 50),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 18), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(ThaumcraftList.Crimson_Rites, 2), itemOutput(ThaumcraftList.Gold_Coin, 20),
        itemOutput(ThaumcraftList.Knowledge_Fragment, 10), itemOutput(ThaumcraftList.Void_Seed, 10),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Crimson_Knight_Drop_Fluid = createMobDropFluids(36);

    public static final ItemStack[] Crimson_Portal_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Crimson_Portal,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(ThaumcraftList.Primordial_Pearl, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Crimson_Portal_Drop_Fluid = createMobDropFluids(500);

    public static final ItemStack[] Crystal_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Crystal,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(ElectroMagicToolsList.Lightning_Summoner, 100),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Creeper_Head, 2),
        itemOutput(MinecraftList.Gunpowder, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Creeper_Heart, 2) };
    public static final FluidStack[] Crystal_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Cursed_Enderman_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Cursed_Enderman,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aer, 12),
        itemOutput(EssenceList.Crystallized_Essence_Alienis, 37), itemOutput(EssenceList.Crystallized_Essence_Iter, 50),
        itemOutput(EssenceList.Crystallized_Essence_Venenum, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Ender_Pearl, 50), itemOutput(MinecraftList.Fermented_Spider_Eye, 6),
        itemOutput(MinecraftList.Glistering_Melon, 6), itemOutput(MinecraftList.Gunpowder, 6),
        itemOutput(MinecraftList.Spider_Eye, 6), itemOutput(MinecraftList.Sugar, 6),
        itemOutput(ThaumicTinkererList.Ender_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Torn_Page, 9) };
    public static final FluidStack[] Cursed_Enderman_Drop_Fluid = createMobDropFluids(40);

    public static final ItemStack[] Dark_Creeper_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Dark_Creeper,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(ElectroMagicToolsList.Lightning_Summoner, 100),
        itemOutput(EssenceList.Crystallized_Essence_Herba, 25), itemOutput(EssenceList.Crystallized_Essence_Ignis, 100),
        itemOutput(EssenceList.Crystallized_Essence_Tenebrae, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Creeper_Head, 2), itemOutput(MinecraftList.Gunpowder, 100),
        itemOutput(MinecraftList.Torch, 75), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Creeper_Heart, 2) };
    public static final FluidStack[] Dark_Creeper_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Death_Creeper_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Death_Creeper,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(ElectroMagicToolsList.Lightning_Summoner, 100),
        itemOutput(EssenceList.Crystallized_Essence_Herba, 25), itemOutput(EssenceList.Crystallized_Essence_Ignis, 50),
        itemOutput(EssenceList.Crystallized_Essence_Mortuus, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Creeper_Head, 2), itemOutput(MinecraftList.Gunpowder, 100),
        itemOutput(MinecraftList.TNT, 2), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Creeper_Heart, 2) };
    public static final FluidStack[] Death_Creeper_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Death_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Death,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Mortuus, 83),
        itemOutput(EssenceList.Crystallized_Essence_Spiritus, 62), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Bone, 100),
        itemOutput(MinecraftList.Book, 100), itemOutput(MinecraftList.Skeleton_Skull, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Binkys_Skull, 100),
        itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Death_Drop_Fluid = createMobDropFluids(1000);

    public static final ItemStack[] Death_Tome_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Death_Tome,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Cognitio, 31),
        itemOutput(EssenceList.Crystallized_Essence_Spiritus, 50),
        itemOutput(EssenceList.Crystallized_Essence_Vinculum, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Book, 80), itemOutput(MinecraftList.Book_and_Quill, 20),
        itemOutput(MinecraftList.Paper, 100), itemOutput(NewHorizonsCoreModList.Lich_Bone_Chip, 49),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(TwilightForestList.Magic_Map_Focus, 2) };
    public static final FluidStack[] Death_Tome_Drop_Fluid = createMobDropFluids(30);

    public static final ItemStack[] Demon_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Demon,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 1),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 37), itemOutput(EssenceList.Crystallized_Essence_Lucrum, 3),
        itemOutput(EssenceList.Crystallized_Essence_Mortuus, 87), itemOutput(EssenceList.Crystallized_Essence_Motus, 6),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 1),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 25),
        itemOutput(EssenceList.Crystallized_Essence_Sensus, 3), itemOutput(EssenceList.Crystallized_Essence_Vacuos, 50),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(MinecraftList.Magma_Cream, 50), itemOutput(WitcheryList.Demon_Heart, 33) };
    public static final FluidStack[] Demon_Drop_Fluid = createMobDropFluids(100);

    public static final ItemStack[] Demon_Grunt_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Demon_Grunt,
        itemOutput(BloodMagicList.Life_Shard, 30), itemOutput(BloodMagicList.Soul_Shard, 30),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Demon_Grunt_Drop_Fluid = createMobDropFluids(200);

    public static final ItemStack[] Demon_Grunt_Guardian_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Demon_Grunt_Guardian, itemOutput(BloodMagicList.Life_Shard, 30),
        itemOutput(BloodMagicList.Soul_Shard, 30), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Demon_Grunt_Guardian_Drop_Fluid = createMobDropFluids(200);

    public static final ItemStack[] Desert_Spider_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Desert_Spider,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 31),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 12),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 75),
        itemOutput(EssenceList.Crystallized_Essence_Venenum, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Leather, 50), itemOutput(MinecraftList.Spider_Eye, 33),
        itemOutput(MinecraftList.String, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Desert_Spider_Drop_Fluid = createMobDropFluids(16);

    public static final ItemStack[] Dire_Wolf_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Dire_Wolf,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 31),
        itemOutput(EssenceList.Crystallized_Essence_Ira, 37), itemOutput(EssenceList.Crystallized_Essence_Terra, 62),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Bone, 33),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Tongue_of_Dog, 66) };
    public static final FluidStack[] Dire_Wolf_Drop_Fluid = createMobDropFluids(16);

    public static final ItemStack[] Dirt_Creeper_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Dirt_Creeper,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(ElectroMagicToolsList.Lightning_Summoner, 100),
        itemOutput(EssenceList.Crystallized_Essence_Herba, 25), itemOutput(EssenceList.Crystallized_Essence_Ignis, 100),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Bread, 33), itemOutput(MinecraftList.Creeper_Head, 2),
        itemOutput(MinecraftList.Dirt, 100), itemOutput(MinecraftList.Gunpowder, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Creeper_Heart, 2) };
    public static final FluidStack[] Dirt_Creeper_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Doom_Creeper_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Doom_Creeper,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(ElectroMagicToolsList.Lightning_Summoner, 100),
        itemOutput(EssenceList.Crystallized_Essence_Herba, 25), itemOutput(EssenceList.Crystallized_Essence_Ignis, 100),
        itemOutput(EssenceList.Crystallized_Essence_Potentia, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Bone, 33), itemOutput(MinecraftList.Creeper_Head, 2),
        itemOutput(MinecraftList.Ghast_Tear, 2), itemOutput(MinecraftList.Gunpowder, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Creeper_Heart, 2) };
    public static final FluidStack[] Doom_Creeper_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Doppelg_nger_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Doppelg_nger,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Exanimis, 37),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 100),
        itemOutput(EssenceList.Crystallized_Essence_Vitium, 18), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(MinecraftList.Rotten_Flesh, 100) };
    public static final FluidStack[] Doppelg_nger_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Drowning_Creeper_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Drowning_Creeper,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(ElectroMagicToolsList.Lightning_Summoner, 100),
        itemOutput(EssenceList.Crystallized_Essence_Aqua, 75), itemOutput(EssenceList.Crystallized_Essence_Herba, 25),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Bucket, 33), itemOutput(MinecraftList.Creeper_Head, 2),
        itemOutput(MinecraftList.Gold_Nugget, 33), itemOutput(MinecraftList.Gunpowder, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Creeper_Heart, 2) };
    public static final FluidStack[] Drowning_Creeper_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Earth_Demon_Grunt_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Earth_Demon_Grunt, itemOutput(BloodMagicList.Life_Shard, 30),
        itemOutput(BloodMagicList.Soul_Shard, 30), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Earth_Demon_Grunt_Drop_Fluid = createMobDropFluids(200);

    public static final ItemStack[] Earth_Demon_Grunt_Guardian_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Earth_Demon_Grunt_Guardian, itemOutput(BloodMagicList.Life_Shard, 30),
        itemOutput(BloodMagicList.Soul_Shard, 30), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Earth_Demon_Grunt_Guardian_Drop_Fluid = createMobDropFluids(200);

    public static final ItemStack[] Earth_Elemental_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Earth_Elemental,
        itemOutput(BloodMagicList.Demon_Blood_Shard, 40), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Earth_Elemental_Drop_Fluid = createMobDropFluids(100);

    public static final ItemStack[] Eldritch_Crab_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Eldritch_Crab,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Ender_Pearl, 33), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Eldritch_Crab_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Eldritch_Guardian_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Eldritch_Guardian, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Alienis, 75),
        itemOutput(EssenceList.Crystallized_Essence_Exanimis, 37),
        itemOutput(EssenceList.Crystallized_Essence_Mortuus, 50), itemOutput(EssenceList.Ethereal_Essence_Alienis, 50),
        itemOutput(EssenceList.Ethereal_Essence_Exanimis, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(ThaumcraftList.Eldritch_Eye, 2), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Eldritch_Guardian_Drop_Fluid = createMobDropFluids(50);

    public static final ItemStack[] Elle_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Elle,
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Elle_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Ember_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Ember,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Alienis, 37),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 75),
        itemOutput(EssenceList.Crystallized_Essence_Strontio, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Blaze_Rod, 50), itemOutput(MinecraftList.Coal, 50),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Ember_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Ender_Creeper_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Ender_Creeper,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(ElectroMagicToolsList.Lightning_Summoner, 100),
        itemOutput(EssenceList.Crystallized_Essence_Alienis, 18),
        itemOutput(EssenceList.Crystallized_Essence_Herba, 50), itemOutput(EssenceList.Crystallized_Essence_Ignis, 100),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Creeper_Head, 2),
        itemOutput(MinecraftList.Ender_Pearl, 50), itemOutput(MinecraftList.Gunpowder, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Creeper_Heart, 2) };
    public static final FluidStack[] Ender_Creeper_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Ender_Demon_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Ender_Demon,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aer, 75),
        itemOutput(EssenceList.Crystallized_Essence_Alienis, 75),
        itemOutput(EssenceList.Crystallized_Essence_Tempestas, 18),
        itemOutput(EssenceList.Crystallized_Essence_Volatus, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100),
        itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Ender_Demon_Drop_Fluid = createMobDropFluids(400);

    public static final ItemStack[] Ender_Dragon_1_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(DraconicEvolutionList.Draconium_Dust, 98),
        itemOutput(DraconicEvolutionList.Dragon_Heart, 100), itemOutput(EssenceList.Crystallized_Essence_Alienis, 91),
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 91),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 68),
        itemOutput(EssenceList.Crystallized_Essence_Superbia, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(GTPlusPlusList.Dragonblood_Nugget, 207),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Ender_Dragon_1_Drop_Fluid = createMobDropFluids(200);

    public static final ItemStack[] Ender_Dragon_2_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(DraconicEvolutionList.Draconium_Dust, 98),
        itemOutput(DraconicEvolutionList.Dragon_Heart, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(IngotList.Dragonblood_Ingot, 450),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Ender_Dragon_2_Drop_Fluid = createMobDropFluids(200);

    public static final ItemStack[] Ender_Dragon_3_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(DraconicEvolutionList.Draconium_Dust, 98),
        itemOutput(DraconicEvolutionList.Dragon_Heart, 100), itemOutput(EssenceList.Crystallized_Essence_Alienis, 91),
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 91),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 68), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(GTPlusPlusList.Dragonblood_Nugget, 207),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Ender_Dragon_3_Drop_Fluid = createMobDropFluids(200);

    public static final ItemStack[] Ender_Dragon_4_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(DraconicEvolutionList.Draconium_Dust, 98),
        itemOutput(DraconicEvolutionList.Dragon_Heart, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(GTPlusPlusList.Dragonblood_Nugget, 2625),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Ender_Dragon_4_Drop_Fluid = createMobDropFluids(330);

    public static final ItemStack[] Ender_Guardian_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Ender_Guardian,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aer, 100),
        itemOutput(EssenceList.Crystallized_Essence_Alienis, 50),
        itemOutput(EssenceList.Crystallized_Essence_Mortuus, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(HardcoreEnderExpansionList.Obsidian_Fragment, 100), itemOutput(MinecraftList.Ender_Pearl, 25),
        itemOutput(MinecraftList.Obsidian, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Ender_Guardian_Drop_Fluid = createMobDropFluids(100);

    public static final ItemStack[] Endermage_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Endermage,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aer, 100),
        itemOutput(EssenceList.Crystallized_Essence_Alienis, 75), itemOutput(EssenceList.Crystallized_Essence_Iter, 25),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 18),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Endermage_Drop_Fluid = createMobDropFluids(80);

    public static final ItemStack[] Enderman_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Enderman,
        // Drops only when the mob has weakness potion effect applied (III or higher)
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aer, 25),
        itemOutput(EssenceList.Crystallized_Essence_Alienis, 75),
        itemOutput(EssenceList.Crystallized_Essence_Invidia, 9), itemOutput(EssenceList.Crystallized_Essence_Iter, 50),
        itemOutput(EssenceList.Crystallized_Essence_Superbia, 18), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(HardcoreEnderExpansionList.Enderman_Head, 2), itemOutput(MinecraftList.Ender_Pearl, 50),
        itemOutput(ThaumicTinkererList.Ender_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Torn_Page, 9) };
    public static final FluidStack[] Enderman_Drop_Fluid = createMobDropFluids(40);

    public static final ItemStack[] Enderminy_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Enderminy,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EnderZooList.Ender_Fragment, 30),
        itemOutput(EssenceList.Crystallized_Essence_Aer, 18), itemOutput(EssenceList.Crystallized_Essence_Alienis, 50),
        itemOutput(EssenceList.Crystallized_Essence_Iter, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Ender_Pearl, 50), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Enderminy_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Endermite_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Endermite,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Alienis, 37),
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 75), itemOutput(EssenceList.Crystallized_Essence_Iter, 18),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Endermite_Drop_Fluid = createMobDropFluids(8);

    public static final ItemStack[] Endersteed_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Endersteed,
        itemOutput(EssenceList.Crystallized_Essence_Alienis, 75),
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 62), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(MinecraftList.Leather, 100) };
    public static final FluidStack[] Endersteed_Drop_Fluid = createMobDropFluids(53);

    public static final ItemStack[] Ent_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Ent,
        itemOutput(BiomesOPlentList.Moss, 100), itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Arbor, 62),
        itemOutput(EssenceList.Crystallized_Essence_Cognitio, 6),
        itemOutput(EssenceList.Crystallized_Essence_Herba, 100), itemOutput(EssenceList.Crystallized_Essence_Motus, 12),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 25),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TwilightForestList.Moss_Patch, 100), itemOutput(WitcheryList.Alder_Sapling, 33),
        itemOutput(WitcheryList.Ent_Twig, 100), itemOutput(WitcheryList.Hawthorn_Sapling, 33),
        itemOutput(WitcheryList.Rowan_Sapling, 33) };
    public static final FluidStack[] Ent_Drop_Fluid = createMobDropFluids(200);

    public static final ItemStack[] Evolved_Blaze_Boss_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Evolved_Blaze_Boss, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Pride_Shard, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Evolved_Blaze_Boss_Drop_Fluid = createMobDropFluids(900);

    public static final ItemStack[] Evolved_Blaze_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Evolved_Blaze,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Blaze_Rod, 50), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Evolved_Blaze_Drop_Fluid = createMobDropFluids(30);

    public static final ItemStack[] Evolved_Cold_Blaze_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Evolved_Cold_Blaze, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(DustList.Blizz_Dust, 50), itemOutput(DustList.Cryotheum_Dust, 2),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(GTPPList.Blizz_Rod, 25),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Evolved_Cold_Blaze_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Evolved_Creeper_Boss_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Evolved_Creeper_Boss_Drop_Fluid = createMobDropFluids(600);

    public static final ItemStack[] Evolved_Creeper_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Evolved_Creeper,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(ElectroMagicToolsList.Lightning_Summoner, 100),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Creeper_Head, 2),
        itemOutput(MinecraftList.Ice, 1), itemOutput(MinecraftList.Redstone_Dust, 100),
        itemOutput(MinecraftList.Sand, 1), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Creeper_Heart, 2) };
    public static final FluidStack[] Evolved_Creeper_Drop_Fluid = createMobDropFluids(25);

    public static final ItemStack[] Evolved_Crystal_Boss_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100),
        itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Evolved_Crystal_Boss_Drop_Fluid = createMobDropFluids(1950);

    public static final ItemStack[] Evolved_Enderman_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Evolved_Enderman,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(GalacticraftList.Oxygen_Concentrator, 1), itemOutput(MinecraftList.Ender_Pearl, 50),
        itemOutput(MinecraftList.Eye_of_Ender, 1), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Evolved_Enderman_Drop_Fluid = createMobDropFluids(40);

    public static final ItemStack[] Evolved_Fire_Creeper_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Evolved_Fire_Creeper, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(ElectroMagicToolsList.Lightning_Summoner, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Creeper_Head, 2), itemOutput(MinecraftList.Gunpowder, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Creeper_Heart, 2) };
    public static final FluidStack[] Evolved_Fire_Creeper_Drop_Fluid = createMobDropFluids(25);

    public static final ItemStack[] Evolved_Fire_Skeleton_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Evolved_Fire_Skeleton, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Arrow, 100),
        itemOutput(MinecraftList.Bone, 100), itemOutput(MinecraftList.Skeleton_Skull, 15),
        itemOutput(MinecraftList.Wither_Skeleton_Skull, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Spectral_Dust, 4), itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Evolved_Fire_Skeleton_Drop_Fluid = createMobDropFluids(25);

    public static final ItemStack[] Evolved_Fire_Spider_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Evolved_Fire_Spider, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Spider_Eye, 33),
        itemOutput(MinecraftList.String, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Evolved_Fire_Spider_Drop_Fluid = createMobDropFluids(22);

    public static final ItemStack[] Evolved_Ghast_Boss_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100),
        itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Evolved_Ghast_Boss_Drop_Fluid = createMobDropFluids(1350);

    public static final ItemStack[] Evolved_Skeleton_Boss_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Evolved_Skeleton_Boss_Drop_Fluid = createMobDropFluids(450);

    public static final ItemStack[] Evolved_Skeleton_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Evolved_Skeleton,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(GalacticraftList.Oxygen_Pipe, 1), itemOutput(GalacticraftList.Tin_Canister, 1),
        itemOutput(MinecraftList.Arrow, 33), itemOutput(MinecraftList.Bone, 33),
        itemOutput(MinecraftList.Skeleton_Skull, 15), itemOutput(MinecraftList.Wither_Skeleton_Skull, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Spectral_Dust, 4),
        itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Evolved_Skeleton_Drop_Fluid = createMobDropFluids(25);

    public static final ItemStack[] Evolved_Slime_Boss_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Evolved_Slime_Boss_Drop_Fluid = createMobDropFluids(2700);

    public static final ItemStack[] Evolved_Spider_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Evolved_Spider,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(GalacticraftList.Cheese_Curd, 1), itemOutput(MinecraftList.Fermented_Spider_Eye, 1),
        itemOutput(MinecraftList.Spider_Eye, 33), itemOutput(MinecraftList.String, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Evolved_Spider_Drop_Fluid = createMobDropFluids(22);

    public static final ItemStack[] Evolved_Wolf_Boss_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Tongue_of_Dog, 66),
        itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Evolved_Wolf_Boss_Drop_Fluid = createMobDropFluids(1200);

    public static final ItemStack[] Evolved_Zombie_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Evolved_Zombie,
        itemOutput(BloodMagicList.Heart, 1), itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(GalacticraftList.Raw_Meteoric_Iron, 1),
        itemOutput(MinecraftList.Carrot, 1), itemOutput(MinecraftList.Rotten_Flesh, 75),
        itemOutput(MinecraftList.Zombie_Head, 4), itemOutput(ThaumcraftList.Zombie_Brain, 10),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Spectral_Dust, 3),
        itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Evolved_Zombie_Drop_Fluid = createMobDropFluids(30);

    public static final ItemStack[] Eye_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Eye,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Eye_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Faint_Ghast_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Faint_Ghast,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aer, 18),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 100),
        itemOutput(EssenceList.Crystallized_Essence_Spiritus, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Ghast_Tear, 50), itemOutput(MinecraftList.Gunpowder, 100),
        itemOutput(MinecraftList.Slimeball, 50), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Faint_Ghast_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Fake_Creeper_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Fake_Creeper,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(ElectroMagicToolsList.Lightning_Summoner, 100),
        itemOutput(EssenceList.Crystallized_Essence_Herba, 100), itemOutput(EssenceList.Crystallized_Essence_Ignis, 37),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Creeper_Head, 2),
        itemOutput(MinecraftList.Gunpowder, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Creeper_Heart, 2) };
    public static final FluidStack[] Fake_Creeper_Drop_Fluid = createMobDropFluids(100);

    public static final ItemStack[] Fallen_Angel_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Fallen_Angel,
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Fallen_Angel_Drop_Fluid = createMobDropFluids(50);

    public static final ItemStack[] Fallen_Knight_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Fallen_Knight,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Exanimis, 50),
        itemOutput(EssenceList.Crystallized_Essence_Gloria, 9),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 18),
        itemOutput(EssenceList.Crystallized_Essence_Tutamen, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Bone, 50), itemOutput(MinecraftList.Rotten_Flesh, 50),
        itemOutput(MinecraftList.Skeleton_Skull, 15), itemOutput(MinecraftList.Wither_Skeleton_Skull, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Spectral_Dust, 4),
        itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Fallen_Knight_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Familiar_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Familiar,
        itemOutput(EssenceList.Crystallized_Essence_Auram, 31), itemOutput(EssenceList.Crystallized_Essence_Bestia, 62),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 62),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Familiar_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Fighter_Ghast_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Fighter_Ghast,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Ignis, 50),
        itemOutput(EssenceList.Crystallized_Essence_Spiritus, 25),
        itemOutput(EssenceList.Crystallized_Essence_Telum, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(IngotList.Iron_Ingot, 33), itemOutput(MinecraftList.Ghast_Tear, 50),
        itemOutput(MinecraftList.Gunpowder, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Fighter_Ghast_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Fire_Beetle_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Fire_Beetle,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(DustList.Fiery_Steel_Dust, 5),
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 50),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Blaze_Powder, 50), itemOutput(MinecraftList.Blaze_Rod, 10),
        itemOutput(MinecraftList.Gunpowder, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TwilightForestList.Fiery_Ingot, 1) };
    public static final FluidStack[] Fire_Beetle_Drop_Fluid = createMobDropFluids(25);

    public static final ItemStack[] Fire_Creeper_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Fire_Creeper,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(ElectroMagicToolsList.Lightning_Summoner, 100),
        itemOutput(EssenceList.Crystallized_Essence_Herba, 50), itemOutput(EssenceList.Crystallized_Essence_Ignis, 62),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Coal, 33),
        itemOutput(MinecraftList.Creeper_Head, 2), itemOutput(MinecraftList.Fire_Charge, 50),
        itemOutput(MinecraftList.Gunpowder, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Creeper_Heart, 2) };
    public static final FluidStack[] Fire_Creeper_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Fire_Demon_Grunt_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Fire_Demon_Grunt,
        itemOutput(BloodMagicList.Life_Shard, 30), itemOutput(BloodMagicList.Soul_Shard, 30),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Fire_Demon_Grunt_Drop_Fluid = createMobDropFluids(200);

    public static final ItemStack[] Fire_Demon_Grunt_Guardian_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Fire_Demon_Grunt_Guardian, itemOutput(BloodMagicList.Life_Shard, 30),
        itemOutput(BloodMagicList.Soul_Shard, 30), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Fire_Demon_Grunt_Guardian_Drop_Fluid = createMobDropFluids(200);

    public static final ItemStack[] Fire_Elemental_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Fire_Elemental,
        itemOutput(BloodMagicList.Demon_Blood_Shard, 40), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Fire_Elemental_Drop_Fluid = createMobDropFluids(100);

    public static final ItemStack[] Fire_Golem_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Fire_Golem,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Alienis, 37),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 31),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 9),
        itemOutput(EssenceList.Crystallized_Essence_Tenebrae, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(HardcoreEnderExpansionList.Fiery_Essence, 83), itemOutput(MinecraftList.Fire_Charge, 50),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Fire_Golem_Drop_Fluid = createMobDropFluids(42);

    public static final ItemStack[] Fire_Skeleton_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Fire_Skeleton,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Exanimis, 31),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 9), itemOutput(EssenceList.Crystallized_Essence_Ignis, 37),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Arrow, 100), itemOutput(MinecraftList.Bone, 100), itemOutput(MinecraftList.Coal, 33),
        itemOutput(MinecraftList.Skeleton_Skull, 15), itemOutput(MinecraftList.Wither_Skeleton_Skull, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Spectral_Dust, 4),
        itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Fire_Skeleton_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Fire_Zombie_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Fire_Zombie,
        itemOutput(BloodMagicList.Heart, 1), itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Exanimis, 25),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 9), itemOutput(EssenceList.Crystallized_Essence_Ignis, 37),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(IngotList.Iron_Ingot, 1), itemOutput(MinecraftList.Carrot, 1), itemOutput(MinecraftList.Coal, 33),
        itemOutput(MinecraftList.Potato, 1), itemOutput(MinecraftList.Rotten_Flesh, 100),
        itemOutput(MinecraftList.Zombie_Head, 4), itemOutput(ThaumcraftList.Zombie_Brain, 10),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Spectral_Dust, 3),
        itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Fire_Zombie_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Firebat_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Firebat,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 100),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 25),
        itemOutput(EssenceList.Crystallized_Essence_Volatus, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Gunpowder, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Wool_of_Bat, 33) };
    public static final FluidStack[] Firebat_Drop_Fluid = createMobDropFluids(5);

    public static final ItemStack[] Firefly_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Firefly,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aer, 18),
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 75),
        itemOutput(EssenceList.Crystallized_Essence_Volatus, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(TwilightForestList.Firefly, 75) };
    public static final FluidStack[] Firefly_Drop_Fluid = createMobDropFluids(6);

    public static final ItemStack[] Fishing_Silverfish_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Fishing_Silverfish, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Aqua, 100), itemOutput(EssenceList.Crystallized_Essence_Bestia, 25),
        itemOutput(EssenceList.Crystallized_Essence_Instrumentum, 37),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 4),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Raw_Cod, 33),
        itemOutput(ThaumcraftList.Silver_Nugget, 20), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Fishing_Silverfish_Drop_Fluid = createMobDropFluids(8);

    public static final ItemStack[] Fishing_Zombie_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Fishing_Zombie,
        itemOutput(BloodMagicList.Heart, 1), itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Exanimis, 50),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 18),
        itemOutput(EssenceList.Crystallized_Essence_Instrumentum, 9),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(IngotList.Iron_Ingot, 1), itemOutput(MinecraftList.Carrot, 1), itemOutput(MinecraftList.Potato, 1),
        itemOutput(MinecraftList.Raw_Cod, 50), itemOutput(MinecraftList.Rotten_Flesh, 100),
        itemOutput(MinecraftList.Zombie_Head, 4), itemOutput(ThaumcraftList.Zombie_Brain, 10),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Spectral_Dust, 3),
        itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Fishing_Zombie_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Fishing_Zombie_Pigman_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Fishing_Zombie_Pigman, itemOutput(BloodMagicList.Heart, 1),
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Exanimis, 75),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 100),
        itemOutput(EssenceList.Crystallized_Essence_Instrumentum, 18),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(IngotList.Gold_Ingot, 2),
        itemOutput(MinecraftList.Cooked_Cod, 50), itemOutput(MinecraftList.Gold_Nugget, 50),
        itemOutput(MinecraftList.Rotten_Flesh, 50), itemOutput(MinecraftList.Zombie_Head, 2),
        itemOutput(ThaumcraftList.Zombie_Brain, 10), itemOutput(ThaumicTinkererList.Nether_Shard, 6),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Spectral_Dust, 3),
        itemOutput(WitcheryList.Torn_Page, 9) };
    public static final FluidStack[] Fishing_Zombie_Pigman_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Flame_Imp_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Flame_Imp,
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 1), itemOutput(EssenceList.Crystallized_Essence_Ignis, 62),
        itemOutput(EssenceList.Crystallized_Essence_Lucrum, 6), itemOutput(EssenceList.Crystallized_Essence_Motus, 12),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 1),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 56),
        itemOutput(EssenceList.Crystallized_Essence_Sensus, 6),
        itemOutput(EssenceList.Crystallized_Essence_Vacuos, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Flame_Imp_Drop_Fluid = createMobDropFluids(50);

    public static final ItemStack[] Flying_Cave_Spider_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Flying_Cave_Spider, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 62),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 25),
        itemOutput(EssenceList.Crystallized_Essence_Venenum, 75),
        itemOutput(EssenceList.Crystallized_Essence_Volatus, 9), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Feather, 50), itemOutput(MinecraftList.Spider_Eye, 33),
        itemOutput(MinecraftList.String, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Flying_Cave_Spider_Drop_Fluid = createMobDropFluids(12);

    public static final ItemStack[] Flying_Silverfish_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Flying_Silverfish, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Aqua, 100), itemOutput(EssenceList.Crystallized_Essence_Bestia, 50),
        itemOutput(EssenceList.Crystallized_Essence_Volatus, 18), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 4), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(IngotList.Silver_Ingot, 3), itemOutput(MinecraftList.Feather, 33),
        itemOutput(ThaumcraftList.Silver_Nugget, 20), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Flying_Silverfish_Drop_Fluid = createMobDropFluids(8);

    public static final ItemStack[] Flying_Spider_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Flying_Spider,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 62),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 50),
        itemOutput(EssenceList.Crystallized_Essence_Volatus, 18), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Feather, 33), itemOutput(MinecraftList.Spider_Eye, 33),
        itemOutput(MinecraftList.String, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Flying_Spider_Drop_Fluid = createMobDropFluids(16);

    public static final ItemStack[] Forest_Bunny_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Forest_Bunny,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 50),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(PamsHarvestCraftList.Raw_Rabbit, 56) };
    public static final FluidStack[] Forest_Bunny_Drop_Fluid = createMobDropFluids(3);

    public static final ItemStack[] Forest_Raven_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Forest_Raven,
        itemOutput(EssenceList.Crystallized_Essence_Aer, 18), itemOutput(EssenceList.Crystallized_Essence_Bestia, 100),
        itemOutput(EssenceList.Crystallized_Essence_Volatus, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(TwilightForestList.Ravens_Feather, 100) };
    public static final FluidStack[] Forest_Raven_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Forest_Squirrel_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Forest_Squirrel,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 50),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Forest_Squirrel_Drop_Fluid = createMobDropFluids(1);

    public static final ItemStack[] Fox_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Fox,
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(WitcheryList.Tongue_of_Dog, 33) };
    public static final FluidStack[] Fox_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Furious_Zombie_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Furious_Zombie,
        itemOutput(BloodMagicList.Heart, 1), itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Cognitio, 18),
        itemOutput(EssenceList.Crystallized_Essence_Exanimis, 75),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 50),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 12), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(IngotList.Thaumium_Ingot, 1), itemOutput(MinecraftList.Carrot, 1),
        itemOutput(MinecraftList.Potato, 1), itemOutput(MinecraftList.Rotten_Flesh, 100),
        itemOutput(MinecraftList.Zombie_Head, 4), itemOutput(ThaumcraftList.Amber, 1),
        itemOutput(ThaumcraftList.Zombie_Brain, 50), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Spectral_Dust, 3), itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Furious_Zombie_Drop_Fluid = createMobDropFluids(60);

    public static final ItemStack[] Gastropod_Villager_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Gastropod_Villager, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Gastropod_Villager_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Gatling_Skeleton_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Gatling_Skeleton,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Exanimis, 15),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 4),
        itemOutput(EssenceList.Crystallized_Essence_Machina, 37),
        itemOutput(EssenceList.Crystallized_Essence_Motus, 18), itemOutput(EssenceList.Crystallized_Essence_Terra, 75),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Arrow, 83),
        itemOutput(MinecraftList.Bone, 100), itemOutput(MinecraftList.Gunpowder, 33),
        itemOutput(MinecraftList.Skeleton_Skull, 15), itemOutput(MinecraftList.Wither_Skeleton_Skull, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Spectral_Dust, 4),
        itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Gatling_Skeleton_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Ghast_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Ghast,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Exanimis, 62),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 50),
        itemOutput(EssenceList.Crystallized_Essence_Infernus, 31), itemOutput(EssenceList.Crystallized_Essence_Ira, 15),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Ghast_Tear, 75),
        itemOutput(MinecraftList.Gunpowder, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Ghast_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Ghost_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Ghost,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Ghost_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Ghost_Spider_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Ghost_Spider,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 62),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 25),
        itemOutput(EssenceList.Crystallized_Essence_Spiritus, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Slimeball, 33), itemOutput(MinecraftList.Spider_Eye, 33),
        itemOutput(MinecraftList.String, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Ghost_Spider_Drop_Fluid = createMobDropFluids(16);

    public static final ItemStack[] Giant_Miner_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Giant_Miner,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Giant_Miner_Drop_Fluid = createMobDropFluids(80);

    public static final ItemStack[] Giant_Skeleton_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Giant_Skeleton,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Exanimis, 100),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 25),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Arrow, 100), itemOutput(MinecraftList.Bone, 83),
        itemOutput(MinecraftList.Skeleton_Skull, 15), itemOutput(MinecraftList.Wither_Skeleton_Skull, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Spectral_Dust, 4),
        itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Giant_Skeleton_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Giant_Spider_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Giant_Spider,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 75),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 62), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Spider_Eye, 33), itemOutput(MinecraftList.String, 83),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Giant_Spider_Drop_Fluid = createMobDropFluids(16);

    public static final ItemStack[] Giant_Taintacle_Drop_Item = new ItemStack[] {
        // Drops only when the mob has weakness potion effect applied (III or higher)
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Tainted_Blood_Shard, 50), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(ThaumcraftList.Primordial_Pearl, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Giant_Taintacle_Drop_Fluid = createMobDropFluids(125);

    public static final ItemStack[] Giant_Zombie_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Giant_Zombie,
        itemOutput(BloodMagicList.Heart, 1), itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Exanimis, 75),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 25),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(IngotList.Iron_Ingot, 1), itemOutput(MinecraftList.Carrot, 1), itemOutput(MinecraftList.Potato, 1),
        itemOutput(MinecraftList.Rotten_Flesh, 83), itemOutput(MinecraftList.Zombie_Head, 4),
        itemOutput(ThaumcraftList.Zombie_Brain, 10), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Spectral_Dust, 3), itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Giant_Zombie_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Giant_Zombie_Pigman_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Giant_Zombie_Pigman, itemOutput(BloodMagicList.Heart, 1),
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Exanimis, 100),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 62), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(IngotList.Gold_Ingot, 2), itemOutput(MinecraftList.Gold_Nugget, 50),
        itemOutput(MinecraftList.Rotten_Flesh, 100), itemOutput(MinecraftList.Zombie_Head, 2),
        itemOutput(ThaumcraftList.Zombie_Brain, 10), itemOutput(ThaumicTinkererList.Nether_Shard, 6),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Spectral_Dust, 3),
        itemOutput(WitcheryList.Torn_Page, 9) };
    public static final FluidStack[] Giant_Zombie_Pigman_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Glob_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Glob,
        itemOutput(BiomesOPlentList.Mud_Ball, 100), itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Limus, 50), itemOutput(EssenceList.Crystallized_Essence_Terra, 100),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Slimeball, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Glob_Drop_Fluid = createMobDropFluids(4);

    public static final ItemStack[] Golden_Chicken_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Golden_Chicken,
        itemOutput(EssenceList.Crystallized_Essence_Aer, 18), itemOutput(EssenceList.Crystallized_Essence_Bestia, 100),
        itemOutput(EssenceList.Crystallized_Essence_Lucrum, 15),
        itemOutput(EssenceList.Crystallized_Essence_Volatus, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(MinecraftList.Feather, 100),
        itemOutput(MinecraftList.Raw_Chicken, 100) };
    public static final FluidStack[] Golden_Chicken_Drop_Fluid = createMobDropFluids(4);

    public static final ItemStack[] Grape_Slime_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Grape_Slime,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aqua, 100),
        itemOutput(EssenceList.Crystallized_Essence_Limus, 50),
        itemOutput(EssenceList.Crystallized_Essence_Volatus, 18), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Purple_Dye, 33), itemOutput(MinecraftList.Slimeball, 83),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Grape_Slime_Drop_Fluid = createMobDropFluids(1);

    public static final ItemStack[] Gravekeeper_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Gravekeeper,
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 62),
        itemOutput(EssenceList.Crystallized_Essence_Mortuus, 62), itemOutput(EssenceList.Crystallized_Essence_Ordo, 31),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Gravekeeper_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Gravel_Creeper_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Gravel_Creeper,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(ElectroMagicToolsList.Lightning_Summoner, 100),
        itemOutput(EssenceList.Crystallized_Essence_Herba, 25), itemOutput(EssenceList.Crystallized_Essence_Ignis, 100),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Creeper_Head, 2), itemOutput(MinecraftList.Flint, 33),
        itemOutput(MinecraftList.Gravel, 100), itemOutput(MinecraftList.Gunpowder, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Creeper_Heart, 2) };
    public static final FluidStack[] Gravel_Creeper_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Gravity_Creeper_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Gravity_Creeper,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(ElectroMagicToolsList.Lightning_Summoner, 100),
        itemOutput(EssenceList.Crystallized_Essence_Herba, 25), itemOutput(EssenceList.Crystallized_Essence_Ignis, 100),
        itemOutput(EssenceList.Crystallized_Essence_Magneto, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Apple, 2), itemOutput(MinecraftList.Creeper_Head, 2),
        itemOutput(MinecraftList.Gold_Nugget, 33), itemOutput(MinecraftList.Gunpowder, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Creeper_Heart, 2) };
    public static final FluidStack[] Gravity_Creeper_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Guard_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Guard,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(MinecraftList.Arrow, 100),
        itemOutput(WitcheryList.Torn_Page, 10) };
    public static final FluidStack[] Guard_Drop_Fluid = createMobDropFluids(40);

    public static final ItemStack[] Guardian_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Guardian,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(BotaniaList.Prismarine_Shard, 100),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Clownfish, 1),
        itemOutput(MinecraftList.Pufferfish, 1), itemOutput(MinecraftList.Raw_Cod, 66),
        itemOutput(MinecraftList.Raw_Salmon, 1), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Guardian_Drop_Fluid = createMobDropFluids(30);

    public static final ItemStack[] Guardian_of_Gaia_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(BotaniaList.Gaia_Guardians_Head, 7),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Guardian_of_Gaia_Drop_Fluid = createMobDropFluids(800);

    public static final ItemStack[] Guardian_Panther_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Guardian_Panther,
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 75),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 37),
        itemOutput(EssenceList.Crystallized_Essence_Telum, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Guardian_Panther_Drop_Fluid = createMobDropFluids(24);

    public static final ItemStack[] Guardian_Snowman_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Guardian_Snowman,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(MinecraftList.Arrow, 100),
        itemOutput(MinecraftList.Bone, 100), itemOutput(MinecraftList.Snowball, 2) };
    public static final FluidStack[] Guardian_Snowman_Drop_Fluid = createMobDropFluids(40);

    public static final ItemStack[] Gulg_Drop_Item = new ItemStack[] { itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Cognitio, 37),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 12),
        itemOutput(EssenceList.Crystallized_Essence_Motus, 25),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 7),
        itemOutput(EssenceList.Crystallized_Essence_Sensus, 100),
        itemOutput(EssenceList.Crystallized_Essence_Tutamen, 3), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Koboldite_Nugget, 100),
        itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Gulg_Drop_Fluid = createMobDropFluids(400);

    public static final ItemStack[] Haunted_Miner_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Haunted_Miner,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Ignis, 75),
        itemOutput(EssenceList.Crystallized_Essence_Perfodio, 75),
        itemOutput(EssenceList.Crystallized_Essence_Spiritus, 21),
        itemOutput(EssenceList.Crystallized_Essence_Telum, 25), itemOutput(EssenceList.Crystallized_Essence_Terra, 4),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(HardcoreEnderExpansionList.Infernium, 68),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Haunted_Miner_Drop_Fluid = createMobDropFluids(100);

    public static final ItemStack[] Heatscar_Spider_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Heatscar_Spider,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 62),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 62),
        itemOutput(EssenceList.Crystallized_Essence_Infernus, 25), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(NaturaList.Flamestring, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Heatscar_Spider_Drop_Fluid = createMobDropFluids(50);

    public static final ItemStack[] Hedge_Spider_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Hedge_Spider,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 62),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Spider_Eye, 33), itemOutput(MinecraftList.String, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Hedge_Spider_Drop_Fluid = createMobDropFluids(16);

    public static final ItemStack[] Hellfire_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Hellfire,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Alienis, 75),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Blaze_Rod, 50), itemOutput(MinecraftList.Gunpowder, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Hellfire_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Hellfire_Wisp_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Hellfire_Wisp,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Ethereal_Essence_Ignis, 75),
        itemOutput(EssenceList.Ethereal_Essence_Infernus, 25), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Hellfire_Wisp_Drop_Fluid = createMobDropFluids(30);

    public static final ItemStack[] Hellhound_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Hellhound,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 62),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 62), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Hellhound_Head, 8),
        itemOutput(WitcheryList.Tongue_of_Dog, 100) };
    public static final FluidStack[] Hellhound_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Helmet_Crab_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Helmet_Crab,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aqua, 75),
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 25), itemOutput(EssenceList.Crystallized_Essence_Terra, 37),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Raw_Cod, 50),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(TwilightForestList.Armor_Shard, 100) };
    public static final FluidStack[] Helmet_Crab_Drop_Fluid = createMobDropFluids(13);

    public static final ItemStack[] Hobgoblin_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Hobgoblin,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Cognitio, 37),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 9), itemOutput(EssenceList.Crystallized_Essence_Motus, 25),
        itemOutput(EssenceList.Crystallized_Essence_Sensus, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Hobgoblin_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Holy_Elemental_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Holy_Elemental,
        itemOutput(BloodMagicList.Demon_Blood_Shard, 40), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Holy_Elemental_Drop_Fluid = createMobDropFluids(100);

    public static final ItemStack[] Homeland_Enderman_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Homeland_Enderman, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Aer, 100), itemOutput(EssenceList.Crystallized_Essence_Alienis, 75),
        itemOutput(EssenceList.Crystallized_Essence_Cognitio, 12),
        itemOutput(EssenceList.Crystallized_Essence_Iter, 18), itemOutput(EssenceList.Crystallized_Essence_Tutamen, 4),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Ender_Pearl, 50),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Homeland_Enderman_Drop_Fluid = createMobDropFluids(40);

    public static final ItemStack[] Horned_Huntsman_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 15),
        itemOutput(EssenceList.Crystallized_Essence_Cognitio, 18),
        itemOutput(EssenceList.Crystallized_Essence_Herba, 100), itemOutput(EssenceList.Crystallized_Essence_Motus, 25),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 75),
        itemOutput(EssenceList.Crystallized_Essence_Spiritus, 2), itemOutput(EssenceList.Crystallized_Essence_Terra, 3),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Pride_Shard, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Book, 100), itemOutput(MinecraftList.Wither_Skeleton_Skull, 77),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Demonic_Blood, 100),
        itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Horned_Huntsman_Drop_Fluid = createMobDropFluids(400);

    public static final ItemStack[] Horse_2_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Horse_2,
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 37),
        itemOutput(EssenceList.Crystallized_Essence_Exanimis, 50),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Leather, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Horse_2_Drop_Fluid = createMobDropFluids(30);

    public static final ItemStack[] Horse_3_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Horse_3,
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(MinecraftList.Leather, 100) };
    public static final FluidStack[] Horse_3_Drop_Fluid = createMobDropFluids(53);

    public static final ItemStack[] Horse_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Horse,
        itemOutput(EssenceList.Crystallized_Essence_Aer, 18), itemOutput(EssenceList.Crystallized_Essence_Bestia, 75),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(MinecraftList.Leather, 100) };
    public static final FluidStack[] Horse_Drop_Fluid = createMobDropFluids(53);

    public static final ItemStack[] Hostile_Wolf_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Hostile_Wolf,
        itemOutput(BloodMagicList.Wolf_Hide, 40), itemOutput(EssenceList.Crystallized_Essence_Bestia, 62),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 62), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Tongue_of_Dog, 33),
        itemOutput(WitcheryList.Wolf_Head, 25) };
    public static final FluidStack[] Hostile_Wolf_Drop_Fluid = createMobDropFluids(8);

    public static final ItemStack[] Hungry_Spider_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Hungry_Spider,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 62),
        itemOutput(EssenceList.Crystallized_Essence_Fames, 75),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 25), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Apple, 33), itemOutput(MinecraftList.Spider_Eye, 33),
        itemOutput(MinecraftList.String, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Hungry_Spider_Drop_Fluid = createMobDropFluids(16);

    public static final ItemStack[] Hungry_Zombie_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Hungry_Zombie,
        itemOutput(BloodMagicList.Heart, 1), itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Exanimis, 50),
        itemOutput(EssenceList.Crystallized_Essence_Fames, 9), itemOutput(EssenceList.Crystallized_Essence_Humanus, 18),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Apple, 33), itemOutput(MinecraftList.Rotten_Flesh, 100),
        itemOutput(MinecraftList.Zombie_Head, 4), itemOutput(ThaumcraftList.Zombie_Brain, 10),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Spectral_Dust, 3),
        itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Hungry_Zombie_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Hungry_Zombie_Pigman_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Hungry_Zombie_Pigman, itemOutput(BloodMagicList.Heart, 1),
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Exanimis, 75),
        itemOutput(EssenceList.Crystallized_Essence_Fames, 18), itemOutput(EssenceList.Crystallized_Essence_Ignis, 100),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Apple, 33),
        itemOutput(MinecraftList.Gold_Nugget, 50), itemOutput(MinecraftList.Golden_Apple, 1),
        itemOutput(MinecraftList.Rotten_Flesh, 50), itemOutput(MinecraftList.Zombie_Head, 2),
        itemOutput(ThaumcraftList.Zombie_Brain, 10), itemOutput(ThaumicTinkererList.Nether_Shard, 6),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Spectral_Dust, 3),
        itemOutput(WitcheryList.Torn_Page, 9) };
    public static final FluidStack[] Hungry_Zombie_Pigman_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Husk_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Husk,
        itemOutput(BloodMagicList.Heart, 1), itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Exanimis, 62),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 50),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 25), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(IngotList.Iron_Ingot, 1), itemOutput(MinecraftList.Carrot, 1), itemOutput(MinecraftList.Potato, 1),
        itemOutput(MinecraftList.Rotten_Flesh, 100), itemOutput(MinecraftList.Zombie_Head, 4),
        itemOutput(ThaumcraftList.Zombie_Brain, 10), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Spectral_Dust, 3), itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Husk_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Hydra_Drop_Item = new ItemStack[] { itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Aer, 1), itemOutput(EssenceList.Crystallized_Essence_Aqua, 75),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 56), itemOutput(EssenceList.Crystallized_Essence_Lucrum, 7),
        itemOutput(EssenceList.Crystallized_Essence_Ordo, 14), itemOutput(EssenceList.Crystallized_Essence_Perditio, 3),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 56),
        itemOutput(EssenceList.Crystallized_Essence_Tutamen, 28), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(TwilightForestList.Fiery_Blood, 94),
        itemOutput(TwilightForestList.Hydra_Chop, 100), itemOutput(TwilightForestList.Hydra_Trophy, 100),
        itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Hydra_Drop_Fluid = createMobDropFluids(360);

    public static final ItemStack[] Ice_Crystal_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Ice_Crystal,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Snowball, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Ice_Crystal_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Ice_Demon_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Ice_Demon,
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Ice_Demon_Drop_Fluid = createMobDropFluids(30);

    public static final ItemStack[] Ice_Demon_Grunt_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Ice_Demon_Grunt,
        itemOutput(BloodMagicList.Life_Shard, 30), itemOutput(BloodMagicList.Soul_Shard, 30),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Ice_Demon_Grunt_Drop_Fluid = createMobDropFluids(200);

    public static final ItemStack[] Ice_Demon_Grunt_Guardian_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Ice_Demon_Grunt_Guardian, itemOutput(BloodMagicList.Life_Shard, 30),
        itemOutput(BloodMagicList.Soul_Shard, 30), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Ice_Demon_Grunt_Guardian_Drop_Fluid = createMobDropFluids(200);

    public static final ItemStack[] Icy_Enderman_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Icy_Enderman,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aer, 12),
        itemOutput(EssenceList.Crystallized_Essence_Alienis, 37),
        itemOutput(EssenceList.Crystallized_Essence_Gelum, 37), itemOutput(EssenceList.Crystallized_Essence_Iter, 100),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Ender_Pearl, 50),
        itemOutput(MinecraftList.Ice, 2), itemOutput(MinecraftList.Snowball, 75),
        itemOutput(ThaumicTinkererList.Ender_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Torn_Page, 9) };
    public static final FluidStack[] Icy_Enderman_Drop_Fluid = createMobDropFluids(40);

    public static final ItemStack[] Imp_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Imp,
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 100),
        itemOutput(EssenceList.Crystallized_Essence_Desidia, 25),
        itemOutput(EssenceList.Crystallized_Essence_Infernus, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(NaturaList.Imp_Leather, 100),
        itemOutput(NaturaList.Raw_Imphide, 100) };
    public static final FluidStack[] Imp_Drop_Fluid = createMobDropFluids(40);

    public static final ItemStack[] Infected_Zealot_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Infected_Zealot,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Slimeball, 50), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Infected_Zealot_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Inferno_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Inferno,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Alienis, 37),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 75), itemOutput(EssenceList.Crystallized_Essence_Ira, 37),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Blaze_Powder, 100),
        itemOutput(MinecraftList.Blaze_Rod, 50), itemOutput(MinecraftList.Fire_Charge, 50),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Inferno_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Infested_Bat_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Infested_Bat,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aer, 75),
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 37),
        itemOutput(EssenceList.Crystallized_Essence_Venenum, 9),
        itemOutput(EssenceList.Crystallized_Essence_Volatus, 18), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(WitcheryList.Wool_of_Bat, 33) };
    public static final FluidStack[] Infested_Bat_Drop_Fluid = createMobDropFluids(6);

    public static final ItemStack[] Iron_Golem_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Iron_Golem,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Metallum, 75),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 62), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(IngotList.Iron_Ingot, 100),
        itemOutput(MinecraftList.Poppy, 100) };
    public static final FluidStack[] Iron_Golem_Drop_Fluid = createMobDropFluids(100);

    public static final ItemStack[] Jolt_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Jolt,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Alienis, 18),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 37), itemOutput(EssenceList.Crystallized_Essence_Iter, 18),
        itemOutput(EssenceList.Crystallized_Essence_Tempestas, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Blaze_Rod, 50), itemOutput(MinecraftList.Redstone_Dust, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Jolt_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Jumping_Creeper_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Jumping_Creeper,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(ElectroMagicToolsList.Lightning_Summoner, 100),
        itemOutput(EssenceList.Crystallized_Essence_Aer, 18), itemOutput(EssenceList.Crystallized_Essence_Herba, 50),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Creeper_Head, 2), itemOutput(MinecraftList.Gunpowder, 100),
        itemOutput(MinecraftList.Slimeball, 33), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Creeper_Heart, 2) };
    public static final FluidStack[] Jumping_Creeper_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Jungle_Spider_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Jungle_Spider,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 18),
        itemOutput(EssenceList.Crystallized_Essence_Herba, 4), itemOutput(EssenceList.Crystallized_Essence_Perditio, 9),
        itemOutput(EssenceList.Crystallized_Essence_Vacuos, 75),
        itemOutput(EssenceList.Crystallized_Essence_Venenum, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Spider_Eye, 33), itemOutput(MinecraftList.String, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Jungle_Spider_Drop_Fluid = createMobDropFluids(6);

    public static final ItemStack[] Khndrel_Keght_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Khndrel_Keght,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Terra, 50),
        itemOutput(EssenceList.Crystallized_Essence_Victus, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Khndrel_Keght_Drop_Fluid = createMobDropFluids(4);

    public static final ItemStack[] King_Ghast_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_King_Ghast,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Gloria, 18),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 62),
        itemOutput(EssenceList.Crystallized_Essence_Spiritus, 62), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(IngotList.Gold_Ingot, 50), itemOutput(MinecraftList.Emerald, 33),
        itemOutput(MinecraftList.Ghast_Tear, 50), itemOutput(MinecraftList.Gunpowder, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] King_Ghast_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] King_Slime_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Slimeball, 75),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 30),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] King_Slime_Drop_Fluid = createMobDropFluids(100);

    public static final ItemStack[] King_Spider_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_King_Spider,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 100),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Spider_Eye, 33), itemOutput(MinecraftList.String, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] King_Spider_Drop_Fluid = createMobDropFluids(30);

    public static final ItemStack[] Knight_Phantom_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Knight_Phantom,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Knight_Phantom_Drop_Fluid = createMobDropFluids(35);

    public static final ItemStack[] Kobold_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Kobold,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(DustList.Aluminium_Dust, 37),
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 50),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(IngotList.Aluminium_Ingot, 15), itemOutput(MinecraftList.Gold_Nugget, 50),
        itemOutput(MinecraftList.Wheat, 100), itemOutput(NewHorizonsCoreModList.Naga_Scale_Chip, 17),
        itemOutput(NewHorizonsCoreModList.Naga_Scale_Fragment, 7), itemOutput(ThaumcraftList.Common_Treasure, 45),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(TwilightForestList.Naga_Scale, 1),
        itemOutput(WitcheryList.Koboldite_Dust, 4) };
    public static final FluidStack[] Kobold_Drop_Fluid = createMobDropFluids(13);

    public static final ItemStack[] Lava_Monster_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Lava_Monster,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Alienis, 25),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 100),
        itemOutput(EssenceList.Crystallized_Essence_Infernus, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Coal, 100), itemOutput(MinecraftList.Fire_Charge, 50),
        itemOutput(MinecraftList.Lava_Bucket, 6), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Lava_Monster_Drop_Fluid = createMobDropFluids(24);

    public static final ItemStack[] Lemon_Slime_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Lemon_Slime,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aqua, 50),
        itemOutput(EssenceList.Crystallized_Essence_Iter, 18), itemOutput(EssenceList.Crystallized_Essence_Limus, 12),
        itemOutput(EssenceList.Crystallized_Essence_Tempestas, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Redstone_Dust, 50), itemOutput(MinecraftList.Slimeball, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Lemon_Slime_Drop_Fluid = createMobDropFluids(1);

    public static final ItemStack[] Lich_Minion_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Lich_Minion,
        itemOutput(BloodMagicList.Heart, 1), itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Exanimis, 62),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 25),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(IngotList.Iron_Ingot, 1), itemOutput(MinecraftList.Carrot, 1), itemOutput(MinecraftList.Potato, 1),
        itemOutput(MinecraftList.Rotten_Flesh, 100), itemOutput(MinecraftList.Zombie_Head, 4),
        itemOutput(ThaumcraftList.Zombie_Brain, 10), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Spectral_Dust, 3), itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Lich_Minion_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Lightning_Creeper_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Lightning_Creeper, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(ElectroMagicToolsList.Lightning_Summoner, 100),
        itemOutput(EssenceList.Crystallized_Essence_Herba, 25), itemOutput(EssenceList.Crystallized_Essence_Ignis, 50),
        itemOutput(EssenceList.Crystallized_Essence_Tempestas, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Creeper_Head, 2), itemOutput(MinecraftList.Gunpowder, 100),
        itemOutput(MinecraftList.Redstone_Dust, 50), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Creeper_Heart, 2) };
    public static final FluidStack[] Lightning_Creeper_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Lightning_Enderman_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Lightning_Enderman, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Aer, 12), itemOutput(EssenceList.Crystallized_Essence_Alienis, 37),
        itemOutput(EssenceList.Crystallized_Essence_Iter, 50),
        itemOutput(EssenceList.Crystallized_Essence_Tempestas, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Ender_Pearl, 50), itemOutput(MinecraftList.Redstone_Dust, 50),
        itemOutput(ThaumicTinkererList.Ender_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Torn_Page, 9) };
    public static final FluidStack[] Lightning_Enderman_Drop_Fluid = createMobDropFluids(40);

    public static final ItemStack[] Lilith_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Lilith_Drop_Fluid = createMobDropFluids(200);

    public static final ItemStack[] Lord_of_Torment_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 1),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 43),
        itemOutput(EssenceList.Crystallized_Essence_Mortuus, 100),
        itemOutput(EssenceList.Crystallized_Essence_Motus, 7), itemOutput(EssenceList.Crystallized_Essence_Perditio, 1),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 31),
        itemOutput(EssenceList.Crystallized_Essence_Sensus, 3), itemOutput(EssenceList.Crystallized_Essence_Vacuos, 50),
        itemOutput(EssenceList.Crystallized_Essence_Vinculum, 1), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Book, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Demon_Heart, 100),
        itemOutput(WitcheryList.Soul_of_Torment_Demon, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Lord_of_Torment_Drop_Fluid = createMobDropFluids(500);

    public static final ItemStack[] Lost_Soul_2_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Lost_Soul_2,
        itemOutput(EssenceList.Crystallized_Essence_Aer, 37), itemOutput(EssenceList.Crystallized_Essence_Spiritus, 62),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(WitcheryList.Subdued_Spirit, 100) };
    public static final FluidStack[] Lost_Soul_2_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Lost_Soul_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Lost_Soul,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Lost_Soul_Drop_Fluid = createMobDropFluids(1);

    public static final ItemStack[] Louse_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Louse,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(HardcoreEnderExpansionList.Rune_of_Agility, 1),
        itemOutput(HardcoreEnderExpansionList.Rune_of_Defense, 1),
        itemOutput(HardcoreEnderExpansionList.Rune_of_Magic, 1),
        itemOutput(HardcoreEnderExpansionList.Rune_of_Power, 1),
        itemOutput(HardcoreEnderExpansionList.Rune_of_Vigor, 1), itemOutput(HardcoreEnderExpansionList.Rune_of_Void, 1),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Louse_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Lower_Goblin_Knight_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Lower_Goblin_Knight, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 12), itemOutput(EssenceList.Crystallized_Essence_Telum, 75),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 50),
        itemOutput(EssenceList.Crystallized_Essence_Tutamen, 18), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Lower_Goblin_Knight_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Lower_Guardian_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Lower_Guardian,
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Lower_Guardian_Drop_Fluid = createMobDropFluids(30);

    public static final ItemStack[] Loyal_Zombie_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Loyal_Zombie,
        itemOutput(EssenceList.Crystallized_Essence_Exanimis, 62),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 25),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Loyal_Zombie_Drop_Fluid = createMobDropFluids(40);

    public static final ItemStack[] Lunar_Wolf_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Lunar_Wolf,
        itemOutput(BloodMagicList.Wolf_Hide, 40), itemOutput(EssenceList.Crystallized_Essence_Bestia, 62),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 31),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 62), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(WitcheryList.Tongue_of_Dog, 33),
        itemOutput(WitcheryList.Wolf_Head, 25) };
    public static final FluidStack[] Lunar_Wolf_Drop_Fluid = createMobDropFluids(8);

    public static final ItemStack[] Magma_Cube_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Magma_Cube,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Ignis, 50),
        itemOutput(EssenceList.Crystallized_Essence_Infernus, 18),
        itemOutput(EssenceList.Crystallized_Essence_Limus, 62), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Magma_Cream, 25), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Magma_Cube_Drop_Fluid = createMobDropFluids(4);

    public static final ItemStack[] Mandrake_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Mandrake,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aer, 25),
        itemOutput(EssenceList.Crystallized_Essence_Herba, 100),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 37), itemOutput(EssenceList.Crystallized_Essence_Motus, 4),
        itemOutput(EssenceList.Crystallized_Essence_Sensus, 12), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Mandrake_Root, 100),
        itemOutput(WitcheryList.Mandrake_Seeds, 100) };
    public static final FluidStack[] Mandrake_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Maze_Slime_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Maze_Slime,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aqua, 100),
        itemOutput(EssenceList.Crystallized_Essence_Limus, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Slimeball, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TwilightForestList.Charm_of_Keeping_I, 2) };
    public static final FluidStack[] Maze_Slime_Drop_Fluid = createMobDropFluids(1);

    public static final ItemStack[] Meat_Slime_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Meat_Slime,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Raw_Beef, 20), itemOutput(MinecraftList.Raw_Chicken, 20),
        itemOutput(MinecraftList.Raw_Cod, 20), itemOutput(MinecraftList.Raw_Porkchop, 20),
        itemOutput(MinecraftList.Rotten_Flesh, 20), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Meat_Slime_Drop_Fluid = createMobDropFluids(1);

    public static final ItemStack[] Medslime_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Medslime,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Medslime_Drop_Fluid = createMobDropFluids(1);

    public static final ItemStack[] Mercurial_Slime_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Mercurial_Slime,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(ThaumcraftList.Quicksilver, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Mercurial_Slime_Drop_Fluid = createMobDropFluids(1);

    public static final ItemStack[] Milijoj_the_Fire_Fiend_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Ignis, 62),
        itemOutput(EssenceList.Crystallized_Essence_Tenebrae, 75),
        itemOutput(EssenceList.Crystallized_Essence_Volatus, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(HardcoreEnderExpansionList.Fiery_Essence, 240),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Milijoj_the_Fire_Fiend_Drop_Fluid = createMobDropFluids(380);

    public static final ItemStack[] Mind_Spider_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Mind_Spider,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Ignis, 50),
        itemOutput(EssenceList.Crystallized_Essence_Vitium, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Mind_Spider_Drop_Fluid = createMobDropFluids(1);

    public static final ItemStack[] Minedrake_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Minedrake,
        itemOutput(EssenceList.Crystallized_Essence_Herba, 100),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 37), itemOutput(EssenceList.Crystallized_Essence_Ignis, 4),
        itemOutput(EssenceList.Crystallized_Essence_Motus, 9), itemOutput(EssenceList.Crystallized_Essence_Sensus, 18),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(WitcheryList.Mandrake_Seeds, 100) };
    public static final FluidStack[] Minedrake_Drop_Fluid = createMobDropFluids(4);

    public static final ItemStack[] Mini_Creeper_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Mini_Creeper,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(ElectroMagicToolsList.Lightning_Summoner, 100),
        itemOutput(EssenceList.Crystallized_Essence_Herba, 37), itemOutput(EssenceList.Crystallized_Essence_Ignis, 75),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Creeper_Head, 2),
        itemOutput(MinecraftList.Gunpowder, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Creeper_Heart, 2) };
    public static final FluidStack[] Mini_Creeper_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Mini_Enderman_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Mini_Enderman,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aer, 18),
        itemOutput(EssenceList.Crystallized_Essence_Alienis, 50), itemOutput(EssenceList.Crystallized_Essence_Iter, 75),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Ender_Pearl, 50),
        itemOutput(ThaumicTinkererList.Ender_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Torn_Page, 9) };
    public static final FluidStack[] Mini_Enderman_Drop_Fluid = createMobDropFluids(40);

    public static final ItemStack[] Mini_Ghast_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Mini_Ghast,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Ignis, 75),
        itemOutput(EssenceList.Crystallized_Essence_Magneto, 37),
        itemOutput(EssenceList.Crystallized_Essence_Spiritus, 18), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Gunpowder, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Mini_Ghast_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Minoshroom_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Minoshroom,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aer, 1),
        itemOutput(EssenceList.Crystallized_Essence_Aqua, 100), itemOutput(EssenceList.Crystallized_Essence_Bestia, 1),
        itemOutput(EssenceList.Crystallized_Essence_Herba, 1), itemOutput(EssenceList.Crystallized_Essence_Humanus, 12),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 25), itemOutput(EssenceList.Crystallized_Essence_Lucrum, 3),
        itemOutput(EssenceList.Crystallized_Essence_Ordo, 6), itemOutput(EssenceList.Crystallized_Essence_Perditio, 1),
        itemOutput(EssenceList.Crystallized_Essence_Telum, 37),
        itemOutput(EssenceList.Crystallized_Essence_Tenebrae, 1),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(TwilightForestList.Maze_Map_Focus, 2),
        itemOutput(TwilightForestList.Meef_Stroganoff, 87), itemOutput(TwilightForestList.Minoshroom_Trophy, 100) };
    public static final FluidStack[] Minoshroom_Drop_Fluid = createMobDropFluids(120);

    public static final ItemStack[] Minotaur_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Minotaur,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 31),
        itemOutput(EssenceList.Crystallized_Essence_Telum, 75), itemOutput(EssenceList.Crystallized_Essence_Terra, 62),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TwilightForestList.Maze_Map_Focus, 2), itemOutput(TwilightForestList.Raw_Meef, 50) };
    public static final FluidStack[] Minotaur_Drop_Fluid = createMobDropFluids(30);

    public static final ItemStack[] Mirage_Enderman_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Mirage_Enderman,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aer, 12),
        itemOutput(EssenceList.Crystallized_Essence_Alienis, 37),
        itemOutput(EssenceList.Crystallized_Essence_Iter, 100),
        itemOutput(EssenceList.Crystallized_Essence_Vesania, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Ender_Pearl, 50), itemOutput(MinecraftList.Infested_Cobblestone, 11),
        itemOutput(MinecraftList.Infested_Stone, 11), itemOutput(MinecraftList.Infested_Stone_Bricks, 11),
        itemOutput(ThaumicTinkererList.Ender_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Torn_Page, 9) };
    public static final FluidStack[] Mirage_Enderman_Drop_Fluid = createMobDropFluids(40);

    public static final ItemStack[] Mirrorface_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Mirrorface,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Mirrorface_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Mist_Wolf_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Mist_Wolf,
        itemOutput(BloodMagicList.Wolf_Hide, 40), itemOutput(EssenceList.Crystallized_Essence_Bestia, 62),
        itemOutput(EssenceList.Crystallized_Essence_Tenebrae, 25),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 62), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Tongue_of_Dog, 33),
        itemOutput(WitcheryList.Wolf_Head, 25) };
    public static final FluidStack[] Mist_Wolf_Drop_Fluid = createMobDropFluids(8);

    public static final ItemStack[] Mog_Drop_Item = new ItemStack[] { itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Cognitio, 37),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 12),
        itemOutput(EssenceList.Crystallized_Essence_Motus, 25),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 7),
        itemOutput(EssenceList.Crystallized_Essence_Sensus, 100),
        itemOutput(EssenceList.Crystallized_Essence_Tutamen, 3), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Koboldite_Nugget, 100),
        itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Mog_Drop_Fluid = createMobDropFluids(400);

    public static final ItemStack[] Mooshroom_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Mooshroom,
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 62), itemOutput(EssenceList.Crystallized_Essence_Herba, 37),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 25), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(MinecraftList.Leather, 100),
        itemOutput(MinecraftList.Raw_Beef, 100) };
    public static final FluidStack[] Mooshroom_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Morsmordre_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Morsmordre,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Morsmordre_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Mosquito_Swarm_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Mosquito_Swarm,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aer, 18),
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 75),
        itemOutput(EssenceList.Crystallized_Essence_Volatus, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Mosquito_Swarm_Drop_Fluid = createMobDropFluids(12);

    public static final ItemStack[] Mother_Cave_Spider_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Mother_Cave_Spider, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 62),
        itemOutput(EssenceList.Crystallized_Essence_Luxuria, 9),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 25),
        itemOutput(EssenceList.Crystallized_Essence_Venenum, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Spider_Eye, 33), itemOutput(MinecraftList.String, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Mother_Cave_Spider_Drop_Fluid = createMobDropFluids(12);

    public static final ItemStack[] Mother_Spider_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Mother_Spider,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 62),
        itemOutput(EssenceList.Crystallized_Essence_Luxuria, 18),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Spider_Eye, 33), itemOutput(MinecraftList.String, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Mother_Spider_Drop_Fluid = createMobDropFluids(16);

    public static final ItemStack[] Naga_Drop_Item = new ItemStack[] { itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Aer, 1), itemOutput(EssenceList.Crystallized_Essence_Aqua, 75),
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 3), itemOutput(EssenceList.Crystallized_Essence_Ignis, 56),
        itemOutput(EssenceList.Crystallized_Essence_Ordo, 14), itemOutput(EssenceList.Crystallized_Essence_Perditio, 7),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 56),
        itemOutput(EssenceList.Crystallized_Essence_Venenum, 28), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(TwilightForestList.Naga_Scale, 94),
        itemOutput(TwilightForestList.Naga_Trophy, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Naga_Drop_Fluid = createMobDropFluids(200);

    public static final ItemStack[] Nature_Tentacle_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Nature_Tentacle,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Nature_Tentacle_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Nether_Hound_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Nether_Hound,
        itemOutput(BloodMagicList.Wolf_Hide, 40), itemOutput(EssenceList.Crystallized_Essence_Bestia, 62),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 31), itemOutput(EssenceList.Crystallized_Essence_Terra, 62),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(WitcheryList.Tongue_of_Dog, 33), itemOutput(WitcheryList.Wolf_Head, 25) };
    public static final FluidStack[] Nether_Hound_Drop_Fluid = createMobDropFluids(8);

    public static final ItemStack[] Nightmare_2_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Nightmare_2,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Fames, 18),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 50),
        itemOutput(EssenceList.Crystallized_Essence_Spiritus, 25),
        itemOutput(EssenceList.Crystallized_Essence_Vacuos, 62), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Nightmare_2_Drop_Fluid = createMobDropFluids(100);

    public static final ItemStack[] Nightmare_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Nightmare,
        itemOutput(EssenceList.Crystallized_Essence_Alienis, 75),
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 62), itemOutput(EssenceList.Crystallized_Essence_Ignis, 37),
        itemOutput(EssenceList.Crystallized_Essence_Iter, 18), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(MinecraftList.Leather, 100) };
    public static final FluidStack[] Nightmare_Drop_Fluid = createMobDropFluids(53);

    public static final ItemStack[] Ninja_Skeleton_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Ninja_Skeleton,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Exanimis, 62),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 18),
        itemOutput(EssenceList.Crystallized_Essence_Permutatio, 9),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Arrow, 100), itemOutput(MinecraftList.Bone, 100),
        itemOutput(MinecraftList.Ink_Sac, 50), itemOutput(MinecraftList.Paper, 100),
        itemOutput(MinecraftList.Skeleton_Skull, 15), itemOutput(MinecraftList.Wither_Skeleton_Skull, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Spectral_Dust, 4),
        itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Ninja_Skeleton_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Nitro_Creeper_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Nitro_Creeper,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(ElectroMagicToolsList.Lightning_Summoner, 100),
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 100),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 75),
        itemOutput(EssenceList.Crystallized_Essence_Infernus, 25),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 18), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Creeper_Head, 2), itemOutput(MinecraftList.Gunpowder, 87),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Creeper_Heart, 2) };
    public static final FluidStack[] Nitro_Creeper_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Ocelot_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Ocelot,
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 62),
        itemOutput(EssenceList.Crystallized_Essence_Desidia, 31),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 62), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Ocelot_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Ore_Boar_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Ore_Boar,
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 100),
        itemOutput(EssenceList.Crystallized_Essence_Metallum, 37),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(MinecraftList.Stone, 100) };
    public static final FluidStack[] Ore_Boar_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Owl_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Owl,
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 9),
        itemOutput(EssenceList.Crystallized_Essence_Cognitio, 18),
        itemOutput(EssenceList.Crystallized_Essence_Motus, 50),
        itemOutput(EssenceList.Crystallized_Essence_Volatus, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(MinecraftList.Feather, 100),
        itemOutput(WitcheryList.Owlets_Wing, 20) };
    public static final FluidStack[] Owl_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Pale_Spider_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Pale_Spider,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 62),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 25),
        itemOutput(EssenceList.Crystallized_Essence_Venenum, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Fermented_Spider_Eye, 20), itemOutput(MinecraftList.Spider_Eye, 33),
        itemOutput(MinecraftList.String, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Pale_Spider_Drop_Fluid = createMobDropFluids(16);

    public static final ItemStack[] Paralyzed_Enderman_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Paralyzed_Enderman, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Aer, 100), itemOutput(EssenceList.Crystallized_Essence_Ordo, 25),
        itemOutput(EssenceList.Crystallized_Essence_Tenebrae, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Ender_Pearl, 33), itemOutput(ThaumicTinkererList.Ender_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Torn_Page, 9) };
    public static final FluidStack[] Paralyzed_Enderman_Drop_Fluid = createMobDropFluids(40);

    public static final ItemStack[] Parasytic_Louse_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Parasytic_Louse,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 18),
        itemOutput(EssenceList.Crystallized_Essence_Motus, 37),
        itemOutput(EssenceList.Crystallized_Essence_Permutatio, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Parasytic_Louse_Drop_Fluid = createMobDropFluids(4);

    public static final ItemStack[] Passive_Creeper_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Passive_Creeper,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(ElectroMagicToolsList.Lightning_Summoner, 100),
        itemOutput(EssenceList.Crystallized_Essence_Herba, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Creeper_Head, 2), itemOutput(MinecraftList.Gunpowder, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Creeper_Heart, 2) };
    public static final FluidStack[] Passive_Creeper_Drop_Fluid = createMobDropFluids(100);

    public static final ItemStack[] Pech_Forager_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Pech_Forager,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Humanus, 100),
        itemOutput(EssenceList.Crystallized_Essence_Lucrum, 12),
        itemOutput(EssenceList.Crystallized_Essence_Permutatio, 25),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 50),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(ThaumcraftList.Gold_Coin, 10),
        itemOutput(ThaumcraftList.Knowledge_Fragment, 2), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Pech_Forager_Drop_Fluid = createMobDropFluids(30);

    public static final ItemStack[] Penguin_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Penguin,
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(MinecraftList.Feather, 100) };
    public static final FluidStack[] Penguin_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Phantom_2_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Phantom_2,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 37),
        itemOutput(EssenceList.Crystallized_Essence_Tenebrae, 62), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Phantom_2_Drop_Fluid = createMobDropFluids(256);

    public static final ItemStack[] Phantom_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Phantom,
        itemOutput(BiomesOPlentList.Ghastly_Soul, 33), itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Fames, 37),
        itemOutput(EssenceList.Crystallized_Essence_Spiritus, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Phantom_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Pig_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Pig,
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 100), itemOutput(EssenceList.Crystallized_Essence_Gula, 31),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(MinecraftList.Raw_Porkchop, 100) };
    public static final FluidStack[] Pig_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Pincer_Bug_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Pincer_Bug,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Pincer_Bug_Drop_Fluid = createMobDropFluids(16);

    public static final ItemStack[] Pinch_Beetle_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Pinch_Beetle,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 25),
        itemOutput(EssenceList.Crystallized_Essence_Telum, 100), itemOutput(EssenceList.Crystallized_Essence_Terra, 50),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Pinch_Beetle_Drop_Fluid = createMobDropFluids(40);

    public static final ItemStack[] Pink_Wither_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ExtraUtilitieList.Division_Sigil, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Pride_Shard, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Pink_Wither_Drop_Fluid = createMobDropFluids(300);

    public static final ItemStack[] Pixie_2_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Pixie_2,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Pixie_2_Drop_Fluid = createMobDropFluids(2);

    public static final ItemStack[] Pixie_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Pixie,
        itemOutput(BiomesOPlentList.Pixie_Dust, 100), itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(DustList.Pixie_Dust, 100), itemOutput(EssenceList.Crystallized_Essence_Lux, 18),
        itemOutput(EssenceList.Crystallized_Essence_Spiritus, 75),
        itemOutput(EssenceList.Crystallized_Essence_Volatus, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Pixie_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Plague_Zombie_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Plague_Zombie,
        itemOutput(BloodMagicList.Heart, 1), itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Exanimis, 50),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 9), itemOutput(EssenceList.Crystallized_Essence_Terra, 75),
        itemOutput(EssenceList.Crystallized_Essence_Venenum, 18), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(IngotList.Iron_Ingot, 1), itemOutput(MinecraftList.Carrot, 1),
        itemOutput(MinecraftList.Mushroom_Brown, 25), itemOutput(MinecraftList.Mushroom_Red, 25),
        itemOutput(MinecraftList.Potato, 1), itemOutput(MinecraftList.Rotten_Flesh, 100),
        itemOutput(MinecraftList.Zombie_Head, 4), itemOutput(ThaumcraftList.Zombie_Brain, 10),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Spectral_Dust, 3),
        itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Plague_Zombie_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Plague_Zombie_Pigman_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Plague_Zombie_Pigman, itemOutput(BloodMagicList.Heart, 1),
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Exanimis, 75),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 100),
        itemOutput(EssenceList.Crystallized_Essence_Venenum, 18), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(IngotList.Gold_Ingot, 2), itemOutput(MinecraftList.Gold_Nugget, 50),
        itemOutput(MinecraftList.Mushroom_Brown, 25), itemOutput(MinecraftList.Mushroom_Red, 25),
        itemOutput(MinecraftList.Rotten_Flesh, 50), itemOutput(MinecraftList.Zombie_Head, 2),
        itemOutput(ThaumcraftList.Zombie_Brain, 10), itemOutput(ThaumicTinkererList.Nether_Shard, 6),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Spectral_Dust, 3),
        itemOutput(WitcheryList.Torn_Page, 9) };
    public static final FluidStack[] Plague_Zombie_Pigman_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Poison_Silverfish_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Poison_Silverfish, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Aqua, 100), itemOutput(EssenceList.Crystallized_Essence_Bestia, 25),
        itemOutput(EssenceList.Crystallized_Essence_Venenum, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 4), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Spider_Eye, 33), itemOutput(ThaumcraftList.Silver_Nugget, 20),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Poison_Silverfish_Drop_Fluid = createMobDropFluids(8);

    public static final ItemStack[] Poison_Skeleton_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Poison_Skeleton,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Exanimis, 62),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 9), itemOutput(EssenceList.Crystallized_Essence_Terra, 75),
        itemOutput(EssenceList.Crystallized_Essence_Venenum, 18), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Arrow, 100), itemOutput(MinecraftList.Bone, 100),
        itemOutput(MinecraftList.Skeleton_Skull, 15), itemOutput(MinecraftList.Spider_Eye, 33),
        itemOutput(MinecraftList.Wither_Skeleton_Skull, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Spectral_Dust, 4), itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Poison_Skeleton_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Poison_Spider_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Poison_Spider,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 62),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 25),
        itemOutput(EssenceList.Crystallized_Essence_Venenum, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Spider_Eye, 66), itemOutput(MinecraftList.String, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Poison_Spider_Drop_Fluid = createMobDropFluids(16);

    public static final ItemStack[] Poltergeist_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Poltergeist,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Exanimis, 37),
        itemOutput(EssenceList.Crystallized_Essence_Mortuus, 100),
        itemOutput(EssenceList.Crystallized_Essence_Motus, 25), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Spectral_Dust, 25),
        itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Poltergeist_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Porcodon_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Porcodon,
        itemOutput(AmunRaList.Porcodon_Meat, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Porcodon_Drop_Fluid = createMobDropFluids(15);

    public static final ItemStack[] Praetor_s_the_s_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(ThaumcraftList.Rare_Treasure, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Praetor_s_the_s_Drop_Fluid = createMobDropFluids(125);

    public static final ItemStack[] Queen_Ghast_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Queen_Ghast,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Ignis, 62),
        itemOutput(EssenceList.Crystallized_Essence_Luxuria, 18),
        itemOutput(EssenceList.Crystallized_Essence_Spiritus, 62), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(IngotList.Gold_Ingot, 50), itemOutput(MinecraftList.Emerald, 33),
        itemOutput(MinecraftList.Ghast_Tear, 50), itemOutput(MinecraftList.Gunpowder, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Queen_Ghast_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Questing_Ram_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Questing_Ram,
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 37),
        itemOutput(EssenceList.Crystallized_Essence_Pannus, 75), itemOutput(EssenceList.Crystallized_Essence_Terra, 75),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Questing_Ram_Drop_Fluid = createMobDropFluids(70);

    public static final ItemStack[] Rabbit_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Rabbit,
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 75), itemOutput(EssenceList.Crystallized_Essence_Motus, 18),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 37), itemOutput(EtFuturumRequiemList.Rabbit_Hide, 50),
        itemOutput(EtFuturumRequiemList.Rabbits_Foot, 11), itemOutput(EtFuturumRequiemList.Raw_Rabbit, 50),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Rabbit_Drop_Fluid = createMobDropFluids(3);

    public static final ItemStack[] Redcap_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Redcap,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 50),
        itemOutput(EssenceList.Crystallized_Essence_Metallum, 18),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(GemList.Flawless_Diamond, 7), itemOutput(MinecraftList.Coal, 100),
        itemOutput(MinecraftList.Diamond, 5), itemOutput(MinecraftList.Gold_Nugget, 100),
        itemOutput(MinecraftList.Golden_Apple, 5), itemOutput(ThaumcraftList.Air_Shard, 15),
        itemOutput(ThaumcraftList.Earth_Shard, 15), itemOutput(ThaumcraftList.Entropy_Shard, 15),
        itemOutput(ThaumcraftList.Fire_Shard, 15), itemOutput(ThaumcraftList.Order_Shard, 15),
        itemOutput(ThaumcraftList.Water_Shard, 15), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Redcap_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Redcap_Sapper_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Redcap_Sapper,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 50),
        itemOutput(EssenceList.Crystallized_Essence_Metallum, 18),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(GemList.Exquisite_Diamond, 2), itemOutput(GemList.Flawless_Diamond, 15),
        itemOutput(MinecraftList.Coal, 100), itemOutput(MinecraftList.Diamond, 10),
        itemOutput(MinecraftList.Gold_Nugget, 75), itemOutput(MinecraftList.Golden_Apple, 8),
        itemOutput(MinecraftList.Golden_Apple_Enchanting, 1), itemOutput(ThaumcraftList.Air_Shard, 37),
        itemOutput(ThaumcraftList.Balanced_Shard, 5), itemOutput(ThaumcraftList.Earth_Shard, 22),
        itemOutput(ThaumcraftList.Entropy_Shard, 22), itemOutput(ThaumcraftList.Fire_Shard, 22),
        itemOutput(ThaumcraftList.Order_Shard, 22), itemOutput(ThaumcraftList.Water_Shard, 22),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Redcap_Sapper_Drop_Fluid = createMobDropFluids(30);

    public static final ItemStack[] Reflection_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Demon_Heart, 100),
        itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Reflection_Drop_Fluid = createMobDropFluids(100);

    public static final ItemStack[] Rideable_Spider_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Rideable_Spider,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(MinecraftList.Spider_Eye, 33),
        itemOutput(MinecraftList.String, 100) };
    public static final FluidStack[] Rideable_Spider_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Rixi_the_Ender_Eye_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aer, 100),
        itemOutput(EssenceList.Crystallized_Essence_Alienis, 37), itemOutput(EssenceList.Crystallized_Essence_Motus, 4),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 12),
        itemOutput(EssenceList.Crystallized_Essence_Sensus, 2),
        itemOutput(EssenceList.Crystallized_Essence_Tenebrae, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(HardcoreEnderExpansionList.Spatial_Dash_Gem, 100),
        itemOutput(MinecraftList.Eye_of_Ender, 100), itemOutput(MinecraftList.Obsidian, 90),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Rixi_the_Ender_Eye_Drop_Fluid = createMobDropFluids(350);

    public static final ItemStack[] Robot_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Robot,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Robot_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Robot_Villager_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Robot_Villager,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Robot_Villager_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Rosester_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Rosester,
        itemOutput(EssenceList.Crystallized_Essence_Aer, 4), itemOutput(EssenceList.Crystallized_Essence_Bestia, 25),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 37), itemOutput(EssenceList.Crystallized_Essence_Victus, 75),
        itemOutput(EssenceList.Crystallized_Essence_Volatus, 12), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(MinecraftList.Raw_Chicken, 100),
        itemOutput(PamsHarvestCraftList.Raw_Turkey, 75) };
    public static final FluidStack[] Rosester_Drop_Fluid = createMobDropFluids(4);

    public static final ItemStack[] s_Eldritch_Construct_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(ThaumcraftList.Primordial_Pearl, 100),
        itemOutput(ThaumcraftList.Rare_Treasure, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] s_Eldritch_Construct_Drop_Fluid = createMobDropFluids(250);

    public static final ItemStack[] s_the_s_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(ThaumcraftList.Primordial_Pearl, 100),
        itemOutput(ThaumcraftList.Rare_Treasure, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] s_the_s_Drop_Fluid = createMobDropFluids(200);

    public static final ItemStack[] Scholars_Chicken_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Scholars_Chicken,
        itemOutput(EssenceList.Crystallized_Essence_Aer, 18), itemOutput(EssenceList.Crystallized_Essence_Bestia, 100),
        itemOutput(EssenceList.Crystallized_Essence_Cognitio, 6),
        itemOutput(EssenceList.Crystallized_Essence_Tenebrae, 12),
        itemOutput(EssenceList.Crystallized_Essence_Volatus, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(MinecraftList.Feather, 100),
        itemOutput(MinecraftList.Raw_Chicken, 100) };
    public static final FluidStack[] Scholars_Chicken_Drop_Fluid = createMobDropFluids(4);

    public static final ItemStack[] Scorching_Lens_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Scorching_Lens,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(HardcoreEnderExpansionList.Fiery_Essence, 100),
        itemOutput(HardcoreEnderExpansionList.Igneous_Rock, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Scorching_Lens_Drop_Fluid = createMobDropFluids(32);

    public static final ItemStack[] Seawolf_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Seawolf,
        itemOutput(BloodMagicList.Wolf_Hide, 40), itemOutput(EssenceList.Crystallized_Essence_Aqua, 31),
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 62), itemOutput(EssenceList.Crystallized_Essence_Terra, 62),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(WitcheryList.Tongue_of_Dog, 33), itemOutput(WitcheryList.Wolf_Head, 25) };
    public static final FluidStack[] Seawolf_Drop_Fluid = createMobDropFluids(8);

    public static final ItemStack[] Self_Shearing_Sheep_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Self_Shearing_Sheep, itemOutput(EssenceList.Crystallized_Essence_Bestia, 100),
        itemOutput(EssenceList.Crystallized_Essence_Instrumentum, 25),
        itemOutput(EssenceList.Crystallized_Essence_Pannus, 12), itemOutput(EssenceList.Crystallized_Essence_Terra, 50),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(MinecraftList.Wool, 100), itemOutput(PamsHarvestCraftList.Raw_Mutton, 83),
        itemOutput(WitcheryList.Raw_Lambchop, 75) };
    public static final FluidStack[] Self_Shearing_Sheep_Drop_Fluid = createMobDropFluids(8);

    public static final ItemStack[] Sentry_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Sentry,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(GalacticraftList.Basic_Wafer, 50), itemOutput(GalacticraftList.Compressed_Aluminium_Plate, 50),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Sentry_Drop_Fluid = createMobDropFluids(5);

    public static final ItemStack[] Shade_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Shade,
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Shade_Drop_Fluid = createMobDropFluids(100);

    public static final ItemStack[] Shade_Elemental_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Shade_Elemental,
        itemOutput(BloodMagicList.Demon_Blood_Shard, 40), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Shade_Elemental_Drop_Fluid = createMobDropFluids(100);

    public static final ItemStack[] Shade_of_Leonard_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Cognitio, 37),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 12),
        itemOutput(EssenceList.Crystallized_Essence_Motus, 25),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 15),
        itemOutput(EssenceList.Crystallized_Essence_Sensus, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Book, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Demon_Heart, 100),
        itemOutput(WitcheryList.Leonards_Urn, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Shade_of_Leonard_Drop_Fluid = createMobDropFluids(600);

    public static final ItemStack[] Shambling_Husk_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Shambling_Husk,
        itemOutput(BloodMagicList.Heart, 1), itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(IngotList.Iron_Ingot, 1),
        itemOutput(MinecraftList.Carrot, 1), itemOutput(MinecraftList.Potato, 1),
        itemOutput(MinecraftList.Zombie_Head, 4), itemOutput(ThaumcraftList.Zombie_Brain, 10),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Spectral_Dust, 3),
        itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Shambling_Husk_Drop_Fluid = createMobDropFluids(30);

    public static final ItemStack[] Sheeder_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Sheeder,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 62),
        itemOutput(EssenceList.Crystallized_Essence_Pannus, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.String, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Sheeder_Drop_Fluid = createMobDropFluids(16);

    public static final ItemStack[] Sheep_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Sheep,
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 100),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(MinecraftList.Wool, 100),
        itemOutput(PamsHarvestCraftList.Raw_Mutton, 83), itemOutput(WitcheryList.Raw_Lambchop, 75) };
    public static final FluidStack[] Sheep_Drop_Fluid = createMobDropFluids(8);

    public static final ItemStack[] Shulker_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Shulker,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Alienis, 87),
        itemOutput(EssenceList.Crystallized_Essence_Tutamen, 62),
        itemOutput(EssenceList.Crystallized_Essence_Volatus, 31), itemOutput(EtFuturumRequiemList.Shulker_Shell, 40),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Shulker_Drop_Fluid = createMobDropFluids(30);

    public static final ItemStack[] Silverfish_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Silverfish,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 75),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 4), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(ThaumcraftList.Silver_Nugget, 20), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Silverfish_Drop_Fluid = createMobDropFluids(8);

    public static final ItemStack[] Skeleton_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Skeleton,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Exanimis, 62),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 37),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 18), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Arrow, 100), itemOutput(MinecraftList.Bone, 100),
        itemOutput(MinecraftList.Skeleton_Skull, 25), itemOutput(MinecraftList.Wither_Skeleton_Skull, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Spectral_Dust, 4),
        itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Skeleton_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Skeleton_Druid_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Skeleton_Druid,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Exanimis, 62),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 12),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 4),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 75),
        itemOutput(EssenceList.Crystallized_Essence_Venenum, 18), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Bone, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TwilightForestList.Torchberries, 100), itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Skeleton_Druid_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Skeleton_Horse_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Skeleton_Horse,
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(MinecraftList.Bone, 100), itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Skeleton_Horse_Drop_Fluid = createMobDropFluids(53);

    public static final ItemStack[] Slime_Beetle_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Slime_Beetle,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 100),
        itemOutput(EssenceList.Crystallized_Essence_Limus, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(IngotList.Aluminium_Ingot, 10), itemOutput(MinecraftList.Slimeball, 200),
        itemOutput(NewHorizonsCoreModList.Naga_Scale_Chip, 7),
        itemOutput(NewHorizonsCoreModList.Naga_Scale_Fragment, 5),
        itemOutput(TinkerConstructList.Congealed_Blue_Slime, 40),
        itemOutput(TinkerConstructList.Congealed_Green_Slime, 50),
        itemOutput(TinkerConstructList.Congealed_Purple_Slime, 30),
        itemOutput(TinkerConstructList.Gelatinous_Slime, 75), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Slime_Crystal_Blue, 10),
        itemOutput(TinkerConstructList.Slime_Crystal_Green, 15) };
    public static final FluidStack[] Slime_Beetle_Drop_Fluid = createMobDropFluids(25);

    public static final ItemStack[] Slime_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Slime,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aqua, 50),
        itemOutput(EssenceList.Crystallized_Essence_Limus, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Slimeball, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Slime_Drop_Fluid = createMobDropFluids(1);

    public static final ItemStack[] Slimeling_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Slimeling,
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(MinecraftList.Slimeball, 100) };
    public static final FluidStack[] Slimeling_Drop_Fluid = createMobDropFluids(8);

    public static final ItemStack[] Sludgeling_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Sludgeling,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Sludgeling_Drop_Fluid = createMobDropFluids(7);

    public static final ItemStack[] Small_Earth_Golem_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Small_Earth_Golem, itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Small_Earth_Golem_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Small_Spider_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Small_Spider,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 50),
        itemOutput(EssenceList.Crystallized_Essence_Motus, 75),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 18), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Spider_Eye, 33), itemOutput(MinecraftList.String, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Small_Spider_Drop_Fluid = createMobDropFluids(16);

    public static final ItemStack[] Smolder_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Smolder,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Alienis, 37),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 75),
        itemOutput(EssenceList.Crystallized_Essence_Tenebrae, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Blaze_Rod, 50), itemOutput(MinecraftList.Coal, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Smolder_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Sniper_Skeleton_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Sniper_Skeleton,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Exanimis, 31),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 9),
        itemOutput(EssenceList.Crystallized_Essence_Sensus, 37), itemOutput(EssenceList.Crystallized_Essence_Terra, 75),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Arrow, 100),
        itemOutput(MinecraftList.Bone, 100), itemOutput(MinecraftList.Feather, 50),
        itemOutput(MinecraftList.Skeleton_Skull, 15), itemOutput(MinecraftList.Wither_Skeleton_Skull, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Spectral_Dust, 4),
        itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Sniper_Skeleton_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Snow_Golem_2_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Snow_Golem_2,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aqua, 37),
        itemOutput(EssenceList.Crystallized_Essence_Gelum, 62), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(MinecraftList.Snowball, 93) };
    public static final FluidStack[] Snow_Golem_2_Drop_Fluid = createMobDropFluids(4);

    public static final ItemStack[] Snow_Golem_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Snow_Golem,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aqua, 37),
        itemOutput(EssenceList.Crystallized_Essence_Gelum, 62), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(MinecraftList.Snowball, 93) };
    public static final FluidStack[] Snow_Golem_Drop_Fluid = createMobDropFluids(4);

    public static final ItemStack[] Snow_Guardian_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Snow_Guardian,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Snowball, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Snow_Guardian_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Snow_Queen_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Packed_Ice, 97),
        itemOutput(MinecraftList.Snowball, 100), itemOutput(NewHorizonsCoreModList.Snow_Queen_Blood, 87),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100),
        itemOutput(TwilightForestList.Snow_Queen_Trophy, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Snow_Queen_Drop_Fluid = createMobDropFluids(200);

    public static final ItemStack[] Special_Blaze_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Special_Blaze,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Alienis, 75),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Blaze_Rod, 50), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Special_Blaze_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Spectral_Familiar_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Spectral_Familiar, itemOutput(EssenceList.Crystallized_Essence_Aer, 87),
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 2), itemOutput(EssenceList.Crystallized_Essence_Motus, 4),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 25),
        itemOutput(EssenceList.Crystallized_Essence_Spiritus, 100),
        itemOutput(EssenceList.Crystallized_Essence_Vacuos, 12), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(WitcheryList.Spectral_Dust, 100) };
    public static final FluidStack[] Spectral_Familiar_Drop_Fluid = createMobDropFluids(40);

    public static final ItemStack[] Spectre_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Spectre,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Exanimis, 37),
        itemOutput(EssenceList.Crystallized_Essence_Mortuus, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Spectral_Dust, 25),
        itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Spectre_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Spider_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Spider,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 62),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Spider_Eye, 33), itemOutput(MinecraftList.String, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Spider_Drop_Fluid = createMobDropFluids(16);

    public static final ItemStack[] Spirit_2_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Spirit_2,
        itemOutput(EssenceList.Crystallized_Essence_Aer, 37), itemOutput(EssenceList.Crystallized_Essence_Spiritus, 62),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(WitcheryList.Subdued_Spirit, 100) };
    public static final FluidStack[] Spirit_2_Drop_Fluid = createMobDropFluids(4);

    public static final ItemStack[] Spirit_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Spirit,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(RandomThingsList.Ectoplasm, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Spirit_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Spitfire_Skeleton_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Spitfire_Skeleton, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Exanimis, 15),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 4), itemOutput(EssenceList.Crystallized_Essence_Ignis, 37),
        itemOutput(EssenceList.Crystallized_Essence_Infernus, 18),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Arrow, 100), itemOutput(MinecraftList.Bone, 83),
        itemOutput(MinecraftList.Fire_Charge, 100), itemOutput(MinecraftList.Skeleton_Skull, 15),
        itemOutput(MinecraftList.Wither_Skeleton_Skull, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Spectral_Dust, 4), itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Spitfire_Skeleton_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Splitting_Creeper_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Splitting_Creeper, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(ElectroMagicToolsList.Lightning_Summoner, 100),
        itemOutput(EssenceList.Crystallized_Essence_Herba, 50), itemOutput(EssenceList.Crystallized_Essence_Ignis, 100),
        itemOutput(EssenceList.Crystallized_Essence_Permutatio, 18), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Creeper_Head, 2), itemOutput(MinecraftList.Gunpowder, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Creeper_Heart, 2) };
    public static final FluidStack[] Splitting_Creeper_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Squid_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Squid,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aqua, 50),
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(MinecraftList.Ink_Sac, 100),
        itemOutput(PamsHarvestCraftList.Raw_Calamari, 83) };
    public static final FluidStack[] Squid_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Staballoy_Construct_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Staballoy_Construct, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(IngotList.Staballoy_Ingot, 100), itemOutput(MinecraftList.Dandelion, 100) };
    public static final FluidStack[] Staballoy_Construct_Drop_Fluid = createMobDropFluids(500);

    public static final ItemStack[] Stable_Ice_Core_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Stable_Ice_Core,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Snowball, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Stable_Ice_Core_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Straw_Golem_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Straw_Golem,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aer, 100),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 25),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Straw_Golem_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Strawberry_Slime_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Strawberry_Slime,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aqua, 100),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 37), itemOutput(EssenceList.Crystallized_Essence_Limus, 25),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Fire_Charge, 50),
        itemOutput(MinecraftList.Slimeball, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Strawberry_Slime_Drop_Fluid = createMobDropFluids(1);

    public static final ItemStack[] Stray_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Stray,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Exanimis, 62),
        itemOutput(EssenceList.Crystallized_Essence_Gelum, 25),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Arrow, 100), itemOutput(MinecraftList.Bone, 100),
        itemOutput(MinecraftList.Skeleton_Skull, 15), itemOutput(MinecraftList.Wither_Skeleton_Skull, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Spectral_Dust, 4),
        itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Stray_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Swarm_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Swarm,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Swarm_Drop_Fluid = createMobDropFluids(30);

    public static final ItemStack[] Swarm_Spider_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Swarm_Spider,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 75),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Spider_Eye, 33), itemOutput(MinecraftList.String, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Swarm_Spider_Drop_Fluid = createMobDropFluids(3);

    public static final ItemStack[] Taint_Spore_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Taint_Spore,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aer, 50),
        itemOutput(EssenceList.Crystallized_Essence_Vitium, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Tainted_Blood_Shard, 50),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(ThaumcraftList.Taint_Tendril, 50),
        itemOutput(ThaumcraftList.Tainted_Goo, 50), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Taint_Spore_Drop_Fluid = createMobDropFluids(1);

    public static final ItemStack[] Taint_Spore_Swarmer_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Taint_Spore_Swarmer, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Aer, 50), itemOutput(EssenceList.Crystallized_Essence_Vitium, 100),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Tainted_Blood_Shard, 50), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(ThaumcraftList.Taint_Tendril, 100), itemOutput(ThaumcraftList.Tainted_Goo, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Taint_Spore_Swarmer_Drop_Fluid = createMobDropFluids(75);

    public static final ItemStack[] Taint_Swarm_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Taint_Swarm,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aer, 62),
        itemOutput(EssenceList.Crystallized_Essence_Vitium, 62), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Tainted_Blood_Shard, 50),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(ThaumcraftList.Tainted_Goo, 50),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Taint_Swarm_Drop_Fluid = createMobDropFluids(30);

    public static final ItemStack[] Taint_Tendril_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Taint_Tendril,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aqua, 37),
        itemOutput(EssenceList.Crystallized_Essence_Vitium, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Tainted_Blood_Shard, 50),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Taint_Tendril_Drop_Fluid = createMobDropFluids(8);

    public static final ItemStack[] Taintacle_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Taintacle,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aqua, 50),
        itemOutput(EssenceList.Crystallized_Essence_Vitium, 62), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Tainted_Blood_Shard, 50),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(ThaumcraftList.Taint_Tendril, 50),
        itemOutput(ThaumcraftList.Tainted_Goo, 50), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Taintacle_Drop_Fluid = createMobDropFluids(8);

    public static final ItemStack[] Tainted_Chicken_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Tainted_Chicken,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(ElectroMagicToolsList.Tainted_Feather, 100),
        itemOutput(EssenceList.Crystallized_Essence_Aer, 18), itemOutput(EssenceList.Crystallized_Essence_Vitium, 100),
        itemOutput(EssenceList.Crystallized_Essence_Volatus, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Tainted_Blood_Shard, 50),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(ThaumcraftList.Taint_Tendril, 75),
        itemOutput(ThaumcraftList.Tainted_Goo, 25), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Tainted_Chicken_Drop_Fluid = createMobDropFluids(8);

    public static final ItemStack[] Tainted_Cow_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Tainted_Cow,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Terra, 62),
        itemOutput(EssenceList.Crystallized_Essence_Vitium, 62), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Tainted_Blood_Shard, 50),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(ThaumcraftList.Taint_Tendril, 50),
        itemOutput(ThaumcraftList.Tainted_Goo, 50), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Tainted_Cow_Drop_Fluid = createMobDropFluids(40);

    public static final ItemStack[] Tainted_Crawler_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Tainted_Crawler,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Terra, 37),
        itemOutput(EssenceList.Crystallized_Essence_Vitium, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Tainted_Blood_Shard, 50),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(ThaumcraftList.Taint_Tendril, 8),
        itemOutput(ThaumcraftList.Tainted_Goo, 8), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Tainted_Crawler_Drop_Fluid = createMobDropFluids(5);

    public static final ItemStack[] Tainted_Creeper_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Tainted_Creeper,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Ignis, 50),
        itemOutput(EssenceList.Crystallized_Essence_Vitium, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Tainted_Blood_Shard, 50),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(ThaumcraftList.Taint_Tendril, 50),
        itemOutput(ThaumcraftList.Tainted_Goo, 50), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Tainted_Creeper_Drop_Fluid = createMobDropFluids(30);

    public static final ItemStack[] Tainted_Pig_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Tainted_Pig,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Terra, 50),
        itemOutput(EssenceList.Crystallized_Essence_Vitium, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Tainted_Blood_Shard, 50),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(ThaumcraftList.Taint_Tendril, 16),
        itemOutput(ThaumcraftList.Tainted_Goo, 16), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Tainted_Pig_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Tainted_Sheep_2_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Tainted_Sheep_2,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Terra, 50),
        itemOutput(EssenceList.Crystallized_Essence_Vitium, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Tainted_Blood_Shard, 50),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(ThaumcraftList.Taint_Tendril, 16),
        itemOutput(ThaumcraftList.Tainted_Goo, 16), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Tainted_Sheep_2_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Tainted_Sheep_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Tainted_Sheep,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Terra, 50),
        itemOutput(EssenceList.Crystallized_Essence_Vitium, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Tainted_Blood_Shard, 50),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(ThaumcraftList.Taint_Tendril, 16),
        itemOutput(ThaumcraftList.Tainted_Goo, 16), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Tainted_Sheep_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Tainted_Villager_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Tainted_Villager,
        // Drops only when the mob has weakness potion effect applied (III or higher)
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aer, 50),
        itemOutput(EssenceList.Crystallized_Essence_Vitium, 62), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Tainted_Blood_Shard, 50),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(ThaumcraftList.Gold_Coin, 7),
        itemOutput(ThaumcraftList.Taint_Tendril, 25), itemOutput(ThaumcraftList.Tainted_Goo, 25),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Tainted_Villager_Drop_Fluid = createMobDropFluids(30);

    public static final ItemStack[] Taintfeeder_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Taintfeeder,
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 100), itemOutput(EssenceList.Crystallized_Essence_Ordo, 12),
        itemOutput(EssenceList.Crystallized_Essence_Sano, 25), itemOutput(EssenceList.Crystallized_Essence_Terra, 50),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(MinecraftList.Raw_Porkchop, 100) };
    public static final FluidStack[] Taintfeeder_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Thaumic_Slime_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Thaumic_Slime,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aqua, 18),
        itemOutput(EssenceList.Crystallized_Essence_Limus, 100),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 37),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Tainted_Blood_Shard, 50), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Thaumic_Slime_Drop_Fluid = createMobDropFluids(4);

    public static final ItemStack[] ThaumicExploration_TaintacleMinion_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_ThaumicExploration_TaintacleMinion, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Tainted_Blood_Shard, 50), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] ThaumicExploration_TaintacleMinion_Drop_Fluid = createMobDropFluids(8);

    public static final ItemStack[] Thief_Enderman_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Thief_Enderman,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aer, 12),
        itemOutput(EssenceList.Crystallized_Essence_Alienis, 37),
        itemOutput(EssenceList.Crystallized_Essence_Iter, 100), itemOutput(EssenceList.Crystallized_Essence_Lucrum, 37),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Ender_Pearl, 75),
        itemOutput(ThaumicTinkererList.Ender_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Torn_Page, 9) };
    public static final FluidStack[] Thief_Enderman_Drop_Fluid = createMobDropFluids(40);

    public static final ItemStack[] Thief_Skeleton_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Thief_Skeleton,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Exanimis, 62),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 18),
        itemOutput(EssenceList.Crystallized_Essence_Lucrum, 9), itemOutput(EssenceList.Crystallized_Essence_Terra, 75),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Arrow, 100),
        itemOutput(MinecraftList.Bone, 100), itemOutput(MinecraftList.Gold_Nugget, 33),
        itemOutput(MinecraftList.Skeleton_Skull, 15), itemOutput(MinecraftList.Wither_Skeleton_Skull, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Spectral_Dust, 4),
        itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Thief_Skeleton_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Tiny_Bird_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Tiny_Bird,
        itemOutput(EssenceList.Crystallized_Essence_Aer, 18), itemOutput(EssenceList.Crystallized_Essence_Bestia, 75),
        itemOutput(EssenceList.Crystallized_Essence_Volatus, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(MinecraftList.Feather, 100) };
    public static final FluidStack[] Tiny_Bird_Drop_Fluid = createMobDropFluids(1);

    public static final ItemStack[] Toad_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Toad,
        itemOutput(EssenceList.Crystallized_Essence_Aqua, 37), itemOutput(EssenceList.Crystallized_Essence_Bestia, 9),
        itemOutput(EssenceList.Crystallized_Essence_Limus, 75), itemOutput(EssenceList.Crystallized_Essence_Motus, 25),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(MinecraftList.Slimeball, 100), itemOutput(WitcheryList.Toe_of_Frog, 20) };
    public static final FluidStack[] Toad_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Tough_Cave_Spider_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Tough_Cave_Spider, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 15),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 6),
        itemOutput(EssenceList.Crystallized_Essence_Tutamen, 37),
        itemOutput(EssenceList.Crystallized_Essence_Venenum, 18),
        itemOutput(EssenceList.Crystallized_Essence_Victus, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(IngotList.Iron_Ingot, 2), itemOutput(MinecraftList.Flint, 50),
        itemOutput(MinecraftList.Spider_Eye, 33), itemOutput(MinecraftList.String, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Tough_Cave_Spider_Drop_Fluid = createMobDropFluids(12);

    public static final ItemStack[] Tough_Silverfish_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Tough_Silverfish,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aqua, 50),
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 12),
        itemOutput(EssenceList.Crystallized_Essence_Tutamen, 18),
        itemOutput(EssenceList.Crystallized_Essence_Victus, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 4), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(IngotList.Iron_Ingot, 2), itemOutput(MinecraftList.Flint, 50),
        itemOutput(ThaumcraftList.Silver_Nugget, 20), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Tough_Silverfish_Drop_Fluid = createMobDropFluids(8);

    public static final ItemStack[] Tough_Spider_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Tough_Spider,
        // Drops only when the mob has weakness potion effect applied (III or higher)
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 31),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 12),
        itemOutput(EssenceList.Crystallized_Essence_Tutamen, 37),
        itemOutput(EssenceList.Crystallized_Essence_Victus, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(IngotList.Iron_Ingot, 2), itemOutput(MinecraftList.Flint, 50),
        itemOutput(MinecraftList.Spider_Eye, 33), itemOutput(MinecraftList.String, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Tough_Spider_Drop_Fluid = createMobDropFluids(16);

    public static final ItemStack[] Towerwood_Borer_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Towerwood_Borer,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 37),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(TwilightForestList.Borer_Essence, 100) };
    public static final FluidStack[] Towerwood_Borer_Drop_Fluid = createMobDropFluids(15);

    public static final ItemStack[] Treefyd_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Treefyd,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Cognitio, 12),
        itemOutput(EssenceList.Crystallized_Essence_Herba, 75), itemOutput(EssenceList.Crystallized_Essence_Motus, 25),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 50),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Poppy, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Treefyd_Seed, 2) };
    public static final FluidStack[] Treefyd_Drop_Fluid = createMobDropFluids(50);

    public static final ItemStack[] Twilight_Lich_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aer, 1),
        itemOutput(EssenceList.Crystallized_Essence_Aqua, 100),
        itemOutput(EssenceList.Crystallized_Essence_Cognitio, 2),
        itemOutput(EssenceList.Crystallized_Essence_Exanimis, 37),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 75), itemOutput(EssenceList.Crystallized_Essence_Ordo, 18),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 4),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 9),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Bone, 100),
        itemOutput(MinecraftList.Ender_Pearl, 83), itemOutput(NewHorizonsCoreModList.Lich_Bone, 87),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(TwilightForestList.Lich_Trophy, 100),
        itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Twilight_Lich_Drop_Fluid = createMobDropFluids(100);

    public static final ItemStack[] Twilight_Wraith_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Twilight_Wraith,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Lucrum, 62),
        itemOutput(EssenceList.Crystallized_Essence_Spiritus, 62),
        itemOutput(EssenceList.Crystallized_Essence_Tenebrae, 25), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Glowstone_Dust, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Twilight_Wraith_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Undead_Pharaoh_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Pride_Shard, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Undead_Pharaoh_Drop_Fluid = createMobDropFluids(600);

    public static final ItemStack[] Unholy_Ghast_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Unholy_Ghast,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Ignis, 100),
        itemOutput(EssenceList.Crystallized_Essence_Sano, 18),
        itemOutput(EssenceList.Crystallized_Essence_Spiritus, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(IngotList.Gold_Ingot, 100), itemOutput(MinecraftList.Ghast_Tear, 50),
        itemOutput(MinecraftList.Gunpowder, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Unholy_Ghast_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Unstable_Ice_Core_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Unstable_Ice_Core, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Snowball, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Unstable_Ice_Core_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Upper_Goblin_Knight_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Upper_Goblin_Knight, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 12), itemOutput(EssenceList.Crystallized_Essence_Telum, 75),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 50),
        itemOutput(EssenceList.Crystallized_Essence_Tutamen, 18), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(TwilightForestList.Armor_Shard, 100) };
    public static final FluidStack[] Upper_Goblin_Knight_Drop_Fluid = createMobDropFluids(30);

    public static final ItemStack[] Ur_ghast_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aer, 2),
        itemOutput(EssenceList.Crystallized_Essence_Aqua, 100),
        itemOutput(EssenceList.Crystallized_Essence_Exanimis, 37),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 75), itemOutput(EssenceList.Crystallized_Essence_Ordo, 18),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 17),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 75), itemOutput(EssenceList.Crystallized_Essence_Volatus, 4),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Pride_Shard, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Ghast_Tear, 50), itemOutput(MinecraftList.Gunpowder, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Ur_ghast_Drop_Fluid = createMobDropFluids(250);

    public static final ItemStack[] Vampire_Bat_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Vampire_Bat,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aer, 75),
        itemOutput(EssenceList.Crystallized_Essence_Alienis, 18),
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 37),
        itemOutput(EssenceList.Crystallized_Essence_Spiritus, 4),
        itemOutput(EssenceList.Crystallized_Essence_Volatus, 9), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(WitcheryList.Wool_of_Bat, 33) };
    public static final FluidStack[] Vampire_Bat_Drop_Fluid = createMobDropFluids(6);

    public static final ItemStack[] Vampire_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Vampire,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Vampire_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Vampire_Pigman_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Vampire_Pigman,
        itemOutput(BloodMagicList.Heart, 1), itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Exanimis, 75),
        itemOutput(EssenceList.Crystallized_Essence_Fames, 9), itemOutput(EssenceList.Crystallized_Essence_Ignis, 100),
        itemOutput(EssenceList.Crystallized_Essence_Sano, 18), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(IngotList.Gold_Ingot, 100), itemOutput(MinecraftList.Gold_Nugget, 50),
        itemOutput(MinecraftList.Rotten_Flesh, 50), itemOutput(MinecraftList.Zombie_Head, 2),
        itemOutput(ThaumcraftList.Zombie_Brain, 10), itemOutput(ThaumicTinkererList.Nether_Shard, 6),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Spectral_Dust, 3),
        itemOutput(WitcheryList.Torn_Page, 9) };
    public static final FluidStack[] Vampire_Pigman_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Villager_2_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Villager_2,
        itemOutput(BloodMagicList.Heart, 25), itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(MinecraftList.Emerald, 100), itemOutput(ThaumcraftList.Gold_Coin, 10),
        itemOutput(WitcheryList.Torn_Page, 10) };
    public static final FluidStack[] Villager_2_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Villager_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Villager,
        itemOutput(BloodMagicList.Heart, 25), itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Aer, 50), itemOutput(EssenceList.Crystallized_Essence_Humanus, 62),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(MinecraftList.Emerald, 100), itemOutput(ThaumcraftList.Gold_Coin, 10),
        itemOutput(WitcheryList.Torn_Page, 10) };
    public static final FluidStack[] Villager_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Villager_Zombie_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Villager_Zombie,
        itemOutput(BloodMagicList.Heart, 1), itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Exanimis, 100),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 37),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 18), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(IngotList.Iron_Ingot, 1), itemOutput(MinecraftList.Carrot, 1), itemOutput(MinecraftList.Potato, 1),
        itemOutput(MinecraftList.Rotten_Flesh, 100), itemOutput(MinecraftList.Zombie_Head, 4),
        itemOutput(ThaumcraftList.Zombie_Brain, 10), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Spectral_Dust, 3), itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Villager_Zombie_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Voidling_Golem_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Voidling_Golem,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aer, 100),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 25),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Voidling_Golem_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Volt_Slime_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Volt_Slime,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Volt_Slime_Drop_Fluid = createMobDropFluids(1);

    public static final ItemStack[] Wasp_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Wasp,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 37),
        itemOutput(EssenceList.Crystallized_Essence_Ordo, 75), itemOutput(EssenceList.Crystallized_Essence_Volatus, 18),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Wasp_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Water_Elemental_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Water_Elemental,
        itemOutput(BloodMagicList.Demon_Blood_Shard, 40), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Water_Elemental_Drop_Fluid = createMobDropFluids(100);

    public static final ItemStack[] Watermelon_Slime_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Watermelon_Slime,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Aqua, 100),
        itemOutput(EssenceList.Crystallized_Essence_Limus, 25), itemOutput(EssenceList.Crystallized_Essence_Motus, 37),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(MinecraftList.Glistering_Melon, 33),
        itemOutput(MinecraftList.Melon_Slice, 100), itemOutput(MinecraftList.Slimeball, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Watermelon_Slime_Drop_Fluid = createMobDropFluids(9);

    public static final ItemStack[] Web_Cave_Spider_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Web_Cave_Spider,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 31),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 12),
        itemOutput(EssenceList.Crystallized_Essence_Venenum, 37),
        itemOutput(EssenceList.Crystallized_Essence_Vinculum, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Cobweb, 2), itemOutput(MinecraftList.Spider_Eye, 33),
        itemOutput(MinecraftList.String, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Web_Cave_Spider_Drop_Fluid = createMobDropFluids(12);

    public static final ItemStack[] Web_Spider_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Web_Spider,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 62),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 25),
        itemOutput(EssenceList.Crystallized_Essence_Vinculum, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Cobweb, 2), itemOutput(MinecraftList.Spider_Eye, 33),
        itemOutput(MinecraftList.String, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Web_Spider_Drop_Fluid = createMobDropFluids(16);

    public static final ItemStack[] Werewolf_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Werewolf,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Bone, 200), itemOutput(MinecraftList.Leather, 1),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(WitcheryList.Silver_Deposits, 1),
        itemOutput(WitcheryList.Tongue_of_Dog, 66) };
    public static final FluidStack[] Werewolf_Drop_Fluid = createMobDropFluids(80);

    public static final ItemStack[] Wild_Boar_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Wild_Boar,
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 25), itemOutput(EssenceList.Crystallized_Essence_Telum, 75),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(MinecraftList.Raw_Porkchop, 100) };
    public static final FluidStack[] Wild_Boar_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Wild_Deer_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Wild_Deer,
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 50),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 100), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(MinecraftList.Leather, 100),
        itemOutput(PamsHarvestCraftList.Raw_Venison, 75), itemOutput(TwilightForestList.Raw_Venison, 100) };
    public static final FluidStack[] Wild_Deer_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Wildfire_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Wildfire,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Alienis, 37),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 75),
        itemOutput(EssenceList.Crystallized_Essence_Luxuria, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Blaze_Rod, 50), itemOutput(MinecraftList.Coal, 50),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Wildfire_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Wind_Demon_Grunt_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Wind_Demon_Grunt,
        itemOutput(BloodMagicList.Life_Shard, 30), itemOutput(BloodMagicList.Soul_Shard, 30),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Wind_Demon_Grunt_Drop_Fluid = createMobDropFluids(200);

    public static final ItemStack[] Wind_Demon_Grunt_Guardian_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Wind_Demon_Grunt_Guardian, itemOutput(BloodMagicList.Life_Shard, 30),
        itemOutput(BloodMagicList.Soul_Shard, 30), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Wind_Demon_Grunt_Guardian_Drop_Fluid = createMobDropFluids(200);

    public static final ItemStack[] Winged_Fire_Demon_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Winged_Fire_Demon, itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] Winged_Fire_Demon_Drop_Fluid = createMobDropFluids(200);

    public static final ItemStack[] Winged_Monkey_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Winged_Monkey,
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(MinecraftList.Feather, 100) };
    public static final FluidStack[] Winged_Monkey_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Winter_Wolf_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Winter_Wolf,
        itemOutput(BloodMagicList.Wolf_Hide, 40), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(TwilightForestList.Arctic_Fur, 100),
        itemOutput(WitcheryList.Tongue_of_Dog, 33), itemOutput(WitcheryList.Wolf_Head, 25) };
    public static final FluidStack[] Winter_Wolf_Drop_Fluid = createMobDropFluids(8);

    public static final ItemStack[] Wisp_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Wisp,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Ethereal_Essence_Aequalitas, 1),
        itemOutput(EssenceList.Ethereal_Essence_Aer, 15), itemOutput(EssenceList.Ethereal_Essence_Alienis, 1),
        itemOutput(EssenceList.Ethereal_Essence_Aqua, 15), itemOutput(EssenceList.Ethereal_Essence_Arbor, 1),
        itemOutput(EssenceList.Ethereal_Essence_Astrum, 1), itemOutput(EssenceList.Ethereal_Essence_Auram, 1),
        itemOutput(EssenceList.Ethereal_Essence_Bestia, 1), itemOutput(EssenceList.Ethereal_Essence_Caelum, 1),
        itemOutput(EssenceList.Ethereal_Essence_Cognitio, 1), itemOutput(EssenceList.Ethereal_Essence_Corpus, 1),
        itemOutput(EssenceList.Ethereal_Essence_Desidia, 1), itemOutput(EssenceList.Ethereal_Essence_Electrum, 1),
        itemOutput(EssenceList.Ethereal_Essence_Exanimis, 1), itemOutput(EssenceList.Ethereal_Essence_Fabrico, 1),
        itemOutput(EssenceList.Ethereal_Essence_Fames, 1), itemOutput(EssenceList.Ethereal_Essence_Gelum, 1),
        itemOutput(EssenceList.Ethereal_Essence_Gloria, 1), itemOutput(EssenceList.Ethereal_Essence_Gula, 1),
        itemOutput(EssenceList.Ethereal_Essence_Herba, 1), itemOutput(EssenceList.Ethereal_Essence_Humanus, 1),
        itemOutput(EssenceList.Ethereal_Essence_Ignis, 15), itemOutput(EssenceList.Ethereal_Essence_Infernus, 1),
        itemOutput(EssenceList.Ethereal_Essence_Instrumentum, 1), itemOutput(EssenceList.Ethereal_Essence_Invidia, 1),
        itemOutput(EssenceList.Ethereal_Essence_Ira, 1), itemOutput(EssenceList.Ethereal_Essence_Iter, 1),
        itemOutput(EssenceList.Ethereal_Essence_Limus, 1), itemOutput(EssenceList.Ethereal_Essence_Lucrum, 1),
        itemOutput(EssenceList.Ethereal_Essence_Lux, 1), itemOutput(EssenceList.Ethereal_Essence_Luxuria, 1),
        itemOutput(EssenceList.Ethereal_Essence_Machina, 1), itemOutput(EssenceList.Ethereal_Essence_Magneto, 1),
        itemOutput(EssenceList.Ethereal_Essence_Messis, 1), itemOutput(EssenceList.Ethereal_Essence_Metallum, 1),
        itemOutput(EssenceList.Ethereal_Essence_Meto, 1), itemOutput(EssenceList.Ethereal_Essence_Mortuus, 1),
        itemOutput(EssenceList.Ethereal_Essence_Motus, 1), itemOutput(EssenceList.Ethereal_Essence_Nebrisum, 1),
        itemOutput(EssenceList.Ethereal_Essence_Ordo, 15), itemOutput(EssenceList.Ethereal_Essence_Pannus, 1),
        itemOutput(EssenceList.Ethereal_Essence_Perditio, 15), itemOutput(EssenceList.Ethereal_Essence_Perfodio, 1),
        itemOutput(EssenceList.Ethereal_Essence_Permutatio, 1), itemOutput(EssenceList.Ethereal_Essence_Potentia, 1),
        itemOutput(EssenceList.Ethereal_Essence_Praecantatio, 1),
        itemOutput(EssenceList.Ethereal_Essence_Primordium, 1), itemOutput(EssenceList.Ethereal_Essence_Radio, 1),
        itemOutput(EssenceList.Ethereal_Essence_Sano, 1), itemOutput(EssenceList.Ethereal_Essence_Sensus, 1),
        itemOutput(EssenceList.Ethereal_Essence_Spiritus, 1), itemOutput(EssenceList.Ethereal_Essence_Strontio, 1),
        itemOutput(EssenceList.Ethereal_Essence_Superbia, 1), itemOutput(EssenceList.Ethereal_Essence_Tabernus, 1),
        itemOutput(EssenceList.Ethereal_Essence_Telum, 1), itemOutput(EssenceList.Ethereal_Essence_Tempestas, 1),
        itemOutput(EssenceList.Ethereal_Essence_Tempus, 1), itemOutput(EssenceList.Ethereal_Essence_Tenebrae, 1),
        itemOutput(EssenceList.Ethereal_Essence_Terminus, 1), itemOutput(EssenceList.Ethereal_Essence_Terra, 15),
        itemOutput(EssenceList.Ethereal_Essence_Tutamen, 1), itemOutput(EssenceList.Ethereal_Essence_Vacuos, 1),
        itemOutput(EssenceList.Ethereal_Essence_Venenum, 1), itemOutput(EssenceList.Ethereal_Essence_Vesania, 1),
        itemOutput(EssenceList.Ethereal_Essence_Victus, 1), itemOutput(EssenceList.Ethereal_Essence_Vinculum, 1),
        itemOutput(EssenceList.Ethereal_Essence_Vitium, 1), itemOutput(EssenceList.Ethereal_Essence_Vitreus, 1),
        itemOutput(EssenceList.Ethereal_Essence_Volatus, 1), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Wisp_Drop_Fluid = createMobDropFluids(22);

    public static final ItemStack[] Witch_Cave_Spider_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Witch_Cave_Spider, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 31),
        itemOutput(EssenceList.Crystallized_Essence_Nebrisum, 75),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 12),
        itemOutput(EssenceList.Crystallized_Essence_Venenum, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Blaze_Powder, 1), itemOutput(MinecraftList.Ghast_Tear, 1),
        itemOutput(MinecraftList.Glowstone_Dust, 1), itemOutput(MinecraftList.Magma_Cream, 1),
        itemOutput(MinecraftList.Redstone_Dust, 1), itemOutput(MinecraftList.Spider_Eye, 33),
        itemOutput(MinecraftList.String, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Witch_Cave_Spider_Drop_Fluid = createMobDropFluids(12);

    public static final ItemStack[] Witch_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Witch,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Motus, 18),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 1),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 3),
        itemOutput(EssenceList.Crystallized_Essence_Sano, 4), itemOutput(EssenceList.Crystallized_Essence_Terra, 37),
        itemOutput(EssenceList.Crystallized_Essence_Venenum, 12),
        itemOutput(EssenceList.Crystallized_Essence_Vinculum, 75),
        itemOutput(EssenceList.Crystallized_Essence_Volatus, 1), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Glass_Bottle, 25), itemOutput(MinecraftList.Glowstone_Dust, 25),
        itemOutput(MinecraftList.Gunpowder, 25), itemOutput(MinecraftList.Redstone_Dust, 25),
        itemOutput(MinecraftList.Spider_Eye, 25), itemOutput(MinecraftList.Stick, 50),
        itemOutput(MinecraftList.Sugar, 25), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Witch_Drop_Fluid = createMobDropFluids(26);

    public static final ItemStack[] Witch_Hunter_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Witch_Hunter,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Cognitio, 50),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 100),
        itemOutput(EssenceList.Crystallized_Essence_Motus, 12),
        itemOutput(EssenceList.Crystallized_Essence_Spiritus, 18), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(WitcheryList.Nullifying_Bolt, 5),
        itemOutput(WitcheryList.Wooden_Bolt, 100) };
    public static final FluidStack[] Witch_Hunter_Drop_Fluid = createMobDropFluids(30);

    public static final ItemStack[] Witch_of_Domination_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Witch_of_Domination, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 31),
        itemOutput(EssenceList.Crystallized_Essence_Mortuus, 75),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 12),
        itemOutput(EssenceList.Crystallized_Essence_Venenum, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Bottle_Enchanting, 100), itemOutput(MinecraftList.Glass_Bottle, 25),
        itemOutput(MinecraftList.Glowstone_Dust, 25), itemOutput(MinecraftList.Gunpowder, 25),
        itemOutput(MinecraftList.Redstone_Dust, 25), itemOutput(MinecraftList.Spider_Eye, 25),
        itemOutput(MinecraftList.Stick, 50), itemOutput(MinecraftList.Sugar, 25),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Witch_of_Domination_Drop_Fluid = createMobDropFluids(26);

    public static final ItemStack[] Witch_of_Rage_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Witch_of_Rage,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Humanus, 62),
        itemOutput(EssenceList.Crystallized_Essence_Ira, 18),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 12),
        itemOutput(EssenceList.Crystallized_Essence_Venenum, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Blaze_Powder, 33), itemOutput(MinecraftList.Glass_Bottle, 25),
        itemOutput(MinecraftList.Glowstone_Dust, 25), itemOutput(MinecraftList.Gunpowder, 25),
        itemOutput(MinecraftList.Redstone_Dust, 25), itemOutput(MinecraftList.Spider_Eye, 25),
        itemOutput(MinecraftList.Stick, 50), itemOutput(MinecraftList.Sugar, 25),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Witch_of_Rage_Drop_Fluid = createMobDropFluids(26);

    public static final ItemStack[] Witch_of_Shadows_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Witch_of_Shadows,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Humanus, 62),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 25),
        itemOutput(EssenceList.Crystallized_Essence_Tenebrae, 9),
        itemOutput(EssenceList.Crystallized_Essence_Venenum, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Glass_Bottle, 25), itemOutput(MinecraftList.Glowstone_Dust, 25),
        itemOutput(MinecraftList.Gunpowder, 25), itemOutput(MinecraftList.Ink_Sac, 33),
        itemOutput(MinecraftList.Redstone_Dust, 25), itemOutput(MinecraftList.Spider_Eye, 25),
        itemOutput(MinecraftList.Stick, 50), itemOutput(MinecraftList.Sugar, 25),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Witch_of_Shadows_Drop_Fluid = createMobDropFluids(26);

    public static final ItemStack[] Witch_of_the_Undead_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Witch_of_the_Undead, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Exanimis, 37),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 31),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 12),
        itemOutput(EssenceList.Crystallized_Essence_Venenum, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Bone, 2), itemOutput(MinecraftList.Glass_Bottle, 25),
        itemOutput(MinecraftList.Glowstone_Dust, 25), itemOutput(MinecraftList.Gunpowder, 25),
        itemOutput(MinecraftList.Redstone_Dust, 25), itemOutput(MinecraftList.Skeleton_Skull, 2),
        itemOutput(MinecraftList.Spider_Eye, 25), itemOutput(MinecraftList.Stick, 50),
        itemOutput(MinecraftList.Sugar, 25), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Witch_of_the_Undead_Drop_Fluid = createMobDropFluids(26);

    public static final ItemStack[] Witch_of_the_Wilds_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Witch_of_the_Wilds, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Bestia, 4),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 31),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 12),
        itemOutput(EssenceList.Crystallized_Essence_Venenum, 37),
        itemOutput(EssenceList.Crystallized_Essence_Victus, 75), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Fermented_Spider_Eye, 33), itemOutput(MinecraftList.Glass_Bottle, 25),
        itemOutput(MinecraftList.Glowstone_Dust, 25), itemOutput(MinecraftList.Gunpowder, 25),
        itemOutput(MinecraftList.Redstone_Dust, 25), itemOutput(MinecraftList.Spider_Eye, 25),
        itemOutput(MinecraftList.Spider_Eye, 33), itemOutput(MinecraftList.Stick, 50),
        itemOutput(MinecraftList.Sugar, 25), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Witch_of_the_Wilds_Drop_Fluid = createMobDropFluids(26);

    public static final ItemStack[] Witch_of_the_Wind_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Witch_of_the_Wind, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 31), itemOutput(EssenceList.Crystallized_Essence_Iter, 9),
        itemOutput(EssenceList.Crystallized_Essence_Motus, 75),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 6),
        itemOutput(EssenceList.Crystallized_Essence_Spiritus, 2),
        itemOutput(EssenceList.Crystallized_Essence_Venenum, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Feather, 33), itemOutput(MinecraftList.Glass_Bottle, 25),
        itemOutput(MinecraftList.Glowstone_Dust, 25), itemOutput(MinecraftList.Gunpowder, 25),
        itemOutput(MinecraftList.Redstone_Dust, 25), itemOutput(MinecraftList.Spider_Eye, 25),
        itemOutput(MinecraftList.Stick, 50), itemOutput(MinecraftList.Sugar, 25),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Witch_of_the_Wind_Drop_Fluid = createMobDropFluids(26);

    public static final ItemStack[] Witch_Spider_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Witch_Spider,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 62),
        itemOutput(EssenceList.Crystallized_Essence_Nebrisum, 75),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 25), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Blaze_Powder, 1), itemOutput(MinecraftList.Ghast_Tear, 1),
        itemOutput(MinecraftList.Glowstone_Dust, 1), itemOutput(MinecraftList.Magma_Cream, 1),
        itemOutput(MinecraftList.Redstone_Dust, 1), itemOutput(MinecraftList.Spider_Eye, 33),
        itemOutput(MinecraftList.String, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Witch_Spider_Drop_Fluid = createMobDropFluids(16);

    public static final ItemStack[] witchery_corpse_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_witchery_corpse,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Cognitio, 50),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 100),
        itemOutput(EssenceList.Crystallized_Essence_Spiritus, 18), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26) };
    public static final FluidStack[] witchery_corpse_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] witchery_illusionCreeper_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_witchery_illusionCreeper, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Aer, 100), itemOutput(EssenceList.Crystallized_Essence_Motus, 25),
        itemOutput(EssenceList.Crystallized_Essence_Sensus, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] witchery_illusionCreeper_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] witchery_illusionSpider_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_witchery_illusionSpider, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Aer, 100), itemOutput(EssenceList.Crystallized_Essence_Motus, 25),
        itemOutput(EssenceList.Crystallized_Essence_Sensus, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] witchery_illusionSpider_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] witchery_illusionZombie_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_witchery_illusionZombie, itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Aer, 100), itemOutput(EssenceList.Crystallized_Essence_Motus, 25),
        itemOutput(EssenceList.Crystallized_Essence_Sensus, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] witchery_illusionZombie_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Wither_Cat_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Wither_Cat,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Bestia, 9),
        itemOutput(EssenceList.Crystallized_Essence_Cognitio, 4),
        itemOutput(EssenceList.Crystallized_Essence_Mortuus, 75),
        itemOutput(EssenceList.Crystallized_Essence_Motus, 50), itemOutput(EssenceList.Crystallized_Essence_Sensus, 25),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Wither_Cat_Drop_Fluid = createMobDropFluids(12);

    public static final ItemStack[] Wither_Drop_Item = new ItemStack[] {
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Exanimis, 91),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 53),
        itemOutput(EssenceList.Crystallized_Essence_Infernus, 28), itemOutput(EssenceList.Crystallized_Essence_Ira, 14),
        itemOutput(EssenceList.Crystallized_Essence_Perditio, 91), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ExtraUtilitieList.Division_Sigil, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Pride_Shard, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Nether_Star, 100), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(TinkerConstructList.Miniature_Yellow_Heart, 100), itemOutput(WitcheryList.Torn_Page, 100) };
    public static final FluidStack[] Wither_Drop_Fluid = createMobDropFluids(200);

    public static final ItemStack[] Wither_Skeleton_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Wither_Skeleton,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EssenceList.Crystallized_Essence_Exanimis, 75),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 37),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 25),
        itemOutput(EssenceList.Crystallized_Essence_Infernus, 15), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(MinecraftList.Bone, 100), itemOutput(MinecraftList.Coal, 33),
        itemOutput(MinecraftList.Skeleton_Skull, 20), itemOutput(MinecraftList.Wither_Skeleton_Skull, 100),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(TinkerConstructList.Necrotic_Bone, 20),
        itemOutput(WitcheryList.Spectral_Dust, 4), itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Wither_Skeleton_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Wither_Witch_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Wither_Witch,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(DustList.Withering_Dust, 42),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 31),
        itemOutput(EssenceList.Crystallized_Essence_Mortuus, 75),
        itemOutput(EssenceList.Crystallized_Essence_Praecantatio, 12),
        itemOutput(EssenceList.Crystallized_Essence_Venenum, 37), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1) };
    public static final FluidStack[] Wither_Witch_Drop_Fluid = createMobDropFluids(30);

    public static final ItemStack[] Wolf_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Wolf,
        itemOutput(BloodMagicList.Wolf_Hide, 40), itemOutput(EssenceList.Crystallized_Essence_Bestia, 62),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 62), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(WitcheryList.Tongue_of_Dog, 33),
        itemOutput(WitcheryList.Wolf_Head, 25) };
    public static final FluidStack[] Wolf_Drop_Fluid = createMobDropFluids(8);

    public static final ItemStack[] Yeti_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Yeti,
        itemOutput(BloodMagicList.Weak_Blood_Shard, 50), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(TinkerConstructList.Miniature_Red_Heart, 1), itemOutput(TwilightForestList.Arctic_Fur, 100) };
    public static final FluidStack[] Yeti_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Zombie_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Zombie,
        itemOutput(BloodMagicList.Heart, 1), itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Exanimis, 100),
        itemOutput(EssenceList.Crystallized_Essence_Humanus, 37),
        itemOutput(EssenceList.Crystallized_Essence_Terra, 18), itemOutput(EtFuturumRequiemList.Wither_Rose, 100),
        itemOutput(ForbiddenMagicList.Emerald_Fragment, 8), itemOutput(ForbiddenMagicList.Greed_Shard, 5),
        itemOutput(ForbiddenMagicList.Sloth_Shard, 26), itemOutput(ForbiddenMagicList.Wrath_Shard, 3),
        itemOutput(IngotList.Iron_Ingot, 1), itemOutput(IngotList.Seared_Brick, 10),
        itemOutput(MinecraftList.Carrot, 1), itemOutput(MinecraftList.Potato, 1),
        itemOutput(MinecraftList.Rotten_Flesh, 100), itemOutput(MinecraftList.Zombie_Head, 10),
        itemOutput(ThaumcraftList.Zombie_Brain, 10), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Spectral_Dust, 3), itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Zombie_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Zombie_Horse_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Zombie_Horse,
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(MinecraftList.Rotten_Flesh, 75), itemOutput(WitcheryList.Torn_Page, 2) };
    public static final FluidStack[] Zombie_Horse_Drop_Fluid = createMobDropFluids(73);

    public static final ItemStack[] Zombie_Pigman_Drop_Item = new ItemStack[] { MobSoulList.MobSoul_Zombie_Pigman,
        itemOutput(BloodMagicList.Heart, 1), itemOutput(BloodMagicList.Weak_Blood_Shard, 50),
        itemOutput(EssenceList.Crystallized_Essence_Exanimis, 75),
        itemOutput(EssenceList.Crystallized_Essence_Ignis, 50), itemOutput(EssenceList.Crystallized_Essence_Ira, 50),
        itemOutput(EtFuturumRequiemList.Wither_Rose, 100), itemOutput(ForbiddenMagicList.Emerald_Fragment, 8),
        itemOutput(ForbiddenMagicList.Greed_Shard, 5), itemOutput(ForbiddenMagicList.Sloth_Shard, 26),
        itemOutput(ForbiddenMagicList.Wrath_Shard, 3), itemOutput(IngotList.Gold_Ingot, 2),
        itemOutput(MinecraftList.Gold_Nugget, 50), itemOutput(MinecraftList.Rotten_Flesh, 50),
        itemOutput(MinecraftList.Zombie_Head, 2), itemOutput(ThaumcraftList.Zombie_Brain, 10),
        itemOutput(ThaumicTinkererList.Nether_Shard, 6), itemOutput(TinkerConstructList.Miniature_Red_Heart, 1),
        itemOutput(WitcheryList.Spectral_Dust, 3), itemOutput(WitcheryList.Torn_Page, 9) };
    public static final FluidStack[] Zombie_Pigman_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[][] Mob_Drop_Item = new ItemStack[][] { Air_Elemental_Drop_Item,
        Alien_Villager_Drop_Item, Alpha_Yeti_Drop_Item, Angry_Enderman_Drop_Item, Angry_Zombie_Drop_Item,
        Armor_Creeper_Drop_Item, Armor_Stand_Drop_Item, Armored_Giant_Drop_Item, Attack_Bat_Drop_Item,
        Baba_Yaga_Drop_Item, Baby_Cave_Spider_Drop_Item, Baby_Enderman_Drop_Item, Baby_Ghast_Drop_Item,
        Baby_Heatscar_Spider_Drop_Item, Baby_Spider_Drop_Item, Banshee_Drop_Item, Bat_Drop_Item,
        Bighorn_Sheep_Drop_Item, Bile_Demon_Drop_Item, Bird_Drop_Item, Blackberry_Slime_Drop_Item, Blaze_Drop_Item,
        Blinding_Enderman_Drop_Item, Blinding_Silverfish_Drop_Item, Block_and_Chain_Goblin_Drop_Item,
        Blue_Slime_Drop_Item, Blueberry_Slime_Drop_Item, Boulder_Fist_Drop_Item, Brown_Mooshroom_Drop_Item,
        Brutish_Skeleton_Drop_Item, Brutish_Zombie_Drop_Item, Brutish_Zombie_Pigman_Drop_Item, Butterfly_Drop_Item,
        Caramel_Slime_Drop_Item, Carminite_Broodling_Drop_Item, Carminite_Ghastguard_Drop_Item,
        Carminite_Ghastling_Drop_Item, Carminite_Golem_Drop_Item, Cat_Drop_Item, Cave_Spider_Drop_Item,
        Cave_Troll_Drop_Item, Chaos_Guardian_Drop_Item, Chicken_Drop_Item, Chocolate_Cow_Drop_Item,
        Chromatic_Sheep_Drop_Item, Cinder_Drop_Item, Concussion_Creeper_Drop_Item, Conflagration_Drop_Item,
        Coven_Witch_Drop_Item, Cow_Drop_Item, Crawler_Drop_Item, Creeper_Drop_Item, Crimson_Cleric_Drop_Item,
        Crimson_Knight_Drop_Item, Crimson_Portal_Drop_Item, Crystal_Drop_Item, Cursed_Enderman_Drop_Item,
        Dark_Creeper_Drop_Item, Death_Creeper_Drop_Item, Death_Drop_Item, Death_Tome_Drop_Item, Demon_Drop_Item,
        Demon_Grunt_Drop_Item, Demon_Grunt_Guardian_Drop_Item, Desert_Spider_Drop_Item, Dire_Wolf_Drop_Item,
        Dirt_Creeper_Drop_Item, Doom_Creeper_Drop_Item, Doppelg_nger_Drop_Item, Drowning_Creeper_Drop_Item,
        Earth_Demon_Grunt_Drop_Item, Earth_Demon_Grunt_Guardian_Drop_Item, Earth_Elemental_Drop_Item,
        Eldritch_Crab_Drop_Item, Eldritch_Guardian_Drop_Item, Elle_Drop_Item, Ember_Drop_Item, Ender_Creeper_Drop_Item,
        Ender_Demon_Drop_Item, Ender_Dragon_1_Drop_Item, Ender_Dragon_2_Drop_Item, Ender_Dragon_3_Drop_Item,
        Ender_Dragon_4_Drop_Item, Ender_Guardian_Drop_Item, Endermage_Drop_Item, Enderman_Drop_Item,
        Enderminy_Drop_Item, Endermite_Drop_Item, Endersteed_Drop_Item, Ent_Drop_Item, Evolved_Blaze_Boss_Drop_Item,
        Evolved_Blaze_Drop_Item, Evolved_Cold_Blaze_Drop_Item, Evolved_Creeper_Boss_Drop_Item,
        Evolved_Creeper_Drop_Item, Evolved_Crystal_Boss_Drop_Item, Evolved_Enderman_Drop_Item,
        Evolved_Fire_Creeper_Drop_Item, Evolved_Fire_Skeleton_Drop_Item, Evolved_Fire_Spider_Drop_Item,
        Evolved_Ghast_Boss_Drop_Item, Evolved_Skeleton_Boss_Drop_Item, Evolved_Skeleton_Drop_Item,
        Evolved_Slime_Boss_Drop_Item, Evolved_Spider_Drop_Item, Evolved_Wolf_Boss_Drop_Item, Evolved_Zombie_Drop_Item,
        Eye_Drop_Item, Faint_Ghast_Drop_Item, Fake_Creeper_Drop_Item, Fallen_Angel_Drop_Item, Fallen_Knight_Drop_Item,
        Familiar_Drop_Item, Fighter_Ghast_Drop_Item, Fire_Beetle_Drop_Item, Fire_Creeper_Drop_Item,
        Fire_Demon_Grunt_Drop_Item, Fire_Demon_Grunt_Guardian_Drop_Item, Fire_Elemental_Drop_Item, Fire_Golem_Drop_Item,
        Fire_Skeleton_Drop_Item, Fire_Zombie_Drop_Item, Firebat_Drop_Item, Firefly_Drop_Item,
        Fishing_Silverfish_Drop_Item, Fishing_Zombie_Drop_Item, Fishing_Zombie_Pigman_Drop_Item, Flame_Imp_Drop_Item,
        Flying_Cave_Spider_Drop_Item, Flying_Silverfish_Drop_Item, Flying_Spider_Drop_Item, Forest_Bunny_Drop_Item,
        Forest_Raven_Drop_Item, Forest_Squirrel_Drop_Item, Fox_Drop_Item, Furious_Zombie_Drop_Item,
        Gastropod_Villager_Drop_Item, Gatling_Skeleton_Drop_Item, Ghast_Drop_Item, Ghost_Drop_Item,
        Ghost_Spider_Drop_Item, Giant_Miner_Drop_Item, Giant_Skeleton_Drop_Item, Giant_Spider_Drop_Item,
        Giant_Taintacle_Drop_Item, Giant_Zombie_Drop_Item, Giant_Zombie_Pigman_Drop_Item, Glob_Drop_Item,
        Golden_Chicken_Drop_Item, Grape_Slime_Drop_Item, Gravekeeper_Drop_Item, Gravel_Creeper_Drop_Item,
        Gravity_Creeper_Drop_Item, Guard_Drop_Item, Guardian_Drop_Item, Guardian_of_Gaia_Drop_Item,
        Guardian_Panther_Drop_Item, Guardian_Snowman_Drop_Item, Gulg_Drop_Item, Haunted_Miner_Drop_Item,
        Heatscar_Spider_Drop_Item, Hedge_Spider_Drop_Item, Hellfire_Drop_Item, Hellfire_Wisp_Drop_Item,
        Hellhound_Drop_Item, Helmet_Crab_Drop_Item, Hobgoblin_Drop_Item, Holy_Elemental_Drop_Item,
        Homeland_Enderman_Drop_Item, Horned_Huntsman_Drop_Item, Horse_2_Drop_Item, Horse_3_Drop_Item, Horse_Drop_Item,
        Hostile_Wolf_Drop_Item, Hungry_Spider_Drop_Item, Hungry_Zombie_Drop_Item, Hungry_Zombie_Pigman_Drop_Item,
        Husk_Drop_Item, Hydra_Drop_Item, Ice_Crystal_Drop_Item, Ice_Demon_Drop_Item, Ice_Demon_Grunt_Drop_Item,
        Ice_Demon_Grunt_Guardian_Drop_Item, Icy_Enderman_Drop_Item, Imp_Drop_Item, Infected_Zealot_Drop_Item,
        Inferno_Drop_Item, Infested_Bat_Drop_Item, Iron_Golem_Drop_Item, Jolt_Drop_Item, Jumping_Creeper_Drop_Item,
        Jungle_Spider_Drop_Item, Khndrel_Keght_Drop_Item, King_Ghast_Drop_Item, King_Slime_Drop_Item,
        King_Spider_Drop_Item, Knight_Phantom_Drop_Item, Kobold_Drop_Item, Lava_Monster_Drop_Item,
        Lemon_Slime_Drop_Item, Lich_Minion_Drop_Item, Lightning_Creeper_Drop_Item, Lightning_Enderman_Drop_Item,
        Lilith_Drop_Item, Lord_of_Torment_Drop_Item, Lost_Soul_2_Drop_Item, Lost_Soul_Drop_Item, Louse_Drop_Item,
        Lower_Goblin_Knight_Drop_Item, Lower_Guardian_Drop_Item, Loyal_Zombie_Drop_Item, Lunar_Wolf_Drop_Item,
        Magma_Cube_Drop_Item, Mandrake_Drop_Item, Maze_Slime_Drop_Item, Meat_Slime_Drop_Item, Medslime_Drop_Item,
        Mercurial_Slime_Drop_Item, Milijoj_the_Fire_Fiend_Drop_Item, Mind_Spider_Drop_Item, Minedrake_Drop_Item,
        Mini_Creeper_Drop_Item, Mini_Enderman_Drop_Item, Mini_Ghast_Drop_Item, Minoshroom_Drop_Item, Minotaur_Drop_Item,
        Mirage_Enderman_Drop_Item, Mirrorface_Drop_Item, Mist_Wolf_Drop_Item, Mog_Drop_Item, Mooshroom_Drop_Item,
        Morsmordre_Drop_Item, Mosquito_Swarm_Drop_Item, Mother_Cave_Spider_Drop_Item, Mother_Spider_Drop_Item,
        Naga_Drop_Item, Nature_Tentacle_Drop_Item, Nether_Hound_Drop_Item, Nightmare_2_Drop_Item, Nightmare_Drop_Item,
        Ninja_Skeleton_Drop_Item, Nitro_Creeper_Drop_Item, Ocelot_Drop_Item, Ore_Boar_Drop_Item, Owl_Drop_Item,
        Pale_Spider_Drop_Item, Paralyzed_Enderman_Drop_Item, Parasytic_Louse_Drop_Item, Passive_Creeper_Drop_Item,
        Pech_Forager_Drop_Item, Penguin_Drop_Item, Phantom_2_Drop_Item, Phantom_Drop_Item, Pig_Drop_Item,
        Pincer_Bug_Drop_Item, Pinch_Beetle_Drop_Item, Pink_Wither_Drop_Item, Pixie_2_Drop_Item, Pixie_Drop_Item,
        Plague_Zombie_Drop_Item, Plague_Zombie_Pigman_Drop_Item, Poison_Silverfish_Drop_Item, Poison_Skeleton_Drop_Item,
        Poison_Spider_Drop_Item, Poltergeist_Drop_Item, Porcodon_Drop_Item, Praetor_s_the_s_Drop_Item,
        Queen_Ghast_Drop_Item, Questing_Ram_Drop_Item, Rabbit_Drop_Item, Redcap_Drop_Item, Redcap_Sapper_Drop_Item,
        Reflection_Drop_Item, Rideable_Spider_Drop_Item, Rixi_the_Ender_Eye_Drop_Item, Robot_Drop_Item,
        Robot_Villager_Drop_Item, Rosester_Drop_Item, s_Eldritch_Construct_Drop_Item, s_the_s_Drop_Item,
        Scholars_Chicken_Drop_Item, Scorching_Lens_Drop_Item, Seawolf_Drop_Item, Self_Shearing_Sheep_Drop_Item,
        Sentry_Drop_Item, Shade_Drop_Item, Shade_Elemental_Drop_Item, Shade_of_Leonard_Drop_Item,
        Shambling_Husk_Drop_Item, Sheeder_Drop_Item, Sheep_Drop_Item, Shulker_Drop_Item, Silverfish_Drop_Item,
        Skeleton_Drop_Item, Skeleton_Druid_Drop_Item, Skeleton_Horse_Drop_Item, Slime_Beetle_Drop_Item, Slime_Drop_Item,
        Slimeling_Drop_Item, Sludgeling_Drop_Item, Small_Earth_Golem_Drop_Item, Small_Spider_Drop_Item,
        Smolder_Drop_Item, Sniper_Skeleton_Drop_Item, Snow_Golem_2_Drop_Item, Snow_Golem_Drop_Item,
        Snow_Guardian_Drop_Item, Snow_Queen_Drop_Item, Special_Blaze_Drop_Item, Spectral_Familiar_Drop_Item,
        Spectre_Drop_Item, Spider_Drop_Item, Spirit_2_Drop_Item, Spirit_Drop_Item, Spitfire_Skeleton_Drop_Item,
        Splitting_Creeper_Drop_Item, Squid_Drop_Item, Staballoy_Construct_Drop_Item, Stable_Ice_Core_Drop_Item,
        Straw_Golem_Drop_Item, Strawberry_Slime_Drop_Item, Stray_Drop_Item, Swarm_Drop_Item, Swarm_Spider_Drop_Item,
        Taint_Spore_Drop_Item, Taint_Spore_Swarmer_Drop_Item, Taint_Swarm_Drop_Item, Taint_Tendril_Drop_Item,
        Taintacle_Drop_Item, Tainted_Chicken_Drop_Item, Tainted_Cow_Drop_Item, Tainted_Crawler_Drop_Item,
        Tainted_Creeper_Drop_Item, Tainted_Pig_Drop_Item, Tainted_Sheep_2_Drop_Item, Tainted_Sheep_Drop_Item,
        Tainted_Villager_Drop_Item, Taintfeeder_Drop_Item, Thaumic_Slime_Drop_Item,
        ThaumicExploration_TaintacleMinion_Drop_Item, Thief_Enderman_Drop_Item, Thief_Skeleton_Drop_Item,
        Tiny_Bird_Drop_Item, Toad_Drop_Item, Tough_Cave_Spider_Drop_Item, Tough_Silverfish_Drop_Item,
        Tough_Spider_Drop_Item, Towerwood_Borer_Drop_Item, Treefyd_Drop_Item, Twilight_Lich_Drop_Item,
        Twilight_Wraith_Drop_Item, Undead_Pharaoh_Drop_Item, Unholy_Ghast_Drop_Item, Unstable_Ice_Core_Drop_Item,
        Upper_Goblin_Knight_Drop_Item, Ur_ghast_Drop_Item, Vampire_Bat_Drop_Item, Vampire_Drop_Item,
        Vampire_Pigman_Drop_Item, Villager_2_Drop_Item, Villager_Drop_Item, Villager_Zombie_Drop_Item,
        Voidling_Golem_Drop_Item, Volt_Slime_Drop_Item, Wasp_Drop_Item, Water_Elemental_Drop_Item,
        Watermelon_Slime_Drop_Item, Web_Cave_Spider_Drop_Item, Web_Spider_Drop_Item, Werewolf_Drop_Item,
        Wild_Boar_Drop_Item, Wild_Deer_Drop_Item, Wildfire_Drop_Item, Wind_Demon_Grunt_Drop_Item,
        Wind_Demon_Grunt_Guardian_Drop_Item, Winged_Fire_Demon_Drop_Item, Winged_Monkey_Drop_Item,
        Winter_Wolf_Drop_Item, Wisp_Drop_Item, Witch_Cave_Spider_Drop_Item, Witch_Drop_Item, Witch_Hunter_Drop_Item,
        Witch_of_Domination_Drop_Item, Witch_of_Rage_Drop_Item, Witch_of_Shadows_Drop_Item,
        Witch_of_the_Undead_Drop_Item, Witch_of_the_Wilds_Drop_Item, Witch_of_the_Wind_Drop_Item,
        Witch_Spider_Drop_Item, witchery_corpse_Drop_Item, witchery_illusionCreeper_Drop_Item,
        witchery_illusionSpider_Drop_Item, witchery_illusionZombie_Drop_Item, Wither_Cat_Drop_Item, Wither_Drop_Item,
        Wither_Skeleton_Drop_Item, Wither_Witch_Drop_Item, Wolf_Drop_Item, Yeti_Drop_Item, Zombie_Drop_Item,
        Zombie_Horse_Drop_Item, Zombie_Pigman_Drop_Item };

    public static final FluidStack[][] Mob_Drop_Fluid = new FluidStack[][] { Air_Elemental_Drop_Fluid,
        Alien_Villager_Drop_Fluid, Alpha_Yeti_Drop_Fluid, Angry_Enderman_Drop_Fluid, Angry_Zombie_Drop_Fluid,
        Armor_Creeper_Drop_Fluid, Armor_Stand_Drop_Fluid, Armored_Giant_Drop_Fluid, Attack_Bat_Drop_Fluid,
        Baba_Yaga_Drop_Fluid, Baby_Cave_Spider_Drop_Fluid, Baby_Enderman_Drop_Fluid, Baby_Ghast_Drop_Fluid,
        Baby_Heatscar_Spider_Drop_Fluid, Baby_Spider_Drop_Fluid, Banshee_Drop_Fluid, Bat_Drop_Fluid,
        Bighorn_Sheep_Drop_Fluid, Bile_Demon_Drop_Fluid, Bird_Drop_Fluid, Blackberry_Slime_Drop_Fluid, Blaze_Drop_Fluid,
        Blinding_Enderman_Drop_Fluid, Blinding_Silverfish_Drop_Fluid, Block_and_Chain_Goblin_Drop_Fluid,
        Blue_Slime_Drop_Fluid, Blueberry_Slime_Drop_Fluid, Boulder_Fist_Drop_Fluid, Brown_Mooshroom_Drop_Fluid,
        Brutish_Skeleton_Drop_Fluid, Brutish_Zombie_Drop_Fluid, Brutish_Zombie_Pigman_Drop_Fluid, Butterfly_Drop_Fluid,
        Caramel_Slime_Drop_Fluid, Carminite_Broodling_Drop_Fluid, Carminite_Ghastguard_Drop_Fluid,
        Carminite_Ghastling_Drop_Fluid, Carminite_Golem_Drop_Fluid, Cat_Drop_Fluid, Cave_Spider_Drop_Fluid,
        Cave_Troll_Drop_Fluid, Chaos_Guardian_Drop_Fluid, Chicken_Drop_Fluid, Chocolate_Cow_Drop_Fluid,
        Chromatic_Sheep_Drop_Fluid, Cinder_Drop_Fluid, Concussion_Creeper_Drop_Fluid, Conflagration_Drop_Fluid,
        Coven_Witch_Drop_Fluid, Cow_Drop_Fluid, Crawler_Drop_Fluid, Creeper_Drop_Fluid, Crimson_Cleric_Drop_Fluid,
        Crimson_Knight_Drop_Fluid, Crimson_Portal_Drop_Fluid, Crystal_Drop_Fluid, Cursed_Enderman_Drop_Fluid,
        Dark_Creeper_Drop_Fluid, Death_Creeper_Drop_Fluid, Death_Drop_Fluid, Death_Tome_Drop_Fluid, Demon_Drop_Fluid,
        Demon_Grunt_Drop_Fluid, Demon_Grunt_Guardian_Drop_Fluid, Desert_Spider_Drop_Fluid, Dire_Wolf_Drop_Fluid,
        Dirt_Creeper_Drop_Fluid, Doom_Creeper_Drop_Fluid, Doppelg_nger_Drop_Fluid, Drowning_Creeper_Drop_Fluid,
        Earth_Demon_Grunt_Drop_Fluid, Earth_Demon_Grunt_Guardian_Drop_Fluid, Earth_Elemental_Drop_Fluid,
        Eldritch_Crab_Drop_Fluid, Eldritch_Guardian_Drop_Fluid, Elle_Drop_Fluid, Ember_Drop_Fluid,
        Ender_Creeper_Drop_Fluid, Ender_Demon_Drop_Fluid, Ender_Dragon_1_Drop_Fluid, Ender_Dragon_2_Drop_Fluid,
        Ender_Dragon_3_Drop_Fluid, Ender_Dragon_4_Drop_Fluid, Ender_Guardian_Drop_Fluid, Endermage_Drop_Fluid,
        Enderman_Drop_Fluid, Enderminy_Drop_Fluid, Endermite_Drop_Fluid, Endersteed_Drop_Fluid, Ent_Drop_Fluid,
        Evolved_Blaze_Boss_Drop_Fluid, Evolved_Blaze_Drop_Fluid, Evolved_Cold_Blaze_Drop_Fluid,
        Evolved_Creeper_Boss_Drop_Fluid, Evolved_Creeper_Drop_Fluid, Evolved_Crystal_Boss_Drop_Fluid,
        Evolved_Enderman_Drop_Fluid, Evolved_Fire_Creeper_Drop_Fluid, Evolved_Fire_Skeleton_Drop_Fluid,
        Evolved_Fire_Spider_Drop_Fluid, Evolved_Ghast_Boss_Drop_Fluid, Evolved_Skeleton_Boss_Drop_Fluid,
        Evolved_Skeleton_Drop_Fluid, Evolved_Slime_Boss_Drop_Fluid, Evolved_Spider_Drop_Fluid,
        Evolved_Wolf_Boss_Drop_Fluid, Evolved_Zombie_Drop_Fluid, Eye_Drop_Fluid, Faint_Ghast_Drop_Fluid,
        Fake_Creeper_Drop_Fluid, Fallen_Angel_Drop_Fluid, Fallen_Knight_Drop_Fluid, Familiar_Drop_Fluid,
        Fighter_Ghast_Drop_Fluid, Fire_Beetle_Drop_Fluid, Fire_Creeper_Drop_Fluid, Fire_Demon_Grunt_Drop_Fluid,
        Fire_Demon_Grunt_Guardian_Drop_Fluid, Fire_Elemental_Drop_Fluid, Fire_Golem_Drop_Fluid,
        Fire_Skeleton_Drop_Fluid, Fire_Zombie_Drop_Fluid, Firebat_Drop_Fluid, Firefly_Drop_Fluid,
        Fishing_Silverfish_Drop_Fluid, Fishing_Zombie_Drop_Fluid, Fishing_Zombie_Pigman_Drop_Fluid,
        Flame_Imp_Drop_Fluid, Flying_Cave_Spider_Drop_Fluid, Flying_Silverfish_Drop_Fluid, Flying_Spider_Drop_Fluid,
        Forest_Bunny_Drop_Fluid, Forest_Raven_Drop_Fluid, Forest_Squirrel_Drop_Fluid, Fox_Drop_Fluid,
        Furious_Zombie_Drop_Fluid, Gastropod_Villager_Drop_Fluid, Gatling_Skeleton_Drop_Fluid, Ghast_Drop_Fluid,
        Ghost_Drop_Fluid, Ghost_Spider_Drop_Fluid, Giant_Miner_Drop_Fluid, Giant_Skeleton_Drop_Fluid,
        Giant_Spider_Drop_Fluid, Giant_Taintacle_Drop_Fluid, Giant_Zombie_Drop_Fluid, Giant_Zombie_Pigman_Drop_Fluid,
        Glob_Drop_Fluid, Golden_Chicken_Drop_Fluid, Grape_Slime_Drop_Fluid, Gravekeeper_Drop_Fluid,
        Gravel_Creeper_Drop_Fluid, Gravity_Creeper_Drop_Fluid, Guard_Drop_Fluid, Guardian_Drop_Fluid,
        Guardian_of_Gaia_Drop_Fluid, Guardian_Panther_Drop_Fluid, Guardian_Snowman_Drop_Fluid, Gulg_Drop_Fluid,
        Haunted_Miner_Drop_Fluid, Heatscar_Spider_Drop_Fluid, Hedge_Spider_Drop_Fluid, Hellfire_Drop_Fluid,
        Hellfire_Wisp_Drop_Fluid, Hellhound_Drop_Fluid, Helmet_Crab_Drop_Fluid, Hobgoblin_Drop_Fluid,
        Holy_Elemental_Drop_Fluid, Homeland_Enderman_Drop_Fluid, Horned_Huntsman_Drop_Fluid, Horse_2_Drop_Fluid,
        Horse_3_Drop_Fluid, Horse_Drop_Fluid, Hostile_Wolf_Drop_Fluid, Hungry_Spider_Drop_Fluid,
        Hungry_Zombie_Drop_Fluid, Hungry_Zombie_Pigman_Drop_Fluid, Husk_Drop_Fluid, Hydra_Drop_Fluid,
        Ice_Crystal_Drop_Fluid, Ice_Demon_Drop_Fluid, Ice_Demon_Grunt_Drop_Fluid, Ice_Demon_Grunt_Guardian_Drop_Fluid,
        Icy_Enderman_Drop_Fluid, Imp_Drop_Fluid, Infected_Zealot_Drop_Fluid, Inferno_Drop_Fluid,
        Infested_Bat_Drop_Fluid, Iron_Golem_Drop_Fluid, Jolt_Drop_Fluid, Jumping_Creeper_Drop_Fluid,
        Jungle_Spider_Drop_Fluid, Khndrel_Keght_Drop_Fluid, King_Ghast_Drop_Fluid, King_Slime_Drop_Fluid,
        King_Spider_Drop_Fluid, Knight_Phantom_Drop_Fluid, Kobold_Drop_Fluid, Lava_Monster_Drop_Fluid,
        Lemon_Slime_Drop_Fluid, Lich_Minion_Drop_Fluid, Lightning_Creeper_Drop_Fluid, Lightning_Enderman_Drop_Fluid,
        Lilith_Drop_Fluid, Lord_of_Torment_Drop_Fluid, Lost_Soul_2_Drop_Fluid, Lost_Soul_Drop_Fluid, Louse_Drop_Fluid,
        Lower_Goblin_Knight_Drop_Fluid, Lower_Guardian_Drop_Fluid, Loyal_Zombie_Drop_Fluid, Lunar_Wolf_Drop_Fluid,
        Magma_Cube_Drop_Fluid, Mandrake_Drop_Fluid, Maze_Slime_Drop_Fluid, Meat_Slime_Drop_Fluid, Medslime_Drop_Fluid,
        Mercurial_Slime_Drop_Fluid, Milijoj_the_Fire_Fiend_Drop_Fluid, Mind_Spider_Drop_Fluid, Minedrake_Drop_Fluid,
        Mini_Creeper_Drop_Fluid, Mini_Enderman_Drop_Fluid, Mini_Ghast_Drop_Fluid, Minoshroom_Drop_Fluid,
        Minotaur_Drop_Fluid, Mirage_Enderman_Drop_Fluid, Mirrorface_Drop_Fluid, Mist_Wolf_Drop_Fluid, Mog_Drop_Fluid,
        Mooshroom_Drop_Fluid, Morsmordre_Drop_Fluid, Mosquito_Swarm_Drop_Fluid, Mother_Cave_Spider_Drop_Fluid,
        Mother_Spider_Drop_Fluid, Naga_Drop_Fluid, Nature_Tentacle_Drop_Fluid, Nether_Hound_Drop_Fluid,
        Nightmare_2_Drop_Fluid, Nightmare_Drop_Fluid, Ninja_Skeleton_Drop_Fluid, Nitro_Creeper_Drop_Fluid,
        Ocelot_Drop_Fluid, Ore_Boar_Drop_Fluid, Owl_Drop_Fluid, Pale_Spider_Drop_Fluid, Paralyzed_Enderman_Drop_Fluid,
        Parasytic_Louse_Drop_Fluid, Passive_Creeper_Drop_Fluid, Pech_Forager_Drop_Fluid, Penguin_Drop_Fluid,
        Phantom_2_Drop_Fluid, Phantom_Drop_Fluid, Pig_Drop_Fluid, Pincer_Bug_Drop_Fluid, Pinch_Beetle_Drop_Fluid,
        Pink_Wither_Drop_Fluid, Pixie_2_Drop_Fluid, Pixie_Drop_Fluid, Plague_Zombie_Drop_Fluid,
        Plague_Zombie_Pigman_Drop_Fluid, Poison_Silverfish_Drop_Fluid, Poison_Skeleton_Drop_Fluid,
        Poison_Spider_Drop_Fluid, Poltergeist_Drop_Fluid, Porcodon_Drop_Fluid, Praetor_s_the_s_Drop_Fluid,
        Queen_Ghast_Drop_Fluid, Questing_Ram_Drop_Fluid, Rabbit_Drop_Fluid, Redcap_Drop_Fluid, Redcap_Sapper_Drop_Fluid,
        Reflection_Drop_Fluid, Rideable_Spider_Drop_Fluid, Rixi_the_Ender_Eye_Drop_Fluid, Robot_Drop_Fluid,
        Robot_Villager_Drop_Fluid, Rosester_Drop_Fluid, s_Eldritch_Construct_Drop_Fluid, s_the_s_Drop_Fluid,
        Scholars_Chicken_Drop_Fluid, Scorching_Lens_Drop_Fluid, Seawolf_Drop_Fluid, Self_Shearing_Sheep_Drop_Fluid,
        Sentry_Drop_Fluid, Shade_Drop_Fluid, Shade_Elemental_Drop_Fluid, Shade_of_Leonard_Drop_Fluid,
        Shambling_Husk_Drop_Fluid, Sheeder_Drop_Fluid, Sheep_Drop_Fluid, Shulker_Drop_Fluid, Silverfish_Drop_Fluid,
        Skeleton_Drop_Fluid, Skeleton_Druid_Drop_Fluid, Skeleton_Horse_Drop_Fluid, Slime_Beetle_Drop_Fluid,
        Slime_Drop_Fluid, Slimeling_Drop_Fluid, Sludgeling_Drop_Fluid, Small_Earth_Golem_Drop_Fluid,
        Small_Spider_Drop_Fluid, Smolder_Drop_Fluid, Sniper_Skeleton_Drop_Fluid, Snow_Golem_2_Drop_Fluid,
        Snow_Golem_Drop_Fluid, Snow_Guardian_Drop_Fluid, Snow_Queen_Drop_Fluid, Special_Blaze_Drop_Fluid,
        Spectral_Familiar_Drop_Fluid, Spectre_Drop_Fluid, Spider_Drop_Fluid, Spirit_2_Drop_Fluid, Spirit_Drop_Fluid,
        Spitfire_Skeleton_Drop_Fluid, Splitting_Creeper_Drop_Fluid, Squid_Drop_Fluid, Staballoy_Construct_Drop_Fluid,
        Stable_Ice_Core_Drop_Fluid, Straw_Golem_Drop_Fluid, Strawberry_Slime_Drop_Fluid, Stray_Drop_Fluid,
        Swarm_Drop_Fluid, Swarm_Spider_Drop_Fluid, Taint_Spore_Drop_Fluid, Taint_Spore_Swarmer_Drop_Fluid,
        Taint_Swarm_Drop_Fluid, Taint_Tendril_Drop_Fluid, Taintacle_Drop_Fluid, Tainted_Chicken_Drop_Fluid,
        Tainted_Cow_Drop_Fluid, Tainted_Crawler_Drop_Fluid, Tainted_Creeper_Drop_Fluid, Tainted_Pig_Drop_Fluid,
        Tainted_Sheep_2_Drop_Fluid, Tainted_Sheep_Drop_Fluid, Tainted_Villager_Drop_Fluid, Taintfeeder_Drop_Fluid,
        Thaumic_Slime_Drop_Fluid, ThaumicExploration_TaintacleMinion_Drop_Fluid, Thief_Enderman_Drop_Fluid,
        Thief_Skeleton_Drop_Fluid, Tiny_Bird_Drop_Fluid, Toad_Drop_Fluid, Tough_Cave_Spider_Drop_Fluid,
        Tough_Silverfish_Drop_Fluid, Tough_Spider_Drop_Fluid, Towerwood_Borer_Drop_Fluid, Treefyd_Drop_Fluid,
        Twilight_Lich_Drop_Fluid, Twilight_Wraith_Drop_Fluid, Undead_Pharaoh_Drop_Fluid, Unholy_Ghast_Drop_Fluid,
        Unstable_Ice_Core_Drop_Fluid, Upper_Goblin_Knight_Drop_Fluid, Ur_ghast_Drop_Fluid, Vampire_Bat_Drop_Fluid,
        Vampire_Drop_Fluid, Vampire_Pigman_Drop_Fluid, Villager_2_Drop_Fluid, Villager_Drop_Fluid,
        Villager_Zombie_Drop_Fluid, Voidling_Golem_Drop_Fluid, Volt_Slime_Drop_Fluid, Wasp_Drop_Fluid,
        Water_Elemental_Drop_Fluid, Watermelon_Slime_Drop_Fluid, Web_Cave_Spider_Drop_Fluid, Web_Spider_Drop_Fluid,
        Werewolf_Drop_Fluid, Wild_Boar_Drop_Fluid, Wild_Deer_Drop_Fluid, Wildfire_Drop_Fluid,
        Wind_Demon_Grunt_Drop_Fluid, Wind_Demon_Grunt_Guardian_Drop_Fluid, Winged_Fire_Demon_Drop_Fluid,
        Winged_Monkey_Drop_Fluid, Winter_Wolf_Drop_Fluid, Wisp_Drop_Fluid, Witch_Cave_Spider_Drop_Fluid,
        Witch_Drop_Fluid, Witch_Hunter_Drop_Fluid, Witch_of_Domination_Drop_Fluid, Witch_of_Rage_Drop_Fluid,
        Witch_of_Shadows_Drop_Fluid, Witch_of_the_Undead_Drop_Fluid, Witch_of_the_Wilds_Drop_Fluid,
        Witch_of_the_Wind_Drop_Fluid, Witch_Spider_Drop_Fluid, witchery_corpse_Drop_Fluid,
        witchery_illusionCreeper_Drop_Fluid, witchery_illusionSpider_Drop_Fluid, witchery_illusionZombie_Drop_Fluid,
        Wither_Cat_Drop_Fluid, Wither_Drop_Fluid, Wither_Skeleton_Drop_Fluid, Wither_Witch_Drop_Fluid, Wolf_Drop_Fluid,
        Yeti_Drop_Fluid, Zombie_Drop_Fluid, Zombie_Horse_Drop_Fluid, Zombie_Pigman_Drop_Fluid };
}
