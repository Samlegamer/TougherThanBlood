package fr.toughasblood.utils;

import fr.toughasblood.config.TTBConfigFabric;
import fr.toughasblood.item.*;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import java.util.List;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

public class TTBAPIFabric implements TTBAPI {
    @Override
    public boolean isClient() {
        return FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT;
    }

    @Override
    public boolean isPresent(LivingEntity livingEntity) {
        return true;
    }

    @Override
    public boolean isLoaded(String modid) {
        return FabricLoader.getInstance().isModLoaded(modid);
    }

    @Override
    public Supplier<AntibloodEquipment> antibloodCharmItem(String name) {
        return () -> new AntibloodCharmItem(new Item.Properties().setId(TTBItems.setKey(name)), 2);
    }

    @Override
    public Supplier<AntibloodEquipment> superAntibloodCharmItem(String name) {
        return () -> new AntibloodCharmItem(new Item.Properties().setId(TTBItems.setKey(name)), 5);
    }

    @Override
    public Supplier<AntibloodEquipment> hyperAntibloodCharmItem(String name) {
        return () -> new AntibloodCharmItem(new Item.Properties().setId(TTBItems.setKey(name)), 7);
    }

    @Override
    public Supplier<AntibloodEquipment> masterAntibloodCharmItem(String name) {
        return () -> new AntibloodCharmItem(new Item.Properties().setId(TTBItems.setKey(name)), 10);
    }

    @Override
    public Supplier<FourLeafCloverEquipment> fourLeafCloverEquipment(String name) {
        return () -> new FourLeafCloverItem(new Item.Properties().setId(TTBItems.setKey(name)));
    }

    @Override
    public float MAX_BLOOD_LEVEL() {
        return TTBConfigFabric.MAX_BLOOD_LEVEL.get().floatValue();
    }

    @Override
    public float BASE_BLOOD_LEVEL() {
        return TTBConfigFabric.BASE_BLOOD_LEVEL.get().floatValue();
    }

    @Override
    public int GAIN_BLOOD_OF_UNDYING() {
        return TTBConfigFabric.GAIN_BLOOD_OF_UNDYING.get();

    }

    @Override
    public int BLOOD_CONTAINER_ADDING() {
        return TTBConfigFabric.BLOOD_CONTAINER_ADDING.get();
    }

    @Override
    public float FOOD_EXHAUSTION() {
        return TTBConfigFabric.FOOD_EXHAUSTION.get().floatValue();
    }

    @Override
    public float BLOOD_DAMAGE_MULTIPLIER() {
        return TTBConfigFabric.BLOOD_DAMAGE_MULTIPLIER.get().floatValue();
    }

    @Override
    public boolean BLOOD_BYPASS_ARMOR() {
        return TTBConfigFabric.BLOOD_BYPASS_ARMOR.get();
    }

    @Override
    public IntSupplier IRON_BLOOD_CATHETER_GAIN() {
        return TTBConfigFabric.IRON_BLOOD_CATHETER_GAIN::get;
    }

    @Override
    public IntSupplier IRON_BLOOD_CATHETER_HEART_LOOSE() {
        return TTBConfigFabric.IRON_BLOOD_CATHETER_HEART_LOOSE::get;
    }

    @Override
    public IntSupplier GOLD_BLOOD_CATHETER_GAIN() {
        return TTBConfigFabric.GOLD_BLOOD_CATHETER_GAIN::get;
    }

    @Override
    public IntSupplier GOLD_BLOOD_CATHETER_HEART_LOOSE() {
        return TTBConfigFabric.GOLD_BLOOD_CATHETER_HEART_LOOSE::get;
    }

    @Override
    public IntSupplier DIAMOND_BLOOD_CATHETER_GAIN() {
        return TTBConfigFabric.DIAMOND_BLOOD_CATHETER_GAIN::get;
    }

    @Override
    public IntSupplier DIAMOND_BLOOD_CATHETER_HEART_LOOSE() {
        return TTBConfigFabric.DIAMOND_BLOOD_CATHETER_HEART_LOOSE::get;
    }

    @Override
    public float BLOOD_VISUAL_EFFECT_PERCENTAGE() {
        return TTBConfigFabric.BLOOD_VISUAL_EFFECT_PERCENTAGE.get().floatValue();
    }

    @Override
    public boolean BLOOD_VISUAL_EFFECT() {
        return TTBConfigFabric.BLOOD_VISUAL_EFFECT.get();
    }

    @Override
    public boolean ENHANCED_VISUALS_HEARTBEAT_COMPAT() {
        return TTBConfigFabric.ENHANCED_VISUALS_HEARTBEAT_COMPAT.get();
    }

    @Override
    public boolean TAN_COMPAT() {
        return TTBConfigFabric.TAN_COMPAT.get();
    }

    @Override
    public float TAN_EXHAUSTION() {
        return TTBConfigFabric.TAN_EXHAUSTION.get().floatValue();
    }

    @Override
    public int TAN_THIRST_GOOD() {
        return TTBConfigFabric.TAN_THIRST_GOOD.get();
    }

    @Override
    public List<? extends String> SUGAR_FOODS_ITEMS() {
        return TTBConfigFabric.SUGAR_FOODS_ITEMS.get();
    }

    @Override
    public List<? extends String> SUGAR_FOODS_BLOCKS() {
        return TTBConfigFabric.SUGAR_FOODS_BLOCKS.get();
    }
}
