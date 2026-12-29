package fr.toughasblood;

import fr.toughasblood.block.TTBBlocksRegistry;
import fr.toughasblood.blood.BloodEvents;
import fr.toughasblood.blood.BloodFunc;
import fr.toughasblood.config.TTBConfigFabric;
import fr.toughasblood.item.TTBItemsRegistry;
import fr.toughasblood.loot_modifiers.TTBLootModifiers;
import fr.toughasblood.network.BloodSyncPacket;
import fr.toughasblood.utils.TTBAPIFabric;
import fuzs.forgeconfigapiport.fabric.api.v6.ConfigRegistry;
import fuzs.forgeconfigapiport.fabric.fml.config.ModConfig;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep;

import java.util.Objects;

public class TougherThanBloodFabric implements ModInitializer
{
    public static final TTBAPIFabric TTBAPI_FABRIC = new TTBAPIFabric();
    public static final BloodFunc BLOOD_FUNC = new BloodFunc(TTBAPI_FABRIC);
    public static final CreativeModeTab TTB_TAB = FabricCreativeModeTab.builder()
            .icon(TTBItemsRegistry.BLOOD_CONTAINER::getDefaultInstance)
            .title(Component.translatable("itemGroup.toughasblood"))
            .build();

    @Override
    public void onInitialize() {
        TougherThanBlood.LOGGER.info("Tougher Than Blood Fabric is loading...");
        ConfigRegistry.INSTANCE.register(TougherThanBlood.MODID, ModConfig.Type.LOCAL, TTBConfigFabric.SPEC);
        TTBItemsRegistry.register();
        TTBBlocksRegistry.register();
        TTBLootModifiers.register();
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.UNDERGROUND_ORES, ResourceKey.create(Registries.PLACED_FEATURE, TougherThanBlood.makeRLTTB("blood_ore")));
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.ICE_CAVES), GenerationStep.Decoration.UNDERGROUND_ORES, ResourceKey.create(Registries.PLACED_FEATURE, TougherThanBlood.makeRLTTB("ice_cave_blood_ore")));
        BloodEvents.register();
        PayloadTypeRegistry.clientboundPlay().register(BloodSyncPacket.TYPE, BloodSyncPacket.STREAM_CODEC);
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, TougherThanBlood.makeRLTTB(TougherThanBlood.TTBCreativeTab().getFirst()), TTB_TAB);
        ResourceKey<CreativeModeTab> key = ResourceKey.create(Registries.CREATIVE_MODE_TAB, Objects.requireNonNull(BuiltInRegistries.CREATIVE_MODE_TAB.getKey(TTB_TAB)));
        CreativeModeTabEvents.modifyOutputEvent(key).register(content -> {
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