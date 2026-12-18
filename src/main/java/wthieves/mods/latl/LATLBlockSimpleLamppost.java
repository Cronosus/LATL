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
/*    */ public class LATLBlockSimpleLamppost
/*    */   extends BlockContainer
/*    */ {
/*    */   private Class anEntityClass;
/*    */   
/*    */   public LATLBlockSimpleLamppost(int i, Class class1) {
/* 29 */     super(Material.field_151594_q);
/* 30 */     this.anEntityClass = class1;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public AxisAlignedBB func_149668_a(World par1World, int par2, int par3, int par4) {
/* 37 */     func_149676_a(0.4F, 0.0F, 0.4F, 0.6F, 1.0F, 0.6F);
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
/*    */   public void func_149726_b(World world, int i, int j, int k) {
/* 58 */     super.func_149726_b(world, i, j, k);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public TileEntity getBlockEntity() {
/*    */     try {
/* 65 */       return this.anEntityClass.newInstance();
/*    */     }
/* 67 */     catch (Exception exception) {
/*    */       
/* 69 */       throw new RuntimeException(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public boolean blockActivated(World world, int i, int j, int k, EntityPlayer player, int un, float us, float ed, float crap) {
/* 74 */     TileEntity tileEntity = world.func_147438_o(i, j, k);
/* 75 */     if (tileEntity == null || player.func_70093_af()) {
/* 76 */       return false;
/*    */     }
/* 78 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public TileEntity func_149915_a(World world, int something) {
/* 83 */     return new LATLTileEntitySimpleLamppost();
/*    */   }
/*    */ 
/*    */   
/*    */   public int idDropped(int i, Random random, int j) {
/* 88 */     return LATLItemSimpleLamppost.func_150891_b(mod_LampsandTrafficlights.itemSimpleLamppost);
/*    */   }
/*    */ 
/*    */   
/*    */   public int func_149745_a(Random random) {
/* 93 */     return 1;
/*    */   }
/*    */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\LATLBlockSimpleLamppost.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */