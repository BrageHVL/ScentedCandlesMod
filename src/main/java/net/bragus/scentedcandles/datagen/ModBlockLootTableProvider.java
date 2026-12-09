package net.bragus.scentedcandles.datagen;

import net.bragus.scentedcandles.block.ModBlocks;
import net.bragus.scentedcandles.item.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    public ModBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        // dropSelf blocks
        dropSelf(ModBlocks.CANDELILLA_WAX_BLOCK.get());
        dropSelf(ModBlocks.OZOKERITE_BLOCK.get());
        dropSelf(ModBlocks.OZOKERITE_WAX_BLOCK.get());

        // Other
        add(ModBlocks.OZOKERITE_ORE.get(), createOreDrop(ModBlocks.OZOKERITE_ORE.get(), ModItems.OZOKERITE.get()));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
