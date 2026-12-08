package com.aetherteam.aetherii;

import com.aetherteam.aetherii.block.AetherIIBlocks;
import com.aetherteam.aetherii.block.utility.AmbrosiumCampfireBlock;
import com.aetherteam.aetherii.blockentity.AmberHourglassBlockEntity;
import com.aetherteam.aetherii.blockentity.AmbrosiumCampfireBlockEntity;
import com.aetherteam.aetherii.blockentity.HolystoneSmokerBlockEntity;
import com.aetherteam.aetherii.effect.AetherIIEffects;
import com.aetherteam.aetherii.entity.AetherIIAttributes;
import com.aetherteam.aetherii.entity.AetherIIEntityTypes;
import com.aetherteam.aetherii.inventory.menu.AmberHourglassMenu;
import com.aetherteam.aetherii.inventory.menu.HolystoneSmokerMenu;
import com.aetherteam.aetherii.item.AetherIIItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@PrefixGameTestTemplate(false)
@GameTestHolder(AetherII.MODID)
public class AetherIIGameTests {
    @GameTest(template = "empty", timeoutTicks = 260)
    public static void amberHourglassProcessesZaniteOre(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 2, 2);
        helper.setBlock(pos, AetherIIBlocks.AMBER_HOURGLASS.get());
        AmberHourglassBlockEntity hourglass = helper.getBlockEntity(pos);
        helper.assertTrue(hourglass != null, "AmberHourglassBlockEntity missing");

        hourglass.setItem(0, new ItemStack(AetherIIBlocks.ZANITE_ORE.get()));
        hourglass.setItem(1, new ItemStack(AetherIIItems.GOLDEN_AMBER.get()));

        Player mockPlayer = helper.makeMockPlayer(GameType.SURVIVAL);
        var menu = hourglass.createMenu(1, mockPlayer.getInventory(), mockPlayer);
        helper.assertTrue(menu instanceof AmberHourglassMenu, "Expected AmberHourglassMenu");

        helper.runAfterDelay(210, () -> {
            helper.assertTrue(hourglass.getItem(0).isEmpty(), "Input zanite_ore should be consumed");
            boolean foundGemstone = false;
            for (int slot = 2; slot <= 4; slot++) {
                if (hourglass.getItem(slot).is(AetherIIItems.ZANITE_GEMSTONE.get())) {
                    foundGemstone = true;
                    break;
                }
            }
            helper.assertTrue(foundGemstone, "Amber Hourglass should produce zanite_gemstone");
            helper.succeed();
        });
    }

    @GameTest(template = "empty")
    public static void holystoneSmokerCreatesMenu(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 2, 2);
        helper.setBlock(pos, AetherIIBlocks.HOLYSTONE_SMOKER.get());
        HolystoneSmokerBlockEntity smoker = helper.getBlockEntity(pos);
        helper.assertTrue(smoker != null, "HolystoneSmokerBlockEntity missing");

        Player mockPlayer = helper.makeMockPlayer(GameType.SURVIVAL);
        var menu = smoker.createMenu(1, mockPlayer.getInventory(), mockPlayer);
        helper.assertTrue(menu instanceof HolystoneSmokerMenu, "Expected HolystoneSmokerMenu");
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void ambrosiumCampfireRelightsWithAmbrosium(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 2, 2);
        helper.setBlock(pos.below(), Blocks.STONE);
        helper.setBlock(pos, AetherIIBlocks.AMBROSIUM_CAMPFIRE.get().defaultBlockState().setValue(AmbrosiumCampfireBlock.LIT, false));
        AmbrosiumCampfireBlockEntity campfire = helper.getBlockEntity(pos);
        helper.assertTrue(campfire != null, "AmbrosiumCampfireBlockEntity missing");

        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(AetherIIItems.AMBROSIUM_SHARD.get()));
        BlockPos absPos = helper.absolutePos(pos);
        helper.getLevel().getBlockState(absPos).useItemOn(
                player.getItemInHand(InteractionHand.MAIN_HAND),
                helper.getLevel(),
                player,
                InteractionHand.MAIN_HAND,
                new BlockHitResult(Vec3.atCenterOf(absPos), Direction.UP, absPos, false)
        );
        helper.assertBlockProperty(pos, AmbrosiumCampfireBlock.LIT, true);
        helper.assertTrue(player.getItemInHand(InteractionHand.MAIN_HAND).isEmpty(), "Ambrosium shard should be consumed");
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void portedMobEffectsApply(GameTestHelper helper) {
        Sheep sheep = helper.spawn(EntityType.SHEEP, new BlockPos(2, 2, 2));
        sheep.addEffect(new MobEffectInstance(AetherIIEffects.NATURAL_CAMOUFLAGE, 60));
        sheep.addEffect(new MobEffectInstance(AetherIIEffects.HEALING_OVERFLOW, 60, 4));
        sheep.addEffect(new MobEffectInstance(AetherIIEffects.CARRION_TRAP, 60));
        sheep.addEffect(new MobEffectInstance(AetherIIEffects.GRAVITATIONAL_PULL, 60));

        helper.assertTrue(sheep.hasEffect(AetherIIEffects.NATURAL_CAMOUFLAGE), "Natural Camouflage missing");
        helper.assertTrue(sheep.hasEffect(AetherIIEffects.HEALING_OVERFLOW), "Healing Overflow missing");
        helper.assertTrue(sheep.getAttributeValue(Attributes.MAX_ABSORPTION) >= 8.0, "Max absorption modifier missing");
        helper.assertTrue(sheep.getAbsorptionAmount() >= 4.0F, "Healing overflow absorption missing");
        helper.assertTrue(sheep.getAttributeValue(Attributes.GRAVITY) > 0.5, "Gravitational pull gravity modifier missing");

        var aerbunny = helper.spawn(AetherIIEntityTypes.AERBUNNY.get(), new BlockPos(2, 2, 2));
        aerbunny.addEffect(new MobEffectInstance(AetherIIEffects.VULNERABILITY, 60));
        helper.assertTrue(aerbunny.getAttributeValue(AetherIIAttributes.SLASH_RESISTANCE) < 0.0, "Vulnerability slash resistance missing");

        float healthBefore = sheep.getHealth();
        sheep.addEffect(new MobEffectInstance(AetherIIEffects.ELECTRIC_SHOCK, 1, 0));
        helper.runAfterDelay(2, () -> {
            helper.assertTrue(sheep.getHealth() < healthBefore, "Electric Shock should damage entity");
            helper.succeed();
        });
    }
}
