package fr.toughasblood.data;

import fr.toughasblood.TougherThanBlood;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class TTBTags {
    public static final TagKey<Item> ANTIBLOODS = TagKey.create(Registries.ITEM, TougherThanBlood.makeRLTTB("antibloods"));
    public static final TagKey<Item> TOTEMS = TagKey.create(Registries.ITEM, TougherThanBlood.makeRLTTB("totems"));

}
