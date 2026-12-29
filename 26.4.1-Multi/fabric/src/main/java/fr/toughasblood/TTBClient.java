package fr.toughasblood;

import fr.toughasblood.blood.BloodGui;
import fr.toughasblood.network.BloodNetwork;
import fr.toughasblood.network.BloodSyncPacket;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jspecify.annotations.NonNull;

public class TTBClient implements ClientModInitializer
{
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(BloodSyncPacket.TYPE, BloodNetwork::handleData);
        HudElementRegistry.addLast(TougherThanBlood.makeRLTTB("blood_hud"), new HudElement() {
            @Override
            public void extractRenderState(@NonNull GuiGraphicsExtractor graphics) {
                BloodGui.setBloodHud(graphics);
            }
        });
        ClientTickEvents.END_CLIENT_TICK.register(server -> {
            server.execute(() -> TTBShader.loadBloodShader(TougherThanBloodFabric.TTBAPI_FABRIC));
        });
    }
}
