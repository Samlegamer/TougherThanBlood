package fr.toughasblood;

import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import fr.toughasblood.item.TTBItems;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;

import java.util.function.Supplier;

public class TougherThanBlood
{
    public static final String MODID = "tougherthanblood";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static Pair<String, Supplier<CreativeModeTab>> TTBCreativeTab()
    {
        return Pair.of("tab", () -> CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0).icon(() -> getItem("blood_container").getDefaultInstance()).title(Component.translatable("itemGroup.toughasblood")).build());
    }

    public static ResourceLocation fromNamespaceAndPath(String namespace, String path)
    {
        return ResourceLocation.fromNamespaceAndPath(namespace, path);
    }

    public static ResourceLocation makeRLTTB(String path)
    {
        return fromNamespaceAndPath(MODID, path);
    }

    public static Item getItem(String name)
    {
        return BuiltInRegistries.ITEM.get(makeRLTTB(name));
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
