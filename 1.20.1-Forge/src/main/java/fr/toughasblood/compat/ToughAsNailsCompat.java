package fr.toughasblood.compat;

import fr.toughasblood.config.TTBConfig;
import net.minecraft.world.entity.player.Player;
import toughasnails.api.thirst.IThirst;
import toughasnails.api.thirst.ThirstHelper;

public final class ToughAsNailsCompat
{
    private ToughAsNailsCompat()
    {
    }

    public static boolean thirstGoodLevelRegenerate(Player player)
    {
        IThirst thirst = ThirstHelper.getThirst(player);

        int level = thirst.getThirst();
        boolean isThirsty = thirst.isThirsty();
        if (isThirsty)
        {
            return level > TTBConfig.TAN_THIRST_GOOD.get();
        }
        return true;
    }

    public static void setThirstExhaustion(Player player)
    {
        IThirst thirst = ThirstHelper.getThirst(player);
        thirst.addExhaustion(TTBConfig.TAN_EXHAUSTION.get().floatValue());
    }
}
