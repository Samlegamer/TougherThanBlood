package fr.toughasblood;

import fr.toughasblood.blood.BloodGui;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@OnlyIn(Dist.CLIENT)
@Mod.EventBusSubscriber(modid = TougherThanBlood.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class TTBClient
{
    @SubscribeEvent
    public static void onOverlayRender(RegisterGuiOverlaysEvent event) {
        event.registerAboveAll("blood_overlay",
                new BloodGui());
    }

}
