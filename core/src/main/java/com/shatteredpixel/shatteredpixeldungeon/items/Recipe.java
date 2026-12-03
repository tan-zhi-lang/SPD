/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.shatteredpixel.shatteredpixeldungeon.items;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.ShatteredPixelDungeon;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.ClothArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.LeatherArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.MailArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.PlateArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.ScaleArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.Bag;
import com.shatteredpixel.shatteredpixeldungeon.items.bombs.Bomb;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Blandfruit;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Food;
import com.shatteredpixel.shatteredpixeldungeon.items.food.MeatPie;
import com.shatteredpixel.shatteredpixeldungeon.items.food.PhantomMeat;
import com.shatteredpixel.shatteredpixeldungeon.items.food.StewedMeat;
import com.shatteredpixel.shatteredpixeldungeon.items.food.红蘑菇;
import com.shatteredpixel.shatteredpixeldungeon.items.food.绿蘑菇;
import com.shatteredpixel.shatteredpixeldungeon.items.food.蓝蘑菇;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.Potion;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.brews.AquaBrew;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.brews.BlizzardBrew;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.brews.CausticBrew;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.brews.InfernalBrew;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.brews.ShockingBrew;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.brews.UnstableBrew;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.ElixirOfAquaticRejuvenation;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.ElixirOfArcaneArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.ElixirOfDragonsBlood;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.ElixirOfFeatherFall;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.ElixirOfHoneyedHealing;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.ElixirOfIcyTouch;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.ElixirOfToxicEssence;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.圣魄秘药;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.巨物秘药;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.暴刹秘药;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.ElixirOfMight;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.永生秘药;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.玄武秘药;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.血怒秘药;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.ExoticPotion;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfPurity;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.Scroll;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ExoticScroll;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRemoveCurse;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.BeaconOfReturning;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.CurseInfusion;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.MagicalInfusion;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.PhaseShift;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.ReclaimTrap;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.SummonElemental;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.TelekineticGrab;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.UnstableSpell;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.WildEnergy;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.分解菱晶;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.清洁菱晶;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.Alchemize;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.箱引菱晶;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.结能菱晶;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.结金菱晶;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.Recycle;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.Trinket;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.TrinketCatalyst;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Glaive;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Sword;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.地裂镰;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.寒冰镖;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Greatsword;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.冰霜箭矢;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.暗金弹;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.毒素箭矢;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.燃烧箭矢;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.石子;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.秘银弹;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.BattleAxe;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.WarScythe;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.日炎链刃;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.星云拳套;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.AssassinsBlade;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.冰结短弓;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.圣银十字弩;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.暗裔短弓;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.灵能短弓;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.炼金动力十字弩;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.自然之力;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.高级弹弓;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.魔法弹弓;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.死神镰刀;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.海神三叉戟;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.火焰剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.猪鲨链球;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.细剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.臻冰刃;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.虚哭神去;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.重锤;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.钻石镐;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.锯齿匕首;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Longsword;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.ForceCube;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.饮血之剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Gauntlet;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.封禁卷轴;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.护甲修理工具包;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.火把神的恩宠;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.血药;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.进力药剂;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.进级卷轴;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.魔力水晶;
import com.watabou.utils.Reflection;

import java.util.ArrayList;

public abstract class Recipe {
	
	public abstract boolean testIngredients(ArrayList<Item> ingredients);
	
	public abstract int cost(ArrayList<Item> ingredients);
	
	public abstract Item brew(ArrayList<Item> ingredients);
	
	public abstract Item sampleOutput(ArrayList<Item> ingredients);
	
	//subclass for the common situation of a recipe with static inputs and outputs
	public static abstract class SimpleRecipe extends Recipe {
		
		//*** These elements must be filled in by subclasses
		protected Class<?extends Item>[] inputs; //each class should be unique
		protected int[] inQuantity;

		protected int cost=1;

		protected Class<?extends Item> output;
		protected int outQuantity=1;
		//***
		
		//gets a simple list of items based on inputs
		public ArrayList<Item> getIngredients() {
			ArrayList<Item> result = new ArrayList<>();
			for (int i = 0; i < inputs.length; i++) {
				Item ingredient = Reflection.newInstance(inputs[i]);
				ingredient.quantity(inQuantity[i]);
				result.add(ingredient);
			}
			return result;
		}
		
		@Override
		public boolean testIngredients(ArrayList<Item> ingredients) {
			
			int[] needed = inQuantity.clone();
			
			for (Item ingredient : ingredients){
				if (!ingredient.isIdentified()) return false;
				for (int i = 0; i < inputs.length; i++){
					if (ingredient.getClass() == inputs[i]){
						needed[i] -= ingredient.quantity();
						break;
					}
				}
			}
			
			for (int i : needed){
				if (i > 0){
					return false;
				}
			}
			
			return true;
		}
		
