package net.danskii.danskiis_expansion.registry;

import java.util.function.Function;
import net.danskii.danskiis_expansion.DanskiisExpansionConstants;
import net.danskii.danskiis_expansion.block.CuriousEggBlock;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.MapColor;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;

public final class ModBlocks {
    private static final float CURIOUS_EGG_HARDNESS = 0.5F;
    private static final int CURIOUS_EGG_LUMINANCE = 3;

    public static final CuriousEggBlock CURIOUS_EGG = register(
            "curious_egg",
            key -> new CuriousEggBlock(AbstractBlock.Settings.create()
                    .registryKey(key)
                    .mapColor(MapColor.DARK_RED)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .luminance(state -> CURIOUS_EGG_LUMINANCE)
                    .strength(CURIOUS_EGG_HARDNESS)
                    .sounds(BlockSoundGroup.STONE)
                    .nonOpaque()
                    .solidBlock((state, world, pos) -> false)
                    .suffocates((state, world, pos) -> false)
                    .blockVision((state, world, pos) -> false))
    );

    private ModBlocks() {
    }

    public static void register() {
        DanskiisExpansionConstants.LOGGER.debug("Registered mod blocks");
    }

    private static <T extends Block> T register(String path, Function<RegistryKey<Block>, T> factory) {
        RegistryKey<Block> blockKey = RegistryKey.of(RegistryKeys.BLOCK, DanskiisExpansionConstants.id(path));
        T block = Registry.register(Registries.BLOCK, blockKey, factory.apply(blockKey));

        registerBlockItem(path, block);
        return block;
    }

    private static void registerBlockItem(String path, Block block) {
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, DanskiisExpansionConstants.id(path));
        BlockItem item = new BlockItem(block, new Item.Settings()
                .registryKey(itemKey)
                .useBlockPrefixedTranslationKey());

        Registry.register(Registries.ITEM, itemKey, item);
    }
}
