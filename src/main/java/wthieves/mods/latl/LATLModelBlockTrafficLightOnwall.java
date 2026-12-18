/*     */ package wthieves.mods.latl;
/*     */ 
/*     */ import net.minecraft.client.model.ModelBase;
/*     */ import net.minecraft.client.model.ModelRenderer;
/*     */ import net.minecraft.entity.Entity;
/*     */ 
/*     */ 
/*     */ public class LATLModelBlockTrafficLightOnwall
/*     */   extends ModelBase
/*     */ {
/*     */   ModelRenderer PoleHookRing;
/*     */   ModelRenderer BackPlate2;
/*     */   ModelRenderer Pole;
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
/*     */   public LATLModelBlockTrafficLightOnwall() {
/*  27 */     this.field_78090_t = 64;
/*  28 */     this.field_78089_u = 32;
/*     */     
/*  30 */     this.PoleHookRing = new ModelRenderer(this, 26, 11);
/*  31 */     this.PoleHookRing.func_78789_a(-2.0F, -2.0F, -2.0F, 4, 4, 4);
/*  32 */     this.PoleHookRing.func_78793_a(0.0F, 39.0F, 17.0F);
/*  33 */     this.PoleHookRing.func_78787_b(64, 32);
/*  34 */     this.PoleHookRing.field_78809_i = true;
/*  35 */     setRotation(this.PoleHookRing, 0.0F, 0.0F, 0.0F);
/*  36 */     this.BackPlate2 = new ModelRenderer(this, 0, 0);
/*  37 */     this.BackPlate2.func_78789_a(-3.0F, -1.0F, -1.0F, 4, 11, 2);
/*  38 */     this.BackPlate2.func_78793_a(1.0F, 35.0F, 8.0F);
/*  39 */     this.BackPlate2.func_78787_b(64, 32);
/*  40 */     this.BackPlate2.field_78809_i = true;
/*  41 */     setRotation(this.BackPlate2, 0.0F, 0.0F, 0.0F);
/*  42 */     this.Pole = new ModelRenderer(this, 12, 15);
/*  43 */     this.Pole.func_78789_a(-1.0F, -1.0F, 0.0F, 2, 2, 5);
/*  44 */     this.Pole.func_78793_a(0.0F, 39.0F, 10.0F);
/*  45 */     this.Pole.func_78787_b(64, 32);
/*  46 */     this.Pole.field_78809_i = true;
/*  47 */     setRotation(this.Pole, 0.0F, 0.0F, 0.0F);
/*  48 */     this.BackPlate = new ModelRenderer(this, 0, 13);
/*  49 */     this.BackPlate.func_78789_a(-3.0F, -1.0F, -1.0F, 4, 9, 1);
/*  50 */     this.BackPlate.func_78793_a(1.0F, 36.0F, 10.0F);
/*  51 */     this.BackPlate.func_78787_b(64, 32);
/*  52 */     this.BackPlate.field_78809_i = true;
/*  53 */     setRotation(this.BackPlate, 0.0F, 0.0F, 0.0F);
/*  54 */     this.BackPlate3 = new ModelRenderer(this, 12, 0);
/*  55 */     this.BackPlate3.func_78789_a(-3.0F, -1.0F, -1.0F, 6, 9, 2);
/*  56 */     this.BackPlate3.func_78793_a(0.0F, 36.0F, 8.0F);
/*  57 */     this.BackPlate3.func_78787_b(64, 32);
/*  58 */     this.BackPlate3.field_78809_i = true;
/*  59 */     setRotation(this.BackPlate3, 0.0F, 0.0F, 0.0F);
/*  60 */     this.Cap2pt1 = new ModelRenderer(this, 12, 11);
/*  61 */     this.Cap2pt1.func_78789_a(-1.0F, -1.0F, -1.0F, 2, 1, 1);
/*  62 */     this.Cap2pt1.func_78793_a(0.0F, 41.0F, 7.0F);
/*  63 */     this.Cap2pt1.func_78787_b(64, 32);
/*  64 */     this.Cap2pt1.field_78809_i = true;
/*  65 */     setRotation(this.Cap2pt1, 0.0F, 0.0F, 0.0F);
/*  66 */     this.Cap2pt2 = new ModelRenderer(this, 12, 13);
/*  67 */     this.Cap2pt2.func_78789_a(-1.0F, -1.0F, -1.0F, 1, 1, 1);
/*  68 */     this.Cap2pt2.func_78793_a(2.0F, 40.0F, 7.0F);
/*  69 */     this.Cap2pt2.func_78787_b(64, 32);
/*  70 */     this.Cap2pt2.field_78809_i = true;
/*  71 */     setRotation(this.Cap2pt2, 0.0F, 0.0F, 0.0F);
/*  72 */     this.Cap2pt3 = new ModelRenderer(this, 12, 13);
/*  73 */     this.Cap2pt3.func_78789_a(-1.0F, -1.0F, -1.0F, 1, 1, 1);
/*  74 */     this.Cap2pt3.func_78793_a(-1.0F, 40.0F, 7.0F);
/*  75 */     this.Cap2pt3.func_78787_b(64, 32);
/*  76 */     this.Cap2pt3.field_78809_i = true;
/*  77 */     setRotation(this.Cap2pt3, 0.0F, 0.0F, 0.0F);
/*  78 */     this.Cap1pt1 = new ModelRenderer(this, 12, 11);
/*  79 */     this.Cap1pt1.func_78789_a(-1.0F, -1.0F, -1.0F, 2, 1, 1);
/*  80 */     this.Cap1pt1.func_78793_a(0.0F, 38.0F, 7.0F);
/*  81 */     this.Cap1pt1.func_78787_b(64, 32);
/*  82 */     this.Cap1pt1.field_78809_i = true;
/*  83 */     setRotation(this.Cap1pt1, 0.0F, 0.0F, 0.0F);
/*  84 */     this.Cap1pt2 = new ModelRenderer(this, 12, 13);
/*  85 */     this.Cap1pt2.func_78789_a(-1.0F, -1.0F, -1.0F, 1, 1, 1);
/*  86 */     this.Cap1pt2.func_78793_a(2.0F, 37.0F, 7.0F);
/*  87 */     this.Cap1pt2.func_78787_b(64, 32);
/*  88 */     this.Cap1pt2.field_78809_i = true;
/*  89 */     setRotation(this.Cap1pt2, 0.0F, 0.0F, 0.0F);
/*  90 */     this.Cap1pt3 = new ModelRenderer(this, 12, 13);
/*  91 */     this.Cap1pt3.func_78789_a(-1.0F, -1.0F, -1.0F, 1, 1, 1);
/*  92 */     this.Cap1pt3.func_78793_a(-1.0F, 37.0F, 7.0F);
/*  93 */     this.Cap1pt3.func_78787_b(64, 32);
/*  94 */     this.Cap1pt3.field_78809_i = true;
/*  95 */     setRotation(this.Cap1pt3, 0.0F, 0.0F, 0.0F);
/*  96 */     this.Cap3pt2 = new ModelRenderer(this, 12, 13);
/*  97 */     this.Cap3pt2.func_78789_a(-1.0F, -1.0F, -1.0F, 1, 1, 1);
/*  98 */     this.Cap3pt2.func_78793_a(2.0F, 43.0F, 7.0F);
/*  99 */     this.Cap3pt2.func_78787_b(64, 32);
/* 100 */     this.Cap3pt2.field_78809_i = true;
/* 101 */     setRotation(this.Cap3pt2, 0.0F, 0.0F, 0.0F);
/* 102 */     this.Cap3pt1 = new ModelRenderer(this, 12, 11);
/* 103 */     this.Cap3pt1.func_78789_a(-1.0F, -1.0F, -1.0F, 2, 1, 1);
/* 104 */     this.Cap3pt1.func_78793_a(0.0F, 44.0F, 7.0F);
/* 105 */     this.Cap3pt1.func_78787_b(64, 32);
/* 106 */     this.Cap3pt1.field_78809_i = true;
/* 107 */     setRotation(this.Cap3pt1, 0.0F, 0.0F, 0.0F);
/* 108 */     this.Cap3pt3 = new ModelRenderer(this, 12, 13);
/* 109 */     this.Cap3pt3.func_78789_a(-1.0F, -1.0F, -1.0F, 1, 1, 1);
/* 110 */     this.Cap3pt3.func_78793_a(-1.0F, 43.0F, 7.0F);
/* 111 */     this.Cap3pt3.func_78787_b(64, 32);
/* 112 */     this.Cap3pt3.field_78809_i = true;
/* 113 */     setRotation(this.Cap3pt3, 0.0F, 0.0F, 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
/* 118 */     super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
/* 119 */     func_78087_a(f, f1, f2, f3, f4, f5, entity);
/* 120 */     this.PoleHookRing.func_78785_a(f5);
/* 121 */     this.BackPlate2.func_78785_a(f5);
/* 122 */     this.Pole.func_78785_a(f5);
/* 123 */     this.BackPlate.func_78785_a(f5);
/* 124 */     this.BackPlate3.func_78785_a(f5);
/* 125 */     this.Cap2pt1.func_78785_a(f5);
/* 126 */     this.Cap2pt2.func_78785_a(f5);
/* 127 */     this.Cap2pt3.func_78785_a(f5);
/* 128 */     this.Cap1pt1.func_78785_a(f5);
/* 129 */     this.Cap1pt2.func_78785_a(f5);
/* 130 */     this.Cap1pt3.func_78785_a(f5);
/* 131 */     this.Cap3pt2.func_78785_a(f5);
/* 132 */     this.Cap3pt1.func_78785_a(f5);
/* 133 */     this.Cap3pt3.func_78785_a(f5);
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderModel(float f1) {
/* 138 */     this.BackPlate2.func_78785_a(f1);
/* 139 */     this.BackPlate.func_78785_a(f1);
/* 140 */     this.BackPlate3.func_78785_a(f1);
/* 141 */     this.Cap2pt1.func_78785_a(f1);
/* 142 */     this.Cap2pt2.func_78785_a(f1);
/* 143 */     this.Cap2pt3.func_78785_a(f1);
/* 144 */     this.Cap1pt1.func_78785_a(f1);
/* 145 */     this.Cap1pt2.func_78785_a(f1);
/* 146 */     this.Cap1pt3.func_78785_a(f1);
/* 147 */     this.Cap3pt2.func_78785_a(f1);
/* 148 */     this.Cap3pt1.func_78785_a(f1);
/* 149 */     this.Cap3pt3.func_78785_a(f1);
/* 150 */     this.Pole.func_78785_a(f1);
/* 151 */     this.PoleHookRing.func_78785_a(f1);
/*     */   }
/*     */ 
/*     */   
/*     */   private void setRotation(ModelRenderer model, float x, float y, float z) {
/* 156 */     model.field_78795_f = x;
/* 157 */     model.field_78796_g = y;
/* 158 */     model.field_78808_h = z;
/*     */   }
/*     */ 
/*     */   
/*     */   public void func_78087_a(float f, float f1, float f2, float f3, float f4, float f5, Entity entity) {
/* 163 */     super.func_78087_a(f, f1, f2, f3, f4, f5, entity);
/*     */   }
/*     */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\LATLModelBlockTrafficLightOnwall.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */