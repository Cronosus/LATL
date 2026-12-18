/*    */ package wthieves.mods.latl;
/*    */ 
/*    */ import cpw.mods.fml.relauncher.Side;
/*    */ import cpw.mods.fml.relauncher.SideOnly;
/*    */ import java.util.List;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.client.renderer.texture.IIconRegister;
/*    */ import net.minecraft.entity.player.EntityPlayer;
/*    */ import net.minecraft.init.Blocks;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.util.MathHelper;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RRItemArmL
/*    */   extends Item
/*    */ {
/*    */   public RRItemArmL(int i, Block block) {}
/*    */   
/*    */   @SideOnly(Side.CLIENT)
/*    */   public void func_94581_a(IIconRegister iconRegister) {
/* 29 */     this.field_77791_bV = iconRegister.func_94245_a("latl:IArmL");
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean func_77648_a(ItemStack itemstack, EntityPlayer entityplayer, World world, int i, int j, int k, int l, float un, float us, float ed) {
/* 34 */     if (!world.field_72995_K) {
/*    */       
/* 36 */       Block i1 = world.func_147439_a(i, j, k);
/* 37 */       if (i1 == Blocks.field_150433_aE) {
/*    */         
/* 39 */         l = 0;
/*    */       }
/* 41 */       else if (i1 != Blocks.field_150395_bd) {
/*    */         
/* 43 */         if (l == 0)
/*    */         {
/* 45 */           j--;
/*    */         }
/* 47 */         if (l == 1)
/*    */         {
/* 49 */           j++;
/*    */         }
/* 51 */         if (l == 2)
/*    */         {
/* 53 */           k--;
/*    */         }
/* 55 */         if (l == 3)
/*    */         {
/* 57 */           k++;
/*    */         }
/* 59 */         if (l == 4)
/*    */         {
/* 61 */           i--;
/*    */         }
/* 63 */         if (l == 5)
/*    */         {
/* 65 */           i++;
/*    */         }
/*    */       } 
/*    */       
/* 69 */       if (itemstack.field_77994_a == 0)
/*    */       {
/* 71 */         return false;
/*    */       }
/* 73 */       Block n = world.func_147439_a(i, j - 1, k);
/* 74 */       int x = 0;
/*    */       
/* 76 */       int m = MathHelper.func_76128_c((entityplayer.field_70177_z * 4.0F / 360.0F) + 0.5D) & 0x3;
/* 77 */       Block block = mod_LampsandTrafficlights.blockRRArmL;
/* 78 */       if (world.func_147449_b(i, j, k, block)) {
/*    */         
/* 80 */         if (world.func_147439_a(i, j, k) == block)
/*    */         {
/* 82 */           world.func_147465_d(i, j, k, block, m, 2);
/*    */         }
/* 84 */         itemstack.field_77994_a--;
/*    */       } 
/*    */     } 
/*    */     
/* 88 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   @SideOnly(Side.CLIENT)
/*    */   public void func_77624_a(ItemStack par1ItemStack, EntityPlayer par2EntityPlayer, List<String> par3List, boolean par4) {
/* 94 */     par3List.add("Works with redstone when on");
/* 95 */     par3List.add("a 'RailRoad crossing stand'");
/*    */   }
/*    */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\RRItemArmL.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */