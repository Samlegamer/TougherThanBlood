package fr.toughasblood;

import com.mojang.logging.LogUtils;
import fr.toughasblood.block.TTBBlocksRegistry;
import fr.toughasblood.blood.BloodEvents;
import fr.toughasblood.client.TTBLang;
import fr.toughasblood.client.TTBModels;
import fr.toughasblood.compat.FirstAidCompat;
import fr.toughasblood.config.TTBConfig;
import fr.toughasblood.data.TTBBlockLootTables;
import fr.toughasblood.data.TTBRecipes;
import fr.toughasblood.data.TTBTags;
import fr.toughasblood.item.TTBItemsRegistry;
import fr.toughasblood.loot_modifiers.TTBLootRegistry;
import fr.toughasblood.network.BloodNetwork;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.slf4j.Logger;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

@Mod(TougherThanBlood.MODID)
public class TougherThanBlood
{
    public static final String MODID = "tougherthanblood";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TougherThanBlood.MODID);
    public static final RegistryObject<CreativeModeTab> TTB_TAB = TABS.register("tab", () -> CreativeModeTab.builder().icon(() -> TTBItemsRegistry.BLOOD_CONTAINER.get().getDefaultInstance()).title(Component.translatable("itemGroup.toughasblood")).build());

    public TougherThanBlood(FMLJavaModLoadingContext context)
    {
        context.registerConfig(ModConfig.Type.COMMON, TTBConfig.SPEC, MODID+"-common.toml");
        BloodNetwork.register();
        TTBItemsRegistry.REGISTER.register(context.getModEventBus());
        TTBBlocksRegistry.REGISTER.register(context.getModEventBus());
        TABS.register(context.getModEventBus());
        TTBLootRegistry.SERIALIZERS.register(context.getModEventBus());
        MinecraftForge.EVENT_BUS.register(BloodEvents.class);
        if(ModList.get().isLoaded("firstaid")){
            MinecraftForge.EVENT_BUS.register(FirstAidCompat.class);
        }
        context.getModEventBus().addListener(this::tabAdd);
        context.getModEventBus().addListener(this::gatherData);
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
            generator.addProvider(true, new TTBModels.Blocks(packOutput, existingFileHelper));
            generator.addProvider(true, new TTBModels.Items(packOutput, existingFileHelper));
            generator.addProvider(true, new TTBLang(packOutput));
        }

        if(event.includeServer())
        {
            TTBTags.Blocks blockTags = new TTBTags.Blocks(packOutput, lookupProvider, existingFileHelper);
            
            generator.addProvider(true, new LootTableProvider(packOutput, Set.of(), List.of(new LootTableProvider.SubProviderEntry(TTBBlockLootTables::new, LootContextParamSets.BLOCK))));
            generator.addProvider(true, new TTBRecipes(packOutput));
            generator.addProvider(true, blockTags);
            generator.addProvider(true, new TTBTags.Items(packOutput, lookupProvider, blockTags.contentsGetter(), existingFileHelper));
        }
    }

    public static ResourceLocation fromNamespaceAndPath(String namespace, String path)
    {
        return new ResourceLocation(namespace, path);
    }

    public static ResourceLocation makeRLTTB(String path)
    {
        return fromNamespaceAndPath(MODID, path);
    }
}