package fr.toughasblood.config;

import com.mojang.datafixers.util.Pair;
import fr.toughasblood.compat.BakeryCompat;
import fr.toughasblood.compat.FarmerDelightCompat;
import fr.toughasblood.compat.MetalApplesCompat;
import fr.toughasblood.compat.PamHarvestCraft2Compat;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.ForgeConfigSpec;
import java.util.ArrayList;
import java.util.List;

public class TTBConfig
{
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.IntValue BASE_BLOOD_LEVEL;
    public static final ForgeConfigSpec.IntValue MAX_BLOOD_LEVEL;
    public static final ForgeConfigSpec.IntValue BLOOD_CONTAINER_ADDING;
    public static final ForgeConfigSpec.DoubleValue FOOD_EXHAUSTION;
    public static final ForgeConfigSpec.IntValue GAIN_BLOOD_OF_UNDYING;
    public static final ForgeConfigSpec.DoubleValue BLOOD_DAMAGE_MULTIPLIER;
    public static final ForgeConfigSpec.BooleanValue BLOOD_BYPASS_ARMOR;
    public static final ForgeConfigSpec.BooleanValue BLOOD_VISUAL_EFFECT;
    public static final ForgeConfigSpec.DoubleValue BLOOD_VISUAL_EFFECT_PERCENTAGE;

    public static final ForgeConfigSpec.DoubleValue ANTIBLOOD_CHARM_DUNGEON_CHANCE;
    public static final ForgeConfigSpec.DoubleValue BLOOD_CRYSTAL_DUNGEON_CHANCE;
    public static final ForgeConfigSpec.DoubleValue BLOOD_CONTAINER_DUNGEON_CHANCE;
    public static final ForgeConfigSpec.DoubleValue FOUR_LEAF_CLOVER_DUNGEON_CHANCE;

    public static final ForgeConfigSpec.IntValue IRON_BLOOD_CATHETER_GAIN;
    public static final ForgeConfigSpec.IntValue IRON_BLOOD_CATHETER_HEART_LOOSE;
    public static final ForgeConfigSpec.IntValue GOLD_BLOOD_CATHETER_GAIN;
    public static final ForgeConfigSpec.IntValue GOLD_BLOOD_CATHETER_HEART_LOOSE;
    public static final ForgeConfigSpec.IntValue DIAMOND_BLOOD_CATHETER_GAIN;
    public static final ForgeConfigSpec.IntValue DIAMOND_BLOOD_CATHETER_HEART_LOOSE;

    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> SUGAR_FOODS_ITEMS;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> SUGAR_FOODS_BLOCKS;

    public static final ForgeConfigSpec.BooleanValue ENHANCED_VISUALS_HEARTBEAT_COMPAT;

    public static final ForgeConfigSpec.BooleanValue TAN_COMPAT;
    public static final ForgeConfigSpec.DoubleValue TAN_EXHAUSTION;
    public static final ForgeConfigSpec.IntValue TAN_THIRST_GOOD;

    public static final ForgeConfigSpec.BooleanValue FIRST_AID_COMPAT;
    public static final ForgeConfigSpec.IntValue FIRST_AID_HEAD_LOOSE_BLOOD;
    public static final ForgeConfigSpec.IntValue FIRST_AID_BODY_LOOSE_BLOOD;

    private static final List<String> VANILLA_FOODS_ITEMS = List.of(
            "minecraft:enchanted_golden_apple=20",
            "minecraft:golden_apple=8",
            "minecraft:honey_bottle=15",
            "minecraft:pumpkin_pie=6",
            "minecraft:beetroot_soup=4",
            "minecraft:cookie=7",
            "minecraft:apple=5",
            "minecraft:sweet_berries=2",
            "minecraft:glow_berries=2",
            "minecraft:melon_slice=3",
            "minecraft:chorus_fruit=2",
            "minecraft:golden_carrot=6",
            "minecraft:carrot=3",
            "minecraft:beetroot=1",
            "minecraft:potato=1");

