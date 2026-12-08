package com.aetherteam.aetherii.client.gui.screen.inventory.recipebook;

import com.aetherteam.aetherii.AetherII;
import com.aetherteam.aetherii.data.resources.registries.AetherIIDataMaps;
import com.aetherteam.aetherii.recipe.recipes.item.HourglassRestoringRecipe;
import net.minecraft.client.gui.components.WidgetSprites;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class AmberHourglassRecipeBookComponent extends RecipeBookComponent {
    private static final WidgetSprites FILTER_SPRITES = new WidgetSprites(
            ResourceLocation.fromNamespaceAndPath(AetherII.MODID, "recipe_book/hourglass_filter_enabled"),
            ResourceLocation.fromNamespaceAndPath(AetherII.MODID, "recipe_book/hourglass_filter_disabled"),
            ResourceLocation.fromNamespaceAndPath(AetherII.MODID, "recipe_book/hourglass_filter_enabled_highlighted"),
            ResourceLocation.fromNamespaceAndPath(AetherII.MODID, "recipe_book/hourglass_filter_disabled_highlighted"));
    private static final Component FILTER_NAME = Component.translatable("gui.aether_ii.recipebook.toggleRecipes.restorable");
    @Nullable
    private Ingredient fuels;

    @Override
    protected void initFilterButtonTextures() {
        this.filterButton.initTextureValues(FILTER_SPRITES);
    }

    @Override
    public void slotClicked(@Nullable Slot slot) {
        super.slotClicked(slot);
        if (slot != null && slot.index < this.menu.getSize()) {
            this.ghostRecipe.clear();
        }
    }

    @Override
    public void setupGhostRecipe(RecipeHolder<?> recipe, List<Slot> slots) {
        this.ghostRecipe.setRecipe(recipe);
        if (recipe.value() instanceof HourglassRestoringRecipe hourglassRecipe) {
            if (!hourglassRecipe.ingredient().isEmpty()) {
                this.ghostRecipe.addIngredient(hourglassRecipe.ingredient(), slots.get(0).x, slots.get(0).y);
            }
            Slot fuelSlot = slots.get(1);
            if (fuelSlot.getItem().isEmpty()) {
                if (this.fuels == null) {
                    this.fuels = Ingredient.of(this.getFuelItems().stream().map(ItemStack::new));
                }
                if (!this.fuels.isEmpty()) {
                    this.ghostRecipe.addIngredient(this.fuels, fuelSlot.x, fuelSlot.y);
                }
            }
            List<ItemStack> out1 = hourglassRecipe.results().output1().list();
            if (!out1.isEmpty()) {
                this.ghostRecipe.addIngredient(Ingredient.of(out1.stream()), slots.get(2).x, slots.get(2).y);
            }
            List<ItemStack> out2 = hourglassRecipe.results().output2().list();
            if (!out2.isEmpty()) {
                this.ghostRecipe.addIngredient(Ingredient.of(out2.stream()), slots.get(3).x, slots.get(3).y);
            }
            List<ItemStack> out3 = hourglassRecipe.results().output3().list();
            if (!out3.isEmpty()) {
                this.ghostRecipe.addIngredient(Ingredient.of(out3.stream()), slots.get(4).x, slots.get(4).y);
            }
        }
    }

    @Override
    protected Component getRecipeFilterName() {
        return FILTER_NAME;
    }

    protected Set<Item> getFuelItems() {
        return BuiltInRegistries.ITEM.getDataMap(AetherIIDataMaps.AMBER_HOURGLASS_FUELS).keySet().stream()
                .map(BuiltInRegistries.ITEM::get)
                .collect(Collectors.toSet());
    }
}
