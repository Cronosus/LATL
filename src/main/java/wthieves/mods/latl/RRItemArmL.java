/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.client.renderer.texture.IIconRegister
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.MathHelper
 *  net.minecraft.world.World
 */
package wthieves.mods.latl;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import wthieves.mods.latl.mod_LampsandTrafficlights;

public class RRItemArmL
extends Item {
    public RRItemArmL(int i, Block block) {
        this.maxStackSize = 8;
    }

    @SideOnly(value=Side.CLIENT)
    public void registerIcons(IIconRegister iconRegister) {
        this.itemIcon = iconRegister.registerIcon("latl:IArmL");
    }

    public boolean onItemUse(ItemStack itemstack, EntityPlayer entityplayer, World world, int i, int j, int k, int l, float un, float us, float ed) {
        if (!world.isRemote) {
            Block i1 = world.getBlock(i, j, k);
            if (i1 == Blocks.snow) {
                l = 0;
            } else if (i1 != Blocks.vine) {
                if (l == 0) {
                    --j;
                }
                if (l == 1) {
                    ++j;
                }
                if (l == 2) {
                    --k;
                }
                if (l == 3) {
                    ++k;
                }
                if (l == 4) {
                    --i;
                }
                if (l == 5) {
                    ++i;
                }
            }
            if (itemstack.stackSize == 0) {
                return false;
            }
            Block n = world.getBlock(i, j - 1, k);
            boolean x = false;
            int m = MathHelper.floor_double((double)((double)(entityplayer.rotationYaw * 4.0f / 360.0f) + 0.5)) & 3;
            Block block = mod_LampsandTrafficlights.blockRRArmL;
            if (world.setBlock(i, j, k, block)) {
                if (world.getBlock(i, j, k) == block) {
                    world.setBlock(i, j, k, block, m, 2);
                }
                --itemstack.stackSize;
            }
        }
        return true;
    }

    @SideOnly(value=Side.CLIENT)
    public void addInformation(ItemStack par1ItemStack, EntityPlayer par2EntityPlayer, List par3List, boolean par4) {
        par3List.add("Works with redstone when on");
        par3List.add("a 'RailRoad crossing stand'");
    }
}

