package thelm.packagedavaritia.block;

import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class PackagedAvaritiaBlocks {

	private PackagedAvaritiaBlocks() {}

	public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks("packagedavaritia");

	public static final DeferredBlock<Block> SCULK_CRAFTER = BLOCKS.registerBlock("sculk_crafter", SculkCrafterBlock::new);
	public static final DeferredBlock<Block> NETHER_CRAFTER = BLOCKS.registerBlock("nether_crafter", NetherCrafterBlock::new);
	public static final DeferredBlock<Block> END_CRAFTER = BLOCKS.registerBlock("end_crafter", EndCrafterBlock::new);
	public static final DeferredBlock<Block> EXTREME_CRAFTER = BLOCKS.registerBlock("extreme_crafter", ExtremeCrafterBlock::new);
}
