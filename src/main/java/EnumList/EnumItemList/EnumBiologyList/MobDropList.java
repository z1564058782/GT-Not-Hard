package EnumList.EnumItemList.EnumBiologyList;

import EnumList.EnumFluidList.FluidList;
import EnumList.EnumItemList.EnumGTList.WireList;
import EnumList.EnumItemList.EnumMagicList.EssenceList;
import EnumList.EnumItemList.EnumModList.BloodMagicList;
import EnumList.EnumItemList.EnumModList.ElectroMagicToolsList;
import EnumList.EnumItemList.EnumModList.ForbiddenMagicList;
import EnumList.EnumItemList.EnumModList.MinecraftList;
import EnumList.EnumItemList.EnumModList.ThaumcraftList;
import EnumList.EnumItemList.EnumModList.TwilightForestList;
import EnumList.EnumItemList.EnumModList.WitcheryList;
import EnumList.EnumItemList.EnumOreProductList.IngotList;
import EnumList.EnumItemList.EnumTinkerConstructList.TinkerConstructList;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

import static util.ChaosAssemblyRecipeBuilder.requiredFluid;
import static util.Utils.setStackSize;
import static util.Utils.toNonNullFluidStackArray;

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

    public static final ItemStack[] Air_Elemental_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Air_Elemental,
        setStackSize(BloodMagicList.Demon_Blood_Shard.copy(), 40),
        setStackSize(ForbiddenMagicList.Emerald_Fragment.copy(), 8),
        setStackSize(ForbiddenMagicList.Greed_Shard.copy(), 5),
        setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26),
        setStackSize(ForbiddenMagicList.Wrath_Shard.copy(), 3),
        setStackSize(TinkerConstructList.Miniature_Red_Heart.copy(), 1)};
    public static final FluidStack[] Air_Elemental_Drop_Fluid = createMobDropFluids(100);

    public static final ItemStack[] Alien_Villager_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Alien_Villager,
        setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26)};
    public static final FluidStack[] Alien_Villager_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Alpha_Yeti_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Alpha_Yeti,
        setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(ForbiddenMagicList.Emerald_Fragment.copy(), 8),
        setStackSize(ForbiddenMagicList.Greed_Shard.copy(), 5),
        setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26),
        setStackSize(ForbiddenMagicList.Wrath_Shard.copy(), 3),
        setStackSize(TinkerConstructList.Miniature_Red_Heart.copy(), 1),
        setStackSize(TwilightForestList.Alpha_Yeti_Fur.copy(), 94),
        setStackSize(TwilightForestList.Alpha_Yeti_Trophy.copy(), 100),
        setStackSize(TwilightForestList.Ice_Bomb.copy(), 94)
    };
    public static final FluidStack[] Alpha_Yeti_Drop_Fluid = createMobDropFluids(200);

    public static final ItemStack[] Angry_Enderman_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Angry_Enderman,
        setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(EssenceList.Crystallized_Essence_Aer.copy(), 100),
        setStackSize(EssenceList.Crystallized_Essence_Alienis.copy(), 18),
        setStackSize(EssenceList.Crystallized_Essence_Iter.copy(), 4),
        setStackSize(EssenceList.Crystallized_Essence_Mortuus.copy(), 18),
        setStackSize(EssenceList.Crystallized_Essence_Tenebrae.copy(), 37),
        setStackSize(ForbiddenMagicList.Emerald_Fragment.copy(), 8),
        setStackSize(ForbiddenMagicList.Greed_Shard.copy(), 5),
        setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26),
        setStackSize(ForbiddenMagicList.Wrath_Shard.copy(), 3),
        setStackSize(MinecraftList.Ender_Pearl.copy(), 50),
        setStackSize(TinkerConstructList.Miniature_Red_Heart.copy(), 1)
    };
    public static final FluidStack[] Angry_Enderman_Drop_Fluid = createMobDropFluids(40);

    public static final ItemStack[] Angry_Zombie_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Angry_Zombie,
        setStackSize(BloodMagicList.Heart.copy(), 1),
        setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(EssenceList.Crystallized_Essence_Cognitio.copy(), 18),
        setStackSize(EssenceList.Crystallized_Essence_Exanimis.copy(), 62),
        setStackSize(EssenceList.Crystallized_Essence_Humanus.copy(), 37),
        setStackSize(EssenceList.Crystallized_Essence_Terra.copy(), 9),
        setStackSize(ForbiddenMagicList.Emerald_Fragment.copy(), 8),
        setStackSize(ForbiddenMagicList.Greed_Shard.copy(), 5),
        setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26),
        setStackSize(ForbiddenMagicList.Wrath_Shard.copy(), 3),
        setStackSize(IngotList.Iron_Ingot.copy(), 1),
        setStackSize(MinecraftList.Carrot.copy(), 1),
        setStackSize(MinecraftList.Potato.copy(), 1),
        setStackSize(MinecraftList.Rotten_Flesh.copy(), 75),
        setStackSize(MinecraftList.Zombie_Head.copy(), 2),
        setStackSize(ThaumcraftList.Zombie_Brain.copy(), 50),
        setStackSize(TinkerConstructList.Miniature_Red_Heart.copy(), 1),
        setStackSize(WitcheryList.Spectral_Dust.copy(), 3),
        setStackSize(WitcheryList.Torn_Page.copy(), 2)
    };
    public static final FluidStack[] Angry_Zombie_Drop_Fluid = createMobDropFluids(25);
    
    public static final ItemStack[] Armor_Creeper_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Armor_Creeper,
        setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(ElectroMagicToolsList.Lightning_Summoner.copy(), 100),
        setStackSize(EssenceList.Crystallized_Essence_Herba.copy(), 25),
        setStackSize(EssenceList.Crystallized_Essence_Ignis.copy(), 100),
        setStackSize(EssenceList.Crystallized_Essence_Tutamen.copy(), 37),
        setStackSize(ForbiddenMagicList.Emerald_Fragment.copy(), 8),
        setStackSize(ForbiddenMagicList.Greed_Shard.copy(), 5),
        setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26),
        setStackSize(ForbiddenMagicList.Wrath_Shard.copy(), 3),
        setStackSize(MinecraftList.Creeper_Head.copy(), 1),
        setStackSize(MinecraftList.Gunpowder.copy(), 100),
        setStackSize(MinecraftList.Leather.copy(), 50),
        setStackSize(TinkerConstructList.Miniature_Red_Heart.copy(), 1),
        setStackSize(WitcheryList.Creeper_Heart.copy(), 1)
    };
    public static final FluidStack[] Armor_Creeper_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Armor_Stand_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Armor_Stand,
        setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(EssenceList.Crystallized_Essence_Arbor.copy(), 75),
        setStackSize(EssenceList.Crystallized_Essence_Tutamen.copy(), 37),
        setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26)};
    public static final FluidStack[] Armor_Stand_Drop_Fluid = createMobDropFluids(20);

    public static final ItemStack[] Armored_Giant_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Armored_Giant,
        setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(ForbiddenMagicList.Emerald_Fragment.copy(), 8),
        setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26),
        setStackSize(ForbiddenMagicList.Wrath_Shard.copy(), 3),
        setStackSize(ForbiddenMagicList.Greed_Shard.copy(), 5),
        setStackSize(TinkerConstructList.Miniature_Red_Heart.copy(), 1),
        setStackSize(TwilightForestList.Giants_Sword.copy(), 100)};
    public static final FluidStack[] Armored_Giant_Drop_Fluid = createMobDropFluids(80);

    public static final ItemStack[] Attack_Bat_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Attack_Bat,
        setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26),
        setStackSize(WitcheryList.Wool_of_Bat.copy(), 33)};
    public static final FluidStack[] Attack_Bat_Drop_Fluid = createMobDropFluids(6);

    public static final ItemStack[] Baba_Yaga_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Baba_Yaga,
        setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(EssenceList.Crystallized_Essence_Cognitio.copy(), 18),
        setStackSize(EssenceList.Crystallized_Essence_Humanus.copy(), 100),
        setStackSize(EssenceList.Crystallized_Essence_Motus.copy(), 25),
        setStackSize(EssenceList.Crystallized_Essence_Praecantatio.copy(), 100),
        setStackSize(EssenceList.Crystallized_Essence_Spiritus.copy(), 15),
        setStackSize(ForbiddenMagicList.Emerald_Fragment.copy(), 8),
        setStackSize(ForbiddenMagicList.Greed_Shard.copy(), 5),
        setStackSize(ForbiddenMagicList.Pride_Shard.copy(), 100),
        setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26),
        setStackSize(ForbiddenMagicList.Wrath_Shard.copy(), 3),
        setStackSize(TinkerConstructList.Miniature_Red_Heart.copy(), 1),
        setStackSize(TinkerConstructList.Miniature_Yellow_Heart.copy(), 100),
        setStackSize(WitcheryList.Baba_Yagas_Hat.copy(), 100),
        setStackSize(WitcheryList.Owlets_Wing.copy(), 40),
        setStackSize(WitcheryList.Spectral_Dust.copy(), 70),
        setStackSize(WitcheryList.Toe_of_Frog.copy(), 40),
        setStackSize(WitcheryList.Tongue_of_Dog.copy(), 40),
        setStackSize(WitcheryList.Torn_Page.copy(), 100),
        setStackSize(WitcheryList.Wool_of_Bat.copy(), 40)
    };
    public static final FluidStack[] Baba_Yaga_Drop_Fluid = createMobDropFluids(500);

    public static final ItemStack[] Baby_Cave_Spider_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Baby_Cave_Spider,
        setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(EssenceList.Crystallized_Essence_Bestia.copy(), 50),
        setStackSize(EssenceList.Crystallized_Essence_Perditio.copy(), 18),
        setStackSize(EssenceList.Crystallized_Essence_Venenum.copy(), 75),
        setStackSize(ForbiddenMagicList.Emerald_Fragment.copy(), 8),
        setStackSize(ForbiddenMagicList.Greed_Shard.copy(), 5),
        setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26),
        setStackSize(ForbiddenMagicList.Wrath_Shard.copy(), 3),
        setStackSize(MinecraftList.String.copy(), 1),
        setStackSize(TinkerConstructList.Miniature_Red_Heart.copy(), 1)
    };
    public static final FluidStack[] Baby_Cave_Spider_Drop_Fluid = createMobDropFluids(12);

    public static final ItemStack[] Baby_Enderman_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Baby_Enderman,
        setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(EssenceList.Crystallized_Essence_Alienis.copy(), 62),
        setStackSize(EssenceList.Crystallized_Essence_Aer.copy(), 72),
        setStackSize(EssenceList.Crystallized_Essence_Permutatio.copy(), 18),
        setStackSize(ForbiddenMagicList.Emerald_Fragment.copy(), 8),
        setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26),
        setStackSize(ForbiddenMagicList.Wrath_Shard.copy(), 3),
        setStackSize(ForbiddenMagicList.Greed_Shard.copy(), 5),
        setStackSize(TinkerConstructList.Miniature_Red_Heart.copy(), 1)};
    public static final FluidStack[] Baby_Enderman_Drop_Fluid = createMobDropFluids(15);

    public static final ItemStack[] Baby_Ghast_Drop_Item = new ItemStack[] {
        MobSoulList.MobSoul_Baby_Ghast,
        setStackSize(EssenceList.Crystallized_Essence_Ignis.copy(), 75),
        setStackSize(EssenceList.Crystallized_Essence_Spiritus.copy(), 37),
        setStackSize(MinecraftList.Gunpowder.copy(), 50),
        setStackSize(BloodMagicList.Weak_Blood_Shard.copy(), 50),
        setStackSize(ForbiddenMagicList.Emerald_Fragment.copy(), 8),
        setStackSize(ForbiddenMagicList.Sloth_Shard.copy(), 26),
        setStackSize(ForbiddenMagicList.Wrath_Shard.copy(), 3),
        setStackSize(ForbiddenMagicList.Greed_Shard.copy(), 5),
        setStackSize(TinkerConstructList.Miniature_Red_Heart.copy(), 1)};
    public static final FluidStack[] Baby_Ghast_Drop_Fluid = createMobDropFluids(10);

    public static final ItemStack[] Baby_Heatscar_Spider_Drop_Item = new ItemStack[] {

    };
    public static final FluidStack[] Baby_Heatscar_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Baby_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Baby_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Banshee_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Banshee_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Bat_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Bat_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Bighorn_Sheep_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Bighorn_Sheep_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Bile_Demon_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Bile_Demon_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Bird_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Bird_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Blackberry_Slime_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Blackberry_Slime_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Blaze_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Blaze_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Blinding_Enderman_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Blinding_Enderman_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Blinding_Silverfish_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Blinding_Silverfish_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Block_and_Chain_Goblin_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Block_and_Chain_Goblin_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Blue_Slime_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Blue_Slime_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Blueberry_Slime_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Blueberry_Slime_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Boulder_Fist_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Boulder_Fist_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Brown_Mooshroom_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Brown_Mooshroom_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Brutish_Skeleton_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Brutish_Skeleton_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Brutish_Zombie_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Brutish_Zombie_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Brutish_Zombie_Pigman_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Brutish_Zombie_Pigman_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Butterfly_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Butterfly_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Caramel_Slime_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Caramel_Slime_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Carminite_Broodling_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Carminite_Broodling_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Carminite_Ghastguard_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Carminite_Ghastguard_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Carminite_Ghastling_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Carminite_Ghastling_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Carminite_Golem_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Carminite_Golem_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Cat_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Cat_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Cave_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Cave_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Cave_Troll_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Cave_Troll_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Chaos_Guardian_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Chaos_Guardian_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Chicken_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Chicken_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Chocolate_Cow_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Chocolate_Cow_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Chromatic_Sheep_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Chromatic_Sheep_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Cinder_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Cinder_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Concussion_Creeper_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Concussion_Creeper_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Conflagration_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Conflagration_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Coven_Witch_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Coven_Witch_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Cow_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Cow_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Crawler_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Crawler_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Creeper_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Creeper_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Crimson_Cleric_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Crimson_Cleric_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Crimson_Knight_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Crimson_Knight_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Crimson_Portal_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Crimson_Portal_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Crystal_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Crystal_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Cursed_Enderman_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Cursed_Enderman_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Dark_Creeper_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Dark_Creeper_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Death_Creeper_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Death_Creeper_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Death_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Death_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Death_Tome_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Death_Tome_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Demon_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Demon_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Demon_Grunt_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Demon_Grunt_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Demon_Grunt_Guardian_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Demon_Grunt_Guardian_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Desert_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Desert_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Dire_Wolf_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Dire_Wolf_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Dirt_Creeper_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Dirt_Creeper_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Doom_Creeper_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Doom_Creeper_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Doppelg_nger_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Doppelg_nger_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Drowning_Creeper_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Drowning_Creeper_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Earth_Demon_Grunt_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Earth_Demon_Grunt_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Earth_Demon_Grunt_Guardian_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Earth_Demon_Grunt_Guardian_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Earth_Elemental_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Earth_Elemental_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Eldritch_Crab_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Eldritch_Crab_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Eldritch_Guardian_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Eldritch_Guardian_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Elle_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Elle_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Ember_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Ember_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Ender_Creeper_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Ender_Creeper_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Ender_Demon_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Ender_Demon_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Ender_Dragon_1_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Ender_Dragon_1_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Ender_Dragon_2_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Ender_Dragon_2_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Ender_Dragon_3_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Ender_Dragon_3_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Ender_Dragon_4_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Ender_Dragon_4_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Ender_Guardian_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Ender_Guardian_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Endermage_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Endermage_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Enderman_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Enderman_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Enderminy_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Enderminy_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Endermite_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Endermite_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Endersteed_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Endersteed_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Ent_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Ent_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Evolved_Blaze_Boss_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Evolved_Blaze_Boss_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Evolved_Blaze_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Evolved_Blaze_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Evolved_Cold_Blaze_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Evolved_Cold_Blaze_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Evolved_Creeper_Boss_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Evolved_Creeper_Boss_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Evolved_Creeper_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Evolved_Creeper_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Evolved_Crystal_Boss_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Evolved_Crystal_Boss_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Evolved_Enderman_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Evolved_Enderman_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Evolved_Fire_Creeper_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Evolved_Fire_Creeper_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Evolved_Fire_Skeleton_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Evolved_Fire_Skeleton_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Evolved_Fire_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Evolved_Fire_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Evolved_Ghast_Boss_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Evolved_Ghast_Boss_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Evolved_Skeleton_Boss_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Evolved_Skeleton_Boss_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Evolved_Skeleton_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Evolved_Skeleton_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Evolved_Slime_Boss_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Evolved_Slime_Boss_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Evolved_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Evolved_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Evolved_Wolf_Boss_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Evolved_Wolf_Boss_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Evolved_Zombie_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Evolved_Zombie_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Eye_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Eye_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Faint_Ghast_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Faint_Ghast_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Fake_Creeper_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Fake_Creeper_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Fallen_Angel_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Fallen_Angel_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Fallen_Knight_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Fallen_Knight_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Familiar_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Familiar_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Fighter_Ghast_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Fighter_Ghast_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Fire_Beetle_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Fire_Beetle_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Fire_Creeper_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Fire_Creeper_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Fire_Demon_Grunt_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Fire_Demon_Grunt_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Fire_Demon_Grunt_Guardian_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Fire_Demon_Grunt_Guardian_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Fire_Elemental_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Fire_Elemental_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Fire_Golem_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Fire_Golem_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Fire_Skeleton_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Fire_Skeleton_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Fire_Zombie_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Fire_Zombie_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Firebat_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Firebat_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Firefly_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Firefly_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Fishing_Silverfish_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Fishing_Silverfish_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Fishing_Zombie_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Fishing_Zombie_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Fishing_Zombie_Pigman_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Fishing_Zombie_Pigman_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Flame_Imp_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Flame_Imp_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Flying_Cave_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Flying_Cave_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Flying_Silverfish_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Flying_Silverfish_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Flying_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Flying_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Forest_Bunny_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Forest_Bunny_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Forest_Raven_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Forest_Raven_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Forest_Squirrel_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Forest_Squirrel_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Fox_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Fox_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Furious_Zombie_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Furious_Zombie_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Gastropod_Villager_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Gastropod_Villager_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Gatling_Skeleton_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Gatling_Skeleton_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Ghast_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Ghast_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Ghost_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Ghost_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Ghost_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Ghost_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Giant_Miner_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Giant_Miner_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Giant_Skeleton_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Giant_Skeleton_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Giant_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Giant_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Giant_Taintacle_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Giant_Taintacle_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Giant_Zombie_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Giant_Zombie_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Giant_Zombie_Pigman_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Giant_Zombie_Pigman_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Glob_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Glob_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Golden_Chicken_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Golden_Chicken_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Grape_Slime_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Grape_Slime_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Gravekeeper_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Gravekeeper_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Gravel_Creeper_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Gravel_Creeper_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Gravity_Creeper_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Gravity_Creeper_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Guard_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Guard_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Guardian_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Guardian_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Guardian_of_Gaia_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Guardian_of_Gaia_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Guardian_Panther_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Guardian_Panther_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Guardian_Snowman_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Guardian_Snowman_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Gulg_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Gulg_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Haunted_Miner_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Haunted_Miner_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Heatscar_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Heatscar_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Hedge_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Hedge_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Hellfire_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Hellfire_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Hellfire_Wisp_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Hellfire_Wisp_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Hellhound_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Hellhound_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Helmet_Crab_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Helmet_Crab_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Hobgoblin_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Hobgoblin_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Holy_Elemental_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Holy_Elemental_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Homeland_Enderman_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Homeland_Enderman_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Horned_Huntsman_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Horned_Huntsman_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Horse_2_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Horse_2_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Horse_3_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Horse_3_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Horse_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Horse_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Hostile_Wolf_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Hostile_Wolf_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Hungry_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Hungry_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Hungry_Zombie_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Hungry_Zombie_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Hungry_Zombie_Pigman_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Hungry_Zombie_Pigman_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Husk_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Husk_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Hydra_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Hydra_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Ice_Crystal_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Ice_Crystal_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Ice_Demon_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Ice_Demon_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Ice_Demon_Grunt_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Ice_Demon_Grunt_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Ice_Demon_Grunt_Guardian_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Ice_Demon_Grunt_Guardian_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Icy_Enderman_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Icy_Enderman_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Imp_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Imp_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Infected_Zealot_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Infected_Zealot_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Inferno_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Inferno_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Infested_Bat_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Infested_Bat_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Iron_Golem_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Iron_Golem_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Jolt_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Jolt_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Jumping_Creeper_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Jumping_Creeper_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Jungle_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Jungle_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Khndrel_Keght_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Khndrel_Keght_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] King_Ghast_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] King_Ghast_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] King_Slime_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] King_Slime_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] King_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] King_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Knight_Phantom_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Knight_Phantom_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Kobold_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Kobold_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Lava_Monster_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Lava_Monster_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Lemon_Slime_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Lemon_Slime_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Lich_Minion_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Lich_Minion_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Lightning_Creeper_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Lightning_Creeper_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Lightning_Enderman_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Lightning_Enderman_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Lilith_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Lilith_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Lord_of_Torment_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Lord_of_Torment_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Lost_Soul_2_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Lost_Soul_2_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Lost_Soul_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Lost_Soul_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Louse_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Louse_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Lower_Goblin_Knight_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Lower_Goblin_Knight_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Lower_Guardian_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Lower_Guardian_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Loyal_Zombie_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Loyal_Zombie_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Lunar_Wolf_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Lunar_Wolf_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Magma_Cube_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Magma_Cube_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Mandrake_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Mandrake_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Maze_Slime_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Maze_Slime_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Meat_Slime_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Meat_Slime_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Medslime_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Medslime_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Mercurial_Slime_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Mercurial_Slime_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Milijoj_the_Fire_Fiend_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Milijoj_the_Fire_Fiend_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Mind_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Mind_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Minedrake_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Minedrake_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Mini_Creeper_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Mini_Creeper_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Mini_Enderman_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Mini_Enderman_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Mini_Ghast_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Mini_Ghast_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Minoshroom_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Minoshroom_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Minotaur_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Minotaur_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Mirage_Enderman_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Mirage_Enderman_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Mirrorface_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Mirrorface_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Mist_Wolf_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Mist_Wolf_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Mog_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Mog_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Mooshroom_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Mooshroom_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Morsmordre_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Morsmordre_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Mosquito_Swarm_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Mosquito_Swarm_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Mother_Cave_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Mother_Cave_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Mother_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Mother_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Naga_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Naga_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Nature_Tentacle_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Nature_Tentacle_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Nether_Hound_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Nether_Hound_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Nightmare_2_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Nightmare_2_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Nightmare_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Nightmare_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Ninja_Skeleton_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Ninja_Skeleton_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Nitro_Creeper_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Nitro_Creeper_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Ocelot_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Ocelot_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Ore_Boar_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Ore_Boar_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Owl_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Owl_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Pale_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Pale_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Paralyzed_Enderman_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Paralyzed_Enderman_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Parasytic_Louse_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Parasytic_Louse_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Passive_Creeper_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Passive_Creeper_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Pech_Forager_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Pech_Forager_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Penguin_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Penguin_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Phantom_2_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Phantom_2_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Phantom_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Phantom_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Pig_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Pig_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Pincer_Bug_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Pincer_Bug_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Pinch_Beetle_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Pinch_Beetle_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Pink_Wither_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Pink_Wither_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Pixie_2_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Pixie_2_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Pixie_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Pixie_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Plague_Zombie_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Plague_Zombie_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Plague_Zombie_Pigman_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Plague_Zombie_Pigman_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Poison_Silverfish_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Poison_Silverfish_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Poison_Skeleton_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Poison_Skeleton_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Poison_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Poison_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Poltergeist_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Poltergeist_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Porcodon_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Porcodon_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Praetor_s_the_s_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Praetor_s_the_s_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Queen_Ghast_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Queen_Ghast_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Questing_Ram_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Questing_Ram_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Rabbit_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Rabbit_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Redcap_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Redcap_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Redcap_Sapper_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Redcap_Sapper_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Reflection_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Reflection_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Rideable_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Rideable_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Rixi_the_Ender_Eye_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Rixi_the_Ender_Eye_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Robot_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Robot_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Robot_Villager_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Robot_Villager_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Rosester_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Rosester_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] s_Eldritch_Construct_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] s_Eldritch_Construct_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] s_the_s_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] s_the_s_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Scholars_Chicken_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Scholars_Chicken_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Scorching_Lens_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Scorching_Lens_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Seawolf_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Seawolf_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Self_Shearing_Sheep_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Self_Shearing_Sheep_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Sentry_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Sentry_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Shade_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Shade_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Shade_Elemental_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Shade_Elemental_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Shade_of_Leonard_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Shade_of_Leonard_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Shambling_Husk_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Shambling_Husk_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Sheeder_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Sheeder_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Sheep_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Sheep_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Shulker_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Shulker_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Silverfish_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Silverfish_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Skeleton_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Skeleton_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Skeleton_Druid_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Skeleton_Druid_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Skeleton_Horse_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Skeleton_Horse_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Slime_Beetle_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Slime_Beetle_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Slime_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Slime_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Slimeling_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Slimeling_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Sludgeling_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Sludgeling_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Small_Earth_Golem_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Small_Earth_Golem_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Small_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Small_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Smolder_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Smolder_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Sniper_Skeleton_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Sniper_Skeleton_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Snow_Golem_2_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Snow_Golem_2_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Snow_Golem_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Snow_Golem_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Snow_Guardian_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Snow_Guardian_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Snow_Queen_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Snow_Queen_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Special_Blaze_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Special_Blaze_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Spectral_Familiar_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Spectral_Familiar_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Spectre_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Spectre_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Spirit_2_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Spirit_2_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Spirit_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Spirit_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Spitfire_Skeleton_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Spitfire_Skeleton_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Splitting_Creeper_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Splitting_Creeper_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Squid_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Squid_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Staballoy_Construct_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Staballoy_Construct_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Stable_Ice_Core_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Stable_Ice_Core_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Straw_Golem_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Straw_Golem_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Strawberry_Slime_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Strawberry_Slime_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Stray_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Stray_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Swarm_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Swarm_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Swarm_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Swarm_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Taint_Spore_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Taint_Spore_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Taint_Spore_Swarmer_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Taint_Spore_Swarmer_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Taint_Swarm_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Taint_Swarm_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Taint_Tendril_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Taint_Tendril_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Taintacle_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Taintacle_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Tainted_Chicken_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Tainted_Chicken_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Tainted_Cow_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Tainted_Cow_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Tainted_Crawler_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Tainted_Crawler_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Tainted_Creeper_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Tainted_Creeper_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Tainted_Pig_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Tainted_Pig_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Tainted_Sheep_2_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Tainted_Sheep_2_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Tainted_Sheep_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Tainted_Sheep_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Tainted_Villager_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Tainted_Villager_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Taintfeeder_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Taintfeeder_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Thaumic_Slime_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Thaumic_Slime_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] ThaumicExploration_TaintacleMinion_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] ThaumicExploration_TaintacleMinion_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Thief_Enderman_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Thief_Enderman_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Thief_Skeleton_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Thief_Skeleton_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Tiny_Bird_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Tiny_Bird_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Toad_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Toad_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Tough_Cave_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Tough_Cave_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Tough_Silverfish_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Tough_Silverfish_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Tough_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Tough_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Towerwood_Borer_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Towerwood_Borer_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Treefyd_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Treefyd_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Twilight_Lich_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Twilight_Lich_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Twilight_Wraith_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Twilight_Wraith_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Undead_Pharaoh_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Undead_Pharaoh_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Unholy_Ghast_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Unholy_Ghast_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Unstable_Ice_Core_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Unstable_Ice_Core_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Upper_Goblin_Knight_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Upper_Goblin_Knight_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Ur_ghast_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Ur_ghast_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Vampire_Bat_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Vampire_Bat_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Vampire_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Vampire_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Vampire_Pigman_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Vampire_Pigman_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Villager_2_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Villager_2_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Villager_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Villager_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Villager_Zombie_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Villager_Zombie_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Voidling_Golem_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Voidling_Golem_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Volt_Slime_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Volt_Slime_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Wasp_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Wasp_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Water_Elemental_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Water_Elemental_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Watermelon_Slime_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Watermelon_Slime_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Web_Cave_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Web_Cave_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Web_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Web_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Werewolf_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Werewolf_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Wild_Boar_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Wild_Boar_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Wild_Deer_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Wild_Deer_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Wildfire_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Wildfire_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Wind_Demon_Grunt_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Wind_Demon_Grunt_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Wind_Demon_Grunt_Guardian_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Wind_Demon_Grunt_Guardian_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Winged_Fire_Demon_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Winged_Fire_Demon_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Winged_Monkey_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Winged_Monkey_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Winter_Wolf_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Winter_Wolf_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Wisp_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Wisp_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Witch_Cave_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Witch_Cave_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Witch_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Witch_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Witch_Hunter_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Witch_Hunter_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Witch_of_Domination_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Witch_of_Domination_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Witch_of_Rage_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Witch_of_Rage_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Witch_of_Shadows_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Witch_of_Shadows_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Witch_of_the_Undead_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Witch_of_the_Undead_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Witch_of_the_Wilds_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Witch_of_the_Wilds_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Witch_of_the_Wind_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Witch_of_the_Wind_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Witch_Spider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Witch_Spider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] witchery_corpse_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] witchery_corpse_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] witchery_illusionCreeper_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] witchery_illusionCreeper_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] witchery_illusionSpider_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] witchery_illusionSpider_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] witchery_illusionZombie_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] witchery_illusionZombie_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Wither_Cat_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Wither_Cat_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Wither_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Wither_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Wither_Skeleton_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Wither_Skeleton_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Wither_Witch_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Wither_Witch_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Wolf_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Wolf_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Yeti_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Yeti_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Zombie_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Zombie_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Zombie_Horse_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Zombie_Horse_Drop_Fluid = createMobDropFluids();
    public static final ItemStack[] Zombie_Pigman_Drop_Item = new ItemStack[] {};
    public static final FluidStack[] Zombie_Pigman_Drop_Fluid = createMobDropFluids();
}
