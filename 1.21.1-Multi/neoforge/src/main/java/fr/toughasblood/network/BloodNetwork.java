package fr.toughasblood.network;

import fr.toughasblood.TougherThanBloodNeoForge;
import fr.toughasblood.blood.BloodData;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public class BloodNetwork
{
    public static final String PROTOCOL_VERSION = "1";

    public static void handleData(final BloodSyncPacket data, final IPayloadContext context) {
        if(TougherThanBloodNeoForge.TTB_API_NEO_FORGE.isClient())
        {
            context.enqueueWork(() -> BloodSyncClient.apply(data));
        }
    }

    public static void syncBlood(ServerPlayer player, BloodData blood) {
        PacketDistributor.sendToPlayer(
                player,
                new BloodSyncPacket(
                        player.getId(),
                        blood.getBloodLevel(),
                        blood.getBloodLevelBarReference()
                )
        );
    }
}
