package fr.toughasblood.compat;

import fr.toughasblood.utils.TTBAPI;
import net.minecraft.world.entity.player.Player;
import toughasnails.api.thirst.IThirst;
import toughasnails.api.thirst.ThirstHelper;

public class ToughAsNailsCompat
{
    public static boolean thirstGoodLevelRegenerate(Player player, TTBAPI ttbapi)
    {
        IThirst thirst = ThirstHelper.getThirst(player);

        int level = thirst.getThirst();
        boolean isThirsty = thirst.isThirsty();
        if (isThirsty)
        {
            return level > ttbapi.TAN_THIRST_GOOD();
        }
        return true;
    }

    public static void setThirstExhaustion(Player player, TTBAPI ttbapi)
    {
        IThirst thirst = ThirstHelper.getThirst(player);
        thirst.addExhaustion(ttbapi.TAN_EXHAUSTION());
    }
}
