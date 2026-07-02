package net.danskii.danskiis_expansion;

import net.danskii.danskiis_expansion.registry.ModRegistries;
import net.fabricmc.api.ModInitializer;

public final class DanskiisExpansion implements ModInitializer {

    @Override
    public void onInitialize() {
        ModRegistries.register();
        DanskiisExpansionConstants.LOGGER.info("Initialized {}", DanskiisExpansionConstants.MOD_NAME);
    }
}
