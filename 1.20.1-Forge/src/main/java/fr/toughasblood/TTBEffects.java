package fr.toughasblood;

import fr.toughasblood.blood.BloodData;
import fr.toughasblood.blood.IBloodHolder;
import fr.toughasblood.compat.EnhancedVisualsCompat;
import fr.toughasblood.config.TTBConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;

@OnlyIn(Dist.CLIENT)
@Mod.EventBusSubscriber(modid = TougherThanBlood.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class TTBEffects
{
    private static final ResourceLocation BLOOD_SHADER =
            ResourceLocation.fromNamespaceAndPath(TougherThanBlood.MODID, "shaders/post/blood_lag.json");

    @SubscribeEvent
    public static void onPlayerTick(LivingEvent.LivingTickEvent event)
    {
        if (!(event.getEntity() instanceof Player player) || !player.level().isClientSide) {
            return;
        }

        Minecraft mc = Minecraft.getInstance();
        if (player != mc.player || !(player instanceof IBloodHolder bloodHolder)) {
            return;
        }

        mc.execute(() -> updateBloodShader(mc, player, bloodHolder));
    }

    private static void updateBloodShader(Minecraft mc, Player player, IBloodHolder bloodHolder)
    {
        if (player != mc.player || !player.level().isClientSide) {
            return;
        }

        BloodData bloodData = bloodHolder.getBlood();
        float bloodBarReference = bloodData.getBloodLevelBarReference();
        float percentage = bloodBarReference > 0.0F
                ? Mth.clamp(bloodData.getBloodLevel() / bloodBarReference, 0.0F, 1.0F)
                : 0.0F;
        GameRenderer renderer = mc.gameRenderer;
        boolean bloodShaderActive = renderer.currentEffect() != null
                && BLOOD_SHADER.toString().equals(renderer.currentEffect().getName());

        boolean bloodVisualEffectEnabled = TTBConfig.BLOOD_VISUAL_EFFECT.get();
        float bloodVisualEffectPercentage = TTBConfig.BLOOD_VISUAL_EFFECT_PERCENTAGE.get().floatValue();
        boolean enhancedVisualsCompat = ModList.get().isLoaded("enhancedvisuals") && TTBConfig.ENHANCED_VISUALS_HEARTBEAT_COMPAT.get();

        if (bloodVisualEffectEnabled && percentage <= bloodVisualEffectPercentage) {
            if (renderer.currentEffect() == null) {
                renderer.loadEffect(BLOOD_SHADER);
            }
            if (enhancedVisualsCompat) {
                EnhancedVisualsCompat.updateHeartbeat(mc, player, percentage, bloodVisualEffectPercentage);
            }
        } else {
            if (enhancedVisualsCompat) {
                EnhancedVisualsCompat.resetHeartbeat();
            }
            if (bloodShaderActive) {
                renderer.shutdownEffect();
            }
        }
    }
}