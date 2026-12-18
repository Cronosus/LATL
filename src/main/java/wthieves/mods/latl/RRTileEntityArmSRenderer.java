/*    */ package wthieves.mods.latl;
/*    */ 
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
/*    */ import net.minecraft.tileentity.TileEntity;
/*    */ import net.minecraft.util.ResourceLocation;
/*    */ import org.lwjgl.opengl.GL11;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RRTileEntityArmSRenderer
/*    */   extends TileEntitySpecialRenderer
/*    */ {
/* 16 */   private RRArmS aModel = new RRArmS();
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 21 */   private ResourceLocation Texture = new ResourceLocation("latl:textures/models/RRArm.png");
/* 22 */   private ResourceLocation Texture2 = new ResourceLocation("latl:textures/models/RRArmOn1.png"); private boolean onoff = false;
/* 23 */   private ResourceLocation Texture3 = new ResourceLocation("latl:textures/models/RRArmOn2.png");
/* 24 */   private int counter = 0; static int j;
/*    */   
/*    */   public void renderAModelAt(RRTileEntityArmS tileentity, double d, double d1, double d2, float f) {
/*    */     int i;
/* 28 */     this.counter++;
/* 29 */     if (tileentity.func_145831_w() == null) {
/*    */       
/* 31 */       i = 0;
/*    */     } else {
/*    */       
/* 34 */       Block block = tileentity.func_145838_q();
/* 35 */       i = tileentity.func_145832_p();
/* 36 */       if (block != null && i == 0)
/*    */       {
/* 38 */         i = tileentity.func_145832_p();
/*    */       }
/*    */     } 
/* 41 */     GL11.glPushMatrix();
/* 42 */     GL11.glTranslatef((float)d + 0.5F, (float)d1 - 1.5F, (float)d2 + 0.5F);
/* 43 */     int j = 0;
/* 44 */     if (i == 2)
/*    */     {
/* 46 */       j = -90;
/*    */     }
/* 48 */     if (i == 3)
/*    */     {
/* 50 */       j = 180;
/*    */     }
/* 52 */     if (i == 0)
/*    */     {
/* 54 */       j = 90;
/*    */     }
/* 56 */     if (i == 1)
/*    */     {
/* 58 */       j = 0;
/*    */     }
/* 60 */     GL11.glRotatef(j, 0.0F, 1.0F, 0.0F);
/* 61 */     GL11.glRotatef(180.0F, 0.0F, 0.0F, 1.0F);
/* 62 */     GL11.glTranslatef(0.0F, -3.0F, 0.014F);
/* 63 */     if (this.counter >= 30) {
/* 64 */       this.counter = 0; this.onoff = !this.onoff;
/* 65 */     }  if (tileentity.down && tileentity.rotatio <= 335) {
/*    */       
/* 67 */       tileentity.rotatio++;
/* 68 */       this.aModel.setArm(-0.004F * tileentity.rotatio);
/* 69 */       func_147499_a(this.onoff ? this.Texture2 : this.Texture3);
/* 70 */       tileentity.func_145831_w().func_72908_a(tileentity.field_145851_c, tileentity.field_145848_d, tileentity.field_145849_e, "latl:rrding", 1.0F, 1.0F);
/*    */     }
/* 72 */     else if (!tileentity.down && tileentity.rotatio >= 0) {
/*    */       
/* 74 */       tileentity.rotatio--;
/* 75 */       this.aModel.setArm(-1.34F + 0.004F * (335 - tileentity.rotatio));
/* 76 */       func_147499_a(this.onoff ? this.Texture2 : this.Texture3);
/* 77 */       tileentity.func_145831_w().func_72908_a(tileentity.field_145851_c, tileentity.field_145848_d, tileentity.field_145849_e, "latl:rrding", 1.0F, 1.0F);
/*    */     }
/* 79 */     else if (tileentity.down) {
/*    */       
/* 81 */       this.aModel.setArm(-1.34F);
/* 82 */       func_147499_a(this.onoff ? this.Texture2 : this.Texture3);
/* 83 */       tileentity.func_145831_w().func_72908_a(tileentity.field_145851_c, tileentity.field_145848_d, tileentity.field_145849_e, "latl:rrding", 1.0F, 1.0F);
/*    */     }
/*    */     else {
/*    */       
/* 87 */       this.aModel.setArm(0.0F);
/* 88 */       func_147499_a(this.Texture);
/*    */     } 
/* 90 */     GL11.glPushMatrix();
/* 91 */     this.aModel.render(0.0625F);
/* 92 */     GL11.glPopMatrix();
/* 93 */     GL11.glPopMatrix();
/*    */   }
/*    */ 
/*    */   
/*    */   public void func_147500_a(TileEntity tileentity, double d, double d1, double d2, float f) {
/* 98 */     renderAModelAt((RRTileEntityArmS)tileentity, d, d1, d2, f);
/*    */   }
/*    */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\RRTileEntityArmSRenderer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */