package fr.toughasblood.damages;

import fr.toughasblood.TougherThanBlood;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageType;

public class TTBDamages {

    public static final ResourceKey<DamageType> BLEEDING_REGISTRY = ResourceKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(TougherThanBlood.MODID, "bleeding"));
}