package fr.toughasblood.mixin;

import fr.toughasblood.blood.BloodData;
import fr.toughasblood.blood.BloodDataNeoForge;
import fr.toughasblood.blood.IBloodHolder;
import fr.toughasblood.network.BloodNetwork;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public class MixinPlayer implements IBloodHolder
{
    @Unique
    protected final BloodDataNeoForge blood = new BloodDataNeoForge();
    @Unique
    private float lastSyncedBloodLevel = Float.NaN;
    @Unique
    private float lastSyncedBloodLevelBarReference = Float.NaN;

    @Inject(method = "tick", at = @At("HEAD"))
    public void tickBlood(CallbackInfo ci)
    {
        Player player = (Player) (Object) this;

        if (player instanceof ServerPlayer serverPlayer) {
            blood.regenerateBleed(player);
            if (lastSyncedBloodLevel != blood.getBloodLevel()
                    || lastSyncedBloodLevelBarReference != blood.getBloodLevelBarReference()) {
                BloodNetwork.syncBlood(serverPlayer, blood);
                lastSyncedBloodLevel = blood.getBloodLevel();
                lastSyncedBloodLevelBarReference = blood.getBloodLevelBarReference();
            }
        }
    }

    @Inject(method = "addAdditionalSaveData", at = @At("HEAD"))
    public void addDataBlood(ValueOutput output, CallbackInfo ci)
    {
        blood.addAdditionalSaveData(output);
    }

    @Inject(method = "readAdditionalSaveData", at = @At("HEAD"))
    public void readDataBlood(ValueInput input, CallbackInfo ci)
    {
        blood.readAdditionalSaveData(input);
    }

    @Override
    public BloodData getBlood() {
        return blood;
    }
}