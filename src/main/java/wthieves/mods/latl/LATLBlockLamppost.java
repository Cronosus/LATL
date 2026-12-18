/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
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
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;
import wthieves.mods.latl.LATLItemLamppost;
import wthieves.mods.latl.LATLTileEntityLamppost;
import wthieves.mods.latl.mod_LampsandTrafficlights;

public class LATLBlockLamppost
extends BlockContainer {
    private Class anEntityClass;

    public LATLBlockLamppost(int i, Class class1) {
        super(Material.circuits);
        this.anEntityClass = class1;
        this.setBlockBounds(0.4f, 0.0f, 0.4f, 0.6f, 1.0f, 0.6f);
    }

    public AxisAlignedBB getCollisionBoundingBoxFromPool(World par1World, int par2, int par3, int par4) {
        this.setBlockBounds(0.4f, 0.0f, 0.4f, 0.6f, 1.0f, 0.6f);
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
        return new LATLTileEntityLamppost();
    }

    public int idDropped(int i, Random random, int j) {
        return LATLItemLamppost.getIdFromItem((Item)mod_LampsandTrafficlights.itemLamppost);
    }

    public int quantityDropped(Random random) {
        return 1;
    }
}

