/*     */ package wthieves.mods.latl;
/*     */ 
/*     */ import cpw.mods.fml.relauncher.Side;
/*     */ import cpw.mods.fml.relauncher.SideOnly;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.client.renderer.texture.IIconRegister;
/*     */ import net.minecraft.entity.player.EntityPlayer;
/*     */ import net.minecraft.init.Blocks;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.util.MathHelper;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LATLItemTrafficLight
/*     */   extends Item
/*     */ {
/*     */   public LATLItemTrafficLight(int i, Block block) {}
/*     */   
/*     */   @SideOnly(Side.CLIENT)
/*     */   public void func_94581_a(IIconRegister iconRegister) {
/*  49 */     this.field_77791_bV = iconRegister.func_94245_a("latl:ITraffL");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean func_77648_a(ItemStack itemstack, EntityPlayer entityplayer, World world, int i, int j, int k, int l, float un, float us, float ed) {
/*  54 */     if (!world.field_72995_K) {
/*     */       
/*  56 */       Block i1 = world.func_147439_a(i, j, k);
/*  57 */       if (i1 == Blocks.field_150433_aE) {
/*     */         
/*  59 */         l = 0;
/*     */       }
/*  61 */       else if (i1 != Blocks.field_150395_bd) {
/*     */         
/*  63 */         if (l == 0)
/*     */         {
/*  65 */           j--;
/*     */         }
/*  67 */         if (l == 1)
/*     */         {
/*  69 */           j++;
/*     */         }
/*  71 */         if (l == 2)
/*     */         {
/*  73 */           k--;
/*     */         }
/*  75 */         if (l == 3)
/*     */         {
/*  77 */           k++;
/*     */         }
/*  79 */         if (l == 4)
/*     */         {
/*  81 */           i--;
/*     */         }
/*  83 */         if (l == 5)
/*     */         {
/*  85 */           i++;
/*     */         }
/*     */       } 
/*     */       
/*  89 */       if (itemstack.field_77994_a == 0)
/*     */       {
/*  91 */         return false;
/*     */       }
/*  93 */       Block n = world.func_147439_a(i, j - 1, k);
/*  94 */       int x = 1;
/*  95 */       if (x == 1) {
/*     */         
/*  97 */         int m = MathHelper.func_76128_c((entityplayer.field_70177_z * 4.0F / 360.0F) + 0.5D) & 0x3;
/*  98 */         Block block = mod_LampsandTrafficlights.blockTrafficLight;
/*  99 */         if (world.func_147449_b(i, j, k, block)) {
/*     */           
/* 101 */           if (l == 1)
/*     */           {
/* 103 */             world.func_147465_d(i, j, k, block, m, 2);
/*     */           }
/* 105 */           if (l == 2 || l == 3 || l == 4 || l == 5)
/*     */           {
/* 107 */             world.func_147465_d(i, j, k, mod_LampsandTrafficlights.blockTrafficLightOnwall, m, 2);
/*     */           }
/* 109 */           if (l == 0)
/*     */           {
/* 111 */             world.func_147465_d(i, j, k, mod_LampsandTrafficlights.blockTrafficLightHang, m, 2);
/*     */           }
/* 113 */           itemstack.field_77994_a--;
/*     */         } 
/*     */       } 
/*     */     } 
/* 117 */     return true;
/*     */   }
/*     */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\LATLItemTrafficLight.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */