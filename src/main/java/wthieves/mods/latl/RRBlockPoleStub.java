/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockContainer
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.world.World
 */
package wthieves.mods.latl;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;
import wthieves.mods.latl.RRBlockArmL;
import wthieves.mods.latl.RRBlockArmM;
import wthieves.mods.latl.RRBlockArmS;
import wthieves.mods.latl.RRItemPoleStub;
import wthieves.mods.latl.RRTileEntityPoleStub;
import wthieves.mods.latl.mod_LampsandTrafficlights;

public class RRBlockPoleStub
extends BlockContainer {
    private Class anEntityClass;

    public RRBlockPoleStub(int i, Class class1) {
        super(Material.circuits);
        this.anEntityClass = class1;
    }

    public AxisAlignedBB getCollisionBoundingBoxFromPool(World par1World, int par2, int par3, int par4) {
        return null;
    }

    public boolean isOpaqueCube() {
        return false;
    }

    public boolean renderAsNormalBlock() {
        return false;
    }

    public int getRenderType() {
        return -1;
    }

    public void onBlockAdded(World world, int i, int j, int k) {
        super.onBlockAdded(world, i, j, k);
        if (!world.isRemote) {
            RRTileEntityPoleStub tileE = (RRTileEntityPoleStub)world.getTileEntity(i, j, k);
            if (!world.isBlockIndirectlyGettingPowered(i, j, k)) {
                tileE.powered = false;
            } else if (world.isBlockIndirectlyGettingPowered(i, j, k)) {
                tileE.powered = true;
            }
            Block blockArm = world.getBlock(i, j + 1, k);
            if (blockArm instanceof RRBlockArmL) {
                ((RRBlockArmL)blockArm).onNeighborBlockChange(world, i, j + 1, k);
            }
            if (blockArm instanceof RRBlockArmM) {
                ((RRBlockArmM)blockArm).onNeighborBlockChange(world, i, j + 1, k);
            }
            if (blockArm instanceof RRBlockArmS) {
                ((RRBlockArmS)blockArm).onNeighborBlockChange(world, i, j + 1, k);
            }
        }
    }

    public TileEntity getBlockEntity() {
        try {
            return (TileEntity)this.anEntityClass.newInstance();
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    public boolean blockActivated(World world, int i, int j, int k, EntityPlayer player, int un, float us, float ed, float crap) {
        TileEntity tileEntity = world.getTileEntity(i, j, k);
        return tileEntity != null && !player.isSneaking();
    }

    public TileEntity createNewTileEntity(World world, int something) {
        return new RRTileEntityPoleStub();
    }

    public int idDropped(int i, Random random, int j) {
        return RRItemPoleStub.getIdFromItem((Item)mod_LampsandTrafficlights.itemRRPoleStub);
    }

    public int quantityDropped(Random random) {
        return 1;
    }

    public void onNeighborBlockChange(World par1World, int par2, int par3, int par4, Block par5) {
        if (!par1World.isRemote) {
            RRTileEntityPoleStub tileE;
            if (!par1World.isBlockIndirectlyGettingPowered(par2, par3, par4)) {
                tileE = (RRTileEntityPoleStub)par1World.getTileEntity(par2, par3, par4);
                tileE.powered = false;
            } else if (par1World.isBlockIndirectlyGettingPowered(par2, par3, par4)) {
                tileE = (RRTileEntityPoleStub)par1World.getTileEntity(par2, par3, par4);
                tileE.powered = true;
            }
            Block blockArm = par1World.getBlock(par2, par3 + 1, par4);
            if (blockArm instanceof RRBlockArmL) {
                ((RRBlockArmL)blockArm).onNeighborBlockChange(par1World, par2, par3 + 1, par4);
            }
            if (blockArm instanceof RRBlockArmM) {
                ((RRBlockArmM)blockArm).onNeighborBlockChange(par1World, par2, par3 + 1, par4);
            }
            if (blockArm instanceof RRBlockArmS) {
                ((RRBlockArmS)blockArm).onNeighborBlockChange(par1World, par2, par3 + 1, par4);
            }
        }
    }

    public int idPicked(World par1World, int par2, int par3, int par4) {
        return RRItemPoleStub.getIdFromItem((Item)mod_LampsandTrafficlights.itemRRPoleStub);
    }

    public boolean canProvidePower() {
        return true;
    }
}

