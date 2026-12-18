/*    */ package wthieves.mods.latl;
/*    */ 
/*    */ import net.minecraft.client.model.ModelBase;
/*    */ import net.minecraft.client.model.ModelRenderer;
/*    */ import net.minecraft.entity.Entity;
/*    */ 
/*    */ 
/*    */ public class RRCrossSign
/*    */   extends ModelBase
/*    */ {
/*    */   ModelRenderer Railroad;
/*    */   ModelRenderer Crossing;
/*    */   
/*    */   public RRCrossSign() {
/* 15 */     this.field_78090_t = 128;
/* 16 */     this.field_78089_u = 64;
/*    */     
/* 18 */     this.Railroad = new ModelRenderer(this, 0, 0);
/* 19 */     this.Railroad.func_78789_a(-19.5F, -3.5F, 0.0F, 39, 7, 1);
/* 20 */     this.Railroad.func_78793_a(0.0F, 9.0F, 6.0F);
/* 21 */     this.Railroad.func_78787_b(128, 64);
/* 22 */     this.Railroad.field_78809_i = true;
/* 23 */     setRotation(this.Railroad, 0.0F, 0.0F, -0.6981317F);
/* 24 */     this.Crossing = new ModelRenderer(this, 0, 8);
/* 25 */     this.Crossing.func_78789_a(-19.5F, -3.5F, 0.0F, 39, 7, 1);
/* 26 */     this.Crossing.func_78793_a(0.0F, 9.0F, 7.0F);
/* 27 */     this.Crossing.func_78787_b(128, 64);
/* 28 */     this.Crossing.field_78809_i = true;
/* 29 */     setRotation(this.Crossing, 0.0F, 0.0F, 0.6981317F);
/*    */   }
/*    */ 
/*    */   
/*    */   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
/* 34 */     super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
/* 35 */     func_78087_a(f, f1, f2, f3, f4, f5, entity);
/* 36 */     this.Railroad.func_78785_a(f5);
/* 37 */     this.Crossing.func_78785_a(f5);
/*    */   }
/*    */ 
/*    */   
/*    */   public void render(float f5) {
/* 42 */     this.Railroad.func_78785_a(f5);
/* 43 */     this.Crossing.func_78785_a(f5);
/*    */   }
/*    */ 
/*    */   
/*    */   private void setRotation(ModelRenderer model, float x, float y, float z) {
/* 48 */     model.field_78795_f = x;
/* 49 */     model.field_78796_g = y;
/* 50 */     model.field_78808_h = z;
/*    */   }
/*    */ 
/*    */   
/*    */   public void func_78087_a(float f, float f1, float f2, float f3, float f4, float f5, Entity entity) {
/* 55 */     super.func_78087_a(f, f1, f2, f3, f4, f5, entity);
/*    */   }
/*    */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\RRCrossSign.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */