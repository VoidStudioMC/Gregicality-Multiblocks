package gregicality.multiblocks.loaders.recipe;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import net.minecraft.item.ItemStack;

import gregtech.api.GTValues;
import gregtech.api.recipes.Recipe;
import gregtech.api.recipes.RecipeMap;
import gregtech.api.recipes.RecipeMaps;
import gregtech.api.recipes.chance.output.ChancedOutputList;
import gregtech.api.recipes.ingredients.GTRecipeInput;
import gregtech.api.recipes.ingredients.GTRecipeItemInput;
import gregtech.api.recipes.properties.RecipePropertyStorage;
import gregtech.api.recipes.properties.impl.ImplosionExplosiveProperty;
import gregtech.api.util.EnumValidationResult;
import gregtech.api.util.ValidationResult;

import gregicality.multiblocks.api.recipes.GCYMRecipeMaps;

public final class ElectricImplosionRecipes {

    private ElectricImplosionRecipes() {}

    public static void init() {
        RecipeMap<?> electricMap = GCYMRecipeMaps.ELECTRIC_IMPLOSION_RECIPES;
        ImplosionExplosiveProperty explosiveProperty = ImplosionExplosiveProperty.getInstance();
        Set<Recipe> registered = new HashSet<>(electricMap.getRecipeList());

        for (Recipe recipe : RecipeMaps.IMPLOSION_RECIPES.getRecipeList()) {
            List<GTRecipeInput> inputs = new ArrayList<>(recipe.getInputs());
            ItemStack explosive = recipe.getProperty(explosiveProperty, ItemStack.EMPTY);
            if (!explosive.isEmpty()) {
                inputs.remove(new GTRecipeItemInput(explosive));
            }
            if (inputs.isEmpty() && recipe.getFluidInputs().isEmpty()) {
                continue;
            }

            RecipePropertyStorage properties = recipe.propertyStorage().copy();
            properties.entrySet().removeIf(entry -> entry.getKey() == explosiveProperty);
            // The default implosion recipes use the chanced item output for Dark Ash.
            Recipe electric = new Recipe(inputs, recipe.getOutputs(), ChancedOutputList.empty(),
                    recipe.getFluidInputs(), recipe.getFluidOutputs(), recipe.getChancedFluidOutputs(),
                    recipe.getDuration(), GTValues.VA[GTValues.LuV], recipe.isHidden(), false, properties,
                    electricMap.getPrimaryRecipeCategory());

            // GregTech registers multiple explosive variants of the same recipe.
            if (registered.add(electric)) {
                electricMap.addRecipe(ValidationResult.newResult(EnumValidationResult.VALID, electric));
            }
        }
    }
}
