package fr.toughasblood.compat;

import fr.toughasblood.blood.BloodData;
import fr.toughasblood.blood.IBloodHolder;
import fr.toughasblood.config.TTBConfig;
import ichttt.mods.firstaid.api.event.FirstAidLivingDamageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;

public class FirstAidCompat
{
    @SubscribeEvent
    public static void onFirstAidDamage(FirstAidLivingDamageEvent event) {
        var before = event.getBeforeDamage();
        var after = event.getAfterDamage();

        if(TTBConfig.FIRST_AID_COMPAT.get()) {
            if (event.getEntity() instanceof IBloodHolder iBloodHolder) {
                BloodData bloodData = iBloodHolder.getBlood();
                if (after.HEAD.currentHealth < before.HEAD.currentHealth) {
                    bloodData.looseBlood(TTBConfig.FIRST_AID_HEAD_LOOSE_BLOOD.get());
                }

                if (after.BODY.currentHealth < before.BODY.currentHealth) {
                    bloodData.looseBlood(TTBConfig.FIRST_AID_BODY_LOOSE_BLOOD.get());
                }
            }
        }
    }
}
