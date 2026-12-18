package wthieves.mods.latl;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.IIcon;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeHooks;

public abstract class TechnicalBlock extends BlockContainer {
    protected TechnicalBlock(Material material) {
        super(material);
        setHardness(5.0F);
        setHarvestLevel("pickaxe", 1);
    }

    @Override
    public float getPlayerRelativeBlockHardness(EntityPlayer player, World world, int x, int y, int z) {
        float hardness = getBlockHardness(world, x, y, z);
        if (hardness < 0.0F) {
            return 0.0F;
        }

        int metadata = world.getBlockMetadata(x, y, z);
        // Match iron's mining penalty without changing which tools can recover the item.
        boolean canHarvestIron = ForgeHooks.canHarvestBlock(Blocks.iron_block, player, metadata);
        return player.getBreakSpeed(this, !canHarvestIron, metadata, x, y, z)
                / hardness / (canHarvestIron ? 30.0F : 100.0F);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void registerBlockIcons(IIconRegister icons) {
    }

    @Override
    @SideOnly(Side.CLIENT)
    public IIcon getIcon(int side, int metadata) {
        return Blocks.stone.getIcon(side, 0);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void getSubBlocks(Item item, CreativeTabs tab, List variants) {
    }
}
