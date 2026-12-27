package fr.toughasblood.item;

import dev.emi.trinkets.api.SlotReference;
import dev.emi.trinkets.api.Trinket;
import fr.toughasblood.TougherThanBloodFabric;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class FourLeafCloverItem extends FourLeafCloverEquipment implements Trinket
{
    public FourLeafCloverItem(Properties pProperties) {
        super(pProperties, TougherThanBloodFabric.TTBAPI_FABRIC);
    }

    @Override
    public void tick(ItemStack stack, SlotReference slot, LivingEntity entity) {
        reloadMobEffect(entity);
    }
}
