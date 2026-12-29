package fr.toughasblood.item;

import com.mojang.datafixers.util.Pair;
import fr.toughasblood.TougherThanBlood;
import fr.toughasblood.utils.TTBAPI;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import java.util.function.Supplier;

public class TTBItems {
    public final Pair<Supplier<Item>, String> BLOOD_CRYSTAL_PAIR;
    public final Pair<Supplier<Item>, String> BLOOD_CONTAINER_PAIR;

    public final Pair<Supplier<AntibloodEquipment>, String> ANTIBLOOD_CHARM_PAIR;
    public final Pair<Supplier<AntibloodEquipment>, String> SUPER_ANTIBLOOD_CHARM_PAIR;
    public final Pair<Supplier<AntibloodEquipment>, String> HYPER_ANTIBLOOD_CHARM_PAIR;
    public final Pair<Supplier<AntibloodEquipment>, String> MASTER_ANTIBLOOD_CHARM_PAIR;
    public final Pair<Supplier<FourLeafCloverEquipment>, String> FOUR_LEAF_CLOVER_PAIR;

    public final Pair<Supplier<Item>, String> IRON_BLOOD_CATHETER_EMPTY_PAIR;
    public final Pair<Supplier<Item>, String> GOLD_BLOOD_CATHETER_EMPTY_PAIR;
    public final Pair<Supplier<Item>, String> DIAMOND_BLOOD_CATHETER_EMPTY_PAIR;
    public final Pair<Supplier<Item>, String> IRON_BLOOD_CATHETER_FULL_PAIR;
    public final Pair<Supplier<Item>, String> GOLD_BLOOD_CATHETER_FULL_PAIR;
    public final Pair<Supplier<Item>, String> DIAMOND_BLOOD_CATHETER_FULL_PAIR;

    public TTBItems(TTBAPI ttbApi) {
        BLOOD_CRYSTAL_PAIR = Pair.of(() -> new Item(new Item.Properties().setId(setKey("blood_crystal"))), "blood_crystal");
        BLOOD_CONTAINER_PAIR = Pair.of(() -> new BloodContainerItem(new Item.Properties().setId(setKey("blood_container"))), "blood_container");

        ANTIBLOOD_CHARM_PAIR = Pair.of(ttbApi.antibloodCharmItem("antiblood_charm"), "antiblood_charm");
        SUPER_ANTIBLOOD_CHARM_PAIR = Pair.of(ttbApi.superAntibloodCharmItem("super_antiblood_charm"), "super_antiblood_charm");
        HYPER_ANTIBLOOD_CHARM_PAIR = Pair.of(ttbApi.hyperAntibloodCharmItem("hyper_antiblood_charm"), "hyper_antiblood_charm");
        MASTER_ANTIBLOOD_CHARM_PAIR = Pair.of(ttbApi.masterAntibloodCharmItem("master_antiblood_charm"), "master_antiblood_charm");
        FOUR_LEAF_CLOVER_PAIR = Pair.of(ttbApi.fourLeafCloverEquipment("four_leaf_clover"), "four_leaf_clover");

        IRON_BLOOD_CATHETER_EMPTY_PAIR = Pair.of(() -> new BloodCatheterItem(new Item.Properties().setId(setKey("iron_blood_catheter_full")), ttbApi.IRON_BLOOD_CATHETER_HEART_LOOSE(), ttbApi.IRON_BLOOD_CATHETER_GAIN(), () -> TougherThanBlood.getItem("iron_blood_catheter_full"), false), "iron_blood_catheter_empty");
        GOLD_BLOOD_CATHETER_EMPTY_PAIR = Pair.of(() -> new BloodCatheterItem(new Item.Properties().setId(setKey("gold_blood_catheter_full")), ttbApi.GOLD_BLOOD_CATHETER_HEART_LOOSE(), ttbApi.GOLD_BLOOD_CATHETER_GAIN(), () -> TougherThanBlood.getItem("gold_blood_catheter_full"), false), "gold_blood_catheter_empty");
        DIAMOND_BLOOD_CATHETER_EMPTY_PAIR = Pair.of(() -> new BloodCatheterItem(new Item.Properties().setId(setKey("diamond_blood_catheter_full")), ttbApi.DIAMOND_BLOOD_CATHETER_HEART_LOOSE(), ttbApi.DIAMOND_BLOOD_CATHETER_GAIN(), () -> TougherThanBlood.getItem("diamond_blood_catheter_full"), false), "diamond_blood_catheter_empty");
        IRON_BLOOD_CATHETER_FULL_PAIR = Pair.of(() -> new BloodCatheterItem(new Item.Properties().setId(setKey("iron_blood_catheter_empty")), ttbApi.IRON_BLOOD_CATHETER_HEART_LOOSE(), ttbApi.IRON_BLOOD_CATHETER_GAIN(), () -> TougherThanBlood.getItem("iron_blood_catheter_empty"), true), "iron_blood_catheter_full");
        GOLD_BLOOD_CATHETER_FULL_PAIR = Pair.of(() -> new BloodCatheterItem(new Item.Properties().setId(setKey("gold_blood_catheter_empty")), ttbApi.GOLD_BLOOD_CATHETER_HEART_LOOSE(), ttbApi.GOLD_BLOOD_CATHETER_GAIN(), () -> TougherThanBlood.getItem("gold_blood_catheter_empty"), true), "gold_blood_catheter_full");
        DIAMOND_BLOOD_CATHETER_FULL_PAIR = Pair.of(() -> new BloodCatheterItem(new Item.Properties().setId(setKey("diamond_blood_catheter_empty")), ttbApi.DIAMOND_BLOOD_CATHETER_HEART_LOOSE(), ttbApi.DIAMOND_BLOOD_CATHETER_GAIN(), () -> TougherThanBlood.getItem("diamond_blood_catheter_empty"), true), "diamond_blood_catheter_full");
    }

    public static ResourceKey<Item> setKey(String name)
    {
        return ResourceKey.create(Registries.ITEM, TougherThanBlood.makeRLTTB(name));
    }
}