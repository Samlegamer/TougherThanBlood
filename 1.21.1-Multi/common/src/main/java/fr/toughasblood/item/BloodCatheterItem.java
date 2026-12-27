package fr.toughasblood.item;

import fr.toughasblood.blood.BloodData;
import fr.toughasblood.blood.IBloodHolder;
import fr.toughasblood.damages.TTBDamages;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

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
    public InteractionResultHolder<ItemStack> use(Level pLevel, Player pPlayer, InteractionHand pUsedHand) {
        ItemStack stack = pPlayer.getItemInHand(pUsedHand);
        pPlayer.getCooldowns().addCooldown(this, 20);

        if (pPlayer instanceof IBloodHolder holder) {
            BloodData blood = holder.getBlood();
            Holder<DamageType> bleedingType = pPlayer.level().registryAccess()
                    .registryOrThrow(Registries.DAMAGE_TYPE)
                    .getHolderOrThrow(TTBDamages.BLEEDING_REGISTRY);

            if (blood != null && !pPlayer.isCreative() && !pPlayer.isSpectator()) {
                if (pLevel.isClientSide) {
                    return InteractionResultHolder.success(stack);
                }

                if (isFull) {
                    if (blood.getBloodLevel() < blood.getBloodLevelBarReference()) {
                        blood.gainBlood(this.bloodGain.getAsInt());
                        pPlayer.hurt(new DamageSource(bleedingType), this.heartLoose.getAsInt());

                        if (!pPlayer.getAbilities().instabuild) {
                            stack = new ItemStack(itemFullOrEmpty.get());
                        }
                    }
                } else {
                    blood.looseBlood(this.bloodGain.getAsInt());
                    pPlayer.hurt(new DamageSource(bleedingType), this.heartLoose.getAsInt());

                    if (!pPlayer.getAbilities().instabuild) {
                        stack = new ItemStack(itemFullOrEmpty.get());
                    }

                    if (blood.getBloodLevel() <= 0 && !pPlayer.isDeadOrDying()) {
                        pPlayer.hurt(new DamageSource(bleedingType), Float.MAX_VALUE);
                    }
                }
                return InteractionResultHolder.sidedSuccess(stack, pLevel.isClientSide);
            }
        }
        return InteractionResultHolder.fail(stack);
    }
}
