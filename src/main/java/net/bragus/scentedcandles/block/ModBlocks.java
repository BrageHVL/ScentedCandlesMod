package net.bragus.scentedcandles.block;

import net.bragus.scentedcandles.ScentedCandles;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(ScentedCandles.MOD_ID);

    // Add blocks here
    public static final DeferredBlock<Block> CANDELILLA_WAX_BLOCK = registerBlock("candelilla_wax_block",
            properties -> new Block(properties.strength(0.6f)
                    .sound(SoundType.CORAL_BLOCK)));

    public static final DeferredBlock<Block> OZOKERITE_ORE = registerBlock("ozokerite_ore",
            properties -> new DropExperienceBlock(UniformInt.of(0, 2), properties.strength(3.0f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final DeferredBlock<Block> OZOKERITE_BLOCK = registerBlock("ozokerite_block",
            properties -> new Block(properties.strength(3.0f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final DeferredBlock<Block> OZOKERITE_WAX_BLOCK = registerBlock("ozokerite_wax_block",
            properties -> new Block(properties.strength(0.6f)
                    .sound(SoundType.CORAL_BLOCK)));






    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        return toReturn;
    }


    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
