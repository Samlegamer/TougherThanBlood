package fr.toughasblood.client;

import fr.toughasblood.TougherThanBlood;
import fr.toughasblood.block.TTBBlocksRegistry;
import fr.toughasblood.item.TTBItemsRegistry;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class TTBLangGenerator extends LanguageProvider
{
    public TTBLangGenerator(PackOutput output) {
        super(output, TougherThanBlood.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        add("itemGroup.toughasblood", "Tougher Than Blood");
        add("death.attack.bleeding.player", "%s bled to death");
        add("death.attack.bleeding", "%s bled to death");

        add("item.fourleaf_clover.tooltip1", "Give Luck");
        add("item.fourleaf_clover.tooltip2", "1/4 chance of preventing blood loss");

        add(TTBBlocksRegistry.BLOOD_ORE.get(), "Blood Ore");
        add(TTBBlocksRegistry.BLOOD_DEEPSLATE_ORE.get(), "Blood Deepslate Ore");

        add(TTBItemsRegistry.BLOOD_CRYSTAL.get(), "Blood Crystal");
        add(TTBItemsRegistry.BLOOD_CONTAINER.get(), "Blood Container");
        add(TTBItemsRegistry.ANTIBLOOD_CHARM.get(), "Antiblood Charm");
        add(TTBItemsRegistry.SUPER_ANTIBLOOD_CHARM.get(), "Super Antiblood Charm");
        add(TTBItemsRegistry.HYPER_ANTIBLOOD_CHARM.get(), "Hyper Antiblood Charm");
        add(TTBItemsRegistry.MASTER_ANTIBLOOD_CHARM.get(), "Master Antiblood Charm");
        add(TTBItemsRegistry.FOUR_LEAF_CLOVER.get(), "Four Leaf Clover");

        add(TTBItemsRegistry.IRON_BLOOD_CATHETER_EMPTY.get(), "Iron Blood Catheter");
        add(TTBItemsRegistry.GOLD_BLOOD_CATHETER_EMPTY.get(), "Gold Blood Catheter");
        add(TTBItemsRegistry.DIAMOND_BLOOD_CATHETER_EMPTY.get(), "Diamond Blood Catheter");
        add(TTBItemsRegistry.IRON_BLOOD_CATHETER_FULL.get(), "Iron Blood Catheter");
        add(TTBItemsRegistry.GOLD_BLOOD_CATHETER_FULL.get(), "Gold Blood Catheter");
        add(TTBItemsRegistry.DIAMOND_BLOOD_CATHETER_FULL.get(), "Diamond Blood Catheter");
    }
}
