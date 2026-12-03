package dev.lpsmods.construction.core;

import com.mrcrayfish.framework.api.registry.RegistryContainer;
import com.mrcrayfish.framework.api.registry.RegistryEntry;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

@RegistryContainer
public class ModBlocks {
    private static RegistryEntry<Block> createBlockItem(String name) {
        return RegistryEntry.blockWithItem(ModUtils.id(name), () -> new Block(BlockBehaviour.Properties.of().instrument(NoteBlockInstrument.HAT).strength(0.3f).sound(SoundType.WOOD)));
    }

    static {}
}
