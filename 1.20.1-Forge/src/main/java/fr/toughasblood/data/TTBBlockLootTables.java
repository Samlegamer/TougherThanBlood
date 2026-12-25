package fr.toughasblood.data;

import fr.toughasblood.block.TTBBlocksRegistry;
import fr.toughasblood.item.TTBItemsRegistry;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

public class TTBBlockLootTables extends BlockLootSubProvider
{
    public TTBBlockLootTables() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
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
        return TTBBlocksRegistry.REGISTER.getEntries().stream()
                .flatMap(RegistryObject::stream)::iterator;
    }
}