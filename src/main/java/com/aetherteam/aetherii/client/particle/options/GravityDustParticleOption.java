package com.aetherteam.aetherii.client.particle.options;

import com.aetherteam.aetherii.client.particle.AetherIIParticleTypes;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.particles.*;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import org.joml.Vector3f;

public class GravityDustParticleOption extends ScalableParticleOptionsBase {
    public static final MapCodec<GravityDustParticleOption> CODEC = RecordCodecBuilder.mapCodec((instance) -> instance.group(
            Codec.INT.fieldOf("color").forGetter((option) -> option.color),
            Codec.FLOAT.fieldOf("gravity").forGetter(GravityDustParticleOption::getGravity),
            ScalableParticleOptionsBase.SCALE.fieldOf("scale").forGetter(ScalableParticleOptionsBase::getScale)
    ).apply(instance, GravityDustParticleOption::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, GravityDustParticleOption> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.INT, (option) -> option.color,
            ByteBufCodecs.FLOAT, GravityDustParticleOption::getGravity,
            ByteBufCodecs.FLOAT, ScalableParticleOptionsBase::getScale,
            GravityDustParticleOption::new);
    private final int color;
    private final float gravity;

    public GravityDustParticleOption(int color, float gravity, float scale) {
        super(scale);
        this.color = color;
        this.gravity = gravity;
    }

    public ParticleType<GravityDustParticleOption> getType() {
        return AetherIIParticleTypes.GRAVITY_DUST.get();
    }

    public Vector3f getColor() {
        return new Vector3f(((this.color >> 16) & 0xFF) / 255.0F, ((this.color >> 8) & 0xFF) / 255.0F, (this.color & 0xFF) / 255.0F);
    }

    public float getGravity() {
        return this.gravity;
    }
}
