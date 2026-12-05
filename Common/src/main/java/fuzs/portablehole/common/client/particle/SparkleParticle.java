/*
 * This class is distributed as part of the Botania Mod.
 * Get the Source Code in github:
 * https://github.com/Vazkii/Botania
 *
 * Botania is Open Source and distributed under the
 * Botania License: http://botaniamod.net/license.php
 */
package fuzs.portablehole.common.client.particle;

import fuzs.portablehole.common.PortableHole;
import fuzs.portablehole.common.client.renderer.rendertype.ModRenderTypes;
import fuzs.portablehole.common.config.ClientConfig;
import fuzs.portablehole.common.core.particles.SparkleParticleOptions;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;

public class SparkleParticle extends SingleQuadParticle {
    private static final SingleQuadParticle.Layer SPARKLE_PARTICLE_LAYER = new SingleQuadParticle.Layer(true,
            TextureAtlas.LOCATION_PARTICLES,
            ModRenderTypes.SPARKLE_PARTICLE,
            ModRenderTypes.OIT_SPARKLE_PARTICLE);

    private final boolean fake;
    private final SpriteSet sprites;

    protected SparkleParticle(ClientLevel clientLevel, double x, double y, double z, float size, float red, float green, float blue, int lifetimeMultiplier, boolean fake, boolean noClip, SpriteSet sprites) {
        super(clientLevel, x, y, z, 0.0, 0.0, 0.0, sprites.first());
        this.rCol = red;
        this.gCol = green;
        this.bCol = blue;
        this.alpha = 0.75F;
        this.xd = this.yd = this.zd = 0;
        this.quadSize = (this.random.nextFloat() * 0.5F + 0.5F) * 0.2F * size;
        this.lifetime = 3 * lifetimeMultiplier;
        this.setSize(0.01F, 0.01F);
        this.xo = x;
        this.yo = y;
        this.zo = z;
        this.fake = fake;
        this.hasPhysics = !fake && !noClip;
        this.sprites = sprites;
        this.setSpriteFromAge(sprites);
    }

    @Override
    public float getQuadSize(float partialTick) {
        return this.quadSize * (this.lifetime - this.age + 1) / (float) this.lifetime;
    }

    @Override
    public void tick() {
        this.setSpriteFromAge(this.sprites);
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;

        if (this.age++ >= this.lifetime) {
            this.remove();
        }

        if (this.hasPhysics && !this.fake) {
            this.moveTowardsClosestSpace(this.x,
                    (this.getBoundingBox().minY + this.getBoundingBox().maxY) / 2.0D,
                    this.z);
        }

        this.move(this.xd, this.yd, this.zd);
        this.xd *= 0.908;
        this.yd *= 0.908;
        this.zd *= 0.908;

        if (this.onGround) {
            this.xd *= 0.7;
            this.zd *= 0.7;
        }

        if (this.fake && this.age > 1) {
            this.remove();
        }
    }

    @Override
    protected Layer getLayer() {
        if (PortableHole.CONFIG.get(ClientConfig.class).opaqueSparkleParticles) {
            return Layer.OPAQUE;
        } else {
            return SPARKLE_PARTICLE_LAYER;
        }
    }

    /**
     * @see net.minecraft.world.entity.Entity#moveTowardsClosestSpace(double, double, double)
     */
    private void moveTowardsClosestSpace(double x, double y, double z) {
        BlockPos pos = BlockPos.containing(x, y, z);
        Vec3 delta = new Vec3(x - (double) pos.getX(), y - (double) pos.getY(), z - (double) pos.getZ());
        BlockPos.MutableBlockPos neighborPos = new BlockPos.MutableBlockPos();
        Direction closestDirection = Direction.UP;
        double closest = Double.MAX_VALUE;

        for (Direction direction : new Direction[]{
                Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST, Direction.UP
        }) {
            neighborPos.setWithOffset(pos, direction);
            if (!this.level.getBlockState(neighborPos).isCollisionShapeFullBlock(this.level, neighborPos)) {
                double d = delta.get(direction.getAxis());
                double orientedDelta = direction.getAxisDirection() == Direction.AxisDirection.POSITIVE ? 1.0D - d : d;
                if (orientedDelta < closest) {
                    closest = orientedDelta;
                    closestDirection = direction;
                }
            }
        }

        // Botania - made multiplier and add both smaller
        float speed = this.random.nextFloat() * 0.05F + 0.025F;
        float step = (float) closestDirection.getAxisDirection().getStep();
        // Botania - Randomness in other axes as well
        float secondary = (this.random.nextFloat() - this.random.nextFloat()) * 0.1F;
        float secondary2 = (this.random.nextFloat() - this.random.nextFloat()) * 0.1F;
        if (closestDirection.getAxis() == Direction.Axis.X) {
            this.xd = step * speed;
            this.yd = secondary;
            this.zd = secondary2;
        } else if (closestDirection.getAxis() == Direction.Axis.Y) {
            this.xd = secondary;
            this.yd = step * speed;
            this.zd = secondary2;
        } else if (closestDirection.getAxis() == Direction.Axis.Z) {
            this.xd = secondary;
            this.yd = secondary2;
            this.zd = step * speed;
        }
    }

    public static class Factory implements ParticleProvider<SparkleParticleOptions> {
        private final SpriteSet sprites;

        public Factory(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(SparkleParticleOptions options, ClientLevel clientLevel, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, RandomSource randomSource) {
            return new SparkleParticle(clientLevel,
                    x,
                    y,
                    z,
                    options.size(),
                    options.red(),
                    options.green(),
                    options.blue(),
                    options.lifetimeMultiplier(),
                    options.fake(),
                    options.noClip(),
                    this.sprites);
        }
    }
}
