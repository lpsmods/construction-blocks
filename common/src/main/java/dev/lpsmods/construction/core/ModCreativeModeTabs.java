package dev.lpsmods.construction.core;

import com.mrcrayfish.framework.api.registry.RegistryContainer;
import com.mrcrayfish.framework.api.registry.RegistryEntry;
import dev.lpsmods.construction.Constants;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

@RegistryContainer
public class ModCreativeModeTabs {
    public static final RegistryEntry<CreativeModeTab> MAIN;

    static {
        MAIN =RegistryEntry.creativeModeTab(ModUtils.id("lpsm_cb"), builder -> {
            builder.icon(() -> new ItemStack(Items.BRICKS));
            builder.title(Component.translatable("itemGroup."+Constants.MOD_ID));
            builder.displayItems((params, output) -> {
                output.accept(Items.BRICKS);
            });
        });
    }
}
