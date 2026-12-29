package fr.toughasblood.client;

import fr.toughasblood.block.TTBBlocksRegistry;
import fr.toughasblood.item.TTBItemsRegistry;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;

public class TTBModelsGenerator extends ModelProvider {
    public TTBModelsGenerator(PackOutput output) {
        super(output);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels)
    {
        blockModels.createTrivialCube(TTBBlocksRegistry.BLOOD_ORE.get());
        blockModels.createTrivialCube(TTBBlocksRegistry.BLOOD_DEEPSLATE_ORE.get());

        basicItem(itemModels, TTBItemsRegistry.BLOOD_CRYSTAL.get());
        basicItem(itemModels, TTBItemsRegistry.BLOOD_CONTAINER.get());
        basicItem(itemModels, TTBItemsRegistry.ANTIBLOOD_CHARM.get());
        basicItem(itemModels, TTBItemsRegistry.SUPER_ANTIBLOOD_CHARM.get());
        basicItem(itemModels, TTBItemsRegistry.HYPER_ANTIBLOOD_CHARM.get());
        basicItem(itemModels, TTBItemsRegistry.MASTER_ANTIBLOOD_CHARM.get());
        basicItem(itemModels, TTBItemsRegistry.FOUR_LEAF_CLOVER.get());

        basicItem(itemModels, TTBItemsRegistry.IRON_BLOOD_CATHETER_EMPTY.get());
        basicItem(itemModels, TTBItemsRegistry.GOLD_BLOOD_CATHETER_EMPTY.get());
        basicItem(itemModels, TTBItemsRegistry.DIAMOND_BLOOD_CATHETER_EMPTY.get());
        basicItem(itemModels, TTBItemsRegistry.IRON_BLOOD_CATHETER_FULL.get());
        basicItem(itemModels, TTBItemsRegistry.GOLD_BLOOD_CATHETER_FULL.get());
        basicItem(itemModels, TTBItemsRegistry.DIAMOND_BLOOD_CATHETER_FULL.get());
    }

    private void basicItem(ItemModelGenerators itemModels, Item item)
    {
        itemModels.generateFlatItem(item, ModelTemplates.FLAT_ITEM);
    }
}