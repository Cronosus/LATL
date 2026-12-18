/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  net.minecraft.block.BlockContainer
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.world.World
 */
package wthieves.mods.latl;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import java.util.Random;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;
import wthieves.mods.latl.RRItemArmL;
import wthieves.mods.latl.RRTileEntityArmL;
import wthieves.mods.latl.RRTileEntityPoleStub;
import wthieves.mods.latl.mod_LampsandTrafficlights;
import wthieves.mods.latl.network.AniCodec;

public class RRBlockArmL
extends BlockContainer {
    private Class anEntityClass;

    public RRBlockArmL(int i, Class class1) {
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
    }

    public boolean blockActivated(World world, int i, int j, int k, EntityPlayer player, int un, float us, float ed, float crap) {
        TileEntity tileEntity = world.getTileEntity(i, j, k);
        return tileEntity != null && !player.isSneaking();
    }

    public int idDropped(int i, Random random, int j) {
        return RRItemArmL.getIdFromItem((Item)mod_LampsandTrafficlights.itemRRArmL);
    }

    public int quantityDropped(Random random) {
        return 1;
    }

    public void onNeighborBlockChange(World par1World, int par2, int par3, int par4) {
        RRTileEntityPoleStub tileE2;
        RRTileEntityArmL tileE;
        if (!par1World.isRemote && (tileE = (RRTileEntityArmL)par1World.getTileEntity(par2, par3, par4)) != null && par1World.getBlock(par2, par3 - 1, par4) == mod_LampsandTrafficlights.blockRRPoleStub && (tileE2 = (RRTileEntityPoleStub)par1World.getTileEntity(par2, par3 - 1, par4)) != null) {
            if (tileE2.powered) {
                mod_LampsandTrafficlights.networkWrapper.sendToAll((IMessage)new AniCodec(tileE.xCoord, tileE.yCoord, tileE.zCoord, true));
                tileE.down = true;
                tileE.rotatio = 335;
            } else {
                mod_LampsandTrafficlights.networkWrapper.sendToAll((IMessage)new AniCodec(tileE.xCoord, tileE.yCoord, tileE.zCoord, false));
                tileE.down = false;
                tileE.rotatio = 0;
            }
        }
    }

    public TileEntity createNewTileEntity(World world, int something) {
        return new RRTileEntityArmL();
    }
}

