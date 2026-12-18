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
import net.minecraft.block.Block;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import wthieves.mods.latl.mod_LampsandTrafficlights;

public class LATLItemTrafficLight
extends Item {
    public LATLItemTrafficLight(int i, Block block) {
        this.maxStackSize = 8;
    }

    @SideOnly(value=Side.CLIENT)
    public void registerIcons(IIconRegister iconRegister) {
        this.itemIcon = iconRegister.registerIcon("latl:ITraffL");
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
            boolean x = true;
            if (x) {
                int m = MathHelper.floor_double((double)((double)(entityplayer.rotationYaw * 4.0f / 360.0f) + 0.5)) & 3;
                Block block = mod_LampsandTrafficlights.blockTrafficLight;
                if (world.setBlock(i, j, k, block)) {
                    if (l == 1) {
                        world.setBlock(i, j, k, block, m, 2);
                    }
                    if (l == 2 || l == 3 || l == 4 || l == 5) {
                        world.setBlock(i, j, k, mod_LampsandTrafficlights.blockTrafficLightOnwall, m, 2);
                    }
                    if (l == 0) {
                        world.setBlock(i, j, k, mod_LampsandTrafficlights.blockTrafficLightHang, m, 2);
                    }
                    --itemstack.stackSize;
                }
            }
        }
        return true;
    }
}

