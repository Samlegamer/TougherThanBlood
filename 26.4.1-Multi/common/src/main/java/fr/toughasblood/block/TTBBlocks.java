package fr.toughasblood.block;

import com.mojang.datafixers.util.Pair;
import fr.toughasblood.TougherThanBlood;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.function.Supplier;

public class TTBBlocks {
    public static final Pair<Supplier<Block>, String> BLOOD_ORE_PAIR = Pair.of(() -> new Block(Block.Properties.ofFullCopy(Blocks.DIAMOND_ORE).setId(setKey("blood_ore"))), "blood_ore");
    public static final Pair<Supplier<Block>, String> BLOOD_DEEPSLATE_ORE_PAIR = Pair.of(() -> new Block(Block.Properties.ofFullCopy(Blocks.DEEPSLATE_DIAMOND_ORE).setId(setKey("blood_deepslate_ore"))), "blood_deepslate_ore");

    private static ResourceKey<Block> setKey(String name)
    {
        return ResourceKey.create(Registries.BLOCK, TougherThanBlood.makeRLTTB(name));
    }
}
