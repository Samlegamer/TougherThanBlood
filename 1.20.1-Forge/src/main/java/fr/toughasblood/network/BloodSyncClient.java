package fr.toughasblood.network;

import fr.toughasblood.blood.IBloodHolder;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
final class BloodSyncClient
{
    private BloodSyncClient() {}

    static void apply(BloodSyncPacket packet) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null) {
            return;
        }

        Entity entity = minecraft.level.getEntity(packet.playerId());
        if (entity instanceof Player player && player instanceof IBloodHolder holder) {
            holder.getBlood().setBloodLevel(packet.bloodLevel());
            holder.getBlood().setBloodLevelBarReference(packet.bloodLevelBarReference());
        }
    }
}
