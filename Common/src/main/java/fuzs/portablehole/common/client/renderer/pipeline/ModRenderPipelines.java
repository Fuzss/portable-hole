package fuzs.portablehole.common.client.renderer.pipeline;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import fuzs.portablehole.common.PortableHole;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import org.jspecify.annotations.Nullable;

public final class ModRenderPipelines {
    /**
     * Custom blend function for supporting proper translucency. The lightning blend function is additive, hence the
     * additive accumulation pass.
     *
     * @see RenderPipelines#particle(RenderPipelines.ParticleParameters)
     * @see RenderPipelines#additiveVisualEffect(RenderPipelines.AdditiveVisualEffectParameters)
     */
    public static RenderPipeline sparkleParticle(@Nullable OitStage stage) {
        return RenderPipelines.dynamicPipeline(stage,
                PortableHole.id("sparkle_particle").toString(),
                (@Nullable OitStage oitStage) -> {
                    RenderPipeline.Builder builder = RenderPipeline.builder(RenderPipelines.MATRICES_FOG_SNIPPET)
                            .withVertexShader("core/particle")
                            .withFragmentShader("core/particle")
                            .withBindGroupLayout(BindGroupLayouts.SAMPLER0)
                            .withVertexBinding(0, DefaultVertexFormat.PARTICLE)
                            .withPrimitiveTopology(PrimitiveTopology.QUADS)
                            .withCull(true);
                    return RenderPipelines.finishDynamicPipeline(builder,
                            "sparkle_particle",
                            true,
                            oitStage,
                            (RenderPipeline.Builder nonOitBuilder) -> {
                                nonOitBuilder.withColorTargetState(new ColorTargetState(BlendFunction.LIGHTNING))
                                        .withDepthStencilState(DepthStencilState.DEFAULT)
                                        .withBindGroupLayout(BindGroupLayouts.SAMPLER2);
                            },
                            (RenderPipeline.Builder oitBuilder) -> {
                                oitBuilder.withShaderDefine("OIT_ADDITIVE");
                            },
                            (RenderPipeline.Builder oitAccumulateBuilder) -> {
                                oitAccumulateBuilder.withBindGroupLayout(BindGroupLayouts.SAMPLER2);
                            },
                            PortableHole.MOD_ID);
                });
    }

    private ModRenderPipelines() {
        // NO-OP
    }
}
