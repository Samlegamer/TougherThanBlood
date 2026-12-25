package fr.toughasblood.network;

import fr.toughasblood.TougherThanBlood;
import fr.toughasblood.blood.BloodData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

public final class BloodNetwork
{
    private static final String PROTOCOL_VERSION = "1";
    private static final SimpleChannel CHANNEL = NetworkRegistry.ChannelBuilder
            .named(ResourceLocation.fromNamespaceAndPath(TougherThanBlood.MODID, "main"))
            .networkProtocolVersion(() -> PROTOCOL_VERSION)
            .clientAcceptedVersions(PROTOCOL_VERSION::equals)
            .serverAcceptedVersions(PROTOCOL_VERSION::equals)
            .simpleChannel();

    private BloodNetwork() {}

    public static void register() {
        CHANNEL.messageBuilder(BloodSyncPacket.class, 0, NetworkDirection.PLAY_TO_CLIENT)
                .encoder(BloodSyncPacket::encode)
                .decoder(BloodSyncPacket::decode)
                .consumerMainThread(BloodSyncPacket::handle)
                .add();
    }

    public static void syncBlood(ServerPlayer player, BloodData blood) {
        CHANNEL.send(
                PacketDistributor.PLAYER.with(() -> player),
                new BloodSyncPacket(player.getId(), blood.getBloodLevel(), blood.getBloodLevelBarReference())
        );
    }
}
