package net.danskii.danskiis_expansion.client;

import net.danskii.danskiis_expansion.registry.ModBlocks;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.render.BlockRenderLayer;

public final class DanskiisExpansionClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        BlockRenderLayerMap.putBlock(ModBlocks.CURIOUS_EGG, BlockRenderLayer.CUTOUT);
    }
}
