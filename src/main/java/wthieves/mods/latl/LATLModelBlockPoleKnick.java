/*    */ package wthieves.mods.latl;
/*    */ 
/*    */ import net.minecraft.client.model.ModelBase;
/*    */ import net.minecraft.client.model.ModelRenderer;
/*    */ import net.minecraft.entity.Entity;
/*    */ 
/*    */ 
/*    */ public class LATLModelBlockPoleKnick
/*    */   extends ModelBase
/*    */ {
/*    */   ModelRenderer Shape1;
/*    */   ModelRenderer PoleExtension;
/*    */   ModelRenderer PoleExtension2;
/*    */   
/*    */   public LATLModelBlockPoleKnick() {
/* 16 */     this.field_78090_t = 64;
/* 17 */     this.field_78089_u = 32;
/*    */     
/* 19 */     this.Shape1 = new ModelRenderer(this, 0, 0);
/* 20 */     this.Shape1.func_78789_a(-1.0F, 0.0F, -1.0F, 2, 16, 2);
/* 21 */     this.Shape1.func_78793_a(0.0F, 24.0F, 0.0F);
/* 22 */     this.Shape1.func_78787_b(64, 32);
/* 23 */     this.Shape1.field_78809_i = true;
/* 24 */     setRotation(this.Shape1, 0.0F, 0.0F, 0.0F);
/* 25 */     this.PoleExtension = new ModelRenderer(this, 0, 0);
/* 26 */     this.PoleExtension.func_78789_a(-1.0F, 0.0F, -1.0F, 23, 2, 2);
/* 27 */     this.PoleExtension.func_78793_a(-23.0F, 38.0F, 0.0F);
/* 28 */     this.PoleExtension.func_78787_b(64, 32);
/* 29 */     this.PoleExtension.field_78809_i = true;
/* 30 */     setRotation(this.PoleExtension, 0.0F, 0.0F, 0.0F);
/* 31 */     this.PoleExtension2 = new ModelRenderer(this, 0, 0);
/* 32 */     this.PoleExtension2.func_78789_a(-1.0F, 0.0F, -1.0F, 27, 2, 2);
/* 33 */     this.PoleExtension2.func_78793_a(-23.0F, 37.5F, 0.0F);
/* 34 */     this.PoleExtension2.func_78787_b(64, 32);
/* 35 */     this.PoleExtension2.field_78809_i = true;
/* 36 */     setRotation(this.PoleExtension2, 0.0F, 0.0F, -0.5235988F);
/*    */   }
/*    */ 
/*    */   
/*    */   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
/* 41 */     super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
/* 42 */     func_78087_a(f, f1, f2, f3, f4, f5, entity);
/* 43 */     this.Shape1.func_78785_a(f5);
/* 44 */     this.PoleExtension.func_78785_a(f5);
/* 45 */     this.PoleExtension2.func_78785_a(f5);
/*    */   }
/*    */ 
/*    */   
/*    */   public void renderModel(float f1) {
/* 50 */     this.Shape1.func_78785_a(f1);
/* 51 */     this.PoleExtension.func_78785_a(f1);
/* 52 */     this.PoleExtension2.func_78785_a(f1);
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


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\LATLModelBlockPoleKnick.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */