/*
 * This class is distributed as part of the Botania Mod.
 * Get the Source Code in github:
 * https://github.com/Vazkii/Botania
 *
 * Botania is Open Source and distributed under the
 * Botania License: http://botaniamod.net/license.php
 */
package fuzs.portablehole.common.core.particles;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import fuzs.portablehole.common.init.ModRegistry;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public record SparkleParticleOptions(float size,
                                     float red,
                                     float green,
                                     float blue,
                                     int lifetimeMultiplier,
                                     boolean noClip,
                                     boolean fake) implements ParticleOptions {
    public static final MapCodec<SparkleParticleOptions> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                    Codec.FLOAT.fieldOf("size").forGetter(SparkleParticleOptions::size),
                    Codec.FLOAT.fieldOf("red").forGetter(SparkleParticleOptions::red),
                    Codec.FLOAT.fieldOf("green").forGetter(SparkleParticleOptions::green),
                    Codec.FLOAT.fieldOf("blue").forGetter(SparkleParticleOptions::blue),
                    Codec.INT.fieldOf("life_span").forGetter(SparkleParticleOptions::lifetimeMultiplier),
                    Codec.BOOL.fieldOf("no_clip").forGetter(SparkleParticleOptions::noClip),
                    Codec.BOOL.fieldOf("fake").forGetter(SparkleParticleOptions::fake))
            .apply(instance, SparkleParticleOptions::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, SparkleParticleOptions> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.FLOAT,
            SparkleParticleOptions::size,
            ByteBufCodecs.FLOAT,
            SparkleParticleOptions::red,
            ByteBufCodecs.FLOAT,
            SparkleParticleOptions::green,
            ByteBufCodecs.FLOAT,
            SparkleParticleOptions::blue,
            ByteBufCodecs.VAR_INT,
            SparkleParticleOptions::lifetimeMultiplier,
            ByteBufCodecs.BOOL,
            SparkleParticleOptions::noClip,
            ByteBufCodecs.BOOL,
            SparkleParticleOptions::fake,
            SparkleParticleOptions::new);

    public static SparkleParticleOptions noClip(float size, float red, float green, float blue, int lifetimeMultiplier) {
        return new SparkleParticleOptions(size, red, green, blue, lifetimeMultiplier, true, false);
    }

    @Override
    public ParticleType<SparkleParticleOptions> getType() {
        return ModRegistry.SPARKLE_PARTICLE_TYPE.value();
    }
}
