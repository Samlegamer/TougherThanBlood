package fr.toughasblood.blood;

import dev.emi.trinkets.api.TrinketsApi;
import fr.toughasblood.TougherThanBlood;
import fr.toughasblood.TougherThanBloodFabric;
import fr.toughasblood.item.FourLeafCloverItem;
import fr.toughasblood.item.TTBItemsRegistry;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;

public class BloodEvents
{
    public static void register()
    {
        ServerPlayerEvents.COPY_FROM.register((oldPlayer, newPlayer, alive) -> {
            if (alive) {
                return;
            }

            if (oldPlayer instanceof IBloodHolder originalHolder
                    && newPlayer instanceof IBloodHolder newHolder) {
                newHolder.getBlood().setBloodLevelBarReference(originalHolder.getBlood().getBloodLevelBarReference());
                newHolder.getBlood().setBloodLevel(originalHolder.getBlood().getBloodLevelBarReference());
            } else {
                TougherThanBlood.LOGGER.error("IBloodHolder missing from player for the respawn");
            }
        });
        UseBlockCallback.EVENT.register((player, world, hand, hitResult) -> {
            Block blockRightClicked = world.getBlockState(hitResult.getBlockPos()).getBlock();

            for(String str : TougherThanBloodFabric.TTBAPI_FABRIC.SUGAR_FOODS_BLOCKS()) {
                String[] parts = str.split("=", 2);
                ResourceLocation id = ResourceLocation.tryParse(parts[0].trim());

                if (player.getFoodData().needsFood() && blockRightClicked == BuiltInRegistries.BLOCK.get(id)) {
                    TougherThanBloodFabric.BLOOD_FUNC.onEatSugarFoodBlock(player, blockRightClicked);
                    return InteractionResult.PASS;
                }
            }
            return InteractionResult.PASS;
        });
        ServerLivingEntityEvents.AFTER_DAMAGE.register((entity, source, baseDamageTaken, damageTaken, blocked) -> {
            if(entity instanceof Player player) {
                if(player instanceof IBloodHolder bloodHolder) {
                    if(bloodHolder.getBlood() instanceof BloodDataFabric bloodDataFabric) {
                        TougherThanBloodFabric.BLOOD_FUNC.onDamaged(source, player, bloodDataFabric, () -> () -> bloodDataFabric.looseBleedFabric(entity, damageTaken));
                    }
                }
            }
        });
    }
}