package fr.toughasblood.item;

import net.minecraft.world.item.Item;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

public class AntibloodCharm extends Item implements ICurioItem
{
    private final int div;

    public AntibloodCharm(Properties pProperties, int div)
    {
        super(pProperties.stacksTo(1));
        this.div = div;
    }

    public int getDivisor() {
        return div;
    }
}