package net.player005.vegandelightfabric.recipe_manipulation;

import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.ShapedRecipe;

import java.util.*;
import java.util.stream.Stream;

/**
 * A helper class for modifying recipes easily.
 */
public class ModificationHelper {

    private final RecipeHolder<?> recipeHolder;

    public ModificationHelper(RecipeHolder<?> recipe) {
        this.recipeHolder = recipe;
    }

    /**
     * Tries to remove the given ingredient from the recipe.
     * Only works for recipes with a mutable ingredient list.
     */
    public void removeIngredient(Ingredient ingredient) {
        var recipe = recipeHolder.value();
        var ingredients = getMutableIngredients(recipe);
        if (ingredients != null) {
            ingredients.remove(ingredient);
        }
    }

    /**
     * Tries to add another ingredient to the recipe.
     * Only works for recipes with a mutable ingredient list.
     */
    public void addIngredient(Ingredient ingredient) {
        var recipe = recipeHolder.value();
        var ingredients = getMutableIngredients(recipe);
        if (!ingredients.isEmpty()) {
            ingredients.add(Optional.of(ingredient));
        }
    }

    /**
     * Add an alternative to matching items.
     */
    public void addAlternative(Item original, Ingredient alternative) {
        var recipe = recipeHolder.value();
        var ingredients = getMutableIngredients(recipe);
        // return if we can't modify the ingredients
        // if the ingredient list is null, we can't modify it
        if (ingredients == null || ingredients.isEmpty()) return;
        var copy = new ArrayList<>(ingredients);

        for (int i = 0; i < ingredients.size(); i++) {
            var elem = ingredients.get(i);
            if (elem.isEmpty()) continue;
            Ingredient ing = elem.get();

            // match by existing stacks
            boolean matches = Arrays.asList(ing.values.stream().toArray()).contains(original);
            // if (!matches) continue;

            List<Item> merged = Stream.concat(
                    ing.values.stream().map(Holder::value).map(stack -> stack.getDefaultInstance().getItem()),
                    alternative.values.stream().map(Holder::value).map(stack -> stack.getDefaultInstance().getItem())
            ).distinct().toList();
            Ingredient newIngredient = Ingredient.of(merged.stream());
            ingredients.set(i, Optional.of(newIngredient));
        }
    }

    //    public void addAlternative(Item original, Ingredient.Value alternative) {
//        for (Ingredient ingredient : recipeHolder.value().getIngredients()) {
//            for (ItemStack item : ingredient.getItems()) {
//                if (item.is(original)) addIngredientValue(ingredient, alternative);
//            }
//
//            Ingredient newIngredient = Ingredient.of(merged.stream());
//            ingredients.set(i, newIngredient);
//        }
//    }

    /**
     * Add an alternative to matching items.
     */
    public void addAlternative(Item original, Item alternative) {
        addAlternative(original, Ingredient.of(alternative));
    }

    /**
     * Add an alternative to matching items.
     */
//    public void addAlternative(Item original, TagKey<Item> alternative) {
//        addAlternative(original, Ingredient.of(alternative));
//    }

    /**
     * Removes a given item alternative from the ingredient.
     */
    public void removeIngredientValue(Ingredient ingredient, Item toRemove) {
        List<Item> filtered = ingredient.values.stream()
                .filter(stack -> !stack.equals(toRemove)).map(
                        Holder::value
                ).map(item -> item.getDefaultInstance().getItem()
                ).toList();
        Ingredient newIngredient = Ingredient.of(filtered.stream());
        replaceIngredient(recipeHolder.value(), ingredient, newIngredient);
    }

    /**
     * Adds an ItemStack as an alternative to the given ingredient.
     */
    public void addIngredientValue(Ingredient ingredient, ItemStack toAdd) {
        if (ingredient.values.stream().anyMatch(stack -> ItemStack.isSameItem(stack.value().getDefaultInstance(), toAdd))) return;
        List<Item> merged = Stream.concat(
                ingredient.values.stream().map(Holder::value).map(stack -> stack.getDefaultInstance().getItem()),
                Stream.of(toAdd.getItem())
        ).toList();
        Ingredient newIngredient = Ingredient.of(merged.stream());
    }

    private void replaceIngredient(Recipe<?> recipe, Ingredient oldIng, Ingredient newIng) {
        var ingredients = getMutableIngredients(recipe);
        var copy = new ArrayList<>(ingredients);
        if (copy == null) return;
        for (int i = 0; i < ingredients.size(); i++) {
            if (ingredients.get(i).equals(oldIng)) {
                copy.set(i, Optional.of((newIng)) );
            }
        }
        ingredients.clear();
        ingredients.addAll(copy);
    }

    /**
     * Returns a mutable list of ingredients for the recipe, if possible.
     */
    private List<Optional<Ingredient>> getMutableIngredients(Recipe<?> recipe) {
        if (recipe instanceof ShapedRecipe shaped) {
            // In modern Mojmap, getIngredients() returns a Optional<List<Ingredient>> which is mutable
            return shaped.pattern.ingredients;
        }
        // TODO: handle other recipe types if you need them to be editable
        return Collections.emptyList();
        // return List(Optional.<Ingredient>empty());
    }

    private static boolean containsStack(List<ItemStack> list, ItemStack stack) {
        for (ItemStack s : list) {
            if (ItemStack.isSameItem(s, stack)) {
                return true;
            }
        }
        return false;
    }

    public RecipeHolder<?> getRecipeHolder() {
        return recipeHolder;
    }
}
