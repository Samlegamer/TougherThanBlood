package fr.toughasblood.blood;

import fr.toughasblood.TougherThanBlood;
import fr.toughasblood.compat.ToughAsNailsCompat;
import fr.toughasblood.config.TTBConfig;
import fr.toughasblood.item.AntibloodCharm;
import fr.toughasblood.item.TTBItemsRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLLoader;
import top.theillusivec4.curios.api.CuriosApi;
import java.util.List;

public class BloodData
{
    private final float bloodLevelMax = TTBConfig.MAX_BLOOD_LEVEL.get();
    private float bloodLevelBarReference;
    private float bloodLevel;
    private float lastBloodLevel;
    private int tickTimer;

    public BloodData()
    {
        this.bloodLevelBarReference = TTBConfig.BASE_BLOOD_LEVEL.get();
        this.bloodLevel = bloodLevelBarReference;
    }

    public void gainBloodOfUndying()
    {
        if(this.bloodLevel <= 0)
        {
            this.bloodLevel = this.bloodLevel + TTBConfig.GAIN_BLOOD_OF_UNDYING.get();
        }
    }

    public void gainBlood(int amount)
    {
        this.bloodLevel = Math.min(this.bloodLevel + amount, this.bloodLevelMax);
    }

    public void looseBlood(int amount)
    {
        this.bloodLevel = this.bloodLevel - amount;
    }

    public void addBloodFromContainer()
    {
        if(bloodLevelBarReference < bloodLevelMax)
        {
            bloodLevelBarReference = Math.min(bloodLevelMax, bloodLevelBarReference + TTBConfig.BLOOD_CONTAINER_ADDING.get());
        }
    }

    public void setBloodLevelBarReference(float val)
    {
        this.bloodLevelBarReference = val;
    }

    public void readAdditionalSaveData(CompoundTag pCompoundTag)
    {
        if (pCompoundTag.contains("bloodLevel", 99))
        {
            bloodLevel = pCompoundTag.getFloat("bloodLevel");
        }
        if (pCompoundTag.contains("bloodLevelBarReference", 99))
        {
            bloodLevelBarReference = pCompoundTag.getFloat("bloodLevelBarReference");
        }
    }

    public void addAdditionalSaveData(CompoundTag pCompoundTag)
    {
        pCompoundTag.putFloat("bloodLevel", bloodLevel);
        pCompoundTag.putFloat("bloodLevelBarReference", bloodLevelBarReference);
    }

    public void regenerateBleed(Player pPlayer)
    {
        this.lastBloodLevel = this.bloodLevel;
        boolean thirstBarGood = true;
        boolean tanCharged = ModList.get().isLoaded("toughasnails") && TTBConfig.TAN_COMPAT.get();

        if(tanCharged)
        {
            thirstBarGood = ToughAsNailsCompat.thirstGoodLevelRegenerate(pPlayer);
        }

        if(!pPlayer.getFoodData().needsFood() && thirstBarGood && this.bloodLevel < this.bloodLevelBarReference)
        {
            ++this.tickTimer;
            if (this.tickTimer >= 40) {
                this.bloodLevel = Math.min(this.bloodLevelBarReference, this.bloodLevel + 0.1f);
                pPlayer.causeFoodExhaustion(TTBConfig.FOOD_EXHAUSTION.get().floatValue());
                if(tanCharged)
                {
                    ToughAsNailsCompat.setThirstExhaustion(pPlayer);
                }
            }
        }
    }

    public float getBloodLevelMax() {
        return bloodLevelMax;
    }

    public float getBloodLevelBarReference() {
        return bloodLevelBarReference;
    }

    public float getBloodLevel() {
        return bloodLevel;
    }

    public float getLastBloodLevel() {
        return lastBloodLevel;
    }

    public void setBloodLevel(float bloodLevel) {
        this.bloodLevel = bloodLevel;
    }

    public void setLastBloodLevel(float lastBloodLevel) {
        this.lastBloodLevel = lastBloodLevel;
    }

    public void looseBleed(LivingDamageEvent ev)
    {
        if(ev.getEntity() instanceof Player)
        {
            float multiplier = TTBConfig.BLOOD_DAMAGE_MULTIPLIER.get().floatValue();
            float damageBeforeArmor = TTBConfig.damageBeforeArmor(ev.getAmount(), ev.getEntity());
            float amount = ev.getAmount() * multiplier;

            if(TTBConfig.BLOOD_BYPASS_ARMOR.get() && !(ev.getEntity().getArmorValue() <= 0))
            {
                amount = amount * damageBeforeArmor;
            }

            if(CuriosApi.getCuriosInventory(ev.getEntity()).resolve().isPresent()) {
                List<AntibloodCharm> antibloodCharms = List.of(TTBItemsRegistry.ANTIBLOOD_CHARM.get(),
                        TTBItemsRegistry.SUPER_ANTIBLOOD_CHARM.get(),
                        TTBItemsRegistry.HYPER_ANTIBLOOD_CHARM.get(),
                        TTBItemsRegistry.MASTER_ANTIBLOOD_CHARM.get());

                for(AntibloodCharm antibloodCharm : antibloodCharms)
                {
                    if (CuriosApi.getCuriosInventory(ev.getEntity()).resolve().get().isEquipped(antibloodCharm)) {
                        amount = amount / antibloodCharm.getDivisor();
                    }
                }

                if (CuriosApi.getCuriosInventory(ev.getEntity()).resolve().get().isEquipped(TTBItemsRegistry.FOUR_LEAF_CLOVER.get())) {
                    RandomSource rand = ev.getEntity().getRandom();
                    float number = rand.nextFloat();
                    if(number <= 0.25F)
                    {
                        TougherThanBlood.LOGGER.info("number is {}", number);
                        amount = 0;
                        if(FMLLoader.getDist() == Dist.CLIENT)
                        {
                            Player player = Minecraft.getInstance().player;
                            if(player != null)
                            {
                                player.playSound(SoundEvents.ANVIL_PLACE, 1.0F, 1.0F);
                            }
                        }
                    }
                }
            }
            bloodLevel = bloodLevel - amount;
        }
    }
}
