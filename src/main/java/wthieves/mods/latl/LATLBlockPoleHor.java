/*    */ package wthieves.mods.latl;
/*    */ 
/*    */ import java.util.Random;
/*    */ import net.minecraft.block.BlockContainer;
/*    */ import net.minecraft.block.material.Material;
/*    */ import net.minecraft.entity.player.EntityPlayer;
/*    */ import net.minecraft.tileentity.TileEntity;
/*    */ import net.minecraft.util.AxisAlignedBB;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LATLBlockPoleHor
/*    */   extends BlockContainer
/*    */ {
/*    */   static int el;
/*    */   private Class anEntityClass;
/*    */   
/*    */   public LATLBlockPoleHor(int i, Class class1) {
/* 30 */     super(Material.field_151594_q);
/* 31 */     this.anEntityClass = class1;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public AxisAlignedBB func_149668_a(World par1World, int par2, int par3, int par4) {
/* 37 */     func_149676_a(0.0F, 0.87F, 0.0F, 1.0F, 1.0F, 1.0F);
/* 38 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean func_149662_c() {
/* 43 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean func_149686_d() {
/* 48 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public int func_149645_b() {
/* 53 */     return -1;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void func_149726_b(World world, int i, int j, int k) {
/* 60 */     super.func_149726_b(world, i, j, k);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public TileEntity func_149915_a(World world, int something) {
/*    */     try {
/* 68 */       return this.anEntityClass.newInstance();
/*    */     }
/* 70 */     catch (Exception exception) {
/*    */       
/* 72 */       throw new RuntimeException(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public boolean blockActivated(World world, int i, int j, int k, EntityPlayer player, int un, float us, float ed, float crap) {
/* 77 */     TileEntity tileEntity = world.func_147438_o(i, j, k);
/* 78 */     if (tileEntity == null || player.func_70093_af()) {
/* 79 */       return false;
/*    */     }
/* 81 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int idDropped(int i, Random random, int j) {
/* 87 */     return LATLItemPoleHor.func_150891_b(mod_LampsandTrafficlights.itemPoleHor);
/*    */   }
/*    */ 
/*    */   
/*    */   public int func_149745_a(Random random) {
/* 92 */     return 1;
/*    */   }
/*    */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\LATLBlockPoleHor.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */