package fr.toughasblood.data;

import fr.toughasblood.block.TTBBlocksRegistry;
import fr.toughasblood.damages.TTBDamages;
import fr.toughasblood.item.TTBItemsRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.DamageTypeTagsProvider;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.DamageTypeTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import java.util.concurrent.CompletableFuture;

public class TTBTagsGenerator {
    public static class Blocks extends BlockTagsProvider {
        public Blocks(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
            super(output, lookupProvider);
        }

        @Override
        protected void addTags(HolderLookup.Provider pProvider) {
            this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(TTBBlocksRegistry.BLOOD_ORE.key(),
                    TTBBlocksRegistry.BLOOD_DEEPSLATE_ORE.key());
        }
    }

    public static class Items extends ItemTagsProvider {
        public Items(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
            super(output, lookupProvider);
        }

        @Override
        protected void addTags (HolderLookup.Provider pProvider){
            this.tag(TTBTags.ANTIBLOODS).add(TTBItemsRegistry.ANTIBLOOD_CHARM.key(),
                            TTBItemsRegistry.SUPER_ANTIBLOOD_CHARM.key(),
                            TTBItemsRegistry.HYPER_ANTIBLOOD_CHARM.key(),
                            TTBItemsRegistry.MASTER_ANTIBLOOD_CHARM.key());
            this.tag(TTBTags.TOTEMS).add(net.minecraft.world.item.Items.TOTEM_OF_UNDYING.builtInRegistryHolder().key());
        }
    }

    public static class DamageType extends DamageTypeTagsProvider {
        public DamageType(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
            super(output, lookupProvider);
        }

        @Override
        protected void addTags(HolderLookup.Provider pProvider) {
            this.tag(DamageTypeTags.NO_KNOCKBACK).addOptional(TTBDamages.BLEEDING_REGISTRY);
        }
    }
}