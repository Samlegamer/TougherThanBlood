package fr.toughasblood.blood;

import fr.toughasblood.TougherThanBlood;
import fr.toughasblood.network.BloodNetwork;
import fr.toughasblood.network.BloodSyncPacket;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = TougherThanBlood.MODID)
public class BloodPayload {
    @SubscribeEvent
    public static void registerPayload(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar(BloodNetwork.PROTOCOL_VERSION);

        registrar.playToClient(
                BloodSyncPacket.TYPE,
                BloodSyncPacket.STREAM_CODEC,
                BloodNetwork::handleData
        );
    }
}
