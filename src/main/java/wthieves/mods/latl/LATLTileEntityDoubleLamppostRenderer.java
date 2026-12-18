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
/*    */ public class LATLTileEntityDoubleLamppostRenderer
/*    */   extends TileEntitySpecialRenderer
/*    */ {
/* 16 */   private LATLModelBlockDoubleLamppost aModel = new LATLModelBlockDoubleLamppost();
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 21 */   private ResourceLocation Texture = new ResourceLocation("latl:textures/models/Lamppost2.png");
/*    */   static int j;
/*    */   
/*    */   public void renderAModelAt(LATLTileEntityDoubleLamppost tileentity1, double d, double d1, double d2, float f) {
/*    */     int i;
/* 26 */     if (tileentity1.func_145831_w() == null) {
/*    */       
/* 28 */       i = 0;
/*    */     } else {
/*    */       
/* 31 */       Block block = tileentity1.func_145838_q();
/* 32 */       i = tileentity1.func_145832_p();
/* 33 */       if (block != null && i == 0)
/*    */       {
/* 35 */         i = tileentity1.func_145832_p();
/*    */       }
/*    */     } 
/* 38 */     GL11.glPushMatrix();
/* 39 */     GL11.glTranslatef((float)d + 0.5F, (float)d1 - 1.5F, (float)d2 + 0.5F);
/* 40 */     int j = 0;
/* 41 */     if (i == 2)
/*    */     {
/* 43 */       j = -90;
/*    */     }
/* 45 */     if (i == 3)
/*    */     {
/* 47 */       j = 180;
/*    */     }
/* 49 */     if (i == 0)
/*    */     {
/* 51 */       j = 90;
/*    */     }
/* 53 */     if (i == 1)
/*    */     {
/* 55 */       j = 0;
/*    */     }
/* 57 */     GL11.glRotatef(j, 0.0F, 1.0F, 0.0F);
/* 58 */     func_147499_a(this.Texture);
/* 59 */     GL11.glPushMatrix();
/* 60 */     this.aModel.renderModel(0.0625F);
/* 61 */     GL11.glPopMatrix();
/* 62 */     GL11.glPopMatrix();
/*    */   }
/*    */ 
/*    */   
/*    */   public void func_147500_a(TileEntity tileentity, double d, double d1, double d2, float f) {
/* 67 */     renderAModelAt((LATLTileEntityDoubleLamppost)tileentity, d, d1, d2, f);
/*    */   }
/*    */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\LATLTileEntityDoubleLamppostRenderer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */