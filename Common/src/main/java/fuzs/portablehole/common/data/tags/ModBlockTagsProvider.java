package fuzs.portablehole.common.data.tags;

import fuzs.portablehole.common.init.ModRegistry;
import fuzs.portablehole.common.init.ModTags;
import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.puzzleslib.common.api.data.v3.tags.AbstractTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;

public class ModBlockTagsProvider extends AbstractTagsProvider<Block> {

    public ModBlockTagsProvider(DataProviderContext context) {
        super(Registries.BLOCK, context);
    }

    @Override
    public void addTags(HolderLookup.Provider provider) {
        this.tag(BlockTags.SUBSTRATE_OVERWORLD).add(ModRegistry.TEMPORARY_HOLE_BLOCK);
        this.tag(BlockTags.SUPPORTS_CROPS).add(ModRegistry.TEMPORARY_HOLE_BLOCK);
        this.tag(ModTags.Blocks.PORTABLE_HOLE_IMMUNE_BLOCK_TAG);
    }
}
