package com.aetherteam.aetherii.world.feature.configuration;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.ProcessorRule;

import java.util.List;

public record ProcessorOreConfiguration(List<ProcessorRule> processorRules, int size, float discardChanceOnAirExposure) implements FeatureConfiguration {
    public static final Codec<ProcessorOreConfiguration> CODEC = RecordCodecBuilder.create((i) -> i.group(
            Codec.list(ProcessorRule.CODEC).fieldOf("processor_rules").forGetter((c) -> c.processorRules),
            Codec.intRange(0, 64).fieldOf("size").forGetter((c) -> c.size),
            Codec.floatRange(0.0F, 1.0F).fieldOf("discard_chance_on_air_exposure").forGetter((c) -> c.discardChanceOnAirExposure)
    ).apply(i, ProcessorOreConfiguration::new));

    public ProcessorOreConfiguration(List<ProcessorRule> processorRules, int size) {
        this(processorRules, size, 0.0F);
    }

    public ProcessorOreConfiguration(ProcessorRule processorRule, int size, float discardChanceOnAirExposure) {
        this(ImmutableList.of(processorRule), size, discardChanceOnAirExposure);
    }

    public ProcessorOreConfiguration(ProcessorRule processorRule, int size) {
        this(ImmutableList.of(processorRule), size, 0.0F);
    }
}
