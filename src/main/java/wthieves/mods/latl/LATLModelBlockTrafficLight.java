/*     */ package wthieves.mods.latl;
/*     */ 
/*     */ import net.minecraft.client.model.ModelBase;
/*     */ import net.minecraft.client.model.ModelRenderer;
/*     */ import net.minecraft.entity.Entity;
/*     */ 
/*     */ 
/*     */ public class LATLModelBlockTrafficLight
/*     */   extends ModelBase
/*     */ {
/*     */   ModelRenderer BackPlate2;
/*     */   ModelRenderer BackPlate;
/*     */   ModelRenderer BackPlate3;
/*     */   ModelRenderer Cap2pt1;
/*     */   ModelRenderer Cap2pt2;
/*     */   ModelRenderer Cap2pt3;
/*     */   ModelRenderer Cap1pt1;
/*     */   ModelRenderer Cap1pt2;
/*     */   ModelRenderer Cap1pt3;
/*     */   ModelRenderer Cap3pt2;
/*     */   ModelRenderer Cap3pt1;
/*     */   ModelRenderer Cap3pt3;
/*     */   
/*     */   public LATLModelBlockTrafficLight() {
/*  25 */     this.field_78090_t = 64;
/*  26 */     this.field_78089_u = 32;
/*     */     
/*  28 */     this.BackPlate2 = new ModelRenderer(this, 0, 0);
/*  29 */     this.BackPlate2.func_78789_a(-3.0F, -1.0F, -1.0F, 4, 11, 2);
/*  30 */     this.BackPlate2.func_78793_a(1.0F, 25.0F, 0.0F);
/*  31 */     this.BackPlate2.func_78787_b(64, 32);
/*  32 */     this.BackPlate2.field_78809_i = true;
/*  33 */     setRotation(this.BackPlate2, 0.0F, 0.0F, 0.0F);
/*  34 */     this.BackPlate = new ModelRenderer(this, 0, 13);
/*  35 */     this.BackPlate.func_78789_a(-3.0F, -1.0F, -1.0F, 4, 9, 1);
/*  36 */     this.BackPlate.func_78793_a(1.0F, 26.0F, 2.0F);
/*  37 */     this.BackPlate.func_78787_b(64, 32);
/*  38 */     this.BackPlate.field_78809_i = true;
/*  39 */     setRotation(this.BackPlate, 0.0F, 0.0F, 0.0F);
/*  40 */     this.BackPlate3 = new ModelRenderer(this, 12, 0);
/*  41 */     this.BackPlate3.func_78789_a(-3.0F, -1.0F, -1.0F, 6, 9, 2);
/*  42 */     this.BackPlate3.func_78793_a(0.0F, 26.0F, 0.0F);
/*  43 */     this.BackPlate3.func_78787_b(64, 32);
/*  44 */     this.BackPlate3.field_78809_i = true;
/*  45 */     setRotation(this.BackPlate3, 0.0F, 0.0F, 0.0F);
/*  46 */     this.Cap2pt1 = new ModelRenderer(this, 12, 11);
/*  47 */     this.Cap2pt1.func_78789_a(-1.0F, -1.0F, -1.0F, 2, 1, 1);
/*  48 */     this.Cap2pt1.func_78793_a(0.0F, 31.0F, -1.0F);
/*  49 */     this.Cap2pt1.func_78787_b(64, 32);
/*  50 */     this.Cap2pt1.field_78809_i = true;
/*  51 */     setRotation(this.Cap2pt1, 0.0F, 0.0F, 0.0F);
/*  52 */     this.Cap2pt2 = new ModelRenderer(this, 12, 13);
/*  53 */     this.Cap2pt2.func_78789_a(-1.0F, -1.0F, -1.0F, 1, 1, 1);
/*  54 */     this.Cap2pt2.func_78793_a(2.0F, 30.0F, -1.0F);
/*  55 */     this.Cap2pt2.func_78787_b(64, 32);
/*  56 */     this.Cap2pt2.field_78809_i = true;
/*  57 */     setRotation(this.Cap2pt2, 0.0F, 0.0F, 0.0F);
/*  58 */     this.Cap2pt3 = new ModelRenderer(this, 12, 13);
/*  59 */     this.Cap2pt3.func_78789_a(-1.0F, -1.0F, -1.0F, 1, 1, 1);
/*  60 */     this.Cap2pt3.func_78793_a(-1.0F, 30.0F, -1.0F);
/*  61 */     this.Cap2pt3.func_78787_b(64, 32);
/*  62 */     this.Cap2pt3.field_78809_i = true;
/*  63 */     setRotation(this.Cap2pt3, 0.0F, 0.0F, 0.0F);
/*  64 */     this.Cap1pt1 = new ModelRenderer(this, 12, 11);
/*  65 */     this.Cap1pt1.func_78789_a(-1.0F, -1.0F, -1.0F, 2, 1, 1);
/*  66 */     this.Cap1pt1.func_78793_a(0.0F, 28.0F, -1.0F);
/*  67 */     this.Cap1pt1.func_78787_b(64, 32);
/*  68 */     this.Cap1pt1.field_78809_i = true;
/*  69 */     setRotation(this.Cap1pt1, 0.0F, 0.0F, 0.0F);
/*  70 */     this.Cap1pt2 = new ModelRenderer(this, 12, 13);
/*  71 */     this.Cap1pt2.func_78789_a(-1.0F, -1.0F, -1.0F, 1, 1, 1);
/*  72 */     this.Cap1pt2.func_78793_a(2.0F, 27.0F, -1.0F);
/*  73 */     this.Cap1pt2.func_78787_b(64, 32);
/*  74 */     this.Cap1pt2.field_78809_i = true;
/*  75 */     setRotation(this.Cap1pt2, 0.0F, 0.0F, 0.0F);
/*  76 */     this.Cap1pt3 = new ModelRenderer(this, 12, 13);
/*  77 */     this.Cap1pt3.func_78789_a(-1.0F, -1.0F, -1.0F, 1, 1, 1);
/*  78 */     this.Cap1pt3.func_78793_a(-1.0F, 27.0F, -1.0F);
/*  79 */     this.Cap1pt3.func_78787_b(64, 32);
/*  80 */     this.Cap1pt3.field_78809_i = true;
/*  81 */     setRotation(this.Cap1pt3, 0.0F, 0.0F, 0.0F);
/*  82 */     this.Cap3pt2 = new ModelRenderer(this, 12, 13);
/*  83 */     this.Cap3pt2.func_78789_a(-1.0F, -1.0F, -1.0F, 1, 1, 1);
/*  84 */     this.Cap3pt2.func_78793_a(2.0F, 33.0F, -1.0F);
/*  85 */     this.Cap3pt2.func_78787_b(64, 32);
/*  86 */     this.Cap3pt2.field_78809_i = true;
/*  87 */     setRotation(this.Cap3pt2, 0.0F, 0.0F, 0.0F);
/*  88 */     this.Cap3pt1 = new ModelRenderer(this, 12, 11);
/*  89 */     this.Cap3pt1.func_78789_a(-1.0F, -1.0F, -1.0F, 2, 1, 1);
/*  90 */     this.Cap3pt1.func_78793_a(0.0F, 34.0F, -1.0F);
/*  91 */     this.Cap3pt1.func_78787_b(64, 32);
/*  92 */     this.Cap3pt1.field_78809_i = true;
/*  93 */     setRotation(this.Cap3pt1, 0.0F, 0.0F, 0.0F);
/*  94 */     this.Cap3pt3 = new ModelRenderer(this, 12, 13);
/*  95 */     this.Cap3pt3.func_78789_a(-1.0F, -1.0F, -1.0F, 1, 1, 1);
/*  96 */     this.Cap3pt3.func_78793_a(-1.0F, 33.0F, -1.0F);
/*  97 */     this.Cap3pt3.func_78787_b(64, 32);
/*  98 */     this.Cap3pt3.field_78809_i = true;
/*  99 */     setRotation(this.Cap3pt3, 0.0F, 0.0F, 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
/* 104 */     super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
/* 105 */     func_78087_a(f, f1, f2, f3, f4, f5, entity);
/* 106 */     this.BackPlate2.func_78785_a(f5);
/* 107 */     this.BackPlate.func_78785_a(f5);
/* 108 */     this.BackPlate3.func_78785_a(f5);
/* 109 */     this.Cap2pt1.func_78785_a(f5);
/* 110 */     this.Cap2pt2.func_78785_a(f5);
/* 111 */     this.Cap2pt3.func_78785_a(f5);
/* 112 */     this.Cap1pt1.func_78785_a(f5);
/* 113 */     this.Cap1pt2.func_78785_a(f5);
/* 114 */     this.Cap1pt3.func_78785_a(f5);
/* 115 */     this.Cap3pt2.func_78785_a(f5);
/* 116 */     this.Cap3pt1.func_78785_a(f5);
/* 117 */     this.Cap3pt3.func_78785_a(f5);
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderModel(float f1) {
/* 122 */     this.BackPlate2.func_78785_a(f1);
/* 123 */     this.BackPlate.func_78785_a(f1);
/* 124 */     this.BackPlate3.func_78785_a(f1);
/* 125 */     this.Cap2pt1.func_78785_a(f1);
/* 126 */     this.Cap2pt2.func_78785_a(f1);
/* 127 */     this.Cap2pt3.func_78785_a(f1);
/* 128 */     this.Cap1pt1.func_78785_a(f1);
/* 129 */     this.Cap1pt2.func_78785_a(f1);
/* 130 */     this.Cap1pt3.func_78785_a(f1);
/* 131 */     this.Cap3pt2.func_78785_a(f1);
/* 132 */     this.Cap3pt1.func_78785_a(f1);
/* 133 */     this.Cap3pt3.func_78785_a(f1);
/*     */   }
/*     */ 
/*     */   
/*     */   private void setRotation(ModelRenderer model, float x, float y, float z) {
/* 138 */     model.field_78795_f = x;
/* 139 */     model.field_78796_g = y;
/* 140 */     model.field_78808_h = z;
/*     */   }
/*     */ 
/*     */   
/*     */   public void func_78087_a(float f, float f1, float f2, float f3, float f4, float f5, Entity entity) {
/* 145 */     super.func_78087_a(f, f1, f2, f3, f4, f5, entity);
/*     */   }
/*     */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\LATLModelBlockTrafficLight.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */