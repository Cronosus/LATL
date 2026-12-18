/*    */ package wthieves.mods.latl;
/*    */ 
/*    */ import net.minecraft.client.model.ModelBase;
/*    */ import net.minecraft.client.model.ModelRenderer;
/*    */ import net.minecraft.entity.Entity;
/*    */ 
/*    */ 
/*    */ public class RRCrossSignWPole
/*    */   extends ModelBase
/*    */ {
/*    */   ModelRenderer Railroad;
/*    */   ModelRenderer Crossing;
/*    */   ModelRenderer Pole;
/*    */   
/*    */   public RRCrossSignWPole() {
/* 16 */     this.field_78090_t = 128;
/* 17 */     this.field_78089_u = 64;
/*    */     
/* 19 */     this.Railroad = new ModelRenderer(this, 0, 0);
/* 20 */     this.Railroad.func_78789_a(-19.5F, -3.5F, 0.0F, 39, 7, 1);
/* 21 */     this.Railroad.func_78793_a(0.0F, 9.0F, -4.0F);
/* 22 */     this.Railroad.func_78787_b(128, 64);
/* 23 */     this.Railroad.field_78809_i = true;
/* 24 */     setRotation(this.Railroad, 0.0F, 0.0F, -0.6981317F);
/* 25 */     this.Crossing = new ModelRenderer(this, 0, 8);
/* 26 */     this.Crossing.func_78789_a(-19.5F, -3.5F, 0.0F, 39, 7, 1);
/* 27 */     this.Crossing.func_78793_a(0.0F, 9.0F, -3.0F);
/* 28 */     this.Crossing.func_78787_b(128, 64);
/* 29 */     this.Crossing.field_78809_i = true;
/* 30 */     setRotation(this.Crossing, 0.0F, 0.0F, 0.6981317F);
/* 31 */     this.Pole = new ModelRenderer(this, 2, 17);
/* 32 */     this.Pole.func_78789_a(0.0F, 0.0F, 0.0F, 4, 32, 4);
/* 33 */     this.Pole.func_78793_a(-2.0F, -8.0F, -2.0F);
/* 34 */     this.Pole.func_78787_b(128, 64);
/* 35 */     this.Pole.field_78809_i = true;
/* 36 */     setRotation(this.Pole, 0.0F, 0.0F, 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
/* 41 */     super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
/* 42 */     func_78087_a(f, f1, f2, f3, f4, f5, entity);
/* 43 */     this.Railroad.func_78785_a(f5);
/* 44 */     this.Crossing.func_78785_a(f5);
/* 45 */     this.Pole.func_78785_a(f5);
/*    */   }
/*    */ 
/*    */   
/*    */   public void render(float f5) {
/* 50 */     this.Railroad.func_78785_a(f5);
/* 51 */     this.Crossing.func_78785_a(f5);
/* 52 */     this.Pole.func_78785_a(f5);
/*    */   }
/*    */ 
/*    */   
/*    */   private void setRotation(ModelRenderer model, float x, float y, float z) {
/* 57 */     model.field_78795_f = x;
/* 58 */     model.field_78796_g = y;
/* 59 */     model.field_78808_h = z;
/*    */   }
/*    */ 
/*    */   
/*    */   public void func_78087_a(float f, float f1, float f2, float f3, float f4, float f5, Entity entity) {
/* 64 */     super.func_78087_a(f, f1, f2, f3, f4, f5, entity);
/*    */   }
/*    */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\RRCrossSignWPole.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */