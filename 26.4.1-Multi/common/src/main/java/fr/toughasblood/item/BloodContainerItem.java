package fr.toughasblood.item;

import fr.toughasblood.blood.BloodData;
import fr.toughasblood.blood.IBloodHolder;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.NonNull;

public class BloodContainerItem extends Item
{
    public BloodContainerItem(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public InteractionResult use(@NonNull Level pLevel, Player pPlayer, @NonNull InteractionHand pUsedHand) {
        ItemStack stack = pPlayer.getItemInHand(pUsedHand);
        if (pPlayer instanceof IBloodHolder holder) {
            BloodData blood = holder.getBlood();
            if (blood != null && blood.getBloodLevelBarReference() < blood.getBloodLevelMax()) {
                if (!pLevel.isClientSide()) {
                    blood.addBloodFromContainer();
                    if (!pPlayer.getAbilities().instabuild) {
                        stack.shrink(1);
                    }
                }
                return InteractionResult.SUCCESS_SERVER;
            }
        }
        return InteractionResult.FAIL;
    }
}
