package com.aetherteam.aetherii.recipe.recipes;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.util.random.WeightedEntry;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class OutputEntry {
    public static final Codec<BaseEntry> ENTRY_CODEC = EntryType.CODEC.dispatch(BaseEntry::type, type -> type.codec.fieldOf("value"));
    public static final StreamCodec<RegistryFriendlyByteBuf, BaseEntry> ENTRY_STREAM_CODEC = EntryType.STREAM_CODEC.dispatch(BaseEntry::type, type -> type.streamCodec);

    public record ListEntry(SimpleWeightedRandomList<BaseEntry> entries) implements BaseEntry {
        public static final Codec<ListEntry> CODEC = SimpleWeightedRandomList.wrappedCodecAllowingEmpty(Codec.lazyInitialized(() -> OutputEntry.ENTRY_CODEC)).xmap(ListEntry::new, ListEntry::entries);
        public static final StreamCodec<RegistryFriendlyByteBuf, ListEntry> STREAM_CODEC = ByteBufCodecs.fromCodecWithRegistries(CODEC);

        @Override
        public List<ItemStack> list() {
            List<ItemStack> stacks = new ArrayList<>();
            this.entries().unwrap().stream().map(WeightedEntry.Wrapper::data).forEach((baseEntry) -> stacks.addAll(baseEntry.list()));
            return stacks;
        }

        @Override
        public ItemStack process(RandomSource random) {
            return this.entries().getRandomValue(random).map((entry) -> entry.process(random)).orElse(ItemStack.EMPTY);
        }

        @Override
        public EntryType type() {
            return EntryType.LIST;
        }
    }

    public record ItemEntry(ItemStack stack) implements BaseEntry {
        public static final Codec<ItemEntry> CODEC = ItemStack.CODEC.xmap(ItemEntry::new, ItemEntry::stack);
        public static final StreamCodec<RegistryFriendlyByteBuf, ItemEntry> STREAM_CODEC = ItemStack.STREAM_CODEC.map(ItemEntry::new, ItemEntry::stack);

        public ItemEntry(ItemLike itemLike) {
            this(new ItemStack(itemLike.asItem()));
        }

        @Override
        public List<ItemStack> list() {
            return List.of(this.stack());
        }

        @Override
        public ItemStack process(RandomSource random) {
            return this.stack().copy();
        }

        @Override
        public EntryType type() {
            return EntryType.ITEM;
        }
    }

    public record EmptyEntry() implements BaseEntry {
        public static final Codec<EmptyEntry> CODEC = Codec.unit(new EmptyEntry());
        public static final StreamCodec<RegistryFriendlyByteBuf, EmptyEntry> STREAM_CODEC = StreamCodec.unit(new EmptyEntry());

        @Override
        public List<ItemStack> list() {
            return List.of();
        }

        @Override
        public ItemStack process(RandomSource random) {
            return ItemStack.EMPTY;
        }

        @Override
        public EntryType type() {
            return EntryType.EMPTY;
        }
    }

    public interface BaseEntry {
        List<ItemStack> list();

        ItemStack process(RandomSource random);

        EntryType type();
    }

    public enum EntryType implements StringRepresentable {
        LIST(ListEntry.CODEC, ListEntry.STREAM_CODEC),
        ITEM(ItemEntry.CODEC, ItemEntry.STREAM_CODEC),
        EMPTY(EmptyEntry.CODEC, EmptyEntry.STREAM_CODEC);

        public static final StringRepresentable.EnumCodec<EntryType> CODEC = StringRepresentable.fromEnum(EntryType::values);
        public static final StreamCodec<RegistryFriendlyByteBuf, EntryType> STREAM_CODEC = ByteBufCodecs.fromCodecWithRegistries(CODEC);
        final Codec<? extends BaseEntry> codec;
        final StreamCodec<RegistryFriendlyByteBuf, ? extends BaseEntry> streamCodec;

        EntryType(Codec<? extends BaseEntry> codec, StreamCodec<RegistryFriendlyByteBuf, ? extends BaseEntry> streamCodec) {
            this.codec = codec;
            this.streamCodec = streamCodec;
        }

        @Override
        public String getSerializedName() {
            return this.name().toLowerCase(Locale.ROOT);
        }
    }
}
