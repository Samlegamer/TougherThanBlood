package fr.toughasblood.data;

import fr.toughasblood.item.TTBItemsRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.CompletableFuture;

public class TTBRecipesGenerator extends RecipeProvider
{
    public TTBRecipesGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(@NotNull RecipeOutput pWriter) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, TTBItemsRegistry.BLOOD_CONTAINER.get())
                .define('#', TTBItemsRegistry.BLOOD_CRYSTAL.get())
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .unlockedBy("has_blood_crystal", has(TTBItemsRegistry.BLOOD_CRYSTAL.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, TTBItemsRegistry.ANTIBLOOD_CHARM.get())
                .define('#', TTBItemsRegistry.BLOOD_CONTAINER.get())
                .define('B', Blocks.IRON_BLOCK)
                .define('I', Items.IRON_INGOT)
                .pattern("IBI")
                .pattern("B#B")
                .pattern("IBI")
                .unlockedBy("has_blood_container", has(TTBItemsRegistry.BLOOD_CONTAINER.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, TTBItemsRegistry.SUPER_ANTIBLOOD_CHARM.get())
                .define('#', TTBItemsRegistry.BLOOD_CONTAINER.get())
                .define('B', Blocks.GOLD_BLOCK)
                .define('I', Items.GOLD_INGOT)
                .pattern("IBI")
                .pattern("B#B")
                .pattern("IBI")
                .unlockedBy("has_blood_container", has(TTBItemsRegistry.BLOOD_CONTAINER.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, TTBItemsRegistry.HYPER_ANTIBLOOD_CHARM.get())
                .define('#', TTBItemsRegistry.BLOOD_CONTAINER.get())
                .define('B', Blocks.DIAMOND_BLOCK)
                .define('I', Items.DIAMOND)
                .pattern("IBI")
                .pattern("B#B")
                .pattern("IBI")
                .unlockedBy("has_blood_container", has(TTBItemsRegistry.BLOOD_CONTAINER.get()))
                .save(pWriter);

        netheriteSmithing(pWriter, TTBItemsRegistry.HYPER_ANTIBLOOD_CHARM.get(), RecipeCategory.MISC, TTBItemsRegistry.MASTER_ANTIBLOOD_CHARM.get());

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, TTBItemsRegistry.IRON_BLOOD_CATHETER_EMPTY.get())
                .define('#', TTBItemsRegistry.BLOOD_CONTAINER.get())
                .define('G', Blocks.GLASS)
                .define('I', Items.IRON_INGOT)
                .pattern("GGG")
                .pattern("G#G")
                .pattern("GIG")
                .unlockedBy("has_blood_container", has(TTBItemsRegistry.BLOOD_CONTAINER.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, TTBItemsRegistry.GOLD_BLOOD_CATHETER_EMPTY.get())
                .define('#', TTBItemsRegistry.BLOOD_CONTAINER.get())
                .define('G', Blocks.GLASS)
                .define('I', Items.GOLD_INGOT)
                .pattern("GGG")
                .pattern("G#G")
                .pattern("GIG")
                .unlockedBy("has_blood_container", has(TTBItemsRegistry.BLOOD_CONTAINER.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, TTBItemsRegistry.DIAMOND_BLOOD_CATHETER_EMPTY.get())
                .define('#', TTBItemsRegistry.BLOOD_CONTAINER.get())
                .define('G', Blocks.GLASS)
                .define('I', Items.DIAMOND)
                .pattern("GGG")
                .pattern("G#G")
                .pattern("GIG")
                .unlockedBy("has_blood_container", has(TTBItemsRegistry.BLOOD_CONTAINER.get()))
                .save(pWriter);
    }
}