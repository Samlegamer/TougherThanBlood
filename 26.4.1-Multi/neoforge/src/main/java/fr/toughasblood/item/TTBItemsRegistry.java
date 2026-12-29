package fr.toughasblood.item;

import fr.toughasblood.TougherThanBlood;
import fr.toughasblood.TougherThanBloodNeoForge;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class TTBItemsRegistry {
    public static final DeferredRegister.Items REGISTER = DeferredRegister.createItems(TougherThanBlood.MODID);
    public static final TTBItems TTB_ITEMS = new TTBItems(TougherThanBloodNeoForge.TTB_API_NEO_FORGE);

    public static final DeferredItem<Item> BLOOD_CRYSTAL = REGISTER.register(TTB_ITEMS.BLOOD_CRYSTAL_PAIR.getSecond(), TTB_ITEMS.BLOOD_CRYSTAL_PAIR.getFirst());
    public static final DeferredItem<Item> BLOOD_CONTAINER = REGISTER.register(TTB_ITEMS.BLOOD_CONTAINER_PAIR.getSecond(), TTB_ITEMS.BLOOD_CONTAINER_PAIR.getFirst());

    public static final DeferredItem<AntibloodEquipment> ANTIBLOOD_CHARM = REGISTER.register(TTB_ITEMS.ANTIBLOOD_CHARM_PAIR.getSecond(), TTB_ITEMS.ANTIBLOOD_CHARM_PAIR.getFirst());
    public static final DeferredItem<AntibloodEquipment> SUPER_ANTIBLOOD_CHARM = REGISTER.register(TTB_ITEMS.SUPER_ANTIBLOOD_CHARM_PAIR.getSecond(), TTB_ITEMS.SUPER_ANTIBLOOD_CHARM_PAIR.getFirst());
    public static final DeferredItem<AntibloodEquipment> HYPER_ANTIBLOOD_CHARM = REGISTER.register(TTB_ITEMS.HYPER_ANTIBLOOD_CHARM_PAIR.getSecond(), TTB_ITEMS.HYPER_ANTIBLOOD_CHARM_PAIR.getFirst());
    public static final DeferredItem<AntibloodEquipment> MASTER_ANTIBLOOD_CHARM = REGISTER.register(TTB_ITEMS.MASTER_ANTIBLOOD_CHARM_PAIR.getSecond(), TTB_ITEMS.MASTER_ANTIBLOOD_CHARM_PAIR.getFirst());

    public static final DeferredItem<Item> FOUR_LEAF_CLOVER = REGISTER.register(TTB_ITEMS.FOUR_LEAF_CLOVER_PAIR.getSecond(), TTB_ITEMS.FOUR_LEAF_CLOVER_PAIR.getFirst());

    public static final DeferredItem<Item> IRON_BLOOD_CATHETER_EMPTY = REGISTER.register(TTB_ITEMS.IRON_BLOOD_CATHETER_EMPTY_PAIR.getSecond(), TTB_ITEMS.IRON_BLOOD_CATHETER_EMPTY_PAIR.getFirst());
    public static final DeferredItem<Item> GOLD_BLOOD_CATHETER_EMPTY = REGISTER.register(TTB_ITEMS.GOLD_BLOOD_CATHETER_EMPTY_PAIR.getSecond(), TTB_ITEMS.GOLD_BLOOD_CATHETER_EMPTY_PAIR.getFirst());
    public static final DeferredItem<Item> DIAMOND_BLOOD_CATHETER_EMPTY = REGISTER.register(TTB_ITEMS.DIAMOND_BLOOD_CATHETER_EMPTY_PAIR.getSecond(), TTB_ITEMS.DIAMOND_BLOOD_CATHETER_EMPTY_PAIR.getFirst());
    public static final DeferredItem<Item> IRON_BLOOD_CATHETER_FULL = REGISTER.register(TTB_ITEMS.IRON_BLOOD_CATHETER_FULL_PAIR.getSecond(), TTB_ITEMS.IRON_BLOOD_CATHETER_FULL_PAIR.getFirst());
    public static final DeferredItem<Item> GOLD_BLOOD_CATHETER_FULL = REGISTER.register(TTB_ITEMS.GOLD_BLOOD_CATHETER_FULL_PAIR.getSecond(), TTB_ITEMS.GOLD_BLOOD_CATHETER_FULL_PAIR.getFirst());
    public static final DeferredItem<Item> DIAMOND_BLOOD_CATHETER_FULL = REGISTER.register(TTB_ITEMS.DIAMOND_BLOOD_CATHETER_FULL_PAIR.getSecond(), TTB_ITEMS.DIAMOND_BLOOD_CATHETER_FULL_PAIR.getFirst());
}