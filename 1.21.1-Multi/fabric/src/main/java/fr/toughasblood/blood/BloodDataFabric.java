package fr.toughasblood.blood;

import dev.emi.trinkets.api.TrinketsApi;
import fr.toughasblood.TougherThanBloodFabric;
import fr.toughasblood.item.AntibloodEquipment;
import fr.toughasblood.item.TTBItemsRegistry;
import net.minecraft.world.entity.LivingEntity;

import java.util.List;

public class BloodDataFabric extends BloodData {
    public BloodDataFabric() {
        super(TougherThanBloodFabric.TTBAPI_FABRIC);
    }

    public void looseBleedFabric(LivingEntity entity, float damageTaken) {
        boolean entityHaveAntiblood = false;
        int divisor = 1;
        boolean entityHaveFourLeafClover = false;

        List<AntibloodEquipment> antibloodCharms = List.of(
                TTBItemsRegistry.ANTIBLOOD_CHARM,
                TTBItemsRegistry.SUPER_ANTIBLOOD_CHARM,
                TTBItemsRegistry.HYPER_ANTIBLOOD_CHARM,
                TTBItemsRegistry.MASTER_ANTIBLOOD_CHARM
        );

        if (TougherThanBloodFabric.TTBAPI_FABRIC.isPresent(entity)) {
            var component = TrinketsApi.getTrinketComponent(entity);
            if (component.isPresent()) {
                for (AntibloodEquipment antibloodCharm : antibloodCharms) {
                    if (component.get().isEquipped(antibloodCharm)) {
                        entityHaveAntiblood = true;
                        divisor = antibloodCharm.getDivisor();
                    }
                }
                if (component.get().isEquipped(TTBItemsRegistry.FOUR_LEAF_CLOVER)) {
                    entityHaveFourLeafClover = true;
                }
            }
        }

        super.looseBleed(
                entity,
                damageTaken,
                TougherThanBloodFabric.TTBAPI_FABRIC.isPresent(entity),
                entityHaveAntiblood,
                divisor,
                entityHaveFourLeafClover
        );
    }
}
