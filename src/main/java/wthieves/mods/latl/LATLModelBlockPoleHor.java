/*    */ package wthieves.mods.latl;
/*    */ 
/*    */ import net.minecraft.client.model.ModelBase;
/*    */ import net.minecraft.client.model.ModelRenderer;
/*    */ import net.minecraft.entity.Entity;
/*    */ 
/*    */ 
/*    */ public class LATLModelBlockPoleHor
/*    */   extends ModelBase
/*    */ {
/*    */   ModelRenderer PoleExtension;
/*    */   
/*    */   public LATLModelBlockPoleHor() {
/* 14 */     this.field_78090_t = 64;
/* 15 */     this.field_78089_u = 32;
/*    */     
/* 17 */     this.PoleExtension = new ModelRenderer(this, 0, 0);
/* 18 */     this.PoleExtension.func_78789_a(-1.0F, 0.0F, -1.0F, 16, 2, 2);
/* 19 */     this.PoleExtension.func_78793_a(-7.0F, 38.0F, 0.0F);
/* 20 */     this.PoleExtension.func_78787_b(64, 32);
/* 21 */     this.PoleExtension.field_78809_i = true;
/* 22 */     setRotation(this.PoleExtension, 0.0F, 0.0F, 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
/* 27 */     super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
/* 28 */     func_78087_a(f, f1, f2, f3, f4, f5, entity);
/* 29 */     this.PoleExtension.func_78785_a(f5);
/*    */   }
/*    */ 
/*    */   
/*    */   public void renderModel(float f1) {
/* 34 */     this.PoleExtension.func_78785_a(f1);
/*    */   }
/*    */ 
/*    */   
/*    */   private void setRotation(ModelRenderer model, float x, float y, float z) {
/* 39 */     model.field_78795_f = x;
/* 40 */     model.field_78796_g = y;
/* 41 */     model.field_78808_h = z;
/*    */   }
/*    */ 
/*    */   
/*    */   public void func_78087_a(float f, float f1, float f2, float f3, float f4, float f5, Entity entity) {
/* 46 */     super.func_78087_a(f, f1, f2, f3, f4, f5, entity);
/*    */   }
/*    */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\LATLModelBlockPoleHor.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */