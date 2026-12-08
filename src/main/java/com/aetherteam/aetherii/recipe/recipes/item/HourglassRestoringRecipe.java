package com.aetherteam.aetherii.recipe.recipes.item;

import com.aetherteam.aetherii.block.AetherIIBlocks;
import com.aetherteam.aetherii.recipe.book.AmberHourglassBookCategory;
import com.aetherteam.aetherii.recipe.input.SingleRecipeInputWithRandom;
import com.aetherteam.aetherii.recipe.recipes.AetherIIRecipeTypes;
import com.aetherteam.aetherii.recipe.recipes.OutputEntry;
import com.aetherteam.aetherii.recipe.serializer.AetherIIRecipeSerializers;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.List;

public class HourglassRestoringRecipe implements Recipe<SingleRecipeInputWithRandom> {
    protected final String group;
    protected final AmberHourglassBookCategory category;
    private final Ingredient ingredient;
    private final HourglassOutput results;
    protected final float experience;
    protected final int processingTime;

    public HourglassRestoringRecipe(String group, AmberHourglassBookCategory category, Ingredient ingredient, HourglassOutput results, float experience, int processingTime) {
        this.group = group;
        this.category = category;
        this.ingredient = ingredient;
        this.results = results;
        this.experience = experience;
        this.processingTime = processingTime;
    }

    @Override
    public String getGroup() {
        return this.group;
    }

    public AmberHourglassBookCategory category() {
        return this.category;
    }

    public Ingredient ingredient() {
        return this.ingredient;
    }

    public HourglassOutput results() {
        return this.results;
    }

    public float experience() {
        return this.experience;
    }

    public int processingTime() {
        return this.processingTime;
    }

    @Override
    public boolean matches(SingleRecipeInputWithRandom input, Level level) {
        return this.ingredient().test(input.item());
    }

    @Override
    public ItemStack assemble(SingleRecipeInputWithRandom input, HolderLookup.Provider registries) {
        return this.results.output1().process(input.randomSource());
    }

    public List<ItemStack> assembleOutputs(SingleRecipeInputWithRandom input) {
        List<ItemStack> outputs = new ArrayList<>();
        outputs.add(0, this.results.output1().process(input.randomSource()));
        outputs.add(1, this.results.output2().process(input.randomSource()));
        outputs.add(2, this.results.output3().process(input.randomSource()));
        return outputs;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        NonNullList<Ingredient> list = NonNullList.create();
        list.add(this.ingredient);
        return list;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        for (OutputEntry.BaseEntry entry : List.of(this.results.output2(), this.results.output1(), this.results.output3())) {
            List<ItemStack> stacks = entry.list();
            if (!stacks.isEmpty()) {
                return stacks.getFirst();
            }
        }
        return ItemStack.EMPTY;
    }

    @Override
    public ItemStack getToastSymbol() {
        return new ItemStack(AetherIIBlocks.AMBER_HOURGLASS.get());
    }

    @Override
    public RecipeType<?> getType() {
        return AetherIIRecipeTypes.HOURGLASS_RESTORING.get();
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return AetherIIRecipeSerializers.HOURGLASS_RESTORING.get();
    }

    public record HourglassOutput(OutputEntry.BaseEntry output1, OutputEntry.BaseEntry output2, OutputEntry.BaseEntry output3) {
        public static final Codec<HourglassOutput> CODEC = RecordCodecBuilder.create(builder -> builder.group(
                OutputEntry.ENTRY_CODEC.fieldOf("output_1").forGetter(HourglassOutput::output1),
                OutputEntry.ENTRY_CODEC.fieldOf("output_2").forGetter(HourglassOutput::output2),
                OutputEntry.ENTRY_CODEC.fieldOf("output_3").forGetter(HourglassOutput::output3)
        ).apply(builder, HourglassOutput::new));
        public static final StreamCodec<RegistryFriendlyByteBuf, HourglassOutput> STREAM_CODEC = StreamCodec.composite(
                OutputEntry.ENTRY_STREAM_CODEC, HourglassOutput::output1,
                OutputEntry.ENTRY_STREAM_CODEC, HourglassOutput::output2,
                OutputEntry.ENTRY_STREAM_CODEC, HourglassOutput::output3,
                HourglassOutput::new
        );
    }

    public static class Serializer implements RecipeSerializer<HourglassRestoringRecipe> {
        private final MapCodec<HourglassRestoringRecipe> codec = RecordCodecBuilder.mapCodec(i -> i.group(
                Codec.STRING.optionalFieldOf("group", "").forGetter(HourglassRestoringRecipe::getGroup),
                AmberHourglassBookCategory.CODEC.fieldOf("category").orElse(AmberHourglassBookCategory.RESTORATION).forGetter(HourglassRestoringRecipe::category),
                Ingredient.CODEC_NONEMPTY.fieldOf("ingredient").forGetter(HourglassRestoringRecipe::ingredient),
                HourglassOutput.CODEC.fieldOf("results").forGetter(HourglassRestoringRecipe::results),
                Codec.FLOAT.fieldOf("experience").orElse(0.0F).forGetter(HourglassRestoringRecipe::experience),
                Codec.INT.fieldOf("processing_time").orElse(200).forGetter(HourglassRestoringRecipe::processingTime)
        ).apply(i, HourglassRestoringRecipe::new));

        private final StreamCodec<RegistryFriendlyByteBuf, HourglassRestoringRecipe> streamCodec = StreamCodec.composite(
                ByteBufCodecs.STRING_UTF8, HourglassRestoringRecipe::getGroup,
                AmberHourglassBookCategory.STREAM_CODEC, HourglassRestoringRecipe::category,
                Ingredient.CONTENTS_STREAM_CODEC, HourglassRestoringRecipe::ingredient,
                HourglassOutput.STREAM_CODEC, HourglassRestoringRecipe::results,
                ByteBufCodecs.FLOAT, HourglassRestoringRecipe::experience,
                ByteBufCodecs.INT, HourglassRestoringRecipe::processingTime,
                HourglassRestoringRecipe::new
        );

        @Override
        public MapCodec<HourglassRestoringRecipe> codec() {
            return this.codec;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, HourglassRestoringRecipe> streamCodec() {
            return this.streamCodec;
        }
    }
}
