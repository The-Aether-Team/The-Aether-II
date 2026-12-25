package com.aetherteam.aetherii.world.density;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.KeyDispatchDataCodec;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.synth.NormalNoise;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class NormalNoiseFunction implements DensityFunction {
    public static final KeyDispatchDataCodec<NormalNoiseFunction> CODEC = KeyDispatchDataCodec.of(RecordCodecBuilder.mapCodec(
            p_208798_ -> p_208798_.group(
                            NormalNoise.NoiseParameters.DIRECT_CODEC.fieldOf("noise").forGetter((func) -> func.params),
                            Codec.DOUBLE.fieldOf("xz_scale").forGetter((func) -> func.xzScale),
                            Codec.DOUBLE.fieldOf("y_scale").forGetter((func) -> func.yScale),
                            Codec.LONG.fieldOf("seed").forGetter((func) -> func.seed)
                    )
                    .apply(p_208798_, NormalNoiseFunction::new)));

    @Nullable
    public NormalNoise noise = null;
    private static final Map<Long, NormalNoiseVisitor> VISITORS = new HashMap<>();
    // This is used before the seed is initialized, for methods such as DensityFunction#maxValue
    private final NormalNoise fakeNoise;
    public final NormalNoise.NoiseParameters params;
    private final long seed;
    private final double xzScale;
    private final double yScale;

    public NormalNoiseFunction(NormalNoise.NoiseParameters params, double xzScale, double yScale, long seed) {
        this.seed = seed;
        this.params = params;
        this.xzScale = xzScale;
        this.yScale = yScale;
        this.fakeNoise = NormalNoise.create(new WorldgenRandom(new LegacyRandomSource(seed)), params);
    }

    public double compute(FunctionContext context) {
        if (this.noise == null) {
            throw new NullPointerException("NormalNoiseFunction has not been initialized yet! Please initialize by running mapAll on this function or a parent function with a PerlinNoiseVisitor!");
        } else {
            return this.noise.getValue((double)context.blockX() * this.xzScale, (double)context.blockY() * this.yScale, (double)context.blockZ() * this.xzScale);
        }
    }

    @Override
    public void fillArray(double[] array, ContextProvider contextProvider) {
        contextProvider.fillAllDirectly(array, this);
    }

    @Override
    public DensityFunction mapAll(Visitor visitor) {
        return visitor.apply(this);
    }

    @Override
    public double minValue() {
        return -this.maxValue();
    }

    @Override
    public double maxValue() {
        if (this.noise != null) {
            return this.noise.maxValue();
        } else {
            return this.fakeNoise.maxValue();
        }
    }

    public NormalNoiseFunction initialize(Function<Long, RandomSource> rand) {
        this.noise = NormalNoise.create(rand.apply(this.seed), this.params);
        return this;
    }

    public static NormalNoiseVisitor createOrGetVisitor(long seed) {
        return VISITORS.computeIfAbsent(seed, l -> new NormalNoiseVisitor(noise -> {
            if (noise.initialized()) {
                return noise;
            } else {
                return noise.initialize(offset -> new WorldgenRandom(new LegacyRandomSource((l + offset))));
            }
        }));
    }

    public boolean initialized() {
        return this.noise != null;
    }

    @Override
    public KeyDispatchDataCodec<? extends DensityFunction> codec() {
        return CODEC;
    }

    public record NormalNoiseVisitor(UnaryOperator<NormalNoiseFunction> operator) implements DensityFunction.Visitor {
        @Override
        public DensityFunction apply(DensityFunction function) {
            if (function instanceof NormalNoiseFunction pnf) {
                return operator.apply(pnf);
            }
            return function;
        }
    }
}
