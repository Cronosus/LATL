/*     */ package wthieves.mods.latl;
/*     */ 
/*     */ import net.minecraft.client.model.ModelBase;
/*     */ import net.minecraft.client.model.ModelRenderer;
/*     */ import net.minecraft.entity.Entity;
/*     */ 
/*     */ 
/*     */ public class LATLModelBlockLamppost
/*     */   extends ModelBase
/*     */ {
/*     */   ModelRenderer PoleP1;
/*     */   ModelRenderer PoleP2;
/*     */   ModelRenderer PoleP3;
/*     */   ModelRenderer PoleP4;
/*     */   ModelRenderer PoleP6;
/*     */   ModelRenderer PoleP7;
/*     */   ModelRenderer PoleP8;
/*     */   ModelRenderer PoleP9;
/*     */   ModelRenderer Lamp;
/*     */   ModelRenderer PoleP5;
/*     */   ModelRenderer PoleP101;
/*     */   ModelRenderer PoleP102;
/*     */   ModelRenderer PoleP103;
/*     */   ModelRenderer PoleP104;
/*     */   ModelRenderer PoleP105;
/*     */   
/*     */   public LATLModelBlockLamppost() {
/*  28 */     this.field_78090_t = 64;
/*  29 */     this.field_78089_u = 64;
/*     */     
/*  31 */     this.PoleP1 = new ModelRenderer(this, 0, 0);
/*  32 */     this.PoleP1.func_78789_a(-2.0F, 0.0F, -1.0F, 3, 28, 3);
/*  33 */     this.PoleP1.func_78793_a(0.5F, 24.0F, -0.5F);
/*  34 */     this.PoleP1.func_78787_b(256, 256);
/*  35 */     this.PoleP1.field_78809_i = true;
/*  36 */     setRotation(this.PoleP1, 0.0F, 0.0F, 0.0F);
/*  37 */     this.PoleP2 = new ModelRenderer(this, 12, 0);
/*  38 */     this.PoleP2.func_78789_a(-1.0F, 0.0F, -1.0F, 2, 18, 2);
/*  39 */     this.PoleP2.func_78793_a(0.0F, 52.0F, 0.0F);
/*  40 */     this.PoleP2.func_78787_b(256, 256);
/*  41 */     this.PoleP2.field_78809_i = true;
/*  42 */     setRotation(this.PoleP2, 0.0F, 0.0F, 0.0F);
/*  43 */     this.PoleP3 = new ModelRenderer(this, 20, 0);
/*  44 */     this.PoleP3.func_78789_a(-1.0F, -4.0F, -1.0F, 2, 4, 2);
/*  45 */     this.PoleP3.func_78793_a(0.0F, 69.7F, 0.0F);
/*  46 */     this.PoleP3.func_78787_b(256, 256);
/*  47 */     this.PoleP3.field_78809_i = true;
/*  48 */     setRotation(this.PoleP3, 0.0F, 0.0F, 2.879793F);
/*  49 */     this.PoleP4 = new ModelRenderer(this, 20, 0);
/*  50 */     this.PoleP4.func_78789_a(-1.0F, -4.0F, -1.0F, 2, 4, 2);
/*  51 */     this.PoleP4.func_78793_a(1.0F, 73.2F, 0.0F);
/*  52 */     this.PoleP4.func_78787_b(256, 256);
/*  53 */     this.PoleP4.field_78809_i = true;
/*  54 */     setRotation(this.PoleP4, 0.0F, 0.0F, 2.617994F);
/*  55 */     this.PoleP6 = new ModelRenderer(this, 20, 0);
/*  56 */     this.PoleP6.func_78789_a(-1.0F, -4.0F, -1.0F, 2, 4, 2);
/*  57 */     this.PoleP6.func_78793_a(5.5F, 79.0F, 0.0F);
/*  58 */     this.PoleP6.func_78787_b(256, 256);
/*  59 */     this.PoleP6.field_78809_i = true;
/*  60 */     setRotation(this.PoleP6, 0.0F, 0.0F, 2.094395F);
/*  61 */     this.PoleP7 = new ModelRenderer(this, 20, 0);
/*  62 */     this.PoleP7.func_78789_a(-1.0F, -4.0F, -1.0F, 2, 4, 2);
/*  63 */     this.PoleP7.func_78793_a(8.7F, 80.9F, 0.0F);
/*  64 */     this.PoleP7.func_78787_b(256, 256);
/*  65 */     this.PoleP7.field_78809_i = true;
/*  66 */     setRotation(this.PoleP7, 0.0F, 0.0F, 1.832596F);
/*  67 */     this.PoleP8 = new ModelRenderer(this, 20, 6);
/*  68 */     this.PoleP8.func_78789_a(-1.0F, -4.0F, -1.0F, 2, 7, 2);
/*  69 */     this.PoleP8.func_78793_a(15.3F, 81.9F, 0.0F);
/*  70 */     this.PoleP8.func_78787_b(256, 256);
/*  71 */     this.PoleP8.field_78809_i = true;
/*  72 */     setRotation(this.PoleP8, 0.0F, 0.0F, 1.570796F);
/*  73 */     this.PoleP9 = new ModelRenderer(this, 12, 20);
/*  74 */     this.PoleP9.func_78789_a(-1.0F, -4.0F, -1.0F, 1, 6, 4);
/*  75 */     this.PoleP9.func_78793_a(21.3F, 82.9F, -1.0F);
/*  76 */     this.PoleP9.func_78787_b(256, 256);
/*  77 */     this.PoleP9.field_78809_i = true;
/*  78 */     setRotation(this.PoleP9, 0.0F, 0.0F, 1.570796F);
/*  79 */     this.Lamp = new ModelRenderer(this, 20, 15);
/*  80 */     this.Lamp.func_78789_a(-1.0F, -4.0F, -1.0F, 1, 4, 1);
/*  81 */     this.Lamp.func_78793_a(20.3F, 81.4F, 0.5F);
/*  82 */     this.Lamp.func_78787_b(256, 256);
/*  83 */     this.Lamp.field_78809_i = true;
/*  84 */     setRotation(this.Lamp, 0.0F, 0.0F, 1.570796F);
/*  85 */     this.PoleP5 = new ModelRenderer(this, 20, 0);
/*  86 */     this.PoleP5.func_78789_a(-1.0F, -4.0F, -1.0F, 2, 4, 2);
/*  87 */     this.PoleP5.func_78793_a(2.9F, 76.4F, 0.0F);
/*  88 */     this.PoleP5.func_78787_b(256, 256);
/*  89 */     this.PoleP5.field_78809_i = true;
/*  90 */     setRotation(this.PoleP5, 0.0F, 0.0F, 2.356194F);
/*  91 */     this.PoleP101 = new ModelRenderer(this, 22, 20);
/*  92 */     this.PoleP101.func_78789_a(-1.0F, -4.0F, -1.0F, 1, 2, 4);
/*  93 */     this.PoleP101.func_78793_a(20.3F, 83.9F, -1.0F);
/*  94 */     this.PoleP101.func_78787_b(256, 256);
/*  95 */     this.PoleP101.field_78809_i = true;
/*  96 */     setRotation(this.PoleP101, 0.0F, 0.0F, 0.0F);
/*  97 */     this.PoleP102 = new ModelRenderer(this, 22, 20);
/*  98 */     this.PoleP102.func_78789_a(-1.0F, -4.0F, -1.0F, 1, 2, 4);
/*  99 */     this.PoleP102.func_78793_a(25.3F, 83.9F, -1.0F);
/* 100 */     this.PoleP102.func_78787_b(256, 256);
/* 101 */     this.PoleP102.field_78809_i = true;
/* 102 */     setRotation(this.PoleP102, 0.0F, 0.0F, 0.0F);
/* 103 */     this.PoleP103 = new ModelRenderer(this, 0, 20);
/* 104 */     this.PoleP103.func_78789_a(-1.0F, -4.0F, -1.0F, 4, 2, 1);
/* 105 */     this.PoleP103.func_78793_a(21.3F, 83.9F, 2.0F);
/* 106 */     this.PoleP103.func_78787_b(256, 256);
/* 107 */     this.PoleP103.field_78809_i = true;
/* 108 */     setRotation(this.PoleP103, 0.0F, 0.0F, 0.0F);
/* 109 */     this.PoleP104 = new ModelRenderer(this, 0, 20);
/* 110 */     this.PoleP104.func_78789_a(-1.0F, -4.0F, -1.0F, 4, 2, 1);
/* 111 */     this.PoleP104.func_78793_a(21.3F, 83.9F, -1.0F);
/* 112 */     this.PoleP104.func_78787_b(256, 256);
/* 113 */     this.PoleP104.field_78809_i = true;
/* 114 */     setRotation(this.PoleP104, 0.0F, 0.0F, 0.0F);
/* 115 */     this.PoleP105 = new ModelRenderer(this, 10, 30);
/* 116 */     this.PoleP105.func_78789_a(-1.0F, -4.0F, -1.0F, 4, 0, 2);
/* 117 */     this.PoleP105.func_78793_a(21.3F, 83.9F, 0.0F);
/* 118 */     this.PoleP105.func_78787_b(256, 256);
/* 119 */     this.PoleP105.field_78809_i = true;
/* 120 */     setRotation(this.PoleP105, 0.0F, 0.0F, 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
/* 125 */     super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
/* 126 */     func_78087_a(f, f1, f2, f3, f4, f5, entity);
/* 127 */     this.PoleP1.func_78785_a(f5);
/* 128 */     this.PoleP2.func_78785_a(f5);
/* 129 */     this.PoleP3.func_78785_a(f5);
/* 130 */     this.PoleP4.func_78785_a(f5);
/* 131 */     this.PoleP6.func_78785_a(f5);
/* 132 */     this.PoleP7.func_78785_a(f5);
/* 133 */     this.PoleP8.func_78785_a(f5);
/* 134 */     this.PoleP9.func_78785_a(f5);
/* 135 */     this.Lamp.func_78785_a(f5);
/* 136 */     this.PoleP5.func_78785_a(f5);
/* 137 */     this.PoleP101.func_78785_a(f5);
/* 138 */     this.PoleP102.func_78785_a(f5);
/* 139 */     this.PoleP103.func_78785_a(f5);
/* 140 */     this.PoleP104.func_78785_a(f5);
/* 141 */     this.PoleP105.func_78785_a(f5);
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderModel(float f1) {
/* 146 */     this.PoleP1.func_78785_a(f1);
/* 147 */     this.PoleP2.func_78785_a(f1);
/* 148 */     this.PoleP3.func_78785_a(f1);
/* 149 */     this.PoleP4.func_78785_a(f1);
/* 150 */     this.PoleP5.func_78785_a(f1);
/* 151 */     this.PoleP6.func_78785_a(f1);
/* 152 */     this.PoleP7.func_78785_a(f1);
/* 153 */     this.PoleP8.func_78785_a(f1);
/* 154 */     this.PoleP9.func_78785_a(f1);
/* 155 */     this.PoleP101.func_78785_a(f1);
/* 156 */     this.PoleP102.func_78785_a(f1);
/* 157 */     this.PoleP103.func_78785_a(f1);
/* 158 */     this.PoleP104.func_78785_a(f1);
/* 159 */     this.Lamp.func_78785_a(f1);
/* 160 */     this.PoleP105.func_78785_a(f1);
/*     */   }
/*     */ 
/*     */   
/*     */   private void setRotation(ModelRenderer model, float x, float y, float z) {
/* 165 */     model.field_78795_f = x;
/* 166 */     model.field_78796_g = y;
/* 167 */     model.field_78808_h = z;
/*     */   }
/*     */ 
/*     */   
/*     */   public void func_78087_a(float f, float f1, float f2, float f3, float f4, float f5, Entity entity) {
/* 172 */     super.func_78087_a(f, f1, f2, f3, f4, f5, entity);
/*     */   }
/*     */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\LATLModelBlockLamppost.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */