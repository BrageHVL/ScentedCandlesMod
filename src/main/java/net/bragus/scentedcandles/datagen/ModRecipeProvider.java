package net.bragus.scentedcandles.datagen;

import net.bragus.scentedcandles.ScentedCandles;
import net.bragus.scentedcandles.block.ModBlocks;
import net.bragus.scentedcandles.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {

    public ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    public static class Runner extends RecipeProvider.Runner {

        public Runner(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries) {
            super(packOutput, registries);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
            return new ModRecipeProvider(registries, output);
        }

        @Override
        public String getName() {
            return "ScentedCandles recipes";
        }
    }

    @Override
    protected void buildRecipes() {

        // Shaped recipes
        // Candelilla wax block
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CANDELILLA_WAX_BLOCK.get())
                .pattern("CCC")
                .pattern("CCC")
                .pattern("CCC")
                .define('C', ModItems.CANDELILLA_WAX.get())
                .unlockedBy(getHasName(ModItems.CANDELILLA_WAX.get()), has(ModItems.CANDELILLA_WAX.get()))
                .group("candelilla_wax")
                .save(output);

        // Ozokerite block
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.OZOKERITE_BLOCK.get())
                .pattern("OOO")
                .pattern("OOO")
                .pattern("OOO")
                .define('O', ModItems.OZOKERITE.get())
                .unlockedBy(getHasName(ModItems.OZOKERITE.get()), has(ModItems.OZOKERITE.get()))
                .group("ozokerite")
                .save(output);

        // Ozokerite wax block
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.OZOKERITE_WAX_BLOCK.get())
                .pattern("OOO")
                .pattern("OOO")
                .pattern("OOO")
                .define('O', ModItems.OZOKERITE_WAX.get())
                .unlockedBy(getHasName(ModItems.OZOKERITE_WAX.get()), has(ModItems.OZOKERITE_WAX.get()))
                .group("ozokerite")
                .save(output);

        // Golden string
        shaped(RecipeCategory.MISC, ModItems.GOLDEN_STRING.get())
                .pattern(" G ")
                .pattern("GSG")
                .pattern(" G ")
                .define('G', Items.GOLD_NUGGET)
                .define('S', Items.STRING)
                .unlockedBy(getHasName(Items.STRING), has(Items.STRING))
                .save(output);



        // Shapeless recipes
        // Candelilla wax from candelilla
        shapeless(RecipeCategory.MISC, ModItems.CANDELILLA_WAX.get(), 1)
                .requires(ModItems.CANDELILLA)
                .unlockedBy(getHasName(ModItems.CANDELILLA.get()), has(ModItems.CANDELILLA.get()))
                .group("candelilla_wax")
                .save(output, "scentedcandles:candelilla_wax_from_candelilla");

        // Candelilla wax from block
        shapeless(RecipeCategory.MISC, ModItems.CANDELILLA_WAX.get(), 9)
                .requires(ModBlocks.CANDELILLA_WAX_BLOCK)
                .unlockedBy(getHasName(ModBlocks.CANDELILLA_WAX_BLOCK.get()), has(ModBlocks.CANDELILLA_WAX_BLOCK.get()))
                .group("candelilla_wax")
                .save(output, "scentedcandles:candelilla_wax_from_block");

        // Ozokerite from block
        shapeless(RecipeCategory.MISC, ModItems.OZOKERITE.get(), 9)
                .requires(ModBlocks.OZOKERITE_BLOCK)
                .unlockedBy(getHasName(ModBlocks.OZOKERITE_BLOCK.get()), has(ModBlocks.OZOKERITE_BLOCK.get()))
                .group("ozokerite")
                .save(output);

        // Ozokerite wax from block
        shapeless(RecipeCategory.MISC, ModItems.OZOKERITE_WAX.get(), 9)
                .requires(ModBlocks.OZOKERITE_WAX_BLOCK)
                .unlockedBy(getHasName(ModBlocks.OZOKERITE_WAX_BLOCK.get()), has(ModBlocks.OZOKERITE_WAX_BLOCK.get()))
                .group("ozokerite")
                .save(output);

        // Ozokerite wax
        List<ItemLike> OZOKERITE_WAX_SMELTABLES = List.of(ModItems.OZOKERITE);
        oreSmelting(OZOKERITE_WAX_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.OZOKERITE_WAX.get(), 0.25f, 200, "ozokerite");
        oreBlasting(OZOKERITE_WAX_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.OZOKERITE_WAX.get(), 0.25f, 100, "ozokerite");

        // Ozokerite
        List<ItemLike> OZOKERITE_SMELTABLES = List.of(ModBlocks.OZOKERITE_ORE);
        oreSmelting(OZOKERITE_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.OZOKERITE.get(), 0.25f, 200, "ozokerite");
        oreBlasting(OZOKERITE_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.OZOKERITE.get(), 0.25f, 100, "ozokerite");
    }



    @Override
    protected <T extends AbstractCookingRecipe> void oreCooking(AbstractCookingRecipe.Factory<T> factory, List<ItemLike> smeltables,
                                                                RecipeCategory craftingCategory, CookingBookCategory cookingCategory, ItemLike result,
                                                                float experience, int cookingTime, String group, String fromDesc) {
        for(ItemLike itemlike : smeltables) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(itemlike), craftingCategory, cookingCategory, result, experience, cookingTime, factory).group(group).unlockedBy(getHasName(itemlike), has(itemlike))
                    .save(output, ScentedCandles.MOD_ID + ":" + getItemName(result) + fromDesc + "_" + getItemName(itemlike));
        }
    }
}