    static {
        BUILDER.push("Tougher Than Blood");
        BASE_BLOOD_LEVEL = BUILDER
                .comment("Set base blood level")
                .defineInRange("base_blood_level", 50, 10, 999);

        MAX_BLOOD_LEVEL = BUILDER
                .comment("Set the maximum blood level")
                .defineInRange("max_blood_level", 100, 20, 999);

        BLOOD_CONTAINER_ADDING = BUILDER
                .comment("Set amount of blood container add")
                .defineInRange("blood_container_adding", 10, 1, 100);

        FOOD_EXHAUSTION = BUILDER
                .comment("Set the food exhaustion(food consume) after one blood regeneration")
                .defineInRange("food_exhaustion", 0.4, 0.01, 1.0);

        GAIN_BLOOD_OF_UNDYING = BUILDER
                .comment("Set the gain of blood add on use Totem of Undying")
                .defineInRange("gain_blood_of_undying", 25, 1, 999);

        BLOOD_DAMAGE_MULTIPLIER = BUILDER
                .comment("Set the multiplier of blood loose 1.30 = 30% | 2.0 = 100%")
                .defineInRange("blood_damage_multiplier", 1.30, 1.0, 2.0);

        BLOOD_BYPASS_ARMOR = BUILDER
                .comment("Set true for allowing blood loose bypass armor")
                .define("blood_bypass_armor", true);

        BLOOD_VISUAL_EFFECT = BUILDER
                .comment("Set the blood visual effect")
                .define("blood_visual_effect", true);

        BLOOD_VISUAL_EFFECT_PERCENTAGE = BUILDER
                .comment("Set the percentage of blood remaining for active the blood lag effect")
                .defineInRange("blood_visual_effect_percentage", 0.25, 0.05, 0.95);

        ANTIBLOOD_CHARM_DUNGEON_CHANCE = BUILDER
                .comment("Set the percentage of chance to dungeon chest generate a antiblood charm")
                .defineInRange("antiblood_charm_dungeon_chance", 0.30, 0.01, 1.0);

        BLOOD_CRYSTAL_DUNGEON_CHANCE = BUILDER
                .comment("Set the percentage of chance to dungeon chest generate a blood crystal")
                .defineInRange("blood_crystal_dungeon_chance", 0.50, 0.01, 1.0);

        BLOOD_CONTAINER_DUNGEON_CHANCE = BUILDER
                .comment("Set the percentage of chance to dungeon chest generate a blood container")
                .defineInRange("blood_container_dungeon_chance", 0.20, 0.01, 1.0);

        FOUR_LEAF_CLOVER_DUNGEON_CHANCE = BUILDER
                .comment("Set the percentage of chance to dungeon chest generate a four leaf clover")
                .defineInRange("four_leaf_clover_dungeon_chance", 0.10, 0.01, 1.0);

        IRON_BLOOD_CATHETER_GAIN = BUILDER
                .comment("Set the blood gain of iron blood catheter")
                .defineInRange("iron_blood_catheter_gain", 25, 1, 999);

        IRON_BLOOD_CATHETER_HEART_LOOSE = BUILDER
                .comment("Set the heart damage for use iron blood catheter")
                .defineInRange("iron_blood_catheter_heart_loose", 2, 1, 999);

        GOLD_BLOOD_CATHETER_GAIN = BUILDER
                .comment("Set the blood gain of gold blood catheter")
                .defineInRange("gold_blood_catheter_gain", 50, 1, 999);

        GOLD_BLOOD_CATHETER_HEART_LOOSE = BUILDER
                .comment("Set the heart damage for use gold blood catheter")
                .defineInRange("gold_blood_catheter_heart_loose", 4, 1, 999);

        DIAMOND_BLOOD_CATHETER_GAIN = BUILDER
                .comment("Set the blood gain of diamond blood catheter")
                .defineInRange("diamond_blood_catheter_gain", 75, 1, 999);

        DIAMOND_BLOOD_CATHETER_HEART_LOOSE = BUILDER
                .comment("Set the heart damage for use diamond blood catheter")
                .defineInRange("diamond_blood_catheter_heart_loose", 6, 1, 999);

        SUGAR_FOODS_ITEMS = BUILDER
                .comment("Format: modid:item_id=blood_bonus (any food with no entry gives 0)")
                .defineList("sugar_foods_items",
                        listFusion(VANILLA_FOODS_ITEMS, FarmerDelightCompat.IDS, BakeryCompat.ITEMS_IDS,
                                PamHarvestCraft2Compat.Crops.IDS, PamHarvestCraft2Compat.FoodCore.IDS,
                                PamHarvestCraft2Compat.FoodExtended.IDS, MetalApplesCompat.IDS),
                        value -> value instanceof String);

        SUGAR_FOODS_BLOCKS = BUILDER
                .comment("Format: modid:block_id=blood_bonus (any block food with no entry gives 0)")
                .defineList("sugar_foods_blocks",
                        listFusion(List.of("minecraft:cake=2"),
                                BakeryCompat.BLOCKS_IDS),
                        value -> value instanceof String);

        BUILDER.push("Enhanced Visuals Compat");

        ENHANCED_VISUALS_HEARTBEAT_COMPAT = BUILDER
                .comment("Set the visual and heart beat sound from Enhanced Visuals mod if player have lower blood")
                .define("enhanced_visuals_heartbeat_compat", true);

        BUILDER.push("Tough as Nails Compat");

        TAN_COMPAT = BUILDER
                .comment("Set the Tough as Nails Compat (if is false, the below settings can't apply)")
                .define("tan_compat", true);

        TAN_EXHAUSTION = BUILDER
                .comment("Set the thirst exhaustion(thirst consume) after one blood regeneration")
                .defineInRange("tan_exhaustion", 0.2, 0.00, 1.0);

        TAN_THIRST_GOOD = BUILDER
                .comment("Set the thirst good for regenerate blood (if thirst > 6 (6=3 drop of water))")
                .defineInRange("tan_thirst_good", 6, 0, 20);

        BUILDER.push("First Aid Compat");

        FIRST_AID_COMPAT = BUILDER
                .comment("Set the First Aid Compat (if is false, the below settings can't apply)")
                .define("first_aid_compat", true);

        FIRST_AID_HEAD_LOOSE_BLOOD = BUILDER
                .comment("Set the blood loose on Head Damage")
                .defineInRange("first_aid_head_loose_blood", 4, 1, 999);

        FIRST_AID_BODY_LOOSE_BLOOD = BUILDER
                .comment("Set the blood loose on Body Damage")
                .defineInRange("first_aid_body_loose_blood", 2, 1, 999);

        BUILDER.pop();
        SPEC = BUILDER.build();
    }

