package net.bragus.scentedcandles.item;

import net.bragus.scentedcandles.ScentedCandles;
import net.bragus.scentedcandles.block.ModBlocks;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ScentedCandles.MOD_ID);

    public static final DeferredItem<Item> CANDELILLA = ITEMS.registerSimpleItem("candelilla");
    public static final DeferredItem<Item> CANDELILLA_WAX = ITEMS.registerSimpleItem("candelilla_wax");
    public static final DeferredItem<Item> GOLDEN_STRING = ITEMS.registerSimpleItem("golden_string");
    public static final DeferredItem<Item> OZOKERITE = ITEMS.registerSimpleItem("ozokerite");
    public static final DeferredItem<Item> OZOKERITE_WAX = ITEMS.registerSimpleItem("ozokerite_wax");

    // Block item for candelilla wax block
    public static final DeferredItem<Item> CANDELILLA_WAX_BLOCK_ITEM = ITEMS.registerItem("candelilla_wax_block",
            properties -> new BlockItem(ModBlocks.CANDELILLA_WAX_BLOCK.get(), properties.useBlockDescriptionPrefix()));

    public static final DeferredItem<Item> OZOKERITE_ORE_ITEM = ITEMS.registerItem("ozokerite_ore",
            properties -> new BlockItem(ModBlocks.OZOKERITE_ORE.get(), properties.useBlockDescriptionPrefix()));

    public static final DeferredItem<Item> OZOKERITE_BLOCK_ITEM = ITEMS.registerItem("ozokerite_block",
            properties -> new BlockItem(ModBlocks.OZOKERITE_BLOCK.get(), properties.useBlockDescriptionPrefix()));

    public static final DeferredItem<Item> OZOKERITE_WAX_BLOCK_ITEM = ITEMS.registerItem("ozokerite_wax_block",
            properties -> new BlockItem(ModBlocks.OZOKERITE_WAX_BLOCK.get(), properties.useBlockDescriptionPrefix()));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}