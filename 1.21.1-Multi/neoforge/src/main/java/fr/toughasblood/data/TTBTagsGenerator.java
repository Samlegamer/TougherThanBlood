package fr.toughasblood.data;

import fr.toughasblood.TougherThanBlood;
import fr.toughasblood.block.TTBBlocksRegistry;
import fr.toughasblood.damages.TTBDamages;
import fr.toughasblood.item.TTBItemsRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.DamageTypeTagsProvider;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class TTBTagsGenerator {
    public static class Blocks extends BlockTagsProvider {
        public Blocks(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
            super(output, lookupProvider, TougherThanBlood.MODID, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.Provider pProvider) {
            this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(TTBBlocksRegistry.BLOOD_ORE.get(), TTBBlocksRegistry.BLOOD_DEEPSLATE_ORE.get());
        }
    }

    public static class Items extends ItemTagsProvider {
        public Items(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider, CompletableFuture<TagLookup<net.minecraft.world.level.block.Block>> pBlockTags, @Nullable ExistingFileHelper existingFileHelper) {
            super(pOutput, pLookupProvider, pBlockTags, TougherThanBlood.MODID, existingFileHelper);
        }

        @Override
        protected void addTags (HolderLookup.Provider pProvider){
            this.tag(TTBTags.ANTIBLOODS).add(TTBItemsRegistry.ANTIBLOOD_CHARM.get(),
                            TTBItemsRegistry.SUPER_ANTIBLOOD_CHARM.get(),
                            TTBItemsRegistry.HYPER_ANTIBLOOD_CHARM.get(),
                            TTBItemsRegistry.MASTER_ANTIBLOOD_CHARM.get());
            this.tag(TTBTags.TOTEMS).add(net.minecraft.world.item.Items.TOTEM_OF_UNDYING);
        }
    }

    public static class DamageType extends DamageTypeTagsProvider {
        public DamageType(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
            super(output, lookupProvider, TougherThanBlood.MODID, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.Provider pProvider) {
            this.tag(DamageTypeTags.NO_KNOCKBACK).add(TTBDamages.BLEEDING_REGISTRY);
        }
    }
}