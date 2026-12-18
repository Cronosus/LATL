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
/*    */ public class LATLTileEntityTrafficLightRendererOnwall
/*    */   extends TileEntitySpecialRenderer
/*    */ {
/* 14 */   private LATLModelBlockTrafficLightOnwall cModel = new LATLModelBlockTrafficLightOnwall();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 20 */   private ResourceLocation Texture = new ResourceLocation("latl:textures/models/LampOne.png");
/*    */   static int getModelState;
/*    */   
/*    */   public void renderAModelAt(LATLTileEntityTrafficLightOnwall tileentity1, double d, double d1, double d2, float f) {
/*    */     int i;
/* 25 */     if (tileentity1.func_145831_w() == null) {
/*    */       
/* 27 */       i = 0;
/*    */     } else {
/*    */       
/* 30 */       Block block = tileentity1.func_145838_q();
/* 31 */       i = tileentity1.func_145832_p();
/* 32 */       if (block != null && i == 0)
/*    */       {
/* 34 */         i = tileentity1.func_145832_p();
/*    */       }
/*    */     } 
/* 37 */     GL11.glPushMatrix();
/* 38 */     GL11.glTranslatef((float)d + 0.5F, (float)d1 - 1.5F, (float)d2 + 0.5F);
/* 39 */     int j = 0;
/* 40 */     if (i == 1)
/*    */     {
/* 42 */       j = -90;
/*    */     }
/* 44 */     if (i == 2)
/*    */     {
/* 46 */       j = 180;
/*    */     }
/* 48 */     if (i == 3)
/*    */     {
/* 50 */       j = 90;
/*    */     }
/* 52 */     if (i == 0)
/*    */     {
/* 54 */       j = 0;
/*    */     }
/* 56 */     GL11.glRotatef(j, 0.0F, 1.0F, 0.0F);
/* 57 */     func_147499_a(this.Texture);
/* 58 */     GL11.glPushMatrix();
/* 59 */     this.cModel.renderModel(0.0625F);
/* 60 */     GL11.glPopMatrix();
/* 61 */     GL11.glPopMatrix();
/*    */   }
/*    */   
/*    */   static int j;
/*    */   
/*    */   public void func_147500_a(TileEntity tileentity, double d, double d1, double d2, float f) {
/* 67 */     renderAModelAt((LATLTileEntityTrafficLightOnwall)tileentity, d, d1, d2, f);
/*    */   }
/*    */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\LATLTileEntityTrafficLightRendererOnwall.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */