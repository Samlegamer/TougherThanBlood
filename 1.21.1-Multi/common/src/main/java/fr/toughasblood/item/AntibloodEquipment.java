package fr.toughasblood.item;

import fr.toughasblood.utils.IEquipment;
import net.minecraft.world.item.Item;

public abstract class AntibloodEquipment extends Item implements IEquipment
{
    private final int div;

    public AntibloodEquipment(Properties pProperties, int div)
    {
        super(pProperties.stacksTo(1));
        this.div = div;
    }

    public int getDivisor() {
        return div;
    }
}