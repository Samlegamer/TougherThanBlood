package fr.toughasblood.data;

import fr.toughasblood.block.TTBBlocksRegistry;
import fr.toughasblood.item.TTBItemsRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.jetbrains.annotations.NotNull;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class TTBBlockLootTablesGenerator extends BlockLootSubProvider
{
    public TTBBlockLootTablesGenerator(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        this.add(TTBBlocksRegistry.BLOOD_ORE.get(),
                block -> this.createOreDrop(block, TTBItemsRegistry.BLOOD_CRYSTAL.get()));
        this.add(TTBBlocksRegistry.BLOOD_DEEPSLATE_ORE.get(),
                block -> this.createOreDrop(block, TTBItemsRegistry.BLOOD_CRYSTAL.get()));
    }

    @Override
    protected @NotNull Iterable<Block> getKnownBlocks() {
        List<Block> blocks = new ArrayList<>();
        for (DeferredHolder<Block, ? extends Block> b : TTBBlocksRegistry.REGISTER.getEntries()) {
            blocks.add(b.get());
        }
        return blocks;
    }
}