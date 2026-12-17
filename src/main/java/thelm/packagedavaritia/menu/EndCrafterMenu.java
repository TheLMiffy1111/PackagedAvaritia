package thelm.packagedavaritia.menu;

import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.transfer.item.ResourceHandlerSlot;
import thelm.packagedauto.menu.BaseMenu;
import thelm.packagedauto.slot.RemoveOnlySlot;
import thelm.packagedavaritia.block.entity.EndCrafterBlockEntity;
import thelm.packagedavaritia.slot.EndCrafterRemoveOnlySlot;

public class EndCrafterMenu extends BaseMenu<EndCrafterBlockEntity> {

	public EndCrafterMenu(int windowId, Inventory inventory, EndCrafterBlockEntity blockEntity) {
		super(PackagedAvaritiaMenus.END_CRAFTER.get(), windowId, inventory, blockEntity);
		addSlot(new ResourceHandlerSlot(itemHandler, itemHandler, 50, 8, 89));
		for(int i = 0; i < 7; ++i) {
			for(int j = 0; j < 7; ++j) {
				addSlot(new EndCrafterRemoveOnlySlot(blockEntity, i*7+j, 44+j*18, 17+i*18));
			}
		}
		addSlot(new RemoveOnlySlot(itemHandler, itemHandler, 49, 206, 71));
		setupPlayerInventory();
	}

	@Override
	public int getPlayerInvX() {
		return 37;
	}

	@Override
	public int getPlayerInvY() {
		return 156;
	}
}
