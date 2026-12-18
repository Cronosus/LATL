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
/*    */ public class RRItemPoleStub
/*    */   extends Item
/*    */ {
/*    */   public RRItemPoleStub(int i, Block block) {}
/*    */   
/*    */   public void func_94581_a(IIconRegister iconRegister) {
/* 28 */     this.field_77791_bV = iconRegister.func_94245_a("latl:IPoleStub");
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean func_77648_a(ItemStack itemstack, EntityPlayer entityplayer, World world, int i, int j, int k, int l, float un, float us, float ed) {
/* 33 */     if (!world.field_72995_K) {
/*    */       
/* 35 */       Block i1 = world.func_147439_a(i, j, k);
/* 36 */       if (i1 == Blocks.field_150433_aE) {
/*    */         
/* 38 */         l = 0;
/*    */       }
/* 40 */       else if (i1 != Blocks.field_150395_bd) {
/*    */         
/* 42 */         if (l == 0)
/*    */         {
/* 44 */           j--;
/*    */         }
/* 46 */         if (l == 1)
/*    */         {
/* 48 */           j++;
/*    */         }
/* 50 */         if (l == 2)
/*    */         {
/* 52 */           k--;
/*    */         }
/* 54 */         if (l == 3)
/*    */         {
/* 56 */           k++;
/*    */         }
/* 58 */         if (l == 4)
/*    */         {
/* 60 */           i--;
/*    */         }
/* 62 */         if (l == 5)
/*    */         {
/* 64 */           i++;
/*    */         }
/*    */       } 
/*    */       
/* 68 */       if (itemstack.field_77994_a == 0)
/*    */       {
/* 70 */         return false;
/*    */       }
/* 72 */       Block n = world.func_147439_a(i, j - 1, k);
/* 73 */       int x = 0;
/*    */       
/* 75 */       int m = MathHelper.func_76128_c((entityplayer.field_70177_z * 4.0F / 360.0F) + 0.5D) & 0x3;
/* 76 */       Block block = mod_LampsandTrafficlights.blockRRPoleStub;
/* 77 */       if (world.func_147449_b(i, j, k, block)) {
/*    */         
/* 79 */         if (world.func_147439_a(i, j, k) == block)
/*    */         {
/* 81 */           world.func_147465_d(i, j, k, block, m, 2);
/*    */         }
/* 83 */         itemstack.field_77994_a--;
/*    */       } 
/*    */     } 
/*    */     
/* 87 */     return true;
/*    */   }
/*    */   
/*    */   @SideOnly(Side.CLIENT)
/*    */   public void func_77624_a(ItemStack par1ItemStack, EntityPlayer par2EntityPlayer, List<String> par3List, boolean par4) {
/* 92 */     par3List.add("When powered will activate");
/* 93 */     par3List.add("'RailRoad crossing arm' on top of it");
/*    */   }
/*    */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\RRItemPoleStub.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */