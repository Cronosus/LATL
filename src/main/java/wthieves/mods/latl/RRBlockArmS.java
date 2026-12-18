/*     */ package wthieves.mods.latl;
/*     */ 
/*     */ import cpw.mods.fml.common.network.simpleimpl.IMessage;
/*     */ import java.util.Random;
/*     */ import net.minecraft.block.BlockContainer;
/*     */ import net.minecraft.block.material.Material;
/*     */ import net.minecraft.entity.player.EntityPlayer;
/*     */ import net.minecraft.tileentity.TileEntity;
/*     */ import net.minecraft.util.AxisAlignedBB;
/*     */ import net.minecraft.world.World;
/*     */ import wthieves.mods.latl.network.AniCodec;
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
/*     */ public class RRBlockArmS
/*     */   extends BlockContainer
/*     */ {
/*     */   private Class anEntityClass;
/*     */   
/*     */   public RRBlockArmS(int i, Class class1) {
/*  31 */     super(Material.field_151594_q);
/*  32 */     this.anEntityClass = class1;
/*     */   }
/*     */ 
/*     */   
/*     */   public AxisAlignedBB func_149668_a(World par1World, int par2, int par3, int par4) {
/*  37 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean func_149662_c() {
/*  42 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean func_149686_d() {
/*  47 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public int func_149645_b() {
/*  52 */     return -1;
/*     */   }
/*     */ 
/*     */   
/*     */   public void func_149726_b(World world, int i, int j, int k) {
/*  57 */     super.func_149726_b(world, i, j, k);
/*     */   }
/*     */   
/*     */   public boolean blockActivated(World world, int i, int j, int k, EntityPlayer player, int un, float us, float ed, float crap) {
/*  61 */     TileEntity tileEntity = world.func_147438_o(i, j, k);
/*  62 */     if (tileEntity == null || player.func_70093_af()) {
/*  63 */       return false;
/*     */     }
/*  65 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public int idDropped(int i, Random random, int j) {
/*  70 */     return RRItemArmS.func_150891_b(mod_LampsandTrafficlights.itemRRArmS);
/*     */   }
/*     */ 
/*     */   
/*     */   public int func_149745_a(Random random) {
/*  75 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onNeighborBlockChange(World par1World, int par2, int par3, int par4) {
/*  80 */     if (!par1World.field_72995_K) {
/*     */       
/*  82 */       RRTileEntityArmS tileE = (RRTileEntityArmS)par1World.func_147438_o(par2, par3, par4);
/*  83 */       if (tileE != null)
/*     */       {
/*  85 */         if (par1World.func_147439_a(par2, par3 - 1, par4) == mod_LampsandTrafficlights.blockRRPoleStub) {
/*     */ 
/*     */ 
/*     */           
/*  89 */           RRTileEntityPoleStub tileE2 = (RRTileEntityPoleStub)par1World.func_147438_o(par2, par3 - 1, par4);
/*  90 */           if (tileE2 != null)
/*     */           {
/*  92 */             if (tileE2.powered) {
/*     */               
/*  94 */               mod_LampsandTrafficlights.networkWrapper.sendToAll((IMessage)new AniCodec(tileE.field_145851_c, tileE.field_145848_d, tileE.field_145849_e, true));
/*  95 */               tileE.down = true;
/*  96 */               tileE.rotatio = 335;
/*     */             }
/*     */             else {
/*     */               
/* 100 */               mod_LampsandTrafficlights.networkWrapper.sendToAll((IMessage)new AniCodec(tileE.field_145851_c, tileE.field_145848_d, tileE.field_145849_e, false));
/* 101 */               tileE.down = false;
/* 102 */               tileE.rotatio = 0;
/*     */             } 
/*     */           }
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TileEntity func_149915_a(World world, int something) {
/* 114 */     return new RRTileEntityArmS();
/*     */   }
/*     */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\RRBlockArmS.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */