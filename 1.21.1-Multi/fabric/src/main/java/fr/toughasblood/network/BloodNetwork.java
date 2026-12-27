package fr.toughasblood.network;

import fr.toughasblood.TougherThanBloodFabric;
import fr.toughasblood.blood.BloodData;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;

public class BloodNetwork
{
    public static void handleData(final BloodSyncPacket data, final ClientPlayNetworking.Context context) {
        if(TougherThanBloodFabric.TTBAPI_FABRIC.isClient())
        {
            context.client().execute(() -> BloodSyncClient.apply(data));
        }
    }

    public static void syncBlood(ServerPlayer player, BloodData blood) {
        ServerPlayNetworking.send(
                player,
                new BloodSyncPacket(
                        player.getId(),
                        blood.getBloodLevel(),
                        blood.getBloodLevelBarReference()
                )
        );
    }
}
