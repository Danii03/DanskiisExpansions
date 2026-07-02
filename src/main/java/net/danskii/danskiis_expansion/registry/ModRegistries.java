package net.danskii.danskiis_expansion.registry;

public final class ModRegistries {

    private ModRegistries() {
    }

    public static void register() {
        ModBlocks.register();
        ModItemGroups.register();
    }
}
