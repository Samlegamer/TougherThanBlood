package fr.toughasblood.loot_modifiers;

import fr.toughasblood.config.TTBConfigFabric;
import fr.toughasblood.item.TTBItemsRegistry;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

public class TTBLootModifiers
{
    public static void register() {
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            if (!source.isBuiltin()) return;

            if (BuiltInLootTables.SIMPLE_DUNGEON.equals(key)) {
                tableBuilder.withPool(createPool(TTBConfigFabric.ANTIBLOOD_CHARM_DUNGEON_CHANCE.get().floatValue(), TTBItemsRegistry.ANTIBLOOD_CHARM));
                tableBuilder.withPool(createPool(TTBConfigFabric.FOUR_LEAF_CLOVER_DUNGEON_CHANCE.get().floatValue(), TTBItemsRegistry.FOUR_LEAF_CLOVER));
                tableBuilder.withPool(createPool(TTBConfigFabric.BLOOD_CONTAINER_DUNGEON_CHANCE.get().floatValue(), TTBItemsRegistry.BLOOD_CONTAINER));
                tableBuilder.withPool(createPool(TTBConfigFabric.BLOOD_CRYSTAL_DUNGEON_CHANCE.get().floatValue(), TTBItemsRegistry.BLOOD_CRYSTAL, 4.0f, 9.0f));
            }
        });
    }

    private static LootPool.Builder createPool(float chance, Item item)
    {
        return createPool(chance, item, 1.0f, 1.0f);
    }

    private static LootPool.Builder createPool(float chance, Item item, float minCount, float maxCount)
    {
        LootPool.Builder pool = LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1))
                .when(LootItemRandomChanceCondition.randomChance(chance));

        if (minCount == maxCount && minCount == 1.0f) {
            pool.add(LootItem.lootTableItem(item));
        } else {
            pool.add(LootItem.lootTableItem(item)
                    .apply(SetItemCountFunction.setCount(UniformGenerator.between(minCount, maxCount)))
            );
        }

        return pool;
    }
}