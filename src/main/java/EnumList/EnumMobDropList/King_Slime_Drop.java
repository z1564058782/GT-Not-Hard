package EnumList.EnumMobDropList;

import net.minecraft.item.ItemStack;
import util.ItemUtils;

import static gregtech.api.enums.Mods.BloodMagic;
import static gregtech.api.enums.Mods.EnderIO;
import static gregtech.api.enums.Mods.EtFuturumRequiem;
import static gregtech.api.enums.Mods.ForbiddenMagic;
import static gregtech.api.enums.Mods.Minecraft;
import static gregtech.api.enums.Mods.TinkerConstruct;
import static gregtech.api.enums.Mods.TinkersDefence;
import static gregtech.api.enums.Mods.Witchery;
import static gregtech.api.util.GTModHandler.getModItem;

public class King_Slime_Drop {
    ItemStack[] Mob = new ItemStack[] {
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "blockPoweredSpawner", 1L), "{eio.abstractMachine:1b,mobType:\"TConstruct.KingSlime\"}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemSoulVessel", 1L), "{id:\"TConstruct.KingSlime\",isStub:1b}", null),
        ItemUtils.getItemStack(getModItem(EnderIO.ID, "itemBrokenSpawner", 1L), "{mobType:\"TConstruct.KingSlime\"}", null),
    };

    ItemStack[] Drop = new ItemStack[] {
        // Normal
        // Chance: 75.00%
        // Looting is applied
        // Please remember that these are average drops.
        getModItem(Minecraft.ID, "slime_ball", 3L),
        // Normal
        // Chance: 3.22%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(TinkerConstruct.ID, "pickaxe", 1L), "{InfiTool:{Accessory:17,Attack:6,BaseAttack:2,BaseDurability:2500,BonusDurability:0,Broken:0b,Damage:0,Handle:17,HarvestLevel:0,Head:17,MiningSpeed:1400,ModDurability:0.0f,Modifiers:0,RenderAccessory:17,RenderHandle:17,RenderHead:17,Shoddy:0.0f,ToolEXP:0L,ToolLevel:1,TotalDurability:2500,Unbreaking:0},display:{Name:\"King Slime Pickaxe\"}}", null),
        // Normal
        // Chance: 3.22%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(TinkerConstruct.ID, "shovel", 1L), "{InfiTool:{Attack:7,BaseAttack:3,BaseDurability:2500,BonusDurability:0,Broken:0b,Damage:0,Handle:17,HarvestLevel:0,Head:17,MiningSpeed:1400,ModDurability:0.0f,Modifiers:0,RenderHandle:17,RenderHead:17,Shoddy:0.0f,ToolEXP:0L,ToolLevel:1,TotalDurability:2500,Unbreaking:0},display:{Name:\"King Slime Shovel\"}}", null),
        // Normal
        // Chance: 3.22%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(TinkerConstruct.ID, "hatchet", 1L), "{InfiTool:{Attack:8,BaseAttack:4,BaseDurability:2500,BonusDurability:0,Broken:0b,Damage:0,Handle:17,HarvestLevel:0,Head:17,MiningSpeed:1400,ModDurability:0.0f,Modifiers:0,RenderHandle:17,RenderHead:17,Shoddy:0.0f,ToolEXP:0L,ToolLevel:1,TotalDurability:2500,Unbreaking:0},display:{Name:\"King Slime Hatchet\"}}", null),
        // Normal
        // Chance: 3.22%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(TinkerConstruct.ID, "broadsword", 1L), "{InfiTool:{Accessory:17,Attack:9,BaseAttack:5,BaseDurability:2500,BonusDurability:0,Broken:0b,Damage:0,Handle:17,HarvestLevel:0,Head:17,MiningSpeed:1400,ModDurability:0.0f,Modifiers:0,RenderAccessory:17,RenderHandle:17,RenderHead:17,Shoddy:0.0f,ToolEXP:0L,ToolLevel:1,TotalDurability:2500,Unbreaking:0},display:{Name:\"King Slime Broadsword\"}}", null),
        // Normal
        // Chance: 3.22%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(TinkerConstruct.ID, "longsword", 1L), "{InfiTool:{Accessory:17,Attack:9,BaseAttack:5,BaseDurability:2500,BonusDurability:0,Broken:0b,Damage:0,Handle:17,HarvestLevel:0,Head:17,MiningSpeed:1400,ModDurability:0.0f,Modifiers:0,RenderAccessory:17,RenderHandle:17,RenderHead:17,Shoddy:0.0f,ToolEXP:0L,ToolLevel:1,TotalDurability:2500,Unbreaking:0},display:{Name:\"King Slime Longsword\"}}", null),
        // Normal
        // Chance: 3.22%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(TinkerConstruct.ID, "rapier", 1L), "{InfiTool:{Accessory:17,Attack:7,BaseAttack:3,BaseDurability:2500,BonusDurability:0,Broken:0b,Damage:0,Handle:17,HarvestLevel:0,Head:17,MiningSpeed:1400,ModDurability:0.0f,Modifiers:0,RenderAccessory:17,RenderHandle:17,RenderHead:17,Shoddy:0.0f,ToolEXP:0L,ToolLevel:1,TotalDurability:2500,Unbreaking:0},display:{Name:\"King Slime Rapier\"}}", null),
        // Normal
        // Chance: 3.22%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(TinkerConstruct.ID, "dagger", 1L), "{InfiTool:{Accessory:17,Attack:6,BaseAttack:2,BaseDurability:2500,BonusDurability:0,Broken:0b,Damage:0,Handle:17,HarvestLevel:0,Head:17,MiningSpeed:1400,ModDurability:0.0f,Modifiers:0,RenderAccessory:17,RenderHandle:17,RenderHead:17,Shoddy:0.0f,ToolEXP:0L,ToolLevel:1,TotalDurability:2500,Unbreaking:0},display:{Name:\"King Slime Dagger\"}}", null),
        // Normal
        // Chance: 3.22%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(TinkerConstruct.ID, "cutlass", 1L), "{InfiTool:{Accessory:17,Attack:9,BaseAttack:5,BaseDurability:2500,BonusDurability:0,Broken:0b,Damage:0,Handle:17,HarvestLevel:0,Head:17,MiningSpeed:1400,ModDurability:0.0f,Modifiers:0,RenderAccessory:17,RenderHandle:17,RenderHead:17,Shoddy:0.0f,ToolEXP:0L,ToolLevel:1,TotalDurability:2500,Unbreaking:0},display:{Name:\"King Slime Cutlass\"}}", null),
        // Normal
        // Chance: 3.22%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(TinkerConstruct.ID, "frypan", 1L), "{InfiTool:{Attack:7,BaseAttack:3,BaseDurability:2500,BonusDurability:0,Broken:0b,Damage:0,Handle:17,HarvestLevel:0,Head:17,MiningSpeed:1400,ModDurability:0.0f,Modifiers:0,RenderHandle:17,RenderHead:17,Shoddy:0.0f,ToolEXP:0L,ToolLevel:1,TotalDurability:2500,Unbreaking:0},display:{Name:\"King Slime Frying Pan\"}}", null),
        // Normal
        // Chance: 3.22%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(TinkerConstruct.ID, "battlesign", 1L), "{InfiTool:{Attack:6,BaseAttack:2,BaseDurability:2500,BonusDurability:0,Broken:0b,Damage:0,Handle:17,HarvestLevel:0,Head:17,MiningSpeed:1400,ModDurability:0.0f,Modifiers:1,RenderHandle:17,RenderHead:17,Shoddy:0.0f,ToolEXP:0L,ToolLevel:1,TotalDurability:2500,Unbreaking:0},display:{Name:\"King Slime Battle Sign\"}}", null),
        // Normal
        // Chance: 3.22%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(TinkerConstruct.ID, "mattock", 1L), "{InfiTool:{Accessory:17,Attack:8,BaseAttack:4,BaseDurability:2500,BonusDurability:0,Broken:0b,Damage:0,Handle:17,HarvestLevel:0,HarvestLevel2:0,Head:17,MiningSpeed:1400,MiningSpeed2:150,ModDurability:0.0f,Modifiers:0,RenderAccessory:17,RenderHandle:17,RenderHead:17,Shoddy:0.0f,ToolEXP:0L,ToolLevel:1,TotalDurability:2500,Unbreaking:0},display:{Name:\"King Slime Mattock\"}}", null),
        // Normal
        // Chance: 3.22%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(TinkerConstruct.ID, "chisel", 1L), "{InfiTool:{Attack:5,BaseAttack:1,BaseDurability:2500,BonusDurability:0,Broken:0b,Damage:0,Handle:17,HarvestLevel:0,Head:17,MiningSpeed:1400,ModDurability:0.0f,Modifiers:0,RenderHandle:17,RenderHead:17,Shoddy:0.0f,ToolEXP:0L,ToolLevel:1,TotalDurability:2500,Unbreaking:0},display:{Name:\"King Slime Chisel\"}}", null),
        // Normal
        // Chance: 3.22%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(TinkerConstruct.ID, "lumberaxe", 1L), "{InfiTool:{Accessory:17,Attack:5,BaseAttack:2,BaseDurability:2500,BonusDurability:0,Broken:0b,Damage:0,Extra:17,Handle:17,HarvestLevel:0,HarvestLevel2:0,Head:17,MiningSpeed:1400,MiningSpeed2:150,ModDurability:0.0f,Modifiers:0,RenderAccessory:17,RenderExtra:17,RenderHandle:17,RenderHead:17,Shoddy:0.0f,ToolEXP:0L,ToolLevel:1,TotalDurability:2500,Unbreaking:0},display:{Name:\"King Slime Lumber Axe\"}}", null),
        // Normal
        // Chance: 3.22%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(TinkerConstruct.ID, "cleaver", 1L), "{InfiTool:{Accessory:17,Attack:10,BaseAttack:6,BaseDurability:2500,BonusDurability:0,Broken:0b,Damage:0,Extra:17,Handle:17,HarvestLevel:0,HarvestLevel2:0,Head:17,MiningSpeed:1400,MiningSpeed2:150,ModDurability:0.0f,Modifiers:0,RenderAccessory:17,RenderExtra:17,RenderHandle:17,RenderHead:17,Shoddy:0.0f,ToolEXP:0L,ToolLevel:1,TotalDurability:2500,Unbreaking:0},display:{Name:\"King Slime Cleaver\"}}", null),
        // Normal
        // Chance: 3.22%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(TinkerConstruct.ID, "scythe", 1L), "{InfiTool:{Accessory:17,Attack:9,BaseAttack:5,BaseDurability:2500,BonusDurability:0,Broken:0b,Damage:0,Extra:17,Handle:17,HarvestLevel:0,Head:17,MiningSpeed:1400,ModDurability:0.0f,Modifiers:0,RenderAccessory:17,RenderExtra:17,RenderHandle:17,RenderHead:17,Shoddy:0.0f,ToolEXP:0L,ToolLevel:1,TotalDurability:2500,Unbreaking:0},display:{Name:\"King Slime Scythe\"}}", null),
        // Normal
        // Chance: 3.22%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(TinkerConstruct.ID, "excavator", 1L), "{InfiTool:{Accessory:17,Attack:7,BaseAttack:4,BaseDurability:2500,BonusDurability:0,Broken:0b,Damage:0,Extra:17,Handle:17,HarvestLevel:0,HarvestLevel2:0,Head:17,MiningSpeed:1400,MiningSpeed2:150,ModDurability:0.0f,Modifiers:0,RenderAccessory:17,RenderExtra:17,RenderHandle:17,RenderHead:17,Shoddy:0.0f,ToolEXP:0L,ToolLevel:1,TotalDurability:2500,Unbreaking:0},display:{Name:\"King Slime Excavator\"}}", null),
        // Normal
        // Chance: 3.22%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(TinkerConstruct.ID, "hammer", 1L), "{InfiTool:{Accessory:17,Attack:7,BaseAttack:3,BaseDurability:2500,BonusDurability:0,Broken:0b,Damage:0,Extra:17,Handle:17,HarvestLevel:0,HarvestLevel2:0,HarvestLevelExtra:0,Head:17,MiningSpeed:1400,MiningSpeed2:150,MiningSpeedExtra:150,ModDurability:0.0f,Modifiers:0,RenderAccessory:17,RenderExtra:17,RenderHandle:17,RenderHead:17,Shoddy:0.0f,ToolEXP:0L,ToolLevel:1,TotalDurability:2500,Unbreaking:0},display:{Name:\"King Slime Hammer\"}}", null),
        // Normal
        // Chance: 3.22%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(TinkerConstruct.ID, "battleaxe", 1L), "{InfiTool:{Accessory:17,Attack:9,BaseAttack:6,BaseDurability:2500,BonusDurability:0,Broken:0b,Damage:0,Extra:17,Handle:17,HarvestLevel:0,HarvestLevel2:0,Head:17,MiningSpeed:1400,MiningSpeed2:150,ModDurability:0.0f,Modifiers:0,RenderAccessory:17,RenderExtra:17,RenderHandle:17,RenderHead:17,Shoddy:0.0f,ToolEXP:0L,ToolLevel:1,TotalDurability:2500,Unbreaking:0},display:{Name:\"King Slime Battleaxe\"}}", null),
        // Normal
        // Chance: 3.22%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(TinkerConstruct.ID, "Shuriken", 1L), "{InfiTool:{Accessory:17,Ammo:225,Attack:6,BaseAttack:3,BaseDurability:2500,BonusDurability:0,Broken:0b,Damage:0,Extra:17,Handle:17,HarvestLevel:0,HarvestLevel2:0,HarvestLevelExtra:0,HarvestLevelHandle:0,Head:17,MiningSpeed:1400,MiningSpeed2:150,MiningSpeedExtra:150,MiningSpeedHandle:150,ModDurability:0.0f,Modifiers:0,RenderAccessory:17,RenderExtra:17,RenderHandle:17,RenderHead:17,Shoddy:0.0f,ToolEXP:0L,ToolLevel:1,TotalDurability:2500,Unbreaking:0},display:{Name:\"King Slime Shuriken\"}}", null),
        // Normal
        // Chance: 3.22%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(TinkerConstruct.ID, "ThrowingKnife", 1L), "{InfiTool:{Ammo:135,Attack:6,BaseAttack:2,BaseDurability:2500,BonusDurability:0,Broken:0b,Damage:0,Handle:17,HarvestLevel:0,Head:17,MiningSpeed:1400,ModDurability:0.0f,Modifiers:0,RenderHandle:17,RenderHead:17,Shoddy:0.0f,ToolEXP:0L,ToolLevel:1,TotalDurability:2500,Unbreaking:0},display:{Name:\"King Slime Throwing Knife\"}}", null),
        // Normal
        // Chance: 3.22%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(TinkerConstruct.ID, "Javelin", 1L), "{InfiTool:{Accessory:17,Ammo:27,Attack:8,BaseAttack:4,BaseDurability:2500,BonusDurability:0,Broken:0b,Damage:0,Handle:17,HarvestLevel:0,Head:17,MiningSpeed:1400,ModDurability:0.0f,Modifiers:0,RenderAccessory:17,RenderHandle:17,RenderHead:17,Shoddy:0.0f,ToolEXP:0L,ToolLevel:1,TotalDurability:2500,Unbreaking:0},display:{Name:\"King Slime Javelin\"}}", null),
        // Normal
        // Chance: 3.22%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(TinkerConstruct.ID, "broadsword", 1L), "{InfiTool:{Accessory:17,Attack:9,BaseAttack:5,BaseDurability:2500,BonusDurability:0,Broken:0b,Damage:0,Handle:17,HarvestLevel:0,Head:17,MiningSpeed:1400,ModDurability:0.0f,Modifiers:0,RenderAccessory:17,RenderHandle:17,RenderHead:17,Shoddy:0.0f,ToolEXP:0L,ToolLevel:1,TotalDurability:2500,Unbreaking:0},display:{Name:\"King Slime Bonæna\"}}", null),
        // Normal
        // Chance: 3.22%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(TinkersDefence.ID, "Round Shield", 1L), "{InfiTool:{Accessory:17,Attack:5,BaseAttack:2,BaseDurability:2500,BonusDurability:0,Broken:0b,Damage:0,Handle:17,HarvestLevel:0,HarvestLevel2:0,Head:17,MiningSpeed:1400,MiningSpeed2:150,ModDurability:0.0f,Modifiers:0,RenderAccessory:17,RenderHandle:17,RenderHead:17,Shoddy:0.0f,ToolEXP:0L,ToolLevel:1,TotalDurability:2500,Unbreaking:0},display:{Name:\"King Slime Round Shield\"}}", null),
        // Normal
        // Chance: 3.22%
        // Please remember that these are average drops.
        ItemUtils.getItemStack(getModItem(TinkersDefence.ID, "Heater Shield", 1L), "{InfiTool:{Accessory:17,Attack:5,BaseAttack:2,BaseDurability:2500,BonusDurability:0,Broken:0b,Damage:0,Extra:17,Handle:17,HarvestLevel:0,HarvestLevel2:0,Head:17,MiningSpeed:1400,MiningSpeed2:150,ModDurability:0.0f,Modifiers:0,RenderAccessory:17,RenderExtra:17,RenderHandle:17,RenderHead:17,Shoddy:0.0f,ToolEXP:0L,ToolLevel:1,TotalDurability:2500,Unbreaking:0},display:{Name:\"King Slime Heater Shield\"}}", null),
        // Normal
        // Chance: 15.48%
        // Please remember that these are average drops.
        getModItem(TinkerConstruct.ID, "heartCanister", 1L, 1),
        // Normal
        // Chance: 100.00%
        // Drops only when player has Vampire book
        // Please remember that these are average drops.
        getModItem(Witchery.ID, "ingredient", 1L, 160),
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
