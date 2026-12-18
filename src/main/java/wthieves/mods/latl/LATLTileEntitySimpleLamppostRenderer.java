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
/*    */ public class LATLTileEntitySimpleLamppostRenderer
/*    */   extends TileEntitySpecialRenderer
/*    */ {
/* 14 */   private LATLModelBlockSimpleLamppost aModel = new LATLModelBlockSimpleLamppost();
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 19 */   private ResourceLocation Texture = new ResourceLocation("latl:textures/models/Simplelamppost.png");
/*    */   static int j;
/*    */   
/*    */   public void renderAModelAt(LATLTileEntitySimpleLamppost tileentity3, double d, double d1, double d2, float f) {
/*    */     int i;
/* 24 */     if (tileentity3.func_145831_w() == null) {
/*    */       
/* 26 */       i = 0;
/*    */     } else {
/*    */       
/* 29 */       Block block = tileentity3.func_145838_q();
/* 30 */       i = tileentity3.func_145832_p();
/* 31 */       if (block != null && i == 0)
/*    */       {
/* 33 */         i = tileentity3.func_145832_p();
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
/* 56 */     func_147499_a(this.Texture);
/* 57 */     GL11.glPushMatrix();
/* 58 */     this.aModel.renderModel(0.0625F);
/* 59 */     GL11.glPopMatrix();
/* 60 */     GL11.glPopMatrix();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void func_147500_a(TileEntity tileentity, double d, double d1, double d2, float f) {
/* 66 */     renderAModelAt((LATLTileEntitySimpleLamppost)tileentity, d, d1, d2, f);
/*    */   }
/*    */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\LATLTileEntitySimpleLamppostRenderer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */