package fr.toughasblood.item;

import fr.toughasblood.TougherThanBlood;
import fr.toughasblood.config.TTBConfig;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class TTBItemsRegistry
{
    public static final DeferredRegister<Item> REGISTER = DeferredRegister.create(ForgeRegistries.ITEMS, TougherThanBlood.MODID);

    public static final RegistryObject<Item> BLOOD_CRYSTAL = REGISTER.register("blood_crystal", () -> new Item(new Item.Properties()));
    public static final RegistryObject<BloodContainerItem> BLOOD_CONTAINER = REGISTER.register("blood_container", () -> new BloodContainerItem(new Item.Properties()));

    public static final RegistryObject<AntibloodCharm> ANTIBLOOD_CHARM = REGISTER.register("antiblood_charm", () -> new AntibloodCharm(new Item.Properties(), 2));
    public static final RegistryObject<AntibloodCharm> SUPER_ANTIBLOOD_CHARM = REGISTER.register("super_antiblood_charm", () -> new AntibloodCharm(new Item.Properties(), 5));
    public static final RegistryObject<AntibloodCharm> HYPER_ANTIBLOOD_CHARM = REGISTER.register("hyper_antiblood_charm", () -> new AntibloodCharm(new Item.Properties(), 7));
    public static final RegistryObject<AntibloodCharm> MASTER_ANTIBLOOD_CHARM = REGISTER.register("master_antiblood_charm", () -> new AntibloodCharm(new Item.Properties(), 10));

    public static final RegistryObject<FourLeafClover> FOUR_LEAF_CLOVER = REGISTER.register("four_leaf_clover", () -> new FourLeafClover(new Item.Properties()));

    public static final RegistryObject<BloodCatheterItem> IRON_BLOOD_CATHETER_EMPTY = REGISTER.register("iron_blood_catheter_empty", () -> new BloodCatheterItem(new Item.Properties(), TTBConfig.IRON_BLOOD_CATHETER_HEART_LOOSE, TTBConfig.IRON_BLOOD_CATHETER_GAIN, TTBItemsRegistry.IRON_BLOOD_CATHETER_FULL::get, false));
    public static final RegistryObject<BloodCatheterItem> GOLD_BLOOD_CATHETER_EMPTY = REGISTER.register("gold_blood_catheter_empty", () -> new BloodCatheterItem(new Item.Properties(), TTBConfig.GOLD_BLOOD_CATHETER_HEART_LOOSE, TTBConfig.GOLD_BLOOD_CATHETER_GAIN, TTBItemsRegistry.GOLD_BLOOD_CATHETER_FULL::get, false));
    public static final RegistryObject<BloodCatheterItem> DIAMOND_BLOOD_CATHETER_EMPTY = REGISTER.register("diamond_blood_catheter_empty", () -> new BloodCatheterItem(new Item.Properties(), TTBConfig.DIAMOND_BLOOD_CATHETER_HEART_LOOSE, TTBConfig.DIAMOND_BLOOD_CATHETER_GAIN, TTBItemsRegistry.DIAMOND_BLOOD_CATHETER_FULL::get, false));
    public static final RegistryObject<BloodCatheterItem> IRON_BLOOD_CATHETER_FULL = REGISTER.register("iron_blood_catheter_full", () -> new BloodCatheterItem(new Item.Properties(), TTBConfig.IRON_BLOOD_CATHETER_HEART_LOOSE, TTBConfig.IRON_BLOOD_CATHETER_GAIN, TTBItemsRegistry.IRON_BLOOD_CATHETER_EMPTY::get, true));
    public static final RegistryObject<BloodCatheterItem> GOLD_BLOOD_CATHETER_FULL = REGISTER.register("gold_blood_catheter_full", () -> new BloodCatheterItem(new Item.Properties(), TTBConfig.GOLD_BLOOD_CATHETER_HEART_LOOSE, TTBConfig.GOLD_BLOOD_CATHETER_GAIN, TTBItemsRegistry.GOLD_BLOOD_CATHETER_EMPTY::get, true));
    public static final RegistryObject<BloodCatheterItem> DIAMOND_BLOOD_CATHETER_FULL = REGISTER.register("diamond_blood_catheter_full", () -> new BloodCatheterItem(new Item.Properties(), TTBConfig.DIAMOND_BLOOD_CATHETER_HEART_LOOSE, TTBConfig.DIAMOND_BLOOD_CATHETER_GAIN, TTBItemsRegistry.DIAMOND_BLOOD_CATHETER_EMPTY::get, true));
}