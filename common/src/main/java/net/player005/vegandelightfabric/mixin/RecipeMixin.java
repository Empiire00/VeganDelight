package net.player005.vegandelightfabric.mixin;

import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.player005.vegandelightfabric.labels.LabelUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Surrogate;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vectorwing.farmersdelight.common.crafting.*;
import vectorwing.farmersdelight.refabricated.inventory.RecipeWrapper;
//import vectorwing.farmersdelight.common.crafting.*;
//import vectorwing.farmersdelight.data.recipe.*;
//import vectorwing.farmersdelight.refabricated.inventory.RecipeWrapper;

@Mixin({
        FireworkRocketRecipe.class,
        FireworkStarRecipe.class,
        ShapedRecipe.class,
        ShapelessRecipe.class,
        SingleItemRecipe.class,
        SmithingTransformRecipe.class, SmithingTrimRecipe.class,
        ArmorDyeRecipe.class, BannerDuplicateRecipe.class,
        BookCloningRecipe.class, DecoratedPotRecipe.class,
        MapCloningRecipe.class, MapExtendingRecipe.class, RepairItemRecipe.class,
        ShieldDecorationRecipe.class,
        TippedArrowRecipe.class,
        // Farmer's Delight recipes
        CuttingBoardRecipe.class,
        CookingPotRecipe.class,
        DoughRecipe.class,
        FoodServingRecipe.class
})
public abstract class RecipeMixin<T extends RecipeInput> implements Recipe<T> {
    @Inject(at = @At("RETURN"), method = "assemble", cancellable = true, remap = false)
    public void resultItemPreview(RecipeInput craftingInput, HolderLookup.Provider provider, CallbackInfoReturnable<ItemStack> cir) {
        ItemStack original = cir.getReturnValue();
        LabelUtils.modifyRecipeResult(craftingInput, original);
        cir.setReturnValue(original);
    }
    @SuppressWarnings("unchecked")
    @Surrogate
    public void resultItemPreview(CraftingInput craftingInput, HolderLookup.Provider provider, CallbackInfoReturnable<ItemStack> cir) {
        this.resultItemPreview((T) craftingInput, provider, cir);
    }

    @SuppressWarnings("unchecked")
    @Surrogate
    public void resultItemPreview(SingleRecipeInput craftingInput, HolderLookup.Provider provider, CallbackInfoReturnable<ItemStack> cir) {
        this.resultItemPreview((T) craftingInput, provider, cir);
    }

    @SuppressWarnings("unchecked")
    @Surrogate
    public void resultItemPreview(SmithingRecipeInput craftingInput, HolderLookup.Provider provider, CallbackInfoReturnable<ItemStack> cir) {
        this.resultItemPreview((T) craftingInput, provider, cir);
    }

    @SuppressWarnings("unchecked")
    @Surrogate
    public void resultItemPreview(CuttingBoardRecipeInput craftingInput, HolderLookup.Provider provider, CallbackInfoReturnable<ItemStack> cir) {
        this.resultItemPreview((T) craftingInput, provider, cir);
    }
    // farmer's delight cooking pot recipe input
    @SuppressWarnings("unchecked")
    @Surrogate
    public void resultItemPreview(RecipeWrapper craftingInput, HolderLookup.Provider provider, CallbackInfoReturnable<ItemStack> cir) {
        this.resultItemPreview((T) craftingInput, provider, cir);
    }
}
