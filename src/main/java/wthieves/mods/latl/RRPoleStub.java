/*    */ package wthieves.mods.latl;
/*    */ 
/*    */ import net.minecraft.client.model.ModelBase;
/*    */ import net.minecraft.client.model.ModelRenderer;
/*    */ import net.minecraft.entity.Entity;
/*    */ 
/*    */ 
/*    */ public class RRPoleStub
/*    */   extends ModelBase
/*    */ {
/*    */   ModelRenderer Foot1;
/*    */   ModelRenderer Foot2;
/*    */   ModelRenderer Foot3;
/*    */   ModelRenderer Foot4;
/*    */   ModelRenderer Foot5;
/*    */   
/*    */   public RRPoleStub() {
/* 18 */     this.field_78090_t = 64;
/* 19 */     this.field_78089_u = 64;
/*    */     
/* 21 */     this.Foot1 = new ModelRenderer(this, 26, 1);
/* 22 */     this.Foot1.func_78789_a(-5.0F, 0.0F, -4.0F, 10, 1, 8);
/* 23 */     this.Foot1.func_78793_a(0.0F, 23.0F, 0.0F);
/* 24 */     this.Foot1.func_78787_b(64, 64);
/* 25 */     this.Foot1.field_78809_i = true;
/* 26 */     setRotation(this.Foot1, 0.0F, 0.0F, 0.0F);
/* 27 */     this.Foot2 = new ModelRenderer(this, 0, 0);
/* 28 */     this.Foot2.func_78789_a(-4.0F, 0.0F, -5.0F, 8, 1, 10);
/* 29 */     this.Foot2.func_78793_a(0.0F, 23.0F, 0.0F);
/* 30 */     this.Foot2.func_78787_b(64, 64);
/* 31 */     this.Foot2.field_78809_i = true;
/* 32 */     setRotation(this.Foot2, 0.0F, 0.0F, 0.0F);
/* 33 */     this.Foot3 = new ModelRenderer(this, 0, 21);
/* 34 */     this.Foot3.func_78789_a(-3.5F, 0.0F, -3.5F, 7, 4, 7);
/* 35 */     this.Foot3.func_78793_a(0.0F, 19.0F, 0.0F);
/* 36 */     this.Foot3.func_78787_b(64, 64);
/* 37 */     this.Foot3.field_78809_i = true;
/* 38 */     setRotation(this.Foot3, 0.0F, 0.0F, 0.0F);
/* 39 */     this.Foot4 = new ModelRenderer(this, 0, 11);
/* 40 */     this.Foot4.func_78789_a(-2.5F, 0.0F, -2.5F, 5, 5, 5);
/* 41 */     this.Foot4.func_78793_a(0.0F, 14.0F, 0.0F);
/* 42 */     this.Foot4.func_78787_b(64, 64);
/* 43 */     this.Foot4.field_78809_i = true;
/* 44 */     setRotation(this.Foot4, 0.0F, 0.0F, 0.0F);
/* 45 */     this.Foot5 = new ModelRenderer(this, 20, 11);
/* 46 */     this.Foot5.func_78789_a(-1.0F, -6.0F, -1.0F, 2, 6, 2);
/* 47 */     this.Foot5.func_78793_a(0.0F, 14.0F, 0.0F);
/* 48 */     this.Foot5.func_78787_b(64, 64);
/* 49 */     this.Foot5.field_78809_i = true;
/* 50 */     setRotation(this.Foot5, 0.0F, 0.0F, 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
/* 55 */     super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
/* 56 */     func_78087_a(f, f1, f2, f3, f4, f5, entity);
/* 57 */     this.Foot1.func_78785_a(f5);
/* 58 */     this.Foot2.func_78785_a(f5);
/* 59 */     this.Foot3.func_78785_a(f5);
/* 60 */     this.Foot4.func_78785_a(f5);
/* 61 */     this.Foot5.func_78785_a(f5);
/*    */   }
/*    */ 
/*    */   
/*    */   public void render(float f5) {
/* 66 */     this.Foot1.func_78785_a(f5);
/* 67 */     this.Foot2.func_78785_a(f5);
/* 68 */     this.Foot3.func_78785_a(f5);
/* 69 */     this.Foot4.func_78785_a(f5);
/* 70 */     this.Foot5.func_78785_a(f5);
/*    */   }
/*    */ 
/*    */   
/*    */   private void setRotation(ModelRenderer model, float x, float y, float z) {
/* 75 */     model.field_78795_f = x;
/* 76 */     model.field_78796_g = y;
/* 77 */     model.field_78808_h = z;
/*    */   }
/*    */ 
/*    */   
/*    */   public void func_78087_a(float f, float f1, float f2, float f3, float f4, float f5, Entity entity) {
/* 82 */     super.func_78087_a(f, f1, f2, f3, f4, f5, entity);
/*    */   }
/*    */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\RRPoleStub.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */