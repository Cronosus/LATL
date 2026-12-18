/*     */ package wthieves.mods.latl;
/*     */ 
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
/*     */ import net.minecraft.tileentity.TileEntity;
/*     */ import net.minecraft.util.ResourceLocation;
/*     */ import org.lwjgl.opengl.GL11;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RRTileEntityArmLRenderer
/*     */   extends TileEntitySpecialRenderer
/*     */ {
/*  19 */   private RRArmL aModel = new RRArmL();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  24 */   private ResourceLocation Texture = new ResourceLocation("latl:textures/models/RRArm.png");
/*  25 */   private ResourceLocation Texture2 = new ResourceLocation("latl:textures/models/RRArmOn1.png"); private boolean onoff = false;
/*  26 */   private ResourceLocation Texture3 = new ResourceLocation("latl:textures/models/RRArmOn2.png");
/*  27 */   private int counter = 0; static int j;
/*     */   
/*     */   public void renderAModelAt(RRTileEntityArmL tileentity, double d, double d1, double d2, float f) {
/*     */     int i;
/*  31 */     this.counter++;
/*  32 */     if (tileentity.func_145831_w() == null) {
/*     */       
/*  34 */       i = 0;
/*     */     } else {
/*     */       
/*  37 */       Block block = tileentity.func_145838_q();
/*  38 */       i = tileentity.func_145832_p();
/*  39 */       if (block != null && i == 0)
/*     */       {
/*  41 */         i = tileentity.func_145832_p();
/*     */       }
/*     */     } 
/*  44 */     GL11.glPushMatrix();
/*  45 */     GL11.glTranslatef((float)d + 0.5F, (float)d1 - 1.5F, (float)d2 + 0.5F);
/*  46 */     int j = 0;
/*  47 */     if (i == 2)
/*     */     {
/*  49 */       j = -90;
/*     */     }
/*  51 */     if (i == 3)
/*     */     {
/*  53 */       j = 180;
/*     */     }
/*  55 */     if (i == 0)
/*     */     {
/*  57 */       j = 90;
/*     */     }
/*  59 */     if (i == 1)
/*     */     {
/*  61 */       j = 0;
/*     */     }
/*  63 */     GL11.glRotatef(j, 0.0F, 1.0F, 0.0F);
/*  64 */     GL11.glRotatef(180.0F, 0.0F, 0.0F, 1.0F);
/*  65 */     GL11.glTranslatef(0.0F, -3.0F, 0.014F);
/*     */     
/*  67 */     if (this.counter >= 30) {
/*  68 */       this.counter = 0; this.onoff = !this.onoff;
/*  69 */     }  if (tileentity.down && tileentity.rotatio <= 335) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  75 */       tileentity.rotatio++;
/*  76 */       this.aModel.setArm(-0.004F * tileentity.rotatio);
/*  77 */       func_147499_a(this.onoff ? this.Texture2 : this.Texture3);
/*     */     
/*     */     }
/*  80 */     else if (!tileentity.down && tileentity.rotatio >= 0) {
/*     */ 
/*     */       
/*  83 */       tileentity.rotatio--;
/*  84 */       this.aModel.setArm(-1.34F + 0.004F * (335 - tileentity.rotatio));
/*  85 */       func_147499_a(this.onoff ? this.Texture2 : this.Texture3);
/*     */     
/*     */     }
/*  88 */     else if (tileentity.down) {
/*     */       
/*  90 */       this.aModel.setArm(-1.34F);
/*  91 */       func_147499_a(this.onoff ? this.Texture2 : this.Texture3);
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */       
/*  98 */       this.aModel.setArm(0.0F);
/*  99 */       func_147499_a(this.Texture);
/*     */     } 
/* 101 */     GL11.glPushMatrix();
/* 102 */     this.aModel.render(0.0625F);
/* 103 */     GL11.glPopMatrix();
/* 104 */     GL11.glPopMatrix();
/*     */   }
/*     */ 
/*     */   
/*     */   public void func_147500_a(TileEntity tileentity, double d, double d1, double d2, float f) {
/* 109 */     renderAModelAt((RRTileEntityArmL)tileentity, d, d1, d2, f);
/*     */   }
/*     */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\RRTileEntityArmLRenderer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */