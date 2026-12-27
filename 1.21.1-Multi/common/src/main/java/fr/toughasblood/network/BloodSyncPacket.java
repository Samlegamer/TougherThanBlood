package fr.toughasblood.network;

import fr.toughasblood.TougherThanBlood;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import org.jetbrains.annotations.NotNull;

public record BloodSyncPacket(int playerId, float bloodLevel, float bloodLevelBarReference) implements CustomPacketPayload
{
    public static final Type<BloodSyncPacket> TYPE =
            new Type<>(TougherThanBlood.makeRLTTB("main"));

    public static final StreamCodec<ByteBuf, BloodSyncPacket> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.INT, BloodSyncPacket::playerId,
            ByteBufCodecs.FLOAT, BloodSyncPacket::bloodLevel,
            ByteBufCodecs.FLOAT, BloodSyncPacket::bloodLevelBarReference,
            BloodSyncPacket::new
    );

    @Override
    public @NotNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
