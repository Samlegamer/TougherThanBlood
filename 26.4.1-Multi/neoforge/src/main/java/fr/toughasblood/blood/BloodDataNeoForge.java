package fr.toughasblood.blood;

import fr.toughasblood.TougherThanBloodNeoForge;
import fr.toughasblood.item.AntibloodEquipment;
import fr.toughasblood.item.TTBItemsRegistry;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import top.theillusivec4.curios.api.CuriosApi;

import java.util.List;

public class BloodDataNeoForge extends BloodData {
    public BloodDataNeoForge() {
        super(TougherThanBloodNeoForge.TTB_API_NEO_FORGE);
    }

    public void looseBleedNeoForge(LivingDamageEvent.Post ev) {
        boolean entityHaveAntiblood = false;
        int divisor = 1;
        boolean entityHaveFourLeafClover = false;

        List<AntibloodEquipment> antibloodCharms = List.of(TTBItemsRegistry.ANTIBLOOD_CHARM.get(),
                TTBItemsRegistry.SUPER_ANTIBLOOD_CHARM.get(),
                TTBItemsRegistry.HYPER_ANTIBLOOD_CHARM.get(),
                TTBItemsRegistry.MASTER_ANTIBLOOD_CHARM.get());

        if(TougherThanBloodNeoForge.TTB_API_NEO_FORGE.isPresent(ev.getEntity()))
        {
            for (AntibloodEquipment antibloodCharm : antibloodCharms) {
                if (CuriosApi.getCuriosInventory(ev.getEntity()).get().isEquipped(antibloodCharm)) {
                    entityHaveAntiblood = true;
                    divisor = antibloodCharm.getDivisor();
                }
            }

            if (CuriosApi.getCuriosInventory(ev.getEntity()).get().isEquipped(TTBItemsRegistry.FOUR_LEAF_CLOVER.get())) {
                entityHaveFourLeafClover = true;
            }
        }



        super.looseBleed(ev.getEntity(), ev.getInflictedDamage(), TougherThanBloodNeoForge.TTB_API_NEO_FORGE.isPresent(ev.getEntity()),
                entityHaveAntiblood, divisor, entityHaveFourLeafClover);
    }
}
