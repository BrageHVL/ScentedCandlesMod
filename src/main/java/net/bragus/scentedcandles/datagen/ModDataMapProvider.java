package net.bragus.scentedcandles.datagen;

import net.bragus.scentedcandles.block.ModBlocks;
import net.bragus.scentedcandles.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.FurnaceFuel;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

import java.util.concurrent.CompletableFuture;

public class ModDataMapProvider extends DataMapProvider {

    public ModDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(HolderLookup.Provider provider) {
        builder(NeoForgeDataMaps.FURNACE_FUELS)
                // Items
                .add(ModItems.OZOKERITE.getId(), new FurnaceFuel(800), false)
                .add(ModItems.OZOKERITE_WAX.getId(), new FurnaceFuel(1600), false)
                .add(ModItems.CANDELILLA_WAX.getId(), new FurnaceFuel(400), false)
                // Blocks
                .add(ModBlocks.OZOKERITE_BLOCK.getId(), new FurnaceFuel(800 * 10), false)
                .add(ModBlocks.OZOKERITE_WAX_BLOCK.getId(), new FurnaceFuel(1600 * 10), false)
                .add(ModBlocks.CANDELILLA_WAX_BLOCK.getId(), new FurnaceFuel(400 * 10), false);

    }
}
