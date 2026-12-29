package fr.toughasblood.item;

import fr.toughasblood.utils.IEquipment;
import fr.toughasblood.utils.TTBAPI;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import java.util.function.Consumer;

public abstract class FourLeafCloverEquipment extends Item implements IEquipment
{
    private final TTBAPI ttbapi;

    public FourLeafCloverEquipment(Properties pProperties, TTBAPI ttbapi)
    {
        super(pProperties.stacksTo(1));
        this.ttbapi = ttbapi;
    }

    protected void reloadMobEffect(LivingEntity livingEntity)
    {
        int baseDuration = 240;
        int minDuration = 100;
        Holder<MobEffect> mbEff = MobEffects.LUCK;

        if (livingEntity.hasEffect(mbEff)) {
            MobEffectInstance currentMobEffect = livingEntity.getEffect(mbEff);
            if(currentMobEffect != null)
            {
                if(currentMobEffect.getDuration() <= minDuration)
                {
                    currentMobEffect.duration = baseDuration;
                    livingEntity.addEffect(currentMobEffect);
                }
            }
        }
        else if (!livingEntity.hasEffect(mbEff) && ttbapi.isPresent(livingEntity))
        {
            MobEffectInstance eff = new MobEffectInstance(mbEff, baseDuration, 0, true, true);
            livingEntity.addEffect(eff);
        }
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
        builder.accept(Component.translatable("item.fourleaf_clover.tooltip1").withStyle(ChatFormatting.DARK_GREEN));
        builder.accept(Component.translatable("item.fourleaf_clover.tooltip2").withStyle(ChatFormatting.GREEN));
    }
}