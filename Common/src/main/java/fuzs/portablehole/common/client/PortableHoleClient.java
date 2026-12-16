package fuzs.portablehole.common.client;

import fuzs.portablehole.common.client.particle.SparkleParticle;
import fuzs.portablehole.common.client.renderer.blockentity.TemporaryHoleRenderer;
import fuzs.portablehole.common.client.renderer.pipeline.ModRenderPipelines;
import fuzs.portablehole.common.init.ModRegistry;
import fuzs.portablehole.common.world.item.PortableHoleItem;
import fuzs.puzzleslib.common.api.client.core.v1.ClientModConstructor;
import fuzs.puzzleslib.common.api.client.core.v1.context.BuiltInClientContentContext;
import fuzs.puzzleslib.common.api.client.core.v2.context.RenderPipelinesContext;
import fuzs.puzzleslib.common.api.client.gui.v2.tooltip.ItemTooltipRegistry;

public class PortableHoleClient implements ClientModConstructor {

    @Override
    public void onClientSetup() {
        ItemTooltipRegistry.ITEM.registerItemTooltip(PortableHoleItem.class, PortableHoleItem::getDescriptionComponent);
    }

    @Override
    public void onRegisterBuiltInClientContent(BuiltInClientContentContext context) {
        context.registerBlockEntityRenderer(ModRegistry.TEMPORARY_HOLE_BLOCK_ENTITY_TYPE, TemporaryHoleRenderer::new);
        context.registerParticleProvider(ModRegistry.SPARKLE_PARTICLE_TYPE, SparkleParticle.Factory::new);
    }

    @Override
    public void onRegisterRenderPipelines(RenderPipelinesContext context) {
        context.registerOitPipeline(ModRenderPipelines::sparkleParticle);
    }
}
