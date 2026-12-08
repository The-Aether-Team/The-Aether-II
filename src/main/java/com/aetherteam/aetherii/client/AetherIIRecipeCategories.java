package com.aetherteam.aetherii.client;

import com.aetherteam.aetherii.inventory.AetherIIRecipeBookTypes;
import com.aetherteam.aetherii.recipe.book.AmberHourglassBookCategory;
import com.aetherteam.aetherii.recipe.builder.book.AltarBookCategory;
import com.aetherteam.aetherii.recipe.recipes.AetherIIRecipeTypes;
import com.aetherteam.aetherii.recipe.recipes.item.AltarEnchantingRecipe;
import com.aetherteam.aetherii.recipe.recipes.item.HourglassRestoringRecipe;
import com.google.common.base.Suppliers;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.RecipeBookCategories;
import net.neoforged.neoforge.client.event.RegisterRecipeBookCategoriesEvent;

import java.util.function.Supplier;

public class AetherIIRecipeCategories {
    public static final Supplier<RecipeBookCategories> ALTAR_SEARCH = Suppliers.memoize(() -> RecipeBookCategories.valueOf("AETHER_II_ALTAR_SEARCH"));
    public static final Supplier<RecipeBookCategories> ALTAR_FOOD = Suppliers.memoize(() -> RecipeBookCategories.valueOf("AETHER_II_ALTAR_FOOD"));
    public static final Supplier<RecipeBookCategories> ALTAR_BLOCKS = Suppliers.memoize(() -> RecipeBookCategories.valueOf("AETHER_II_ALTAR_BLOCKS"));
    public static final Supplier<RecipeBookCategories> ALTAR_REPAIR = Suppliers.memoize(() -> RecipeBookCategories.valueOf("AETHER_II_ALTAR_REPAIR"));
    public static final Supplier<RecipeBookCategories> ALTAR_MISC = Suppliers.memoize(() -> RecipeBookCategories.valueOf("AETHER_II_ALTAR_MISC"));

    public static final Supplier<RecipeBookCategories> AMBER_HOURGLASS_SEARCH = Suppliers.memoize(() -> RecipeBookCategories.valueOf("AETHER_II_AMBER_HOURGLASS_SEARCH"));
    public static final Supplier<RecipeBookCategories> AMBER_HOURGLASS_RESTORATION = Suppliers.memoize(() -> RecipeBookCategories.valueOf("AETHER_II_AMBER_HOURGLASS_RESTORATION"));
    public static final Supplier<RecipeBookCategories> AMBER_HOURGLASS_UNCRAFTING = Suppliers.memoize(() -> RecipeBookCategories.valueOf("AETHER_II_AMBER_HOURGLASS_UNCRAFTING"));

    public static void registerRecipeCategories(RegisterRecipeBookCategoriesEvent event) {
        // Altar Enchanting
        event.registerBookCategories(AetherIIRecipeBookTypes.ALTAR, ImmutableList.of(ALTAR_SEARCH.get(), ALTAR_FOOD.get(), ALTAR_BLOCKS.get(), ALTAR_REPAIR.get(), ALTAR_MISC.get()));
        event.registerAggregateCategory(ALTAR_SEARCH.get(), ImmutableList.of(ALTAR_FOOD.get(), ALTAR_BLOCKS.get(), ALTAR_REPAIR.get(), ALTAR_MISC.get()));
        event.registerRecipeCategoryFinder(AetherIIRecipeTypes.ALTAR_ENCHANTING.get(), recipe -> {
            if (recipe.value() instanceof AltarEnchantingRecipe altarEnchantingRecipe) {
                if (altarEnchantingRecipe.category() == AltarBookCategory.FOOD) {
                    return ALTAR_FOOD.get();
                } else if (altarEnchantingRecipe.category() == AltarBookCategory.BLOCKS) {
                    return ALTAR_BLOCKS.get();
                } else if (altarEnchantingRecipe.category() == AltarBookCategory.REPAIRING) {
                    return ALTAR_REPAIR.get();
                }
            }
            return ALTAR_MISC.get();
        });

        // Amber Hourglass
        event.registerBookCategories(AetherIIRecipeBookTypes.AMBER_HOURGLASS, ImmutableList.of(AMBER_HOURGLASS_SEARCH.get(), AMBER_HOURGLASS_RESTORATION.get(), AMBER_HOURGLASS_UNCRAFTING.get()));
        event.registerAggregateCategory(AMBER_HOURGLASS_SEARCH.get(), ImmutableList.of(AMBER_HOURGLASS_RESTORATION.get(), AMBER_HOURGLASS_UNCRAFTING.get()));
        event.registerRecipeCategoryFinder(AetherIIRecipeTypes.HOURGLASS_RESTORING.get(), recipe -> {
            if (recipe.value() instanceof HourglassRestoringRecipe hourglassRecipe && hourglassRecipe.category() == AmberHourglassBookCategory.UNCRAFTING) {
                return AMBER_HOURGLASS_UNCRAFTING.get();
            }
            return AMBER_HOURGLASS_RESTORATION.get();
        });
    }
}
