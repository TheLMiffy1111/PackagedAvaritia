package thelm.packagedavaritia.recipe;

import java.util.List;

import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import remby.avaritia.recipe.ITableRecipe;
import thelm.packagedauto.api.IPackageRecipeInfo;

public interface IExtremePackageRecipeInfo extends IPackageRecipeInfo {

	ItemStack getOutput();

	ITableRecipe getRecipe();

	Container getMatrix();

	List<ItemStack> getRemainingItems();

	@Override
	default List<ItemStack> getOutputs() {
		ItemStack output = getOutput();
		return output.isEmpty() ? List.of() : List.of(output);
	}
}