		public int cost(ArrayList<Item> ingredients){
			return cost;
		}
		
		@Override
		public Item brew(ArrayList<Item> ingredients) {
			if (!testIngredients(ingredients)) return null;
			
			int[] needed = inQuantity.clone();

			// ★ 1. 记录输入材料的最高等级
			int maxLevel = 0;
			boolean levelKnown = false;
			boolean cursed = false;
			boolean cursedKnown = false;
			Armor.Glyph ag=null;
			Weapon.Enchantment we=null;
			for (Item ingredient : ingredients) {
				if(ingredient instanceof EquipableItem){
					if(ingredient.level()>maxLevel){
						maxLevel=ingredient.level();
					}
					levelKnown=ingredient.levelKnown;
					cursed=ingredient.cursed;
					cursedKnown=ingredient.cursedKnown;
					if(ingredient instanceof Armor a)
						ag=a.glyph;
					if(ingredient instanceof Weapon w)
						we=w.enchantment;
				}
			}
			//int firstLevel = ingredients.get(0).level();

			// ★ 2. 消耗材料（原有逻辑）
			for (Item ingredient : ingredients){
				for (int i = 0; i < inputs.length; i++) {
					if (ingredient.getClass() == inputs[i] && needed[i] > 0) {
						if (needed[i] <= ingredient.quantity()) {
							ingredient.quantity(ingredient.quantity() - needed[i]);
							needed[i] = 0;
						} else {
							needed[i] -= ingredient.quantity();
							ingredient.数量0();
						}
					}
				}
			}

			// ★ 3. 创建产物并继承最高等级
			Item result = sampleOutput(null);
			if (result != null) {
				if(result instanceof EquipableItem){
					result.level(maxLevel);
					result.levelKnown=levelKnown;
					result.cursed=cursed;
					result.cursedKnown=cursedKnown;
					if(result instanceof Armor a)
						a.glyph=ag;
					if(result instanceof Weapon w)
						w.enchantment=we;
				}
			}
			//sample output and real output are identical in this case.
			return result;
			}

		//ingredients are ignored, as output doesn't vary
		public Item sampleOutput(ArrayList<Item> ingredients){
			try {
				Item result = Reflection.newInstance(output);
				result.quantity(outQuantity);
				return result;
			} catch (Exception e) {
				ShatteredPixelDungeon.reportException( e );
				return null;
			}
		}
	}
	
	
	//*******
	// Static members
	//*******

	private static Recipe[] variableRecipes = new Recipe[]{
//			new LiquidMetal.Recipe(),
			new StewedMeat.Recipe(),
	};
	
	private static Recipe[] oneIngredientRecipes = new Recipe[]{
		new Scroll.ScrollToStone(),
		new ExoticPotion.PotionToExotic(),
		new ExoticScroll.ScrollToExotic(),
		new LiquidMetal.Recipe(),
		new ArcaneResin.Recipe(),
		new 护甲修理工具包.Recipe(),
		new BlizzardBrew.Recipe(),
		new InfernalBrew.Recipe(),
		new AquaBrew.Recipe(),
		new ShockingBrew.Recipe(),
		new ElixirOfDragonsBlood.Recipe(),
		new ElixirOfIcyTouch.Recipe(),
		new ElixirOfToxicEssence.Recipe(),
		new ElixirOfFeatherFall.Recipe(),
		new BeaconOfReturning.Recipe(),
		new PhaseShift.Recipe(),
		new TelekineticGrab.Recipe(),
		new SummonElemental.Recipe(),
		new TrinketCatalyst.Recipe(),
		new Trinket.UpgradeTrinket(),
		new 魔力水晶.Recipe(),
		new PotionOfPurity.Recipe(),
		new ScrollOfRemoveCurse.Recipe(),
		new 器灵.Recipe(),
		new 秘银.Recipe(),
		new 红蘑菇.Recipe(),
		new 蓝蘑菇.Recipe(),
		new 绿蘑菇.Recipe(),
		new 血药.Recipe(),
		new Food.Recipe(),
		new 封禁卷轴.Recipe(),
		new 石子.Recipe(),
		new 秘银弹.Recipe(),
		new 暗金弹.Recipe(),

		new 火把神的恩宠.R(),
	};
	
