package fr.toughasblood.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.List;

public class FourLeafClover extends Item implements ICurioItem
{
    public FourLeafClover(Properties pProperties)
    {
        super(pProperties.stacksTo(1));
    }

    @Override
    public void curioTick(SlotContext slotContext, ItemStack stack) {
        reloadMobEffect(slotContext.entity());
    }

    private void reloadMobEffect(LivingEntity livingEntity)
    {
        int baseDuration = 240;
        int minDuration = 100;
        MobEffect mbEff = MobEffects.LUCK;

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
        else if (!livingEntity.hasEffect(mbEff) && CuriosApi.getCuriosInventory(livingEntity).resolve().isPresent())
        {
            if(CuriosApi.getCuriosInventory(livingEntity).resolve().get().findCurios(this).size() == 1) {
                MobEffectInstance eff = new MobEffectInstance(mbEff, baseDuration, CuriosApi.getCuriosInventory(livingEntity).resolve().get().findCurios(this).size() - 1, true, true);
                livingEntity.addEffect(eff);
            }
        }
    }

    @Override
    public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {
        pTooltipComponents.add(Component.translatable("item.fourleaf_clover.tooltip1").withStyle(ChatFormatting.DARK_GREEN));
        pTooltipComponents.add(Component.translatable("item.fourleaf_clover.tooltip2").withStyle(ChatFormatting.GREEN));
    }
}