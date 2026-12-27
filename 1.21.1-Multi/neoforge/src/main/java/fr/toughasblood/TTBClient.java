package fr.toughasblood;

import fr.toughasblood.blood.BloodData;
import fr.toughasblood.blood.BloodGui;
import fr.toughasblood.blood.IBloodHolder;
import fr.toughasblood.compat.EnhancedVisualsCompat;
import fr.toughasblood.config.TTBConfigNeoForge;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = TougherThanBlood.MODID, value = Dist.CLIENT)
public class TTBClient {
    private static final ResourceLocation BLOOD_SHADER = TougherThanBlood.makeRLTTB("shaders/post/blood_lag.json");

    @SubscribeEvent
    public static void registerGuiLayers(RegisterGuiLayersEvent event) {
        event.registerAbove(
                VanillaGuiLayers.FOOD_LEVEL,
                ResourceLocation.fromNamespaceAndPath(TougherThanBlood.MODID, "blood_hud"),
                BloodGui.BLOOD_HUD
        );
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event)
    {
        Player player = event.getEntity();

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

        boolean bloodVisualEffectEnabled = TTBConfigNeoForge.BLOOD_VISUAL_EFFECT.get();
        float bloodVisualEffectPercentage = TTBConfigNeoForge.BLOOD_VISUAL_EFFECT_PERCENTAGE.get().floatValue();
        boolean enhancedVisualsCompat = TougherThanBloodNeoForge.TTB_API_NEO_FORGE.isLoaded("enhancedvisuals") && TTBConfigNeoForge.ENHANCED_VISUALS_HEARTBEAT_COMPAT.get();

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
