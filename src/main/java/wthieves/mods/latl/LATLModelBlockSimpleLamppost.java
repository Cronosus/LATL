/*     */ package wthieves.mods.latl;
/*     */ 
/*     */ import net.minecraft.client.model.ModelBase;
/*     */ import net.minecraft.client.model.ModelRenderer;
/*     */ import net.minecraft.entity.Entity;
/*     */ 
/*     */ 
/*     */ public class LATLModelBlockSimpleLamppost
/*     */   extends ModelBase
/*     */ {
/*     */   ModelRenderer PoleFoot1;
/*     */   ModelRenderer PoleFoot2;
/*     */   ModelRenderer PoleFoor3;
/*     */   ModelRenderer PoleFoot4;
/*     */   ModelRenderer PoleFoot5;
/*     */   ModelRenderer PoleFoot6;
/*     */   ModelRenderer PoleFoot7;
/*     */   ModelRenderer Pole1;
/*     */   ModelRenderer Pole2;
/*     */   ModelRenderer Stick;
/*     */   ModelRenderer Pole3;
/*     */   ModelRenderer Pole4;
/*     */   ModelRenderer Pole5;
/*     */   ModelRenderer TopPart1;
/*     */   ModelRenderer LampPole1;
/*     */   ModelRenderer LampPole2;
/*     */   ModelRenderer LampPole3;
/*     */   ModelRenderer LampPole4;
/*     */   ModelRenderer TopPart2;
/*     */   ModelRenderer TopPart3;
/*     */   ModelRenderer TopPart4;
/*     */   ModelRenderer TopPart5;
/*     */   ModelRenderer TopPart6;
/*     */   ModelRenderer TopPart7;
/*     */   ModelRenderer Window1;
/*     */   ModelRenderer Window2;
/*     */   ModelRenderer Window3;
/*     */   ModelRenderer Window4;
/*     */   ModelRenderer Pole6;
/*     */   
/*     */   public LATLModelBlockSimpleLamppost() {
/*  42 */     this.field_78090_t = 64;
/*  43 */     this.field_78089_u = 64;
/*     */     
/*  45 */     this.PoleFoot1 = new ModelRenderer(this, 0, 0);
/*  46 */     this.PoleFoot1.func_78789_a(-4.0F, 2.0F, -4.0F, 9, 2, 9);
/*  47 */     this.PoleFoot1.func_78793_a(0.0F, 22.0F, 0.0F);
/*  48 */     this.PoleFoot1.func_78787_b(64, 64);
/*  49 */     this.PoleFoot1.field_78809_i = true;
/*  50 */     setRotation(this.PoleFoot1, 0.0F, 0.0F, 0.0F);
/*  51 */     this.PoleFoot2 = new ModelRenderer(this, 0, 11);
/*  52 */     this.PoleFoot2.func_78789_a(-3.0F, 4.0F, -3.0F, 7, 2, 7);
/*  53 */     this.PoleFoot2.func_78793_a(0.0F, 22.0F, 0.0F);
/*  54 */     this.PoleFoot2.func_78787_b(64, 64);
/*  55 */     this.PoleFoot2.field_78809_i = true;
/*  56 */     setRotation(this.PoleFoot2, 0.0F, 0.0F, 0.0F);
/*  57 */     this.PoleFoor3 = new ModelRenderer(this, 0, 20);
/*  58 */     this.PoleFoor3.func_78789_a(-2.0F, 4.0F, -2.0F, 5, 2, 5);
/*  59 */     this.PoleFoor3.func_78793_a(0.0F, 24.0F, 0.0F);
/*  60 */     this.PoleFoor3.func_78787_b(64, 64);
/*  61 */     this.PoleFoor3.field_78809_i = true;
/*  62 */     setRotation(this.PoleFoor3, 0.0F, 0.0F, 0.0F);
/*  63 */     this.PoleFoot4 = new ModelRenderer(this, 20, 20);
/*  64 */     this.PoleFoot4.func_78789_a(-1.0F, 4.0F, -1.0F, 3, 6, 3);
/*  65 */     this.PoleFoot4.func_78793_a(0.0F, 26.0F, 0.0F);
/*  66 */     this.PoleFoot4.func_78787_b(64, 64);
/*  67 */     this.PoleFoot4.field_78809_i = true;
/*  68 */     setRotation(this.PoleFoot4, 0.0F, 0.0F, 0.0F);
/*  69 */     this.PoleFoot5 = new ModelRenderer(this, 0, 20);
/*  70 */     this.PoleFoot5.func_78789_a(-2.0F, 4.0F, -2.0F, 5, 1, 5);
/*  71 */     this.PoleFoot5.func_78793_a(0.0F, 32.0F, 0.0F);
/*  72 */     this.PoleFoot5.func_78787_b(64, 64);
/*  73 */     this.PoleFoot5.field_78809_i = true;
/*  74 */     setRotation(this.PoleFoot5, 0.0F, 0.0F, 0.0F);
/*  75 */     this.PoleFoot6 = new ModelRenderer(this, 0, 11);
/*  76 */     this.PoleFoot6.func_78789_a(-3.0F, 4.0F, -3.0F, 7, 1, 7);
/*  77 */     this.PoleFoot6.func_78793_a(0.0F, 33.0F, 0.0F);
/*  78 */     this.PoleFoot6.func_78787_b(64, 64);
/*  79 */     this.PoleFoot6.field_78809_i = true;
/*  80 */     setRotation(this.PoleFoot6, 0.0F, 0.0F, 0.0F);
/*  81 */     this.PoleFoot7 = new ModelRenderer(this, 0, 20);
/*  82 */     this.PoleFoot7.func_78789_a(-2.0F, 4.0F, -2.0F, 5, 1, 5);
/*  83 */     this.PoleFoot7.func_78793_a(0.0F, 34.0F, 0.0F);
/*  84 */     this.PoleFoot7.func_78787_b(64, 64);
/*  85 */     this.PoleFoot7.field_78809_i = true;
/*  86 */     setRotation(this.PoleFoot7, 0.0F, 0.0F, 0.0F);
/*  87 */     this.Pole1 = new ModelRenderer(this, 0, 27);
/*  88 */     this.Pole1.func_78789_a(-1.0F, 4.0F, -1.0F, 3, 17, 3);
/*  89 */     this.Pole1.func_78793_a(0.0F, 35.0F, 0.0F);
/*  90 */     this.Pole1.func_78787_b(64, 64);
/*  91 */     this.Pole1.field_78809_i = true;
/*  92 */     setRotation(this.Pole1, 0.0F, 0.0F, 0.0F);
/*  93 */     this.Pole2 = new ModelRenderer(this, 12, 27);
/*  94 */     this.Pole2.func_78789_a(-1.0F, 4.0F, -1.0F, 1, 15, 1);
/*  95 */     this.Pole2.func_78793_a(0.0F, 51.8F, 2.0F);
/*  96 */     this.Pole2.func_78787_b(64, 64);
/*  97 */     this.Pole2.field_78809_i = true;
/*  98 */     setRotation(this.Pole2, 0.0F, 0.0F, 0.0F);
/*  99 */     this.Stick = new ModelRenderer(this, 16, 27);
/* 100 */     this.Stick.func_78789_a(-1.0F, 4.0F, -1.0F, 1, 3, 1);
/* 101 */     this.Stick.func_78793_a(1.0F, 68.8F, 1.0F);
/* 102 */     this.Stick.func_78787_b(64, 64);
/* 103 */     this.Stick.field_78809_i = true;
/* 104 */     setRotation(this.Stick, 0.0F, 0.0F, 0.0F);
/* 105 */     this.Pole3 = new ModelRenderer(this, 12, 27);
/* 106 */     this.Pole3.func_78789_a(-1.0F, 4.0F, -1.0F, 1, 15, 1);
/* 107 */     this.Pole3.func_78793_a(0.0F, 51.8F, 0.0F);
/* 108 */     this.Pole3.func_78787_b(64, 64);
/* 109 */     this.Pole3.field_78809_i = true;
/* 110 */     setRotation(this.Pole3, 0.0F, 0.0F, 0.0F);
/* 111 */     this.Pole4 = new ModelRenderer(this, 12, 27);
/* 112 */     this.Pole4.func_78789_a(-1.0F, 4.0F, -1.0F, 1, 15, 1);
/* 113 */     this.Pole4.func_78793_a(2.0F, 51.8F, 0.0F);
/* 114 */     this.Pole4.func_78787_b(64, 64);
/* 115 */     this.Pole4.field_78809_i = true;
/* 116 */     setRotation(this.Pole4, 0.0F, 0.0F, 0.0F);
/* 117 */     this.Pole5 = new ModelRenderer(this, 12, 27);
/* 118 */     this.Pole5.func_78789_a(-1.0F, 4.0F, -1.0F, 1, 15, 1);
/* 119 */     this.Pole5.func_78793_a(2.0F, 51.8F, 2.0F);
/* 120 */     this.Pole5.func_78787_b(64, 64);
/* 121 */     this.Pole5.field_78809_i = true;
/* 122 */     setRotation(this.Pole5, 0.0F, 0.0F, 0.0F);
/* 123 */     this.TopPart1 = new ModelRenderer(this, 12, 43);
/* 124 */     this.TopPart1.func_78789_a(-1.0F, 4.0F, -1.0F, 1, 3, 1);
/* 125 */     this.TopPart1.func_78793_a(1.0F, 77.8F, 1.0F);
/* 126 */     this.TopPart1.func_78787_b(64, 64);
/* 127 */     this.TopPart1.field_78809_i = true;
/* 128 */     setRotation(this.TopPart1, 0.0F, 0.0F, 0.0F);
/* 129 */     this.LampPole1 = new ModelRenderer(this, 16, 31);
/* 130 */     this.LampPole1.func_78789_a(-0.5F, 0.0F, -0.5F, 1, 6, 1);
/* 131 */     this.LampPole1.func_78793_a(-2.0F, 72.6F, 3.0F);
/* 132 */     this.LampPole1.func_78787_b(64, 64);
/* 133 */     this.LampPole1.field_78809_i = true;
/* 134 */     setRotation(this.LampPole1, 0.1745329F, 0.0F, 0.1745329F);
/* 135 */     this.LampPole2 = new ModelRenderer(this, 16, 31);
/* 136 */     this.LampPole2.func_78789_a(-0.5F, 0.0F, -0.5F, 1, 6, 1);
/* 137 */     this.LampPole2.func_78793_a(-2.0F, 72.6F, -2.0F);
/* 138 */     this.LampPole2.func_78787_b(64, 64);
/* 139 */     this.LampPole2.field_78809_i = true;
/* 140 */     setRotation(this.LampPole2, -0.1745329F, 0.0F, 0.1745329F);
/* 141 */     this.LampPole3 = new ModelRenderer(this, 16, 31);
/* 142 */     this.LampPole3.func_78789_a(-0.5F, 0.0F, -0.5F, 1, 6, 1);
/* 143 */     this.LampPole3.func_78793_a(3.0F, 72.6F, -2.0F);
/* 144 */     this.LampPole3.func_78787_b(64, 64);
/* 145 */     this.LampPole3.field_78809_i = true;
/* 146 */     setRotation(this.LampPole3, -0.1745329F, 0.0F, -0.1745329F);
/* 147 */     this.LampPole4 = new ModelRenderer(this, 16, 31);
/* 148 */     this.LampPole4.func_78789_a(-0.5F, 0.0F, -0.5F, 1, 6, 1);
/* 149 */     this.LampPole4.func_78793_a(3.0F, 72.6F, 3.0F);
/* 150 */     this.LampPole4.func_78787_b(64, 64);
/* 151 */     this.LampPole4.field_78809_i = true;
/* 152 */     setRotation(this.LampPole4, 0.1745329F, 0.0F, -0.1745329F);
/* 153 */     this.TopPart2 = new ModelRenderer(this, 36, 0);
/* 154 */     this.TopPart2.func_78789_a(-0.5F, 4.0F, -0.5F, 5, 1, 5);
/* 155 */     this.TopPart2.func_78793_a(-1.5F, 66.8F, -1.5F);
/* 156 */     this.TopPart2.func_78787_b(64, 64);
/* 157 */     this.TopPart2.field_78809_i = true;
/* 158 */     setRotation(this.TopPart2, 0.0F, 0.0F, 0.0F);
/* 159 */     this.TopPart3 = new ModelRenderer(this, 32, 20);
/* 160 */     this.TopPart3.func_78789_a(-1.0F, 4.0F, -1.0F, 8, 1, 8);
/* 161 */     this.TopPart3.func_78793_a(-2.5F, 73.8F, -2.5F);
/* 162 */     this.TopPart3.func_78787_b(64, 64);
/* 163 */     this.TopPart3.field_78809_i = true;
/* 164 */     setRotation(this.TopPart3, 0.0F, 0.0F, 0.0F);
/* 165 */     this.TopPart4 = new ModelRenderer(this, 28, 11);
/* 166 */     this.TopPart4.func_78789_a(-1.0F, 4.0F, -1.0F, 6, 1, 6);
/* 167 */     this.TopPart4.func_78793_a(-1.5F, 74.8F, -1.5F);
/* 168 */     this.TopPart4.func_78787_b(64, 64);
/* 169 */     this.TopPart4.field_78809_i = true;
/* 170 */     setRotation(this.TopPart4, 0.0F, 0.0F, 0.0F);
/* 171 */     this.TopPart5 = new ModelRenderer(this, 36, 6);
/* 172 */     this.TopPart5.func_78789_a(-1.0F, 4.0F, -1.0F, 4, 1, 4);
/* 173 */     this.TopPart5.func_78793_a(-0.5F, 75.8F, -0.5F);
/* 174 */     this.TopPart5.func_78787_b(64, 64);
/* 175 */     this.TopPart5.field_78809_i = true;
/* 176 */     setRotation(this.TopPart5, 0.0F, 0.0F, 0.0F);
/* 177 */     this.TopPart6 = new ModelRenderer(this, 52, 17);
/* 178 */     this.TopPart6.func_78789_a(-0.5F, 4.0F, -0.5F, 2, 1, 2);
/* 179 */     this.TopPart6.func_78793_a(0.0F, 76.8F, 0.0F);
/* 180 */     this.TopPart6.func_78787_b(64, 64);
/* 181 */     this.TopPart6.field_78809_i = true;
/* 182 */     setRotation(this.TopPart6, 0.0F, 0.0F, 0.0F);
/* 183 */     this.TopPart7 = new ModelRenderer(this, 28, 11);
/* 184 */     this.TopPart7.func_78789_a(-1.0F, 4.0F, -1.0F, 6, 1, 6);
/* 185 */     this.TopPart7.func_78793_a(-1.5F, 67.8F, -1.5F);
/* 186 */     this.TopPart7.func_78787_b(64, 64);
/* 187 */     this.TopPart7.field_78809_i = true;
/* 188 */     setRotation(this.TopPart7, 0.0F, 0.0F, 0.0F);
/* 189 */     this.Window1 = new ModelRenderer(this, 20, 29);
/* 190 */     this.Window1.func_78789_a(-0.5F, 0.0F, -0.5F, 6, 6, 0);
/* 191 */     this.Window1.func_78793_a(-2.0F, 72.6F, 3.5F);
/* 192 */     this.Window1.func_78787_b(64, 64);
/* 193 */     this.Window1.field_78809_i = true;
/* 194 */     setRotation(this.Window1, 0.1745329F, 0.0F, 0.0F);
/* 195 */     this.Window2 = new ModelRenderer(this, 20, 23);
/* 196 */     this.Window2.func_78789_a(-0.5F, 0.0F, -0.5F, 0, 6, 6);
/* 197 */     this.Window2.func_78793_a(3.5F, 72.6F, -2.0F);
/* 198 */     this.Window2.func_78787_b(64, 64);
/* 199 */     this.Window2.field_78809_i = true;
/* 200 */     setRotation(this.Window2, 0.0F, 0.0F, -0.1745329F);
/* 201 */     this.Window3 = new ModelRenderer(this, 20, 23);
/* 202 */     this.Window3.func_78789_a(-0.5F, 0.0F, -0.5F, 0, 6, 6);
/* 203 */     this.Window3.func_78793_a(-1.5F, 72.6F, -2.0F);
/* 204 */     this.Window3.func_78787_b(64, 64);
/* 205 */     this.Window3.field_78809_i = true;
/* 206 */     setRotation(this.Window3, 0.0F, 0.0F, 0.1745329F);
/* 207 */     this.Window4 = new ModelRenderer(this, 20, 29);
/* 208 */     this.Window4.func_78789_a(-0.5F, 0.0F, -0.5F, 6, 6, 0);
/* 209 */     this.Window4.func_78793_a(-2.0F, 72.6F, -1.5F);
/* 210 */     this.Window4.func_78787_b(64, 64);
/* 211 */     this.Window4.field_78809_i = true;
/* 212 */     setRotation(this.Window4, -0.1745329F, 0.0F, 0.0F);
/* 213 */     this.Pole6 = new ModelRenderer(this, 0, 47);
/* 214 */     this.Pole6.func_78789_a(-1.0F, 4.0F, -1.0F, 2, 15, 2);
/* 215 */     this.Pole6.func_78793_a(0.5F, 51.8F, 0.5F);
/* 216 */     this.Pole6.func_78787_b(64, 64);
/* 217 */     this.Pole6.field_78809_i = true;
/* 218 */     setRotation(this.Pole6, 0.0F, 0.0F, 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
/* 223 */     super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
/* 224 */     func_78087_a(f, f1, f2, f3, f4, f5, entity);
/* 225 */     this.PoleFoot1.func_78785_a(f5);
/* 226 */     this.PoleFoot2.func_78785_a(f5);
/* 227 */     this.PoleFoor3.func_78785_a(f5);
/* 228 */     this.PoleFoot4.func_78785_a(f5);
/* 229 */     this.PoleFoot5.func_78785_a(f5);
/* 230 */     this.PoleFoot6.func_78785_a(f5);
/* 231 */     this.PoleFoot7.func_78785_a(f5);
/* 232 */     this.Pole1.func_78785_a(f5);
/* 233 */     this.Pole2.func_78785_a(f5);
/* 234 */     this.Stick.func_78785_a(f5);
/* 235 */     this.Pole3.func_78785_a(f5);
/* 236 */     this.Pole4.func_78785_a(f5);
/* 237 */     this.Pole5.func_78785_a(f5);
/* 238 */     this.TopPart1.func_78785_a(f5);
/* 239 */     this.LampPole1.func_78785_a(f5);
/* 240 */     this.LampPole2.func_78785_a(f5);
/* 241 */     this.LampPole3.func_78785_a(f5);
/* 242 */     this.LampPole4.func_78785_a(f5);
/* 243 */     this.TopPart2.func_78785_a(f5);
/* 244 */     this.TopPart3.func_78785_a(f5);
/* 245 */     this.TopPart4.func_78785_a(f5);
/* 246 */     this.TopPart5.func_78785_a(f5);
/* 247 */     this.TopPart6.func_78785_a(f5);
/* 248 */     this.TopPart7.func_78785_a(f5);
/* 249 */     this.Window1.func_78785_a(f5);
/* 250 */     this.Window2.func_78785_a(f5);
/* 251 */     this.Window3.func_78785_a(f5);
/* 252 */     this.Window4.func_78785_a(f5);
/* 253 */     this.Pole6.func_78785_a(f5);
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderModel(float f1) {
/* 258 */     this.PoleFoot1.func_78785_a(f1);
/* 259 */     this.PoleFoot2.func_78785_a(f1);
/* 260 */     this.PoleFoor3.func_78785_a(f1);
/* 261 */     this.PoleFoot4.func_78785_a(f1);
/* 262 */     this.PoleFoot5.func_78785_a(f1);
/* 263 */     this.PoleFoot6.func_78785_a(f1);
/* 264 */     this.PoleFoot7.func_78785_a(f1);
/* 265 */     this.Pole1.func_78785_a(f1);
/* 266 */     this.Pole2.func_78785_a(f1);
/* 267 */     this.Stick.func_78785_a(f1);
/* 268 */     this.Pole3.func_78785_a(f1);
/* 269 */     this.Pole4.func_78785_a(f1);
/* 270 */     this.Pole5.func_78785_a(f1);
/* 271 */     this.TopPart1.func_78785_a(f1);
/* 272 */     this.LampPole1.func_78785_a(f1);
/* 273 */     this.LampPole2.func_78785_a(f1);
/* 274 */     this.LampPole3.func_78785_a(f1);
/* 275 */     this.LampPole4.func_78785_a(f1);
/* 276 */     this.TopPart2.func_78785_a(f1);
/* 277 */     this.TopPart3.func_78785_a(f1);
/* 278 */     this.TopPart4.func_78785_a(f1);
/* 279 */     this.TopPart5.func_78785_a(f1);
/* 280 */     this.TopPart6.func_78785_a(f1);
/* 281 */     this.TopPart7.func_78785_a(f1);
/* 282 */     this.Window1.func_78785_a(f1);
/* 283 */     this.Window2.func_78785_a(f1);
/* 284 */     this.Window3.func_78785_a(f1);
/* 285 */     this.Window4.func_78785_a(f1);
/* 286 */     this.Pole6.func_78785_a(f1);
/*     */   }
/*     */ 
/*     */   
/*     */   private void setRotation(ModelRenderer model, float x, float y, float z) {
/* 291 */     model.field_78795_f = x;
/* 292 */     model.field_78796_g = y;
/* 293 */     model.field_78808_h = z;
/*     */   }
/*     */ 
/*     */   
/*     */   public void func_78087_a(float f, float f1, float f2, float f3, float f4, float f5, Entity entity) {
/* 298 */     super.func_78087_a(f, f1, f2, f3, f4, f5, entity);
/*     */   }
/*     */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\LATLModelBlockSimpleLamppost.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */