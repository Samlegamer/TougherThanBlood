package fr.toughasblood;

import fr.toughasblood.block.TTBBlocksRegistry;
import fr.toughasblood.blood.BloodEvents;
import fr.toughasblood.blood.BloodFunc;
import fr.toughasblood.client.TTBLangGenerator;
import fr.toughasblood.client.TTBModelsGenerator;
import fr.toughasblood.config.TTBConfigNeoForge;
import fr.toughasblood.data.TTBBlockLootTablesGenerator;
import fr.toughasblood.data.TTBRecipesGenerator;
import fr.toughasblood.data.TTBTagsGenerator;
import fr.toughasblood.item.TTBItemsRegistry;
import fr.toughasblood.loot_modifiers.TTBLootRegistry;
import fr.toughasblood.utils.TTBAPINeoForge;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

@Mod(TougherThanBlood.MODID)
public class TougherThanBloodNeoForge
{
    public static final TTBAPINeoForge TTB_API_NEO_FORGE = new TTBAPINeoForge();
    public static final BloodFunc BLOOD_FUNC = new BloodFunc(TTB_API_NEO_FORGE);
    protected static final DeferredRegister<CreativeModeTab> REGISTER = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TougherThanBlood.MODID);
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TTB_TAB = REGISTER.register(TougherThanBlood.TTBCreativeTab().getFirst(), TougherThanBlood.TTBCreativeTab().getSecond());

    public TougherThanBloodNeoForge(IEventBus modBus, ModContainer container)
    {
        container.registerConfig(ModConfig.Type.COMMON, TTBConfigNeoForge.SPEC, TougherThanBlood.MODID+"-common.toml");
        TougherThanBlood.LOGGER.info("Tougher Than Blood Forge is loading...");
        TTBItemsRegistry.REGISTER.register(modBus);
        TTBBlocksRegistry.REGISTER.register(modBus);
        TTBLootRegistry.SERIALIZERS.register(modBus);
        REGISTER.register(modBus);
        NeoForge.EVENT_BUS.register(BloodEvents.class);
        modBus.addListener(this::tabAdd);
        modBus.addListener(this::gatherData);
        TougherThanBlood.LOGGER.info("Tougher Than Blood Forge is charged !");
    }

    private void tabAdd(BuildCreativeModeTabContentsEvent event)
    {
        if (event.getTabKey() == TTB_TAB.getKey())
        {
            event.accept(TTBBlocksRegistry.BLOOD_ORE.get());
            event.accept(TTBBlocksRegistry.BLOOD_DEEPSLATE_ORE.get());

            event.accept(TTBItemsRegistry.BLOOD_CRYSTAL.get());
            event.accept(TTBItemsRegistry.BLOOD_CONTAINER.get());
            event.accept(TTBItemsRegistry.ANTIBLOOD_CHARM.get());
            event.accept(TTBItemsRegistry.SUPER_ANTIBLOOD_CHARM.get());
            event.accept(TTBItemsRegistry.HYPER_ANTIBLOOD_CHARM.get());
            event.accept(TTBItemsRegistry.MASTER_ANTIBLOOD_CHARM.get());
            event.accept(TTBItemsRegistry.FOUR_LEAF_CLOVER.get());

            event.accept(TTBItemsRegistry.IRON_BLOOD_CATHETER_EMPTY.get());
            event.accept(TTBItemsRegistry.GOLD_BLOOD_CATHETER_EMPTY.get());
            event.accept(TTBItemsRegistry.DIAMOND_BLOOD_CATHETER_EMPTY.get());

            event.accept(TTBItemsRegistry.IRON_BLOOD_CATHETER_FULL.get());
            event.accept(TTBItemsRegistry.GOLD_BLOOD_CATHETER_FULL.get());
            event.accept(TTBItemsRegistry.DIAMOND_BLOOD_CATHETER_FULL.get());
        }
    }

    private void gatherData(GatherDataEvent event)
    {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        if(event.includeClient())
        {
            generator.addProvider(true, new TTBModelsGenerator.Blocks(packOutput, existingFileHelper));
            generator.addProvider(true, new TTBModelsGenerator.Items(packOutput, existingFileHelper));
            generator.addProvider(true, new TTBLangGenerator(packOutput));
        }

        if(event.includeServer())
        {
            TTBTagsGenerator.Blocks blockTags = new TTBTagsGenerator.Blocks(packOutput, lookupProvider, existingFileHelper);

            generator.addProvider(true, new LootTableProvider(packOutput, Set.of(), List.of(new LootTableProvider.SubProviderEntry(TTBBlockLootTablesGenerator::new, LootContextParamSets.BLOCK)), lookupProvider));
            generator.addProvider(true, new TTBRecipesGenerator(packOutput, lookupProvider));
            generator.addProvider(true, blockTags);
            generator.addProvider(true, new TTBTagsGenerator.Items(packOutput, lookupProvider, blockTags.contentsGetter(), existingFileHelper));
            generator.addProvider(true, new TTBTagsGenerator.DamageType(packOutput, lookupProvider, existingFileHelper));
        }
    }
}
