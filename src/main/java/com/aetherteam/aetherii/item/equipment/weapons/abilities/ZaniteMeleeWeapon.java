package com.aetherteam.aetherii.item.equipment.weapons.abilities;

import com.aetherteam.aetherii.AetherII;
import com.aetherteam.aetherii.entity.attributes.AetherIIAttributes;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.neoforged.neoforge.event.ItemAttributeModifierEvent;

import java.util.*;

public interface ZaniteMeleeWeapon {
    Identifier DAMAGE_MODIFIER_ID = Identifier.fromNamespaceAndPath(AetherII.MODID, "zanite_modified_attack_damage");
    Identifier SLASH_DAMAGE_MODIFIER_ID = Identifier.fromNamespaceAndPath(AetherII.MODID, "zanite_modified_slash_attack_damage");
    Identifier IMPACT_DAMAGE_MODIFIER_ID = Identifier.fromNamespaceAndPath(AetherII.MODID, "zanite_modified_impact_attack_damage");
    Identifier PIERCE_DAMAGE_MODIFIER_ID = Identifier.fromNamespaceAndPath(AetherII.MODID, "zanite_modified_pierce_attack_damage");

    Map<Holder<Attribute>, Identifier> DAMAGE_TYPES = Map.ofEntries(
            Map.entry(AetherIIAttributes.SLASH_DAMAGE, SLASH_DAMAGE_MODIFIER_ID),
            Map.entry(AetherIIAttributes.IMPACT_DAMAGE, IMPACT_DAMAGE_MODIFIER_ID),
            Map.entry(AetherIIAttributes.PIERCE_DAMAGE, PIERCE_DAMAGE_MODIFIER_ID)
    );

    static void updateWeaponAttributes(ItemAttributeModifierEvent event) {
        ItemStack stack = event.getItemStack();
        List<ItemAttributeModifiers.Entry> modifiers = event.getModifiers();

        if (stack.getItem() instanceof ZaniteMeleeWeapon zaniteWeapon) {
            Set<ItemAttributeModifiers.Entry> updatedEntries = new HashSet<>();
            Set<ItemAttributeModifiers.Entry> newEntries = new HashSet<>(zaniteWeapon.increaseDamage(zaniteWeapon.getDamageType(), stack));
            for (ItemAttributeModifiers.Entry newEntry : newEntries) {
                boolean flag = true;
                for (ItemAttributeModifiers.Entry oldEntry : modifiers) {
                    double newAmount = newEntry.modifier().amount();
                    double oldAmount = oldEntry.modifier().amount();
                    if (oldEntry.matches(newEntry.attribute(), newEntry.modifier().id())) {
                        if (oldAmount != newAmount) {
                            updatedEntries.add(newEntry);
                            flag = false;
                        }
                    }
                }
                if (flag) {
                    updatedEntries.add(newEntry);
                }
            }
            for (ItemAttributeModifiers.Entry updatedEntry : updatedEntries) {
                event.replaceModifier(updatedEntry.attribute(), updatedEntry.modifier(), updatedEntry.slot());
            }
        }
    }

    default List<ItemAttributeModifiers.Entry> increaseDamage(Holder<Attribute> typeAttribute, ItemStack stack) {
        List<ItemAttributeModifiers.Entry> modifierEntryList = new ArrayList<>();

        modifierEntryList.add(new ItemAttributeModifiers.Entry(typeAttribute, new AttributeModifier(DAMAGE_TYPES.get(typeAttribute), this.calculateZaniteBuff(stack, 1.5), AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND));
        modifierEntryList.add(new ItemAttributeModifiers.Entry(Attributes.ATTACK_DAMAGE, new AttributeModifier(DAMAGE_MODIFIER_ID, this.calculateZaniteBuff(stack, 1.5), AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND));

        return modifierEntryList;
    }

    default double calculateZaniteBuff(ItemStack stack, double max) {
        double calculation = max * ((double) stack.getDamageValue() / stack.getMaxDamage());
        return Math.ceil(calculation * 2.0) / 2.0;
    }

    Holder<Attribute> getDamageType();
}
