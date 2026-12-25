package fr.toughasblood.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public record BloodSyncPacket(int playerId, float bloodLevel, float bloodLevelBarReference)
{
    public static void encode(BloodSyncPacket packet, FriendlyByteBuf buffer) {
        buffer.writeVarInt(packet.playerId);
        buffer.writeFloat(packet.bloodLevel);
        buffer.writeFloat(packet.bloodLevelBarReference);
    }

    public static BloodSyncPacket decode(FriendlyByteBuf buffer) {
        return new BloodSyncPacket(buffer.readVarInt(), buffer.readFloat(), buffer.readFloat());
    }

    public static void handle(BloodSyncPacket packet, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() ->
                DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> BloodSyncClient.apply(packet))
        );
        context.setPacketHandled(true);
    }
}