	private static Recipe[] twoIngredientRecipes = new Recipe[]{
		new Blandfruit.CookFruit(),
		new Bomb.EnhanceBomb(),
		new UnstableBrew.Recipe(),
		new CausticBrew.Recipe(),
		new ElixirOfArcaneArmor.Recipe(),
		new ElixirOfAquaticRejuvenation.Recipe(),
		new ElixirOfHoneyedHealing.Recipe(),
		new UnstableSpell.Recipe(),
		new Alchemize.Recipe(),
		new 进级卷轴.Recipe(),
		new 进力药剂.Recipe(),
			new 巨物秘药.Recipe(),
			new ElixirOfMight.Recipe(),
			new 永生秘药.Recipe(),
			new 玄武秘药.Recipe(),
			new 血怒秘药.Recipe(),
			new 圣魄秘药.Recipe(),
			new 暴刹秘药.Recipe(),
			new 燃烧箭矢.Recipe(),
			new 冰霜箭矢.Recipe(),
			new 毒素箭矢.Recipe(),

		new 激泥酞酶.Recipe(),
		new 精纯药液.Recipe(),
		new 结金菱晶.Recipe(),
		new 结能菱晶.Recipe(),
		new 清洁菱晶.Recipe(),
		new 箱引菱晶.Recipe(),
		new 分解菱晶.Recipe(),
			new Recycle.Recipe(),

		new ClothArmor.Recipe(),
		new LeatherArmor.Recipe(),
		new MailArmor.Recipe(),
		new ScaleArmor.Recipe(),
		new PlateArmor.Recipe(),

		new 细剑.Recipe(),
		new 锯齿匕首.Recipe(),
		new Sword.Recipe(),
		new Longsword.Recipe(),
		new ForceCube.Recipe(),
		new Glaive.Recipe(),
		new BattleAxe.Recipe(),
		new Greatsword.Recipe(),
		new Gauntlet.Recipe(),
		new WarScythe.Recipe(),

		new CurseInfusion.Recipe(),
		new ReclaimTrap.Recipe(),
		new WildEnergy.Recipe(),
		new PhantomMeat.R()
	};
	
	private static Recipe[] threeIngredientRecipes = new Recipe[]{
		new Potion.SeedToPotion(),
		new MeatPie.Recipe(),
			new MagicalInfusion.Recipe(),
			new 灵能短弓.Recipe(),
			new 炼金动力十字弩.Recipe(),
			new 圣银十字弩.Recipe(),
			new 高级弹弓.Recipe(),
			new 魔法弹弓.Recipe(),
			new 自然之力.Recipe(),
			new 暗裔短弓.Recipe(),
			new 冰结短弓.Recipe(),
			new 火焰剑.Recipe(),
			new 寒冰镖.Recipe(),
			new 日炎链刃.Recipe(),
			new 虚哭神去.Recipe(),
			new 重锤.Recipe(),
			new AssassinsBlade.Recipe(),
			new 饮血之剑.Recipe(),
			new 海神三叉戟.Recipe(),
			new 猪鲨链球.Recipe(),
			new 星云拳套.Recipe(),
			new 钻石镐.Recipe(),
			new 死神镰刀.Recipe(),
			new 臻冰刃.Recipe(),
			new 地裂镰.Recipe(),
	};
	private static Recipe[] x4IngredientRecipes = new Recipe[]{

	};
	private static Recipe[] x5IngredientRecipes = new Recipe[]{
	};
	private static Recipe[] x6IngredientRecipes = new Recipe[]{

	};
	
	public static ArrayList<Recipe> findRecipes(ArrayList<Item> ingredients){

		ArrayList<Recipe> result = new ArrayList<>();

		for (Recipe recipe : variableRecipes){
			if (recipe.testIngredients(ingredients)){
				result.add(recipe);
			}
		}

		if (ingredients.size() == 1){
			for (Recipe recipe : oneIngredientRecipes){
				if (recipe.testIngredients(ingredients)){
					result.add(recipe);
				}
			}
			
		} else if (ingredients.size() == 2){
			for (Recipe recipe : twoIngredientRecipes){
				if (recipe.testIngredients(ingredients)){
					result.add(recipe);
				}
			}
			
		} else if (ingredients.size() == 3){
			for (Recipe recipe : threeIngredientRecipes){
				if (recipe.testIngredients(ingredients)){
					result.add(recipe);
				}
			}
		}else if (ingredients.size() == 4){
			for (Recipe recipe : x4IngredientRecipes){
				if (recipe.testIngredients(ingredients)){
					result.add(recipe);
				}
			}
		}else if (ingredients.size() == 5){
			for (Recipe recipe : x5IngredientRecipes){
				if (recipe.testIngredients(ingredients)){
					result.add(recipe);
				}
			}
		}else if (ingredients.size() == 6){
			for (Recipe recipe : x6IngredientRecipes){
				if (recipe.testIngredients(ingredients)){
					result.add(recipe);
				}
			}
		}
		
		return result;
	}
	
	public static boolean usableInRecipe(Item item){//可以放入 炼金条件
		//only upgradeable thrown weapons and wands allowed among equipment items

		if (item instanceof EquipableItem&&item.isEquipped(Dungeon.hero))
			return false;
		if(item instanceof Bag)return false;
		//other items can be unidentified, but not cursed
		return true;

	}
}


