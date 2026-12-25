package fr.toughasblood.block;

import fr.toughasblood.TougherThanBlood;
import fr.toughasblood.item.TTBItemsRegistry;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class TTBBlocksRegistry {
    public static final DeferredRegister<Block> REGISTER = DeferredRegister.create(ForgeRegistries.BLOCKS, TougherThanBlood.MODID);

    public static final RegistryObject<Block> BLOOD_ORE = createBlock("blood_ore", () -> new Block(Block.Properties.copy(Blocks.DIAMOND_ORE)));
    public static final RegistryObject<Block> BLOOD_DEEPSLATE_ORE = createBlock("blood_deepslate_ore", () -> new Block(Block.Properties.copy(Blocks.DEEPSLATE_DIAMOND_ORE)));

    public static RegistryObject<Block> createBlock(String name, Supplier<? extends Block> supplier) {
        RegistryObject<Block> block = REGISTER.register(name, supplier);
        TTBItemsRegistry.REGISTER.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        return block;
    }
}
