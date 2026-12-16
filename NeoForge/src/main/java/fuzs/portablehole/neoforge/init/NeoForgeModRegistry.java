package fuzs.portablehole.neoforge.init;

import fuzs.portablehole.common.PortableHole;
import fuzs.portablehole.common.init.ModRegistry;
import fuzs.portablehole.neoforge.world.level.block.NeoForgeTemporaryHoleBlock;
import fuzs.puzzleslib.common.api.init.v4.registrar.RegistryManager;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;

public class NeoForgeModRegistry {
    static final RegistryManager REGISTRIES = RegistryManager.from(PortableHole.MOD_ID);
    public static final Holder.Reference<Block> TEMPORARY_HOLE_BLOCK = REGISTRIES.registerBlock("temporary_hole",
            NeoForgeTemporaryHoleBlock::new,
            ModRegistry::temporaryHole);

    public static void bootstrap() {
        // NO-OP
    }
}
