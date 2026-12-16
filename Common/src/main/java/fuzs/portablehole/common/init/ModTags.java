package fuzs.portablehole.common.init;

import fuzs.portablehole.common.PortableHole;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> PORTABLE_HOLE_IMMUNE_BLOCK_TAG = register("portable_hole_immune");

        private static TagKey<Block> register(String name) {
            return TagKey.create(Registries.BLOCK, PortableHole.id(name));
        }
    }
}
