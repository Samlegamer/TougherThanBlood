package fr.toughasblood.blood;

import fr.toughasblood.TougherThanBlood;
import fr.toughasblood.config.TTBConfig;
import fr.toughasblood.damages.TTBDamages;
import fr.toughasblood.data.TTBTags;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;

public class BloodEvents
{
    @SubscribeEvent
    public static void onEatSugarFoodBlock(PlayerInteractEvent.RightClickBlock event)
    {
        Player player = event.getEntity();
        Level level = event.getLevel();

        if (player instanceof IBloodHolder holder) {
            BloodData blood = holder.getBlood();
            if (blood != null) {
                for(String str : TTBConfig.SUGAR_FOODS_BLOCKS.get())
                {
                    String[] parts = str.split("=", 2);
                    ResourceLocation id = ResourceLocation.tryParse(parts[0].trim());
                    int bloodBonus = Integer.parseInt(parts[1].trim());
                    String mod_id = parts[0].split(":")[0];
                    Block block = BuiltInRegistries.BLOCK.get(id);

                    if(ModList.get().isLoaded(mod_id)) {
                        if(block != Blocks.AIR) {
                            if (level.getBlockState(event.getPos()).getBlock() == block) {
                                blood.gainBlood(bloodBonus);
                            }
                        }
                        else
                        {
                            TougherThanBlood.LOGGER.info("block {} not found", id);
                        }
                    }
                }
            }
        }
    }

    @SubscribeEvent
    public static void onEatSugarFoodItem(LivingEntityUseItemEvent.Finish event)
    {
        if (event.getEntity() instanceof Player player) {
            if (player instanceof IBloodHolder holder) {
                BloodData blood = holder.getBlood();
                if (blood != null) {
                    for(String str : TTBConfig.SUGAR_FOODS_ITEMS.get())
                    {
                        String[] parts = str.split("=", 2);
                        ResourceLocation id = ResourceLocation.tryParse(parts[0].trim());
                        int bloodBonus = Integer.parseInt(parts[1].trim());
                        String mod_id = parts[0].split(":")[0];
                        Item item = BuiltInRegistries.ITEM.get(id);

                        if(ModList.get().isLoaded(mod_id)) {
                            if(item != Items.AIR) {
                                if (event.getItem().isEdible() && event.getItem().getItem() == item) {
                                    blood.gainBlood(bloodBonus);
                                }
                            }
                            else
                            {
                                TougherThanBlood.LOGGER.info("item {} not found", id);
                            }
                        }
                    }
                }
            }
        }
    }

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
    public static void onDamaged(LivingDamageEvent ev)
    {
        if (ev.getSource().is(TTBDamages.BLEEDING_REGISTRY)) {
            return;
        }

        LivingEntity livingEntity = ev.getEntity();

        if(livingEntity instanceof Player player) {
            if (player instanceof IBloodHolder holder) {
                BloodData blood = holder.getBlood();
                if(blood != null) {
                    blood.looseBleed(ev);
                    if(player.getItemInHand(InteractionHand.MAIN_HAND).is(TTBTags.TOTEMS) || player.getItemInHand(InteractionHand.OFF_HAND).is(TTBTags.TOTEMS))
                    {
                        blood.gainBloodOfUndying();
                    }

                    if(blood.getBloodLevel() <= 0.99f) {
                        Holder<DamageType> bleedingType = player.level().registryAccess()
                                .registryOrThrow(Registries.DAMAGE_TYPE)
                                .getHolderOrThrow(TTBDamages.BLEEDING_REGISTRY);
                        player.hurt(new DamageSource(bleedingType), Float.MAX_VALUE);
                    }
                }
                else {
                    TougherThanBlood.LOGGER.error("BloodData missing from player : mixin not apply");
                }
            } else {
                TougherThanBlood.LOGGER.error("IBloodHolder missing from player : mixin not apply");
            }
        }
    }
}
