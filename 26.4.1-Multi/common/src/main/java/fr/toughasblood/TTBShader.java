package fr.toughasblood;

import fr.toughasblood.blood.BloodData;
import fr.toughasblood.blood.IBloodHolder;
import fr.toughasblood.compat.EnhancedVisualsCompat;
import fr.toughasblood.utils.TTBAPI;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public final class TTBShader
{
    private static final Identifier BLOOD_SHADER = TougherThanBlood.makeRLTTB("blood_lag");

    private TTBShader() {}

    public static void loadBloodShader(TTBAPI ttbapi)
    {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        boolean enhancedVisualsLoaded = ttbapi.isLoaded("enhancedvisuals");
        BloodData bloodData = player instanceof IBloodHolder bloodHolder ? bloodHolder.getBlood() : null;
        float bloodVisualEffectPercentage = ttbapi.BLOOD_VISUAL_EFFECT_PERCENTAGE();
        float bloodBarReference = bloodData != null ? bloodData.getBloodLevelBarReference() : 0.0F;
        float percentage = bloodBarReference > 0.0F
                ? Mth.clampedLerp(bloodData.getBloodLevel() / bloodBarReference, 0.0F, 1.0F)
                : 0.0F;
        boolean active = bloodData != null && ttbapi.BLOOD_VISUAL_EFFECT()
                && percentage <= bloodVisualEffectPercentage;

        if (player != null) {
            if (active) {
                if (!player.getActivePostEffects().contains(BLOOD_SHADER)) {
                    player.getActivePostEffects().add(BLOOD_SHADER);
                }
            } else {
                player.getActivePostEffects().remove(BLOOD_SHADER);
            }
        }

        if (enhancedVisualsLoaded) {
            if (active && ttbapi.ENHANCED_VISUALS_HEARTBEAT_COMPAT()) {
                EnhancedVisualsCompat.updateHeartbeat(mc, player, percentage, bloodVisualEffectPercentage);
            } else {
                EnhancedVisualsCompat.resetHeartbeat();
            }
        }
    }
}
