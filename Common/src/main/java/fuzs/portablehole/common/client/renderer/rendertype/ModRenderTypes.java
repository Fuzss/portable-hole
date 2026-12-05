package fuzs.portablehole.common.client.renderer.rendertype;

import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import fuzs.portablehole.common.PortableHole;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.oit.OitPipelineSet;

public final class ModRenderTypes {
    /**
     * Custom blend function for supporting proper translucency.
     *
     * @see RenderPipelines#TRANSLUCENT_PARTICLE
     */
    public static final RenderPipeline SPARKLE_PARTICLE = RenderPipeline.builder(RenderPipelines.PARTICLE_SNIPPET)
            .withLocation(PortableHole.id("pipeline/sparkle_particle"))
            .withColorTargetState(new ColorTargetState(BlendFunction.LIGHTNING))
            .build();
    /**
     * The lightning blend function is additive, hence the additive accumulation pass.
     *
     * @see RenderPipelines#OIT_LIGHTNING
     */
    public static final OitPipelineSet OIT_SPARKLE_PARTICLE = OitPipelineSet.builder("sparkle_particle",
            RenderPipeline.builder(RenderPipelines.OIT_PARTICLE_SNIPPET).withShaderDefine("OIT_ADDITIVE")).build();

    private ModRenderTypes() {
        // NO-OP
    }
}
