package fr.toughasblood.item;

import eu.pb4.trinkets.api.TrinketSlotAccess;
import eu.pb4.trinkets.api.callback.TrinketCallback;
import fr.toughasblood.TougherThanBloodFabric;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class FourLeafCloverItem extends FourLeafCloverEquipment implements TrinketCallback
{
    public FourLeafCloverItem(Properties pProperties) {
        super(pProperties, TougherThanBloodFabric.TTBAPI_FABRIC);
    }

    @Override
    public void tick(ItemStack stack, TrinketSlotAccess slot, LivingEntity entity) {
        reloadMobEffect(entity);
    }
}
