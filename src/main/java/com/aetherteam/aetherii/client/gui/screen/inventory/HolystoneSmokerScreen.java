package com.aetherteam.aetherii.client.gui.screen.inventory;

import com.aetherteam.aetherii.AetherII;
import com.aetherteam.aetherii.inventory.menu.HolystoneSmokerMenu;
import net.minecraft.client.gui.screens.inventory.AbstractFurnaceScreen;
import net.minecraft.client.gui.screens.recipebook.SmokingRecipeBookComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class HolystoneSmokerScreen extends AbstractFurnaceScreen<HolystoneSmokerMenu> {
    private static final ResourceLocation SMOKER_GUI_TEXTURES = ResourceLocation.fromNamespaceAndPath(AetherII.MODID, "textures/gui/menu/holystone_furnace.png");
    private static final ResourceLocation LIT_PROGRESS_TEXTURE = ResourceLocation.withDefaultNamespace("container/smoker/lit_progress");
    private static final ResourceLocation BURN_PROGRESS_TEXTURE = ResourceLocation.withDefaultNamespace("container/smoker/burn_progress");

    public HolystoneSmokerScreen(HolystoneSmokerMenu menu, Inventory inventory, Component title) {
        super(menu, new SmokingRecipeBookComponent(), inventory, title, SMOKER_GUI_TEXTURES, LIT_PROGRESS_TEXTURE, BURN_PROGRESS_TEXTURE);
    }
}
