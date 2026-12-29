package fr.toughasblood.block;

import fr.toughasblood.TougherThanBlood;
import fr.toughasblood.item.TTBItems;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;

public class TTBBlocksRegistry {
    public static final Block BLOOD_ORE = TTBBlocks.BLOOD_ORE_PAIR.getFirst().get();
    public static final Block BLOOD_DEEPSLATE_ORE = TTBBlocks.BLOOD_DEEPSLATE_ORE_PAIR.getFirst().get();

    public static void register() {
        Registry.register(BuiltInRegistries.BLOCK, TougherThanBlood.makeRLTTB(TTBBlocks.BLOOD_ORE_PAIR.getSecond()), BLOOD_ORE);
        Registry.register(BuiltInRegistries.BLOCK, TougherThanBlood.makeRLTTB(TTBBlocks.BLOOD_DEEPSLATE_ORE_PAIR.getSecond()), BLOOD_DEEPSLATE_ORE);
        Registry.register(BuiltInRegistries.ITEM, TougherThanBlood.makeRLTTB(TTBBlocks.BLOOD_ORE_PAIR.getSecond()), new BlockItem(BLOOD_ORE, new BlockItem.Properties().useBlockDescriptionPrefix().setId(TTBItems.setKey(TTBBlocks.BLOOD_ORE_PAIR.getSecond()))));
        Registry.register(BuiltInRegistries.ITEM, TougherThanBlood.makeRLTTB(TTBBlocks.BLOOD_DEEPSLATE_ORE_PAIR.getSecond()), new BlockItem(BLOOD_DEEPSLATE_ORE, new BlockItem.Properties().useBlockDescriptionPrefix().setId(TTBItems.setKey(TTBBlocks.BLOOD_DEEPSLATE_ORE_PAIR.getSecond()))));
    }
}
