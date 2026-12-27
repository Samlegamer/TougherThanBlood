package fr.toughasblood;

import fr.toughasblood.blood.BloodData;
import fr.toughasblood.blood.BloodGui;
import fr.toughasblood.blood.IBloodHolder;
import fr.toughasblood.compat.EnhancedVisualsCompat;
import fr.toughasblood.config.TTBConfigFabric;
import fr.toughasblood.network.BloodNetwork;
import fr.toughasblood.network.BloodSyncPacket;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;

public class TTBClient implements ClientModInitializer {
    private static final ResourceLocation BLOOD_SHADER = TougherThanBlood.makeRLTTB("shaders/post/blood_lag.json");

    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(BloodSyncPacket.TYPE, BloodNetwork::handleData);
        HudRenderCallback.EVENT.register(BloodGui.BLOOD_HUD::render);
        ClientTickEvents.END_CLIENT_TICK.register(server -> {
            LocalPlayer player = server.player;
            if (player instanceof IBloodHolder bloodHolder) {
                server.execute(() -> updateBloodShader(server, player, bloodHolder));
            }
        });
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

        boolean bloodVisualEffectEnabled = TTBConfigFabric.BLOOD_VISUAL_EFFECT.get();
        float bloodVisualEffectPercentage = TTBConfigFabric.BLOOD_VISUAL_EFFECT_PERCENTAGE.get().floatValue();
        boolean enhancedVisualsCompat = TougherThanBloodFabric.TTBAPI_FABRIC.isLoaded("enhancedvisuals") && TTBConfigFabric.ENHANCED_VISUALS_HEARTBEAT_COMPAT.get();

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
