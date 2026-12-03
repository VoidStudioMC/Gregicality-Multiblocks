package gregicality.multiblocks.api.recipes;

import net.minecraft.init.SoundEvents;

import gregtech.api.GTValues;
import gregtech.api.gui.GuiTextures;
import gregtech.api.recipes.RecipeMap;
import gregtech.api.recipes.RecipeMapBuilder;
import gregtech.api.recipes.builders.BlastRecipeBuilder;
import gregtech.api.recipes.builders.SimpleRecipeBuilder;
import gregtech.core.sound.GTSoundEvents;

public final class GCYMRecipeMaps {

    public static final RecipeMap<BlastRecipeBuilder> ALLOY_BLAST_RECIPES = new RecipeMapBuilder<>(
            "alloy_blast_smelter",
            new BlastRecipeBuilder())
                    .itemInputs(9)
                    .itemOutputs(0)
                    .fluidInputs(3)
                    .fluidOutputs(1)
                    .itemSlotOverlay(GuiTextures.FURNACE_OVERLAY_1, false, false)
                    .itemSlotOverlay(GuiTextures.FURNACE_OVERLAY_1, false, true)
                    .fluidSlotOverlay(GuiTextures.FURNACE_OVERLAY_2, false, false)
                    .fluidSlotOverlay(GuiTextures.FURNACE_OVERLAY_2, false, true)
                    .fluidSlotOverlay(GuiTextures.FURNACE_OVERLAY_2, true, false)
                    .fluidSlotOverlay(GuiTextures.FURNACE_OVERLAY_2, true, true)
                    .sound(GTSoundEvents.FURNACE)
                    .build();

    public static final RecipeMap<SimpleRecipeBuilder> ELECTRIC_IMPLOSION_RECIPES = new RecipeMapBuilder<>(
            "electric_implosion_compressor",
            new SimpleRecipeBuilder().duration(20).EUt(GTValues.VA[GTValues.LuV]))
                    .itemInputs(2)
                    .itemOutputs(1)
                    .itemSlotOverlay(GuiTextures.COMPRESSOR_OVERLAY, false)
                    .progressBar(GuiTextures.PROGRESS_BAR_ARROW_MULTIPLE)
                    .sound(SoundEvents.ENTITY_GENERIC_EXPLODE)
                    .build();

    private GCYMRecipeMaps() {}
}
