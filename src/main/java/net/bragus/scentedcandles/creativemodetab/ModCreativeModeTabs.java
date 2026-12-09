package net.bragus.scentedcandles.creativemodetab;

import net.bragus.scentedcandles.ScentedCandles;
import net.bragus.scentedcandles.block.ModBlocks;
import net.bragus.scentedcandles.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ScentedCandles.MOD_ID);


    public static final Supplier<CreativeModeTab> SCENTED_CANDLES_TAB = CREATIVE_MODE_TABS.register("scented_candles_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.CANDELILLA.get()))
                    .title(Component.translatable("creativemodetab.scentedcandles.scented_candles"))
                    .displayItems((itemDisplayParameters, output) -> {
                        // Add items
                        output.accept(ModItems.CANDELILLA);
                        output.accept(ModItems.CANDELILLA_WAX);
                        output.accept(ModItems.GOLDEN_STRING);
                        output.accept(ModItems.OZOKERITE);
                        output.accept(ModItems.OZOKERITE_WAX);

                        output.accept(ModBlocks.CANDELILLA_WAX_BLOCK);
                        output.accept(ModBlocks.OZOKERITE_ORE);
                        output.accept(ModBlocks.OZOKERITE_BLOCK);
                        output.accept(ModBlocks.OZOKERITE_WAX_BLOCK);



                    }).build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }

}
