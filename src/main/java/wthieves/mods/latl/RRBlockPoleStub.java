/*     */ package wthieves.mods.latl;
/*     */ 
/*     */ import java.util.Random;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockContainer;
/*     */ import net.minecraft.block.material.Material;
/*     */ import net.minecraft.entity.player.EntityPlayer;
/*     */ import net.minecraft.tileentity.TileEntity;
/*     */ import net.minecraft.util.AxisAlignedBB;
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
/*     */ public class RRBlockPoleStub
/*     */   extends BlockContainer
/*     */ {
/*     */   private Class anEntityClass;
/*     */   
/*     */   public RRBlockPoleStub(int i, Class class1) {
/*  30 */     super(Material.field_151594_q);
/*  31 */     this.anEntityClass = class1;
/*     */   }
/*     */ 
/*     */   
/*     */   public AxisAlignedBB func_149668_a(World par1World, int par2, int par3, int par4) {
/*  36 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean func_149662_c() {
/*  41 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean func_149686_d() {
/*  46 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public int func_149645_b() {
/*  51 */     return -1;
/*     */   }
/*     */ 
/*     */   
/*     */   public void func_149726_b(World world, int i, int j, int k) {
/*  56 */     super.func_149726_b(world, i, j, k);
/*  57 */     if (!world.field_72995_K) {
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
/*  83 */       RRTileEntityPoleStub tileE = (RRTileEntityPoleStub)world.func_147438_o(i, j, k);
/*  84 */       if (!world.func_72864_z(i, j, k)) {
/*     */         
/*  86 */         tileE.powered = false;
/*     */       }
/*  88 */       else if (world.func_72864_z(i, j, k)) {
/*     */         
/*  90 */         tileE.powered = true;
/*     */       } 
/*  92 */       Block blockArm = world.func_147439_a(i, j + 1, k);
/*  93 */       if (blockArm instanceof RRBlockArmL)
/*  94 */         ((RRBlockArmL)blockArm).onNeighborBlockChange(world, i, j + 1, k); 
/*  95 */       if (blockArm instanceof RRBlockArmM)
/*  96 */         ((RRBlockArmM)blockArm).onNeighborBlockChange(world, i, j + 1, k); 
/*  97 */       if (blockArm instanceof RRBlockArmS) {
/*  98 */         ((RRBlockArmS)blockArm).onNeighborBlockChange(world, i, j + 1, k);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public TileEntity getBlockEntity() {
/*     */     try {
/* 106 */       return this.anEntityClass.newInstance();
/*     */     }
/* 108 */     catch (Exception exception) {
/*     */       
/* 110 */       throw new RuntimeException(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean blockActivated(World world, int i, int j, int k, EntityPlayer player, int un, float us, float ed, float crap) {
/* 115 */     TileEntity tileEntity = world.func_147438_o(i, j, k);
/* 116 */     if (tileEntity == null || player.func_70093_af()) {
/* 117 */       return false;
/*     */     }
/* 119 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public TileEntity func_149915_a(World world, int something) {
/* 124 */     return new RRTileEntityPoleStub();
/*     */   }
/*     */ 
/*     */   
/*     */   public int idDropped(int i, Random random, int j) {
/* 129 */     return RRItemPoleStub.func_150891_b(mod_LampsandTrafficlights.itemRRPoleStub);
/*     */   }
/*     */ 
/*     */   
/*     */   public int func_149745_a(Random random) {
/* 134 */     return 1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void func_149695_a(World par1World, int par2, int par3, int par4, Block par5) {
/* 140 */     if (!par1World.field_72995_K) {
/*     */       
/* 142 */       if (!par1World.func_72864_z(par2, par3, par4)) {
/*     */         
/* 144 */         RRTileEntityPoleStub tileE = (RRTileEntityPoleStub)par1World.func_147438_o(par2, par3, par4);
/* 145 */         tileE.powered = false;
/*     */       }
/* 147 */       else if (par1World.func_72864_z(par2, par3, par4)) {
/*     */         
/* 149 */         RRTileEntityPoleStub tileE = (RRTileEntityPoleStub)par1World.func_147438_o(par2, par3, par4);
/* 150 */         tileE.powered = true;
/*     */       } 
/* 152 */       Block blockArm = par1World.func_147439_a(par2, par3 + 1, par4);
/* 153 */       if (blockArm instanceof RRBlockArmL)
/* 154 */         ((RRBlockArmL)blockArm).onNeighborBlockChange(par1World, par2, par3 + 1, par4); 
/* 155 */       if (blockArm instanceof RRBlockArmM)
/* 156 */         ((RRBlockArmM)blockArm).onNeighborBlockChange(par1World, par2, par3 + 1, par4); 
/* 157 */       if (blockArm instanceof RRBlockArmS) {
/* 158 */         ((RRBlockArmS)blockArm).onNeighborBlockChange(par1World, par2, par3 + 1, par4);
/*     */       }
/*     */     } 
/*     */   }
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
/*     */   public int idPicked(World par1World, int par2, int par3, int par4) {
/* 184 */     return RRItemPoleStub.func_150891_b(mod_LampsandTrafficlights.itemRRPoleStub);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean func_149744_f() {
/* 189 */     return true;
/*     */   }
/*     */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\RRBlockPoleStub.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */