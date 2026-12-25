package fr.toughasblood.loot_modifiers;

import com.google.common.base.Suppliers;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import fr.toughasblood.TougherThanBlood;
import fr.toughasblood.config.TTBConfig;
import fr.toughasblood.item.TTBItemsRegistry;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.common.loot.LootModifier;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

public class TTBLootModifiers extends LootModifier
{
    public static final Supplier<Codec<TTBLootModifiers>> CODEC = Suppliers.memoize(() -> RecordCodecBuilder.create(inst -> codecStart(inst).apply(inst, TTBLootModifiers::new)));
    private static final ResourceLocation DONJON_TABLE = TougherThanBlood.fromNamespaceAndPath("minecraft", "chests/simple_dungeon");

    protected TTBLootModifiers(LootItemCondition[] conditionsIn) {
        super(conditionsIn);
    }

    @Override
    protected @NotNull ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        addLootAndChance(TTBItemsRegistry.ANTIBLOOD_CHARM.get(), TTBConfig.ANTIBLOOD_CHARM_DUNGEON_CHANCE.get().floatValue(), generatedLoot, context);
        addLootAndChance(TTBItemsRegistry.BLOOD_CRYSTAL.get(), context.getRandom().nextInt(4, 9), TTBConfig.BLOOD_CRYSTAL_DUNGEON_CHANCE.get().floatValue(), generatedLoot, context);
        addLootAndChance(TTBItemsRegistry.BLOOD_CONTAINER.get(), TTBConfig.BLOOD_CONTAINER_DUNGEON_CHANCE.get().floatValue(), generatedLoot, context);
        addLootAndChance(TTBItemsRegistry.FOUR_LEAF_CLOVER.get(), TTBConfig.FOUR_LEAF_CLOVER_DUNGEON_CHANCE.get().floatValue(), generatedLoot, context);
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
    public Codec<? extends IGlobalLootModifier> codec() {
        return CODEC.get();
    }
}