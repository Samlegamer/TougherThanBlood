package fr.toughasblood.utils;

import fr.toughasblood.item.AntibloodEquipment;
import fr.toughasblood.item.FourLeafCloverEquipment;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;

import java.util.List;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

public interface TTBAPI {
    boolean isClient();
    boolean isPresent(LivingEntity livingEntity);
    boolean isLoaded(String modid);

    Supplier<AntibloodEquipment> antibloodCharmItem(String name);
    Supplier<AntibloodEquipment> superAntibloodCharmItem(String name);
    Supplier<AntibloodEquipment> hyperAntibloodCharmItem(String name);
    Supplier<AntibloodEquipment> masterAntibloodCharmItem(String name);
    Supplier<FourLeafCloverEquipment> fourLeafCloverEquipment(String name);

    // Configuration values
    float MAX_BLOOD_LEVEL();
    float BASE_BLOOD_LEVEL();
    int GAIN_BLOOD_OF_UNDYING();
    int BLOOD_CONTAINER_ADDING();
    float FOOD_EXHAUSTION();
    float BLOOD_DAMAGE_MULTIPLIER();
    boolean BLOOD_BYPASS_ARMOR();
    IntSupplier IRON_BLOOD_CATHETER_GAIN();
    IntSupplier IRON_BLOOD_CATHETER_HEART_LOOSE();
    IntSupplier GOLD_BLOOD_CATHETER_GAIN();
    IntSupplier GOLD_BLOOD_CATHETER_HEART_LOOSE();
    IntSupplier DIAMOND_BLOOD_CATHETER_GAIN();
    IntSupplier DIAMOND_BLOOD_CATHETER_HEART_LOOSE();
    float BLOOD_VISUAL_EFFECT_PERCENTAGE();
    boolean BLOOD_VISUAL_EFFECT();
    boolean ENHANCED_VISUALS_HEARTBEAT_COMPAT();

    boolean TAN_COMPAT();
    float TAN_EXHAUSTION();
    int TAN_THIRST_GOOD();

    List<? extends String> SUGAR_FOODS_ITEMS();
    List<? extends String> SUGAR_FOODS_BLOCKS();

}
