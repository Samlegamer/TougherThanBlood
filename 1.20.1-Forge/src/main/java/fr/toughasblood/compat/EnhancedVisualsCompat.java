package fr.toughasblood.compat;

import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import team.creative.creativecore.common.config.premade.curve.DecimalCurve;
import team.creative.enhancedvisuals.client.VisualManager;
import team.creative.enhancedvisuals.common.handler.VisualHandlers;

@OnlyIn(Dist.CLIENT)
public final class EnhancedVisualsCompat
{
    private static int heartbeatTicks;

    private EnhancedVisualsCompat()
    {
    }

    public static void updateHeartbeat(Minecraft mc, Player player, float bloodPercentage,
                                       float bloodVisualEffectPercentage)
    {
        if (mc.isPaused() || !player.isAlive()) {
            resetHeartbeat();
            return;
        }

        var heartbeat = VisualHandlers.HEARTBEAT;
        float intensity = Mth.clamp(
                (bloodVisualEffectPercentage - bloodPercentage) / bloodVisualEffectPercentage * 2.0F,
                0.0F,
                0.7F);

        if (heartbeatTicks <= 0) {
            heartbeatTicks = (int) (bloodPercentage * heartbeat.heartbeatTimeFactor + heartbeat.minHeartbeatLength);
            VisualManager.addVisualFadeOut(
                    heartbeat.lowhealth,
                    heartbeat,
                    new DecimalCurve(
                            0,
                            intensity * heartbeat.heartbeatOverlayIntensity,
                            heartbeat.heartbeatOverlayDuration,
                            0));
            VisualManager.addVisualFadeOut(
                    heartbeat.blur,
                    heartbeat,
                    new DecimalCurve(
                            0,
                            intensity * heartbeat.heartbeatBlurIntensity,
                            heartbeat.heartbeatBlurDuration,
                            0));
            heartbeat.playSound(ResourceLocation.tryBuild("enhancedvisuals", "heartbeatout"), heartbeat.heartbeatVolume);
        } else if (heartbeatTicks == 5) {
            VisualManager.addVisualFadeOut(
                    heartbeat.blur,
                    heartbeat,
                    new DecimalCurve(
                            0,
                            intensity * heartbeat.heartbeatBlurIntensity,
                            heartbeat.heartbeatBlurDuration,
                            0));
            heartbeat.playSound(ResourceLocation.tryBuild("enhancedvisuals", "heartbeatin"), heartbeat.heartbeatVolume);
        }

        heartbeatTicks--;
    }

    public static void resetHeartbeat()
    {
        heartbeatTicks = 0;
    }
}
