package fr.toughasblood.blood;

import fr.toughasblood.TougherThanBlood;
import fr.toughasblood.damages.TTBDamages;
import fr.toughasblood.data.TTBTags;
import fr.toughasblood.utils.TTBAPI;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.function.Supplier;

public class BloodFunc
{
    private final TTBAPI ttbapi;

    public BloodFunc(TTBAPI ttbapi)
    {
        this.ttbapi = ttbapi;
    }

    public void onEatSugarFoodBlock(Player player, Block blockRightClicked)
    {
        if (player instanceof IBloodHolder holder) {
            BloodData blood = holder.getBlood();
            if (blood != null) {
                for(String str : ttbapi.SUGAR_FOODS_BLOCKS())
                {
                    String[] parts = str.split("=", 2);
                    Identifier id = Identifier.tryParse(parts[0].trim());
                    int bloodBonus = Integer.parseInt(parts[1].trim());
                    String mod_id = parts[0].split(":")[0];

                    if(BuiltInRegistries.BLOCK.get(id).isPresent())
                    {
                        Block block = BuiltInRegistries.BLOCK.get(id).get().value();

                        if (ttbapi.isLoaded(mod_id)) {
                            if (block != Blocks.AIR) {
                                if (blockRightClicked == block) {
                                    blood.gainBlood(bloodBonus);
                                }
                            } else {
                                TougherThanBlood.LOGGER.info("block {} not found", id);
                            }
                        }
                    }
                }
            }
        }
    }

    public void onEatSugarFoodItem(LivingEntity livingEntity, Item itemRightClicked, boolean edibleItem)
    {
        if (livingEntity instanceof Player player) {
            if (player instanceof IBloodHolder holder) {
                BloodData blood = holder.getBlood();
                if (blood != null) {
                    for(String str : ttbapi.SUGAR_FOODS_ITEMS())
                    {
                        String[] parts = str.split("=", 2);
                        Identifier id = Identifier.tryParse(parts[0].trim());
                        int bloodBonus = Integer.parseInt(parts[1].trim());
                        String mod_id = parts[0].split(":")[0];
                        if(BuiltInRegistries.ITEM.get(id).isPresent())
                        {
                            Item item = BuiltInRegistries.ITEM.get(id).get().value();

                            if (ttbapi.isLoaded(mod_id)) {
                                if (item != Items.AIR) {
                                    if (edibleItem && itemRightClicked == item) {
                                        blood.gainBlood(bloodBonus);
                                    }
                                } else {
                                    TougherThanBlood.LOGGER.info("item {} not found", id);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void onDamaged(DamageSource damageSource, Player player, BloodData bloodDataModLoader, Supplier<Runnable> looseBleedModLoader)
    {
        if (damageSource.is(TTBDamages.BLEEDING_REGISTRY)) {
            return;
        }

        if(bloodDataModLoader != null) {
            looseBleedModLoader.get().run();
            if(player.getItemInHand(InteractionHand.MAIN_HAND).is(TTBTags.TOTEMS) || player.getItemInHand(InteractionHand.OFF_HAND).is(TTBTags.TOTEMS))
            {
                bloodDataModLoader.gainBloodOfUndying();
            }

            if(bloodDataModLoader.getBloodLevel() <= 0.99f) {
                Holder<DamageType> bleedingType = player.level().registryAccess()
                        .lookupOrThrow(Registries.DAMAGE_TYPE)
                        .getOrThrow(TTBDamages.BLEEDING_REGISTRY);
                player.hurt(new DamageSource(bleedingType), Float.MAX_VALUE);
            }
        }
        else {
            TougherThanBlood.LOGGER.error("BloodData missing from player : mixin not apply");
        }
    }
}
