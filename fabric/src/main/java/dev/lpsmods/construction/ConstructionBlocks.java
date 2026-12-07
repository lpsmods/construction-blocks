package dev.lpsmods.construction;

import dev.lpsmods.construction.datafixer.FabricLegacyIds;
import net.fabricmc.api.ModInitializer;

public class ConstructionBlocks implements ModInitializer {
    
    @Override
    public void onInitialize() {
        Bootstrap.init();
        FabricLegacyIds.registerLegacyAliases();
    }
}
