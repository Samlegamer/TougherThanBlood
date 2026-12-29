package fr.toughasblood;

import fr.toughasblood.blood.BloodGui;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterHudLayersEvent;
import net.neoforged.neoforge.client.gui.HudLayer;
import net.neoforged.neoforge.client.gui.VanillaHudLayers;
import org.jspecify.annotations.NonNull;

@EventBusSubscriber(modid = TougherThanBlood.MODID, value = Dist.CLIENT)
public class TTBClient {

    @SubscribeEvent
    public static void registerGuiLayers(RegisterHudLayersEvent event) {
        event.registerAbove(
                VanillaHudLayers.FOOD_LEVEL,
                TougherThanBlood.makeRLTTB("blood_hud"),
                new HudLayer() {
                    @Override
                    public void render(@NonNull GuiGraphicsExtractor guiGraphics) {
                        BloodGui.setBloodHud(guiGraphics);
                    }
                }
        );
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        TTBShader.loadBloodShader(TougherThanBloodNeoForge.TTB_API_NEO_FORGE);
    }
}
