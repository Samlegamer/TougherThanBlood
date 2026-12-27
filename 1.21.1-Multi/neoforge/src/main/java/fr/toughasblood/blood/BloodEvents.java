package fr.toughasblood.blood;

import fr.toughasblood.TougherThanBlood;
import fr.toughasblood.TougherThanBloodNeoForge;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

public class BloodEvents
{
    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event)
    {
        if (!event.isWasDeath()) {
            return;
        }

        if (event.getOriginal() instanceof IBloodHolder originalHolder
                && event.getEntity() instanceof IBloodHolder newHolder) {
            newHolder.getBlood().setBloodLevelBarReference(originalHolder.getBlood().getBloodLevelBarReference());
            newHolder.getBlood().setBloodLevel(originalHolder.getBlood().getBloodLevelBarReference());
        } else {
            TougherThanBlood.LOGGER.error("IBloodHolder missing from player for the respawn");
        }
    }

    @SubscribeEvent
    public static void onEatSugarFoodBlock(PlayerInteractEvent.RightClickBlock event) {
        Player player = event.getEntity();
        Level level = event.getLevel();
        Block blockRightClicked = level.getBlockState(event.getPos()).getBlock();

        TougherThanBloodNeoForge.BLOOD_FUNC.onEatSugarFoodBlock(player, blockRightClicked);
    }

    @SubscribeEvent
    public static void onEatSugarFoodItem(LivingEntityUseItemEvent.Finish event)
    {
        TougherThanBloodNeoForge.BLOOD_FUNC.onEatSugarFoodItem(event.getEntity(), event.getItem().getItem(), event.getItem().has(DataComponents.FOOD));
    }

    @SubscribeEvent
    public static void onDamaged(LivingDamageEvent.Post ev)
    {
        if(ev.getEntity() instanceof Player player) {
            if(player instanceof IBloodHolder bloodHolder) {
                if(bloodHolder.getBlood() instanceof BloodDataNeoForge bloodDataNeoForge) {
                    TougherThanBloodNeoForge.BLOOD_FUNC.onDamaged(ev.getSource(), player, bloodDataNeoForge, () -> () -> bloodDataNeoForge.looseBleedNeoForge(ev));
                }
            }
        }
    }
}