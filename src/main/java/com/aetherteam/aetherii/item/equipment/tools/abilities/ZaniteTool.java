package com.aetherteam.aetherii.item.equipment.tools.abilities;

import com.aetherteam.aetherii.AetherII;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.neoforged.neoforge.event.ItemAttributeModifierEvent;

import java.util.List;

public interface ZaniteTool {
    Identifier MINING_EFFICIENCY_MODIFIER_ID = Identifier.fromNamespaceAndPath(AetherII.MODID, "zanite_modified_mining_efficiency");

    static void updateToolAttributes(ItemAttributeModifierEvent event) {
        ItemStack stack = event.getItemStack();
        List<ItemAttributeModifiers.Entry> modifiers = event.getModifiers();

        if (stack.getItem() instanceof ZaniteTool zaniteTool) {
            ItemAttributeModifiers.Entry updatedEntry = null;
            ItemAttributeModifiers.Entry newEntry = zaniteTool.increaseSpeed(stack);
            double newAmount = newEntry.modifier().amount();
            boolean flag = true;
            for (ItemAttributeModifiers.Entry oldEntry : modifiers) {
                double oldAmount = oldEntry.modifier().amount();
                if (oldEntry.matches(newEntry.attribute(), newEntry.modifier().id())) {
                    if (oldAmount != newAmount) {
                        updatedEntry = newEntry;
                    }
                    flag = false;
                }
            }
            if (flag) {
                updatedEntry = newEntry;
            }
            if (updatedEntry != null) {
                event.replaceModifier(updatedEntry.attribute(), updatedEntry.modifier(), updatedEntry.slot());
            }
        }
    }

    default ItemAttributeModifiers.Entry increaseSpeed(ItemStack stack) {
        return new ItemAttributeModifiers.Entry(Attributes.BLOCK_BREAK_SPEED, new AttributeModifier(MINING_EFFICIENCY_MODIFIER_ID, this.calculateZaniteBuff(stack, 1.5), AttributeModifier.Operation.ADD_MULTIPLIED_BASE), EquipmentSlotGroup.MAINHAND); //todo this needs to display a tooltip even when 0
    }

    default double calculateZaniteBuff(ItemStack stack, double max) {
        double calculation = max * ((double) stack.getDamageValue() / stack.getMaxDamage());
        return Math.ceil(calculation * 100.0) / 100.0;
    }
}
