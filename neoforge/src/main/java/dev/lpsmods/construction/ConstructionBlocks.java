package dev.lpsmods.construction;


import dev.lpsmods.construction.datafixer.NeoForgeLegacyIds;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(Constants.MOD_ID)
public class ConstructionBlocks {

    public ConstructionBlocks(IEventBus eventBus) {
        Bootstrap.init();
        NeoForgeLegacyIds.registerLegacyAliases(eventBus);
    }
}