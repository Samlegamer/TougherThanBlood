package fr.toughasblood.blood;

import fr.toughasblood.TougherThanBlood;
import fr.toughasblood.compat.ToughAsNailsCompat;
import fr.toughasblood.utils.TTBAPI;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public abstract class BloodData
{
    private final TTBAPI config;
    private final float bloodLevelMax;
    private float bloodLevelBarReference;
    private float bloodLevel;
    private float lastBloodLevel;

    public BloodData(TTBAPI config)
    {
        this.config = config;
        this.bloodLevelMax = config.MAX_BLOOD_LEVEL();
        this.bloodLevelBarReference = config.BASE_BLOOD_LEVEL();
        this.bloodLevel = bloodLevelBarReference;
    }

    public void updatePacket(float bloodLevel, float bloodLevelBarReference)
    {
        this.bloodLevelBarReference = bloodLevelBarReference;
        this.bloodLevel = bloodLevel;
    }

    public void gainBloodOfUndying()
    {
        if(this.bloodLevel <= 0)
        {
            this.bloodLevel = this.bloodLevel + config.GAIN_BLOOD_OF_UNDYING();
        }
    }

    public void gainBlood(int amount)
    {
        this.bloodLevel = Math.min(this.bloodLevel + amount, this.bloodLevelBarReference);
    }

    public void looseBlood(int amount)
    {
        this.bloodLevel = this.bloodLevel - amount;
    }

    public void addBloodFromContainer()
    {
        if(bloodLevelBarReference < bloodLevelMax)
        {
            bloodLevelBarReference = Math.min(bloodLevelMax, bloodLevelBarReference + config.BLOOD_CONTAINER_ADDING());
        }
    }

    public void setBloodLevelBarReference(float val)
    {
        this.bloodLevelBarReference = val;
    }

    public void readAdditionalSaveData(ValueInput input)
    {
        bloodLevel = input.getFloatOr("bloodLevel", 10.0f);
        bloodLevelBarReference = input.getFloatOr("bloodLevelBarReference", 10.0f);
    }

    public void addAdditionalSaveData(ValueOutput output)
    {
        output.putFloat("bloodLevel", bloodLevel);
        output.putFloat("bloodLevelBarReference", bloodLevelBarReference);
    }

    public void regenerateBleed(Player pPlayer)
    {
        boolean thirstBarGood = true;
        boolean tanCharged = config.isLoaded("toughasnails") && config.TAN_COMPAT();

        if(tanCharged)
        {
            thirstBarGood = ToughAsNailsCompat.thirstGoodLevelRegenerate(pPlayer, config);
        }

        if(!pPlayer.getFoodData().needsFood() && thirstBarGood && this.bloodLevel < this.bloodLevelBarReference)
        {
            this.bloodLevel = Math.min(this.bloodLevelBarReference, this.bloodLevel + 0.1f);
            pPlayer.causeFoodExhaustion(config.FOOD_EXHAUSTION());
            if(tanCharged)
            {
                ToughAsNailsCompat.setThirstExhaustion(pPlayer, config);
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

    public void looseBleed(LivingEntity livingEntity, float getAmount, boolean entityHaveSlot, boolean entityHaveAntiblood, int divisor, boolean entityHaveFourLeafClover)
    {
        if(livingEntity instanceof Player)
        {
            float multiplier = config.BLOOD_DAMAGE_MULTIPLIER();
            float damageBeforeArmor = TougherThanBlood.damageBeforeArmor(getAmount, livingEntity);
            float amount = getAmount * multiplier;

            if(config.BLOOD_BYPASS_ARMOR() && !(livingEntity.getArmorValue() <= 0))
            {
                amount = amount * damageBeforeArmor;
            }

            if(entityHaveSlot) {
                if (entityHaveAntiblood) {
                    amount = amount / divisor;
                }

                if (entityHaveFourLeafClover) {
                    if(!livingEntity.level().isClientSide()) {
                        RandomSource rand = livingEntity.getRandom();
                        float number = rand.nextFloat();
                        if (number <= 0.25F) {
                            amount = 0;
                            livingEntity.level().playSound(
                                    null,
                                    livingEntity.blockPosition(),
                                    SoundEvents.ANVIL_LAND,
                                    livingEntity.getSoundSource(),
                                    1.0F,
                                    1.0F
                            );
                        }
                    }
                }
            }
            bloodLevel = bloodLevel - amount;
        }
    }
}
