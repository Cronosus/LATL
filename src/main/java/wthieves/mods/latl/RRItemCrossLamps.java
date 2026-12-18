/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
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

import net.minecraft.block.Block;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import wthieves.mods.latl.mod_LampsandTrafficlights;

public class RRItemCrossLamps
extends Item {
    public RRItemCrossLamps(int i, Block block) {
        this.maxStackSize = 8;
    }

    public void registerIcons(IIconRegister iconRegister) {
        this.itemIcon = iconRegister.registerIcon("latl:ICrossLamps");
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
            Block block = mod_LampsandTrafficlights.blockRRCrossLamps;
            if (world.setBlock(i, j, k, block)) {
                if (world.getBlock(i, j, k) == block) {
                    world.setBlock(i, j, k, block, m, 2);
                }
                --itemstack.stackSize;
            }
        }
        return true;
    }
}

