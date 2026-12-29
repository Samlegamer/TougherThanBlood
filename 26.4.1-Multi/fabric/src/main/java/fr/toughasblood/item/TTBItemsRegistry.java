package fr.toughasblood.item;

import fr.toughasblood.TougherThanBlood;
import fr.toughasblood.TougherThanBloodFabric;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;

public class TTBItemsRegistry
{
    public static final TTBItems TTB_ITEMS = new TTBItems(TougherThanBloodFabric.TTBAPI_FABRIC);

    public static final Item BLOOD_CRYSTAL = TTB_ITEMS.BLOOD_CRYSTAL_PAIR.getFirst().get();
    public static final Item BLOOD_CONTAINER = TTB_ITEMS.BLOOD_CONTAINER_PAIR.getFirst().get();

    public static final AntibloodEquipment ANTIBLOOD_CHARM = TTB_ITEMS.ANTIBLOOD_CHARM_PAIR.getFirst().get();
    public static final AntibloodEquipment SUPER_ANTIBLOOD_CHARM = TTB_ITEMS.SUPER_ANTIBLOOD_CHARM_PAIR.getFirst().get();
    public static final AntibloodEquipment HYPER_ANTIBLOOD_CHARM = TTB_ITEMS.HYPER_ANTIBLOOD_CHARM_PAIR.getFirst().get();
    public static final AntibloodEquipment MASTER_ANTIBLOOD_CHARM = TTB_ITEMS.MASTER_ANTIBLOOD_CHARM_PAIR.getFirst().get();

    public static final FourLeafCloverEquipment FOUR_LEAF_CLOVER = TTB_ITEMS.FOUR_LEAF_CLOVER_PAIR.getFirst().get();

    public static final Item IRON_BLOOD_CATHETER_EMPTY = TTB_ITEMS.IRON_BLOOD_CATHETER_EMPTY_PAIR.getFirst().get();
    public static final Item GOLD_BLOOD_CATHETER_EMPTY = TTB_ITEMS.GOLD_BLOOD_CATHETER_EMPTY_PAIR.getFirst().get();
    public static final Item DIAMOND_BLOOD_CATHETER_EMPTY = TTB_ITEMS.DIAMOND_BLOOD_CATHETER_EMPTY_PAIR.getFirst().get();
    public static final Item IRON_BLOOD_CATHETER_FULL = TTB_ITEMS.IRON_BLOOD_CATHETER_FULL_PAIR.getFirst().get();
    public static final Item GOLD_BLOOD_CATHETER_FULL = TTB_ITEMS.GOLD_BLOOD_CATHETER_FULL_PAIR.getFirst().get();
    public static final Item DIAMOND_BLOOD_CATHETER_FULL = TTB_ITEMS.DIAMOND_BLOOD_CATHETER_FULL_PAIR.getFirst().get();

    public static void register()
    {
        Registry.register(BuiltInRegistries.ITEM, TougherThanBlood.makeRLTTB(TTB_ITEMS.BLOOD_CRYSTAL_PAIR.getSecond()), BLOOD_CRYSTAL);
        Registry.register(BuiltInRegistries.ITEM, TougherThanBlood.makeRLTTB(TTB_ITEMS.BLOOD_CONTAINER_PAIR.getSecond()), BLOOD_CONTAINER);

        Registry.register(BuiltInRegistries.ITEM, TougherThanBlood.makeRLTTB(TTB_ITEMS.ANTIBLOOD_CHARM_PAIR.getSecond()), ANTIBLOOD_CHARM);
        Registry.register(BuiltInRegistries.ITEM, TougherThanBlood.makeRLTTB(TTB_ITEMS.SUPER_ANTIBLOOD_CHARM_PAIR.getSecond()), SUPER_ANTIBLOOD_CHARM);
        Registry.register(BuiltInRegistries.ITEM, TougherThanBlood.makeRLTTB(TTB_ITEMS.HYPER_ANTIBLOOD_CHARM_PAIR.getSecond()), HYPER_ANTIBLOOD_CHARM);
        Registry.register(BuiltInRegistries.ITEM, TougherThanBlood.makeRLTTB(TTB_ITEMS.MASTER_ANTIBLOOD_CHARM_PAIR.getSecond()), MASTER_ANTIBLOOD_CHARM);

        Registry.register(BuiltInRegistries.ITEM, TougherThanBlood.makeRLTTB(TTB_ITEMS.FOUR_LEAF_CLOVER_PAIR.getSecond()), FOUR_LEAF_CLOVER);

        Registry.register(BuiltInRegistries.ITEM, TougherThanBlood.makeRLTTB(TTB_ITEMS.IRON_BLOOD_CATHETER_EMPTY_PAIR.getSecond()), IRON_BLOOD_CATHETER_EMPTY);
        Registry.register(BuiltInRegistries.ITEM, TougherThanBlood.makeRLTTB(TTB_ITEMS.GOLD_BLOOD_CATHETER_EMPTY_PAIR.getSecond()), GOLD_BLOOD_CATHETER_EMPTY);
        Registry.register(BuiltInRegistries.ITEM, TougherThanBlood.makeRLTTB(TTB_ITEMS.DIAMOND_BLOOD_CATHETER_EMPTY_PAIR.getSecond()), DIAMOND_BLOOD_CATHETER_EMPTY);
        Registry.register(BuiltInRegistries.ITEM, TougherThanBlood.makeRLTTB(TTB_ITEMS.IRON_BLOOD_CATHETER_FULL_PAIR.getSecond()), IRON_BLOOD_CATHETER_FULL);
        Registry.register(BuiltInRegistries.ITEM, TougherThanBlood.makeRLTTB(TTB_ITEMS.GOLD_BLOOD_CATHETER_FULL_PAIR.getSecond()), GOLD_BLOOD_CATHETER_FULL);
        Registry.register(BuiltInRegistries.ITEM, TougherThanBlood.makeRLTTB(TTB_ITEMS.DIAMOND_BLOOD_CATHETER_FULL_PAIR.getSecond()), DIAMOND_BLOOD_CATHETER_FULL);
    }
}
