package fr.toughasblood.block;

import fr.toughasblood.TougherThanBlood;
import fr.toughasblood.item.TTBItems;
import fr.toughasblood.item.TTBItemsRegistry;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class TTBBlocksRegistry {
    public static final DeferredRegister.Blocks REGISTER = DeferredRegister.createBlocks(TougherThanBlood.MODID);

    public static final DeferredBlock<Block> BLOOD_ORE = createBlock(TTBBlocks.BLOOD_ORE_PAIR.getSecond(), TTBBlocks.BLOOD_ORE_PAIR.getFirst());
    public static final DeferredBlock<Block> BLOOD_DEEPSLATE_ORE = createBlock(TTBBlocks.BLOOD_DEEPSLATE_ORE_PAIR.getSecond(), TTBBlocks.BLOOD_DEEPSLATE_ORE_PAIR.getFirst());

    public static DeferredBlock<Block> createBlock(String name, Supplier<? extends Block> supplier) {
        DeferredBlock<Block> block = REGISTER.register(name, supplier);
        TTBItemsRegistry.REGISTER.register(name, () -> new BlockItem(block.get(), new Item.Properties().useBlockDescriptionPrefix().setId(TTBItems.setKey(name))));
        return block;
    }


}