    @SafeVarargs
    private static List<String> listFusion(List<String>... list) {
        List<String> listFusion = new ArrayList<>();

        for (List<String> listFusions : list) {
            listFusion.addAll(listFusions);
        }
        return listFusion;
    }

    private static Pair<Float, Float> extractArmorAndToughness(LivingEntity livingEntity) {
        float armor = 0.0f;
        float toughness = 0.0f;
        for(ItemStack stack : livingEntity.getArmorSlots())
        {
            if(stack.getItem() instanceof ArmorItem armorItem)
            {
                armor = armor + armorItem.getDefense();
                toughness = toughness + armorItem.getToughness();
            }
        }
        return Pair.of(armor, toughness);
    }

    public static float damageBeforeArmor(float damageAfterArmor, LivingEntity livingEntity) {
        if (damageAfterArmor <= 0.0F) {
            return 0.0F;
        }

        Pair<Float, Float> floatPair = extractArmorAndToughness(livingEntity);
        float armor = floatPair.getFirst();
        float toughness = floatPair.getSecond();

        double low = 0.0;
        double high = damageAfterArmor * 5.0;

        for (int i = 0; i < 32; i++) {
            double incoming = (low + high) * 0.5;
            double effectiveArmor = Math.max(
                    armor * 0.2,
                    Math.min(20.0, armor - incoming / (2.0 + toughness / 4.0))
            );
            double reducedDamage = incoming * (1.0 - effectiveArmor / 25.0);

            if (reducedDamage < damageAfterArmor) {
                low = incoming;
            } else {
                high = incoming;
            }
        }

        return (float) ((low + high) * 0.5);
    }
}