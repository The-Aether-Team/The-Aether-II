package com.aetherteam.aetherii.world.feature.modifier;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerChunkCache;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementFilter;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

import java.util.List;

public class CarverNoiseFilter extends PlacementFilter {
    public static final MapCodec<CarverNoiseFilter> CODEC = RecordCodecBuilder.mapCodec(
            instance -> instance.group(
                    Entry.CODEC.listOf().fieldOf("entries").forGetter(filter -> filter.entries)
            ).apply(instance, CarverNoiseFilter::new));
    private final List<Entry> entries;

    protected CarverNoiseFilter(List<Entry> entries) {
        this.entries = entries;
    }

    public CarverNoiseFilter(Entry... entries) {
        this.entries = List.of(entries);
    }

    @Override
    protected boolean shouldPlace(PlacementContext context, RandomSource random, BlockPos pos) {
        if (context.getLevel().getChunkSource() instanceof ServerChunkCache serverChunkCache) {
            RandomState randomState = serverChunkCache.randomState();
            for (Entry entry : this.entries) {
                NormalNoise noise = randomState.getOrCreateNoise(entry.noise());
                double value = noise.getValue(pos.getX(), 0.0, pos.getZ());
                if (value >= entry.minThreshold() && value <= entry.maxThreshold()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public PlacementModifierType<?> type() {
        return AetherIIPlacementModifierTypes.CARVER_NOISE_FILTER.get();
    }

    public record Entry(ResourceKey<NormalNoise.NoiseParameters> noise, double minThreshold, double maxThreshold) {
        public static final Codec<Entry> CODEC = RecordCodecBuilder.create(
                instance -> instance.group(
                        ResourceKey.codec(Registries.NOISE).fieldOf("noise").forGetter(Entry::noise),
                        Codec.DOUBLE.fieldOf("min_threshold").forGetter(Entry::minThreshold),
                        Codec.DOUBLE.fieldOf("max_threshold").forGetter(Entry::maxThreshold)
                ).apply(instance, Entry::new));
    }
}
