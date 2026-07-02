package net.danskii.danskiis_expansion.registry;

import net.minecraft.item.ItemGroup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;

public final class ModItemGroups {
    private static final RegistryKey<ItemGroup> FUNCTIONAL_BLOCKS = RegistryKey.of(
            RegistryKeys.ITEM_GROUP,
            Identifier.ofVanilla("functional_blocks")
    );

    private ModItemGroups() {
    }

    public static void register() {
        ItemGroupEvents.modifyEntriesEvent(FUNCTIONAL_BLOCKS).register(entries -> entries.add(ModBlocks.CURIOUS_EGG));
    }
}
