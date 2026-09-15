package archives.tater.drinkingflask.datagen;

import archives.tater.drinkingflask.registry.DrinkingFlaskItemTags;
import archives.tater.drinkingflask.registry.DrinkingFlaskItems;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;

import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;

import java.util.concurrent.CompletableFuture;

public class DFRecipeGenerator extends RecipeProvider {


    private final HolderGetter<Item> itemLookup;

    protected DFRecipeGenerator(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
        itemLookup = recipeOutput.lookup(Registries.ITEM);
    }

    @Override
    public void buildRecipes() {
        shaped(RecipeCategory.TOOLS, DrinkingFlaskItems.DRINKING_FLASK)
                .pattern(" % ")
                .pattern("#$#")
                .pattern(" # ")
                .define('%', ConventionalItemTags.IRON_INGOTS)
                .define('$', Items.HONEYCOMB)
                .define('#', Ingredient.of(itemLookup.getOrThrow(DrinkingFlaskItemTags.FLASK_MATERIAL)))
                .unlockedBy("has_material", has(DrinkingFlaskItemTags.FLASK_MATERIAL))
                .save(output);

        shaped(RecipeCategory.TOOLS, DrinkingFlaskItems.PHANTOM_DRINKING_FLASK)
                .pattern(" % ")
                .pattern("#$#")
                .pattern(" # ")
                .define('%', ConventionalItemTags.IRON_INGOTS)
                .define('$', Items.HONEYCOMB)
                .define('#', Items.PHANTOM_MEMBRANE)
                .unlockedBy(getHasName(DrinkingFlaskItems.DRINKING_FLASK), has(DrinkingFlaskItems.DRINKING_FLASK))
                .save(output);
    }

    public static class Provider extends FabricRecipeProvider {

        public Provider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
            super(output, registriesFuture);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
            return new DFRecipeGenerator(recipes, advancements);
        }
    }
}
