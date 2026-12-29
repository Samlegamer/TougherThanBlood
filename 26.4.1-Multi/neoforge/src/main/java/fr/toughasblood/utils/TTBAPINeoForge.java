package fr.toughasblood.utils;

import fr.toughasblood.config.TTBConfigNeoForge;
import fr.toughasblood.item.*;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLLoader;
import top.theillusivec4.curios.api.CuriosApi;

import java.util.List;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

public class TTBAPINeoForge implements TTBAPI
{
    @Override
    public boolean isClient() {
        return FMLLoader.getCurrent().getDist() == Dist.CLIENT;
    }

    @Override
    public boolean isPresent(LivingEntity livingEntity) {
        return CuriosApi.getCuriosInventory(livingEntity).isPresent();
    }

    @Override
    public boolean isLoaded(String modid) {
        return ModList.get().isLoaded(modid);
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
        return TTBConfigNeoForge.MAX_BLOOD_LEVEL.get().floatValue();
    }

    @Override
    public float BASE_BLOOD_LEVEL() {
        return TTBConfigNeoForge.BASE_BLOOD_LEVEL.get().floatValue();
    }

    @Override
    public int GAIN_BLOOD_OF_UNDYING() {
        return TTBConfigNeoForge.GAIN_BLOOD_OF_UNDYING.get();

    }

    @Override
    public int BLOOD_CONTAINER_ADDING() {
        return TTBConfigNeoForge.BLOOD_CONTAINER_ADDING.get();
    }

    @Override
    public float FOOD_EXHAUSTION() {
        return TTBConfigNeoForge.FOOD_EXHAUSTION.get().floatValue();
    }

    @Override
    public float BLOOD_DAMAGE_MULTIPLIER() {
        return TTBConfigNeoForge.BLOOD_DAMAGE_MULTIPLIER.get().floatValue();
    }

    @Override
    public boolean BLOOD_BYPASS_ARMOR() {
        return TTBConfigNeoForge.BLOOD_BYPASS_ARMOR.get();
    }

    @Override
    public IntSupplier IRON_BLOOD_CATHETER_GAIN() {
        return TTBConfigNeoForge.IRON_BLOOD_CATHETER_GAIN::get;
    }

    @Override
    public IntSupplier IRON_BLOOD_CATHETER_HEART_LOOSE() {
        return TTBConfigNeoForge.IRON_BLOOD_CATHETER_HEART_LOOSE::get;
    }

    @Override
    public IntSupplier GOLD_BLOOD_CATHETER_GAIN() {
        return TTBConfigNeoForge.GOLD_BLOOD_CATHETER_GAIN::get;
    }

    @Override
    public IntSupplier GOLD_BLOOD_CATHETER_HEART_LOOSE() {
        return TTBConfigNeoForge.GOLD_BLOOD_CATHETER_HEART_LOOSE::get;
    }

    @Override
    public IntSupplier DIAMOND_BLOOD_CATHETER_GAIN() {
        return TTBConfigNeoForge.DIAMOND_BLOOD_CATHETER_GAIN::get;
    }

    @Override
    public IntSupplier DIAMOND_BLOOD_CATHETER_HEART_LOOSE() {
        return TTBConfigNeoForge.DIAMOND_BLOOD_CATHETER_HEART_LOOSE::get;
    }

    @Override
    public float BLOOD_VISUAL_EFFECT_PERCENTAGE() {
        return TTBConfigNeoForge.BLOOD_VISUAL_EFFECT_PERCENTAGE.get().floatValue();
    }

    @Override
    public boolean BLOOD_VISUAL_EFFECT() {
        return TTBConfigNeoForge.BLOOD_VISUAL_EFFECT.get();
    }

    @Override
    public boolean ENHANCED_VISUALS_HEARTBEAT_COMPAT() {
        return TTBConfigNeoForge.ENHANCED_VISUALS_HEARTBEAT_COMPAT.get();
    }

    @Override
    public boolean TAN_COMPAT() {
        return TTBConfigNeoForge.TAN_COMPAT.get();
    }

    @Override
    public float TAN_EXHAUSTION() {
        return TTBConfigNeoForge.TAN_EXHAUSTION.get().floatValue();
    }

    @Override
    public int TAN_THIRST_GOOD() {
        return TTBConfigNeoForge.TAN_THIRST_GOOD.get();
    }

    @Override
    public List<? extends String> SUGAR_FOODS_ITEMS() {
        return TTBConfigNeoForge.SUGAR_FOODS_ITEMS.get();
    }

    @Override
    public List<? extends String> SUGAR_FOODS_BLOCKS() {
        return TTBConfigNeoForge.SUGAR_FOODS_BLOCKS.get();
    }
}