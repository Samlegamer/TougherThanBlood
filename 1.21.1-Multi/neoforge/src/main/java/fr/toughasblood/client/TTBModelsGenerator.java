package fr.toughasblood.client;

import fr.toughasblood.TougherThanBlood;
import fr.toughasblood.block.TTBBlocksRegistry;
import fr.toughasblood.item.TTBItemsRegistry;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class TTBModelsGenerator {
    public static class Blocks extends BlockStateProvider {
        public Blocks(PackOutput output, ExistingFileHelper existingFileHelper) {
            super(output, TougherThanBlood.MODID, existingFileHelper);
        }

        @Override
        protected void registerStatesAndModels() {
            this.simpleBlockWithItem(
                    TTBBlocksRegistry.BLOOD_ORE.get(),
                    this.cubeAll(TTBBlocksRegistry.BLOOD_ORE.get())
            );
            this.simpleBlockWithItem(
                    TTBBlocksRegistry.BLOOD_DEEPSLATE_ORE.get(),
                    this.cubeAll(TTBBlocksRegistry.BLOOD_DEEPSLATE_ORE.get())
            );
        }
    }

    public static class Items extends ItemModelProvider {
        public Items(PackOutput output, ExistingFileHelper existingFileHelper) {
            super(output, TougherThanBlood.MODID, existingFileHelper);
        }

        @Override
        protected void registerModels() {
            basicItem(TTBItemsRegistry.BLOOD_CRYSTAL.get());
            basicItem(TTBItemsRegistry.BLOOD_CONTAINER.get());
            basicItem(TTBItemsRegistry.ANTIBLOOD_CHARM.get());
            basicItem(TTBItemsRegistry.SUPER_ANTIBLOOD_CHARM.get());
            basicItem(TTBItemsRegistry.HYPER_ANTIBLOOD_CHARM.get());
            basicItem(TTBItemsRegistry.MASTER_ANTIBLOOD_CHARM.get());
            basicItem(TTBItemsRegistry.FOUR_LEAF_CLOVER.get());

            basicItem(TTBItemsRegistry.IRON_BLOOD_CATHETER_EMPTY.get());
            basicItem(TTBItemsRegistry.GOLD_BLOOD_CATHETER_EMPTY.get());
            basicItem(TTBItemsRegistry.DIAMOND_BLOOD_CATHETER_EMPTY.get());
            basicItem(TTBItemsRegistry.IRON_BLOOD_CATHETER_FULL.get());
            basicItem(TTBItemsRegistry.GOLD_BLOOD_CATHETER_FULL.get());
            basicItem(TTBItemsRegistry.DIAMOND_BLOOD_CATHETER_FULL.get());
        }
    }
}