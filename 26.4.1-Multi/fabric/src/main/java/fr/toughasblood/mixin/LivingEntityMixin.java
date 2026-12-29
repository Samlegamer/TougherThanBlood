package fr.toughasblood.mixin;

import fr.toughasblood.TougherThanBloodFabric;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    @Shadow
    protected ItemStack useItem;

    @Inject(method = "completeUsingItem", at = @At("HEAD"))
    private void onCompleteUsingItem(CallbackInfo ci) {
        if (!this.useItem.isEmpty()) {
            LivingEntity entity = (LivingEntity) (Object) this;
            TougherThanBloodFabric.BLOOD_FUNC.onEatSugarFoodItem(
                    entity,
                    this.useItem.getItem(),
                    this.useItem.has(DataComponents.FOOD)
            );
        }
    }
}
