package fr.toughasblood.loot_modifiers;

import com.google.common.base.Suppliers;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import fr.toughasblood.TougherThanBlood;
import fr.toughasblood.config.TTBConfigNeoForge;
import fr.toughasblood.item.TTBItemsRegistry;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;
import org.jetbrains.annotations.NotNull;
import java.util.Optional;
import java.util.function.Supplier;

public class TTBLootModifiers extends LootModifier
{
    public static final Supplier<MapCodec<TTBLootModifiers>> CODEC = Suppliers.memoize(() -> MapCodec.assumeMapUnsafe(RecordCodecBuilder.create(inst -> codecStart(inst).apply(inst, TTBLootModifiers::new))));
    private static final Identifier DONJON_TABLE = TougherThanBlood.fromNamespaceAndPath("minecraft", "chests/simple_dungeon");

    protected TTBLootModifiers(Optional<Holder<LootItemCondition>> condition, int priority) {
        super(condition, priority);
    }

    @Override
    protected @NotNull ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        addLootAndChance(TTBItemsRegistry.ANTIBLOOD_CHARM.get(), TTBConfigNeoForge.ANTIBLOOD_CHARM_DUNGEON_CHANCE.get().floatValue(), generatedLoot, context);
        addLootAndChance(TTBItemsRegistry.BLOOD_CRYSTAL.get(), context.getRandom().nextInt(4, 9), TTBConfigNeoForge.BLOOD_CRYSTAL_DUNGEON_CHANCE.get().floatValue(), generatedLoot, context);
        addLootAndChance(TTBItemsRegistry.BLOOD_CONTAINER.get(), TTBConfigNeoForge.BLOOD_CONTAINER_DUNGEON_CHANCE.get().floatValue(), generatedLoot, context);
        addLootAndChance(TTBItemsRegistry.FOUR_LEAF_CLOVER.get(), TTBConfigNeoForge.FOUR_LEAF_CLOVER_DUNGEON_CHANCE.get().floatValue(), generatedLoot, context);
        return generatedLoot;
    }

    private void addLootAndChance(Item item, float chance, ObjectArrayList<ItemStack> generatedLoot, LootContext context)
    {
        addLootAndChance(item, 1, chance, generatedLoot, context);
    }

    private void addLootAndChance(Item item, int quantity, float chance, ObjectArrayList<ItemStack> generatedLoot, LootContext context)
    {
        if (context.getQueriedLootTableId().equals(DONJON_TABLE) && context.getRandom().nextFloat() < chance) {
            generatedLoot.add(new ItemStack(item, quantity));
        }
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC.get();
    }
}