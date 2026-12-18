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
/*    */ public class RRTileEntityCrossSignPoleRenderer
/*    */   extends TileEntitySpecialRenderer
/*    */ {
/* 14 */   private RRCrossSignWPole aModel = new RRCrossSignWPole();
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 19 */   private ResourceLocation Texture = new ResourceLocation("latl:textures/models/RRCrosSign.png");
/*    */   static int j;
/*    */   
/*    */   public void renderAModelAt(RRTileEntityCrossSignPole tileentity, double d, double d1, double d2, float f) {
/*    */     int i;
/* 24 */     if (tileentity.func_145831_w() == null) {
/*    */       
/* 26 */       i = 0;
/*    */     } else {
/*    */       
/* 29 */       Block block = tileentity.func_145838_q();
/* 30 */       i = tileentity.func_145832_p();
/* 31 */       if (block != null && i == 0)
/*    */       {
/* 33 */         i = tileentity.func_145832_p();
/*    */       }
/*    */     } 
/* 36 */     GL11.glPushMatrix();
/* 37 */     GL11.glTranslatef((float)d + 0.5F, (float)d1 - 1.5F, (float)d2 + 0.5F);
/* 38 */     int j = 0;
/* 39 */     if (i == 2)
/*    */     {
/* 41 */       j = -90;
/*    */     }
/* 43 */     if (i == 3)
/*    */     {
/* 45 */       j = 180;
/*    */     }
/* 47 */     if (i == 0)
/*    */     {
/* 49 */       j = 90;
/*    */     }
/* 51 */     if (i == 1)
/*    */     {
/* 53 */       j = 0;
/*    */     }
/* 55 */     GL11.glRotatef(j, 0.0F, 1.0F, 0.0F);
/* 56 */     GL11.glTranslatef(0.0F, 2.25F, 0.0F);
/* 57 */     GL11.glScalef(0.5F, 0.5F, 0.5F);
/* 58 */     GL11.glRotatef(180.0F, 0.0F, 0.0F, 1.0F);
/* 59 */     func_147499_a(this.Texture);
/* 60 */     GL11.glPushMatrix();
/* 61 */     this.aModel.render(0.0625F);
/* 62 */     GL11.glPopMatrix();
/* 63 */     GL11.glPopMatrix();
/*    */   }
/*    */ 
/*    */   
/*    */   public void func_147500_a(TileEntity tileentity, double d, double d1, double d2, float f) {
/* 68 */     renderAModelAt((RRTileEntityCrossSignPole)tileentity, d, d1, d2, f);
/*    */   }
/*    */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\RRTileEntityCrossSignPoleRenderer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */