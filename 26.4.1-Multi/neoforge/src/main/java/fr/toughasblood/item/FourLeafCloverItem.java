package fr.toughasblood.item;

import fr.toughasblood.TougherThanBloodNeoForge;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

public class FourLeafCloverItem extends FourLeafCloverEquipment implements ICurioItem
{
    public FourLeafCloverItem(Properties pProperties) {
        super(pProperties, TougherThanBloodNeoForge.TTB_API_NEO_FORGE);
    }

    @Override
    public void curioTick(SlotContext slotContext, ItemStack stack) {
        reloadMobEffect(slotContext.entity());
    }
}
