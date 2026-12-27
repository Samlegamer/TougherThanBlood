package fr.toughasblood;

import dev.emi.trinkets.api.Trinket;
import dev.emi.trinkets.api.TrinketsApi;
import fr.toughasblood.block.TTBBlocksRegistry;
import fr.toughasblood.blood.BloodEvents;
import fr.toughasblood.blood.BloodFunc;
import fr.toughasblood.config.TTBConfigFabric;
import fr.toughasblood.item.TTBItemsRegistry;
import fr.toughasblood.loot_modifiers.TTBLootModifiers;
import fr.toughasblood.network.BloodSyncPacket;
import fr.toughasblood.utils.TTBAPIFabric;
import fuzs.forgeconfigapiport.fabric.api.neoforge.v4.NeoForgeConfigRegistry;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.neoforged.fml.config.ModConfig;

import java.util.Objects;

public class TougherThanBloodFabric implements ModInitializer
{
    public static final TTBAPIFabric TTBAPI_FABRIC = new TTBAPIFabric();
    public static final BloodFunc BLOOD_FUNC = new BloodFunc(TTBAPI_FABRIC);
    public static final CreativeModeTab TTB_TAB = FabricItemGroup.builder()
            .icon(TTBItemsRegistry.BLOOD_CONTAINER::getDefaultInstance)
            .title(Component.translatable("itemGroup.toughasblood"))
            .build();

    @Override
    public void onInitialize() {
        TougherThanBlood.LOGGER.info("Tougher Than Blood Fabric is loading...");
        NeoForgeConfigRegistry.INSTANCE.register(TougherThanBlood.MODID, ModConfig.Type.COMMON, TTBConfigFabric.SPEC);
        TTBItemsRegistry.register();
        TTBBlocksRegistry.register();
        TTBLootModifiers.register();
        TrinketsApi.registerTrinket(TTBItemsRegistry.FOUR_LEAF_CLOVER, (Trinket) TTBItemsRegistry.FOUR_LEAF_CLOVER);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.UNDERGROUND_ORES, ResourceKey.create(Registries.PLACED_FEATURE, TougherThanBlood.makeRLTTB("blood_ore")));
        BloodEvents.register();
        PayloadTypeRegistry.playS2C().register(BloodSyncPacket.TYPE, BloodSyncPacket.STREAM_CODEC);
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, TougherThanBlood.makeRLTTB(TougherThanBlood.TTBCreativeTab().getFirst()), TTB_TAB);
        ResourceKey<CreativeModeTab> key = ResourceKey.create(Registries.CREATIVE_MODE_TAB, Objects.requireNonNull(BuiltInRegistries.CREATIVE_MODE_TAB.getKey(TTB_TAB)));
        ItemGroupEvents.modifyEntriesEvent(key).register(content -> {
            content.accept(TTBBlocksRegistry.BLOOD_ORE);
            content.accept(TTBBlocksRegistry.BLOOD_DEEPSLATE_ORE);

            content.accept(TTBItemsRegistry.BLOOD_CRYSTAL);
            content.accept(TTBItemsRegistry.BLOOD_CONTAINER);
            content.accept(TTBItemsRegistry.ANTIBLOOD_CHARM);
            content.accept(TTBItemsRegistry.SUPER_ANTIBLOOD_CHARM);
            content.accept(TTBItemsRegistry.HYPER_ANTIBLOOD_CHARM);
            content.accept(TTBItemsRegistry.MASTER_ANTIBLOOD_CHARM);
            content.accept(TTBItemsRegistry.FOUR_LEAF_CLOVER);

            content.accept(TTBItemsRegistry.IRON_BLOOD_CATHETER_EMPTY);
            content.accept(TTBItemsRegistry.GOLD_BLOOD_CATHETER_EMPTY);
            content.accept(TTBItemsRegistry.DIAMOND_BLOOD_CATHETER_EMPTY);

            content.accept(TTBItemsRegistry.IRON_BLOOD_CATHETER_FULL);
            content.accept(TTBItemsRegistry.GOLD_BLOOD_CATHETER_FULL);
            content.accept(TTBItemsRegistry.DIAMOND_BLOOD_CATHETER_FULL);
        });
        TougherThanBlood.LOGGER.info("Tougher Than Blood Fabric is charged !");
    }
}