package fr.toughasblood.blood;

import fr.toughasblood.TougherThanBlood;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;

public class BloodGui {
    private static final Identifier BLOOD_BAR_TEXTURE =
            TougherThanBlood.makeRLTTB("textures/gui/blood_bar.png");
    private static final Identifier BLOOD_BAR_BACKGROUND_TEXTURE =
            TougherThanBlood.makeRLTTB("textures/gui/blood_full.png");
    private static final int TEXTURE_SIZE = 22;
    private static final int BLOOD_FILL_HEIGHT = 20;
    private static final int BLOOD_FILL_TOP = 1;
    private static final int HOTBAR_WIDTH = 182;
    private static final int HOTBAR_HEIGHT = 22;
    private static final int HOTBAR_GAP = 2;

    public static void setBloodHud(GuiGraphicsExtractor guiGraphics)
    {
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        int screenWidth = guiGraphics.guiWidth();
        int screenHeight = guiGraphics.guiHeight();
        int x = screenWidth / 2 + HOTBAR_WIDTH / 2 + HOTBAR_GAP;
        int y = screenHeight - HOTBAR_HEIGHT;
        int bloodY = y - 1;

        if(player != null) {
            if(!player.isCreative() && !player.isSpectator()) {
                guiGraphics.blit(GuiPipeline.TEXTURED, BLOOD_BAR_TEXTURE, x, bloodY, 0, 0, TEXTURE_SIZE, TEXTURE_SIZE, TEXTURE_SIZE, TEXTURE_SIZE);
                if (player instanceof IBloodHolder holder) {
                    BloodData blood = holder.getBlood();
                    if (blood != null) {
                        int bloodLevel = (int) blood.getBloodLevel();
                        float bloodBarReference = blood.getBloodLevelBarReference();
                        float bloodPercentage = bloodBarReference > 0.0F
                                ? Mth.clampedLerp(blood.getBloodLevel() / bloodBarReference, 0.0F, 1.0F)
                                : 0.0F;
                        int filledPixels = Mth.ceil(BLOOD_FILL_HEIGHT * bloodPercentage);
                        int cutFromTop = BLOOD_FILL_HEIGHT - filledPixels;

                        if (filledPixels == BLOOD_FILL_HEIGHT) {
                            guiGraphics.blit(GuiPipeline.TEXTURED,
                                    BLOOD_BAR_BACKGROUND_TEXTURE,
                                    x, bloodY, 0, 0,
                                    TEXTURE_SIZE, TEXTURE_SIZE,
                                    TEXTURE_SIZE, TEXTURE_SIZE
                            );
                        } else if (filledPixels > 0) {
                            guiGraphics.enableScissor(
                                    x,
                                    bloodY + BLOOD_FILL_TOP + cutFromTop,
                                    x + TEXTURE_SIZE,
                                    bloodY + BLOOD_FILL_TOP + BLOOD_FILL_HEIGHT
                            );
                            guiGraphics.blit(GuiPipeline.TEXTURED,
                                    BLOOD_BAR_BACKGROUND_TEXTURE,
                                    x, bloodY, 0, 0,
                                    TEXTURE_SIZE, TEXTURE_SIZE,
                                    TEXTURE_SIZE, TEXTURE_SIZE
                            );
                            guiGraphics.disableScissor();
                        }

                        if (bloodLevel < 0) {
                            bloodLevel = 0;
                        }

                        String bloodText = bloodLevel + " / " + Mth.ceil(bloodBarReference);
                        guiGraphics.text(
                                mc.font,
                                bloodText,
                                x + TEXTURE_SIZE + HOTBAR_GAP,
                                y + 13,
                                0xFFFFFFFF
                        );
                    }
                }
            }
        }
    }
}
