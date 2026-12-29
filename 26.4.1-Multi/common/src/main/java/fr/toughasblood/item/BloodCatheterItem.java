package fr.toughasblood.item;

import fr.toughasblood.blood.BloodData;
import fr.toughasblood.blood.IBloodHolder;
import fr.toughasblood.damages.TTBDamages;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.NonNull;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

public class BloodCatheterItem extends Item
{
    private final IntSupplier heartLoose;
    private final IntSupplier bloodGain;
    private final Supplier<Item> itemFullOrEmpty;
    private final boolean isFull;

    public BloodCatheterItem(Properties pProperties, IntSupplier heartLoose,
                             IntSupplier bloodGain, Supplier<Item> itemFullOrEmpty,
                             boolean isFull) {
        super(pProperties.stacksTo(1));
        this.heartLoose = heartLoose;
        this.bloodGain = bloodGain;
        this.itemFullOrEmpty = itemFullOrEmpty;
        this.isFull = isFull;
    }

    @Override
    public @NonNull InteractionResult use(@NonNull Level pLevel, Player pPlayer, @NonNull InteractionHand pUsedHand)
    {
        pPlayer.getCooldowns().addCooldown(this.getDefaultInstance(), 20);

        if (pPlayer instanceof IBloodHolder holder) {
            BloodData blood = holder.getBlood();
            Holder<DamageType> bleedingType = pPlayer.level().registryAccess()
                    .lookupOrThrow(Registries.DAMAGE_TYPE)
                    .getOrThrow(TTBDamages.BLEEDING_REGISTRY);

            if (blood != null && !pPlayer.isCreative() && !pPlayer.isSpectator()) {
                if (pLevel.isClientSide()) {
                    return InteractionResult.SUCCESS;
                }

                if(pLevel instanceof ServerLevel serverLevel)
                {
                if (isFull) {
                    if (blood.getBloodLevel() < blood.getBloodLevelBarReference()) {
                        blood.gainBlood(this.bloodGain.getAsInt());
                        pPlayer.hurtServer(serverLevel, new DamageSource(bleedingType), this.heartLoose.getAsInt());

                        if (!pPlayer.getAbilities().instabuild) {
                            pPlayer.setItemInHand(pUsedHand, itemFullOrEmpty.get().getDefaultInstance());
                        }
                    }
                } else {
                    blood.looseBlood(this.bloodGain.getAsInt());
                    pPlayer.hurtServer(serverLevel, new DamageSource(bleedingType), this.heartLoose.getAsInt());

                    if (!pPlayer.getAbilities().instabuild && blood.getBloodLevel() > 0) {
                        pPlayer.setItemInHand(pUsedHand, itemFullOrEmpty.get().getDefaultInstance());
                    }

                    if (blood.getBloodLevel() <= 0 && !pPlayer.isDeadOrDying()) {
                        pPlayer.hurtServer(serverLevel, new DamageSource(bleedingType), Float.MAX_VALUE);
                    }
                }
                }
                return InteractionResult.SUCCESS_SERVER;
            }
        }
        return InteractionResult.FAIL;
    }
}