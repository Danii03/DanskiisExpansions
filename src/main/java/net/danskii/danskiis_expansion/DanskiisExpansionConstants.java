package net.danskii.danskiis_expansion;

import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class DanskiisExpansionConstants {
    public static final String MOD_ID = "danskiis_expansion";
    public static final String MOD_NAME = "Danskiis Expansion";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_NAME);

    private DanskiisExpansionConstants() {
    }

    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }
}
