package fr.toughasblood.loot_modifiers;

import com.mojang.serialization.Codec;
import fr.toughasblood.TougherThanBlood;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class TTBLootRegistry {
    public static final DeferredRegister<Codec<? extends IGlobalLootModifier>> SERIALIZERS = DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, TougherThanBlood.MODID);

    public static final RegistryObject<Codec<? extends IGlobalLootModifier>> ADD_BLOOD_STUFF_IN_SIMPLE_DUNGEON =
            SERIALIZERS.register("add_blood_stuff_in_simple_dungeon", TTBLootModifiers.CODEC);
}