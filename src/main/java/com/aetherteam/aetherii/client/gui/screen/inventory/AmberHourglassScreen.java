package com.aetherteam.aetherii.client.gui.screen.inventory;

import com.aetherteam.aetherii.AetherII;
import com.aetherteam.aetherii.client.gui.screen.inventory.recipebook.AmberHourglassRecipeBookComponent;
import com.aetherteam.aetherii.inventory.menu.AmberHourglassMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.client.gui.screens.recipebook.RecipeUpdateListener;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;

public class AmberHourglassScreen extends AbstractContainerScreen<AmberHourglassMenu> implements RecipeUpdateListener {
    private static final ResourceLocation AMBER_HOURGLASS_TEXTURE = ResourceLocation.fromNamespaceAndPath(AetherII.MODID, "textures/gui/menu/amber_hourglass.png");
    private static final ResourceLocation FUEL_BAR_LEFT_SPRITE = ResourceLocation.fromNamespaceAndPath(AetherII.MODID, "container/amber_hourglass/fuel_bar_left");
    private static final ResourceLocation FUEL_BAR_RIGHT_SPRITE = ResourceLocation.fromNamespaceAndPath(AetherII.MODID, "container/amber_hourglass/fuel_bar_right");
    private static final ResourceLocation PROGRESS_BAR_LEFT_SPRITE = ResourceLocation.fromNamespaceAndPath(AetherII.MODID, "container/amber_hourglass/progress_bar_left");
    private static final ResourceLocation PROGRESS_BAR_RIGHT_SPRITE = ResourceLocation.fromNamespaceAndPath(AetherII.MODID, "container/amber_hourglass/progress_bar_right");

    public final AmberHourglassRecipeBookComponent recipeBookComponent;
    private boolean widthTooNarrow;

    public AmberHourglassScreen(AmberHourglassMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        this.recipeBookComponent = new AmberHourglassRecipeBookComponent();
    }

    @Override
    protected void init() {
        super.init();
        this.imageWidth = 176;
        this.imageHeight = 222;
        this.leftPos = (this.width - this.imageWidth) / 2;
        this.topPos = (this.height - this.imageHeight) / 2;
        this.widthTooNarrow = this.width < 379;
        this.recipeBookComponent.init(this.width, this.height, this.minecraft, this.widthTooNarrow, this.menu);
        this.leftPos = this.recipeBookComponent.updateScreenPosition(this.width, this.imageWidth);
        this.addRenderableWidget(new ImageButton(this.leftPos + 9, this.height / 2 - 50, 20, 18, RecipeBookComponent.RECIPE_BUTTON_SPRITES, button -> {
            this.recipeBookComponent.toggleVisibility();
            this.leftPos = this.recipeBookComponent.updateScreenPosition(this.width, this.imageWidth);
            button.setPosition(this.leftPos + 9, this.height / 2 - 50);
        }));
        this.titleLabelX = (this.imageWidth - this.font.width(this.title)) / 2;
        this.inventoryLabelY = this.imageHeight - 94;
    }

    @Override
    protected void containerTick() {
        super.containerTick();
        this.recipeBookComponent.tick();
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        if (this.recipeBookComponent.isVisible() && this.widthTooNarrow) {
            this.renderBackground(guiGraphics, mouseX, mouseY, partialTick);
            this.recipeBookComponent.render(guiGraphics, mouseX, mouseY, partialTick);
        } else {
            super.render(guiGraphics, mouseX, mouseY, partialTick);
            this.recipeBookComponent.render(guiGraphics, mouseX, mouseY, partialTick);
            this.recipeBookComponent.renderGhostRecipe(guiGraphics, this.leftPos, this.topPos, true, partialTick);
        }

        this.renderTooltip(guiGraphics, mouseX, mouseY);
        this.recipeBookComponent.renderTooltip(guiGraphics, this.leftPos, this.topPos, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        int i = this.leftPos;
        int j = this.topPos;
        guiGraphics.blit(AMBER_HOURGLASS_TEXTURE, i, j, 0, 0, this.imageWidth, this.imageHeight);

        if (this.menu.isPowered()) {
            int l = Mth.ceil(this.menu.getPowerProgress() * 19.0F) + 1;
            guiGraphics.blitSprite(FUEL_BAR_LEFT_SPRITE, 4, 20, 0, 20 - l, i + 71, j + 60 + 20 - l, 4, l);
            guiGraphics.blitSprite(FUEL_BAR_RIGHT_SPRITE, 4, 20, 0, 20 - l, i + 101, j + 60 + 20 - l, 4, l);
        }

        int j1 = Mth.ceil(this.menu.getProcessingProgress() * 47.0F);
        guiGraphics.blitSprite(PROGRESS_BAR_LEFT_SPRITE, 28, 47, 0, 0, i + 41, j + 23, 28, j1);
        guiGraphics.blitSprite(PROGRESS_BAR_RIGHT_SPRITE, 28, 47, 0, 0, i + 107, j + 23, 28, j1);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (this.recipeBookComponent.mouseClicked(mouseX, mouseY, button)) {
            return true;
        } else {
            return this.widthTooNarrow && this.recipeBookComponent.isVisible() || super.mouseClicked(mouseX, mouseY, button);
        }
    }

    @Override
    protected void slotClicked(Slot slot, int slotId, int mouseButton, ClickType type) {
        super.slotClicked(slot, slotId, mouseButton, type);
        this.recipeBookComponent.slotClicked(slot);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        return !this.recipeBookComponent.keyPressed(keyCode, scanCode, modifiers) && super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    protected boolean hasClickedOutside(double mouseX, double mouseY, int guiLeft, int guiTop, int mouseButton) {
        boolean flag = mouseX < (double) guiLeft || mouseY < (double) guiTop || mouseX >= (double) (guiLeft + this.imageWidth) || mouseY >= (double) (guiTop + this.imageHeight);
        return this.recipeBookComponent.hasClickedOutside(mouseX, mouseY, this.leftPos, this.topPos, this.imageWidth, this.imageHeight, mouseButton) && flag;
    }

    @Override
    public boolean charTyped(char codePoint, int modifiers) {
        return this.recipeBookComponent.charTyped(codePoint, modifiers) || super.charTyped(codePoint, modifiers);
    }

    @Override
    public void recipesUpdated() {
        this.recipeBookComponent.recipesUpdated();
    }

    @Override
    public RecipeBookComponent getRecipeBookComponent() {
        return this.recipeBookComponent;
    }
}
