package net.player005.vegandelightfabric.mixin;

import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.SingleItemRecipe;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.player005.vegandelightfabric.labels.LabelUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({
//        AbstractCookingRecipe.class,
//        BlastingRecipe.class,
//        CampfireCookingRecipe.class,
//          SmeltingRecipe.class,
//          SmokingRecipe.class
//        ArmorDyeRecipe.class, BannerDuplicateRecipe.class,
//        BookCloningRecipe.class, DecoratedPotRecipe.class,
//        FireworkRocketRecipe.class, FireworkStarFadeRecipe.class, FireworkStarRecipe.class,
//        MapCloningRecipe.class, MapExtendingRecipe.class, RepairItemRecipe.class,
//        ShapedRecipe.class, ShapelessRecipe.class, ShieldDecorationRecipe.class,
//        BlockEntityShulkerBoxColorFix.class, SingleItemRecipe.class,
//         SmithingTransformRecipe.class, SmithingTrimRecipe.class,
//         TippedArrowRecipe.class
        SingleItemRecipe.class
})
public abstract class RecipeMixin2 {

    @Inject(at = @At("RETURN"), method= "assemble(Lnet/minecraft/world/item/crafting/SingleRecipeInput;Lnet/minecraft/core/HolderLookup$Provider;)Lnet/minecraft/world/item/ItemStack;", cancellable = true)
    private void modifyAssemble(SingleRecipeInput recipeInput, HolderLookup.Provider provider, CallbackInfoReturnable<ItemStack> cir) {
        // Call your helper; adjust params/signature to match your LabelUtils
        ItemStack original = cir.getReturnValue();
        // Call your helper; adjust params/signature to match your LabelUtils
        // LabelUtils.modifyRecipeResult((Recipe<?>) (Object) this, original);
        LabelUtils.modifyRecipeResult((SingleRecipeInput) recipeInput, original);
        cir.setReturnValue(original);
    }
}