package fr.toughasblood.data;

import fr.toughasblood.TougherThanBlood;
import fr.toughasblood.item.TTBItemsRegistry;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.MultiRegistryBootstrap;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Blocks;

import java.util.Set;

public class TTBRecipesGenerator extends RecipeProvider
{
    protected TTBRecipesGenerator(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    @Override
    protected void buildRecipes() {
        shaped(RecipeCategory.MISC, TTBItemsRegistry.BLOOD_CONTAINER.get())
                .define('#', TTBItemsRegistry.BLOOD_CRYSTAL.get())
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .unlockedBy("has_blood_crystal", has(TTBItemsRegistry.BLOOD_CRYSTAL.get()))
                .save(this.output);

        shaped(RecipeCategory.MISC, TTBItemsRegistry.ANTIBLOOD_CHARM.get())
                .define('#', TTBItemsRegistry.BLOOD_CONTAINER.get())
                .define('B', Blocks.IRON_BLOCK)
                .define('I', Items.IRON_INGOT)
                .pattern("IBI")
                .pattern("B#B")
                .pattern("IBI")
                .unlockedBy("has_blood_container", has(TTBItemsRegistry.BLOOD_CONTAINER.get()))
                .save(this.output);

        shaped(RecipeCategory.MISC, TTBItemsRegistry.SUPER_ANTIBLOOD_CHARM.get())
                .define('#', TTBItemsRegistry.BLOOD_CONTAINER.get())
                .define('B', Blocks.GOLD_BLOCK)
                .define('I', Items.GOLD_INGOT)
                .pattern("IBI")
                .pattern("B#B")
                .pattern("IBI")
                .unlockedBy("has_blood_container", has(TTBItemsRegistry.BLOOD_CONTAINER.get()))
                .save(this.output);

        shaped(RecipeCategory.MISC, TTBItemsRegistry.HYPER_ANTIBLOOD_CHARM.get())
                .define('#', TTBItemsRegistry.BLOOD_CONTAINER.get())
                .define('B', Blocks.DIAMOND_BLOCK)
                .define('I', Items.DIAMOND)
                .pattern("IBI")
                .pattern("B#B")
                .pattern("IBI")
                .unlockedBy("has_blood_container", has(TTBItemsRegistry.BLOOD_CONTAINER.get()))
                .save(this.output);

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE),
                        Ingredient.of(TTBItemsRegistry.HYPER_ANTIBLOOD_CHARM.get()),
                        Ingredient.of(Items.NETHERITE_INGOT),
                        RecipeCategory.MISC,
                        TTBItemsRegistry.MASTER_ANTIBLOOD_CHARM.get()
                )
                .unlocks("has_netherite_ingot", has(Items.NETHERITE_INGOT))
                .save(this.output, TougherThanBlood.MODID + ":" + getItemName(TTBItemsRegistry.MASTER_ANTIBLOOD_CHARM.get()) + "_smithing");

        shaped(RecipeCategory.MISC, TTBItemsRegistry.IRON_BLOOD_CATHETER_EMPTY.get())
                .define('#', TTBItemsRegistry.BLOOD_CONTAINER.get())
                .define('G', Blocks.GLASS)
                .define('I', Items.IRON_INGOT)
                .pattern("GGG")
                .pattern("G#G")
                .pattern("GIG")
                .unlockedBy("has_blood_container", has(TTBItemsRegistry.BLOOD_CONTAINER.get()))
                .save(this.output);

        shaped(RecipeCategory.MISC, TTBItemsRegistry.GOLD_BLOOD_CATHETER_EMPTY.get())
                .define('#', TTBItemsRegistry.BLOOD_CONTAINER.get())
                .define('G', Blocks.GLASS)
                .define('I', Items.GOLD_INGOT)
                .pattern("GGG")
                .pattern("G#G")
                .pattern("GIG")
                .unlockedBy("has_blood_container", has(TTBItemsRegistry.BLOOD_CONTAINER.get()))
                .save(this.output);

        shaped(RecipeCategory.MISC, TTBItemsRegistry.DIAMOND_BLOOD_CATHETER_EMPTY.get())
                .define('#', TTBItemsRegistry.BLOOD_CONTAINER.get())
                .define('G', Blocks.GLASS)
                .define('I', Items.DIAMOND)
                .pattern("GGG")
                .pattern("G#G")
                .pattern("GIG")
                .unlockedBy("has_blood_container", has(TTBItemsRegistry.BLOOD_CONTAINER.get()))
                .save(this.output);
    }

    public static MultiRegistryBootstrap create()
    {
        return new MultiRegistryBootstrap()
        {
            @Override
            public Set<ResourceKey<? extends Registry<?>>> requestedRegistries()
            {
                return Set.of(Registries.RECIPE, Registries.ADVANCEMENT);
            }

            @Override
            public void run(MultiRegistryBootstrap.BootstrapGetter registries)
            {
                new TTBRecipesGenerator(registries.get(Registries.RECIPE), registries.get(Registries.ADVANCEMENT)).buildRecipes();
            }
        };
    }
}