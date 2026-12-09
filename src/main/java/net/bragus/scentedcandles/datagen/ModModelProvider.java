package net.bragus.scentedcandles.datagen;

import net.bragus.scentedcandles.ScentedCandles;
import net.bragus.scentedcandles.block.ModBlocks;
import net.bragus.scentedcandles.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, ScentedCandles.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        itemModels.generateFlatItem(ModItems.CANDELILLA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CANDELILLA_WAX.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.GOLDEN_STRING.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.OZOKERITE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.OZOKERITE_WAX.get(), ModelTemplates.FLAT_ITEM);


        /* BLOCKS */
        blockModels.createTrivialCube(ModBlocks.CANDELILLA_WAX_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.OZOKERITE_ORE.get());
        blockModels.createTrivialCube(ModBlocks.OZOKERITE_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.OZOKERITE_WAX_BLOCK.get());

    }
}
