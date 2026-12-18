/*     */ package wthieves.mods.latl;
/*     */ 
/*     */ import net.minecraft.client.model.ModelBase;
/*     */ import net.minecraft.client.model.ModelRenderer;
/*     */ import net.minecraft.entity.Entity;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RRArmS
/*     */   extends ModelBase
/*     */ {
/*     */   ModelRenderer Connector;
/*     */   ModelRenderer ConnectorPole;
/*     */   ModelRenderer Pole;
/*     */   ModelRenderer RightHandWeight;
/*     */   ModelRenderer LeftHandWeight;
/*     */   ModelRenderer WeightnMachine;
/*     */   ModelRenderer PoleLights;
/*     */   ModelRenderer LeftHandle;
/*     */   ModelRenderer Pole2;
/*     */   ModelRenderer PoleConnector;
/*     */   ModelRenderer RightHandle;
/*     */   public float rotationStandard;
/*     */   public float mirrorRotationStandard;
/*     */   
/*     */   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
/*     */     super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
/*     */     func_78087_a(f, f1, f2, f3, f4, f5, entity);
/*     */     this.Connector.func_78785_a(f5);
/*     */     this.ConnectorPole.func_78785_a(f5);
/*     */     this.Pole.func_78785_a(f5);
/*     */     this.RightHandWeight.func_78785_a(f5);
/*     */     this.LeftHandWeight.func_78785_a(f5);
/*     */     this.WeightnMachine.func_78785_a(f5);
/*     */     this.PoleLights.func_78785_a(f5);
/*     */     this.LeftHandle.func_78785_a(f5);
/*     */     this.Pole2.func_78785_a(f5);
/*     */     this.PoleConnector.func_78785_a(f5);
/*     */     this.RightHandle.func_78785_a(f5);
/*     */   }
/*     */   
/*     */   public RRArmS() {
/* 135 */     this.rotationStandard = 1.308997F;
/* 136 */     this.mirrorRotationStandard = 0.6457718F; this.field_78090_t = 128; this.field_78089_u = 64; this.Connector = new ModelRenderer(this, 8, 9); this.Connector.func_78789_a(-1.0F, 0.0F, -1.0F, 2, 4, 2); this.Connector.func_78793_a(2.0F, 14.0F, 0.0F); this.Connector.func_78787_b(128, 64); this.Connector.field_78809_i = true; setRotation(this.Connector, 0.0F, 0.0F, 0.0F); this.ConnectorPole = new ModelRenderer(this, 8, 4); this.ConnectorPole.func_78789_a(-1.0F, 0.0F, -2.0F, 1, 1, 4); this.ConnectorPole.func_78793_a(2.5F, 16.0F, 0.0F); this.ConnectorPole.func_78787_b(128, 64); this.ConnectorPole.field_78809_i = true; setRotation(this.ConnectorPole, 0.0F, 0.0F, 1.308997F); this.Pole = new ModelRenderer(this, 0, 4); this.Pole.func_78789_a(-1.0F, 0.0F, -1.0F, 2, 16, 2); this.Pole.func_78793_a(0.0F, 8.0F, -0.2F); this.Pole.func_78787_b(128, 64); this.Pole.field_78809_i = true; setRotation(this.Pole, 0.0F, 0.0F, 0.0F); this.RightHandWeight = new ModelRenderer(this, 8, 15); this.RightHandWeight.func_78789_a(-2.0F, -1.5F, 0.0F, 6, 3, 1); this.RightHandWeight.func_78793_a(2.0F, 16.5F, 2.0F); this.RightHandWeight.func_78787_b(128, 64); this.RightHandWeight.field_78809_i = true; setRotation(this.RightHandWeight, 0.0F, 0.0F, 1.308997F); this.RightHandWeight.field_78809_i = false; this.LeftHandWeight = new ModelRenderer(this, 8, 15); this.LeftHandWeight.func_78789_a(-2.0F, -1.5F, -1.0F, 6, 3, 1); this.LeftHandWeight.func_78793_a(2.0F, 16.5F, -2.0F); this.LeftHandWeight.func_78787_b(128, 64); this.LeftHandWeight.field_78809_i = true; setRotation(this.LeftHandWeight, 0.0F, 0.0F, 1.308997F); this.LeftHandWeight.field_78809_i = false; this.WeightnMachine = new ModelRenderer(this, 0, 22); this.WeightnMachine.func_78789_a(2.0F, -1.966667F, -2.0F, 2, 3, 4); this.WeightnMachine.func_78793_a(2.0F, 16.5F, 0.0F); this.WeightnMachine.func_78787_b(128, 64); this.WeightnMachine.field_78809_i = true; setRotation(this.WeightnMachine, 0.0F, 0.0F, 1.308997F); this.WeightnMachine.field_78809_i = false; this.PoleLights = new ModelRenderer(this, 0, 3); this.PoleLights.func_78789_a(-26.0F, 1.0F, 0.0F, 20, 1, 0); this.PoleLights.func_78793_a(2.0F, 16.5F, 0.0F); this.PoleLights.func_78787_b(128, 64); this.PoleLights.field_78809_i = true; setRotation(this.PoleLights, 0.0F, 0.0F, 1.308997F); this.PoleLights.field_78809_i = false; this.LeftHandle = new ModelRenderer(this, 8, 19); this.LeftHandle.func_78789_a(-6.0F, -1.9F, 1.9F, 5, 2, 1); this.LeftHandle.func_78793_a(2.0F, 16.5F, 0.0F); this.LeftHandle.func_78787_b(128, 64); this.LeftHandle.field_78809_i = true; setRotation(this.LeftHandle, 0.0F, 0.0F, 0.6457718F); this.LeftHandle.field_78809_i = false; this.Pole2 = new ModelRenderer(this, 0, 0); this.Pole2.func_78789_a(-26.0F, 2.0F, -0.5F, 20, 2, 1); this.Pole2.func_78793_a(2.0F, 16.5F, 0.0F); this.Pole2.func_78787_b(128, 64); this.Pole2.field_78809_i = true; setRotation(this.Pole2, 0.0F, 0.0F, 1.308997F); this.Pole2.field_78809_i = false; this.PoleConnector = new ModelRenderer(this, 12, 22); this.PoleConnector.func_78789_a(-6.0F, 2.1F, -3.0F, 2, 2, 6); this.PoleConnector.func_78793_a(2.0F, 16.5F, 0.0F); this.PoleConnector.func_78787_b(128, 64); this.PoleConnector.field_78809_i = true; setRotation(this.PoleConnector, 0.0F, 0.0F, 1.308997F); this.PoleConnector.field_78809_i = false; this.RightHandle = new ModelRenderer(this, 8, 19); this.RightHandle.func_78789_a(-6.0F, -1.9F, -2.933333F, 5, 2, 1); this.RightHandle.func_78793_a(2.0F, 16.5F, 0.0F);
/*     */     this.RightHandle.func_78787_b(128, 64);
/*     */     this.RightHandle.field_78809_i = true;
/*     */     setRotation(this.RightHandle, 0.0F, 0.0F, 0.6457718F);
/* 140 */     this.RightHandle.field_78809_i = false; } public void setArm(float val) { this.ConnectorPole.field_78808_h = this.rotationStandard + val;
/* 141 */     this.RightHandWeight.field_78808_h = this.rotationStandard + val;
/* 142 */     this.LeftHandWeight.field_78808_h = this.rotationStandard + val;
/* 143 */     this.WeightnMachine.field_78808_h = this.rotationStandard + val;
/* 144 */     this.PoleLights.field_78808_h = this.rotationStandard + val;
/* 145 */     this.LeftHandle.field_78808_h = this.mirrorRotationStandard + val;
/* 146 */     this.Pole2.field_78808_h = this.rotationStandard + val;
/* 147 */     this.PoleConnector.field_78808_h = this.rotationStandard + val;
/* 148 */     this.RightHandle.field_78808_h = this.mirrorRotationStandard + val; } public void render(float f5) { this.Connector.func_78785_a(f5); this.ConnectorPole.func_78785_a(f5); this.Pole.func_78785_a(f5); this.RightHandWeight.func_78785_a(f5); this.LeftHandWeight.func_78785_a(f5); this.WeightnMachine.func_78785_a(f5); this.PoleLights.func_78785_a(f5);
/*     */     this.LeftHandle.func_78785_a(f5);
/*     */     this.Pole2.func_78785_a(f5);
/*     */     this.PoleConnector.func_78785_a(f5);
/*     */     this.RightHandle.func_78785_a(f5); }
/* 153 */   private void setRotation(ModelRenderer model, float x, float y, float z) { model.field_78795_f = x;
/* 154 */     model.field_78796_g = y;
/* 155 */     model.field_78808_h = z; }
/*     */ 
/*     */ 
/*     */   
/*     */   public void armMovement(float diff) {
/* 160 */     this.ConnectorPole.field_78795_f += diff;
/* 161 */     this.RightHandWeight.field_78795_f += diff;
/* 162 */     this.LeftHandWeight.field_78795_f += diff;
/* 163 */     this.WeightnMachine.field_78795_f += diff;
/* 164 */     this.PoleLights.field_78795_f += diff;
/* 165 */     this.LeftHandle.field_78795_f += diff;
/* 166 */     this.Pole2.field_78795_f += diff;
/* 167 */     this.PoleConnector.field_78795_f += diff;
/* 168 */     this.RightHandle.field_78795_f += diff;
/*     */   }
/*     */ 
/*     */   
/*     */   public void func_78087_a(float f, float f1, float f2, float f3, float f4, float f5, Entity entity) {
/* 173 */     super.func_78087_a(f, f1, f2, f3, f4, f5, entity);
/*     */   }
/*     */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\RRArmS.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */