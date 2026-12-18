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
/*     */ public class RRArmL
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
/*     */   ModelRenderer PoleLights2;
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
/*     */     this.PoleLights2.func_78785_a(f5);
/*     */   }
/*     */   
/*     */   public RRArmL() {
/* 158 */     this.rotationStandard = 1.308997F;
/* 159 */     this.mirrorRotationStandard = 0.6457718F; this.field_78090_t = 128; this.field_78089_u = 64; this.Connector = new ModelRenderer(this, 8, 9); this.Connector.func_78789_a(-1.0F, 0.0F, -1.0F, 2, 4, 2); this.Connector.func_78793_a(2.0F, 14.0F, 0.0F); this.Connector.func_78787_b(128, 64); this.Connector.field_78809_i = true; setRotation(this.Connector, 0.0F, 0.0F, 0.0F); this.ConnectorPole = new ModelRenderer(this, 8, 4); this.ConnectorPole.func_78789_a(-1.0F, 0.0F, -2.0F, 1, 1, 4); this.ConnectorPole.func_78793_a(2.5F, 16.0F, 0.0F); this.ConnectorPole.func_78787_b(128, 64); this.ConnectorPole.field_78809_i = true; setRotation(this.ConnectorPole, 0.0F, 0.0F, 0.0F); this.Pole = new ModelRenderer(this, 0, 4); this.Pole.func_78789_a(-1.0F, 0.0F, -1.0F, 2, 16, 2); this.Pole.func_78793_a(0.0F, 8.0F, -0.2F); this.Pole.func_78787_b(128, 64); this.Pole.field_78809_i = true; setRotation(this.Pole, 0.0F, 0.0F, 0.0F); this.RightHandWeight = new ModelRenderer(this, 8, 15); this.RightHandWeight.func_78789_a(-2.0F, -1.5F, 0.0F, 6, 3, 1); this.RightHandWeight.func_78793_a(2.0F, 16.5F, 2.0F); this.RightHandWeight.func_78787_b(128, 64); this.RightHandWeight.field_78809_i = true; setRotation(this.RightHandWeight, 0.0F, 0.0F, 1.308997F); this.RightHandWeight.field_78809_i = false; this.LeftHandWeight = new ModelRenderer(this, 8, 15); this.LeftHandWeight.func_78789_a(-2.0F, -1.5F, -1.0F, 6, 3, 1); this.LeftHandWeight.func_78793_a(2.0F, 16.5F, -2.0F); this.LeftHandWeight.func_78787_b(128, 64); this.LeftHandWeight.field_78809_i = true; setRotation(this.LeftHandWeight, 0.0F, 0.0F, 1.308997F); this.LeftHandWeight.field_78809_i = false; this.WeightnMachine = new ModelRenderer(this, 0, 22); this.WeightnMachine.func_78789_a(2.0F, -1.966667F, -2.0F, 2, 3, 4); this.WeightnMachine.func_78793_a(2.0F, 16.5F, 0.0F); this.WeightnMachine.func_78787_b(128, 64); this.WeightnMachine.field_78809_i = true; setRotation(this.WeightnMachine, 0.0F, 0.0F, 1.308997F); this.WeightnMachine.field_78809_i = false; this.PoleLights = new ModelRenderer(this, 0, 3); this.PoleLights.func_78789_a(-50.0F, 1.0F, 0.0F, 20, 1, 0); this.PoleLights.func_78793_a(2.0F, 16.5F, 0.0F); this.PoleLights.func_78787_b(128, 64); this.PoleLights.field_78809_i = true; setRotation(this.PoleLights, 0.0F, 0.0F, 1.308997F); this.PoleLights.field_78809_i = false; this.LeftHandle = new ModelRenderer(this, 8, 19); this.LeftHandle.func_78789_a(-6.0F, -1.9F, 1.9F, 5, 2, 1); this.LeftHandle.func_78793_a(2.0F, 16.5F, 0.0F); this.LeftHandle.func_78787_b(128, 64); this.LeftHandle.field_78809_i = true; setRotation(this.LeftHandle, 0.0F, 0.0F, 0.6457718F); this.LeftHandle.field_78809_i = false; this.Pole2 = new ModelRenderer(this, 0, 0); this.Pole2.func_78789_a(-50.0F, 2.0F, -0.5F, 44, 2, 1); this.Pole2.func_78793_a(2.0F, 16.5F, 0.0F); this.Pole2.func_78787_b(128, 64); this.Pole2.field_78809_i = true; setRotation(this.Pole2, 0.0F, 0.0F, 1.308997F); this.PoleConnector = new ModelRenderer(this, 12, 22); this.PoleConnector.func_78789_a(-6.0F, 2.1F, -3.0F, 2, 2, 6); this.PoleConnector.func_78793_a(2.0F, 16.5F, 0.0F);
/*     */     this.PoleConnector.func_78787_b(128, 64);
/*     */     this.PoleConnector.field_78809_i = true;
/*     */     setRotation(this.PoleConnector, 0.0F, 0.0F, 1.308997F);
/*     */     this.PoleConnector.field_78809_i = false;
/*     */     this.RightHandle = new ModelRenderer(this, 8, 19);
/*     */     this.RightHandle.func_78789_a(-6.0F, -1.9F, -2.933333F, 5, 2, 1);
/*     */     this.RightHandle.func_78793_a(2.0F, 16.5F, 0.0F);
/*     */     this.RightHandle.func_78787_b(128, 64);
/*     */     this.RightHandle.field_78809_i = true;
/*     */     setRotation(this.RightHandle, 0.0F, 0.0F, 0.6457718F);
/*     */     this.RightHandle.field_78809_i = false;
/*     */     this.PoleLights2 = new ModelRenderer(this, 18, 4);
/*     */     this.PoleLights2.func_78789_a(-28.0F, 1.0F, 0.0F, 20, 1, 0);
/*     */     this.PoleLights2.func_78793_a(2.0F, 16.5F, 0.0F);
/*     */     this.PoleLights2.func_78787_b(128, 64);
/*     */     this.PoleLights2.field_78809_i = true;
/*     */     setRotation(this.PoleLights2, 0.0F, 0.0F, 1.308997F);
/* 177 */     this.PoleLights2.field_78809_i = false; } public void setArm(float val) { this.ConnectorPole.field_78808_h = this.rotationStandard + val;
/* 178 */     this.RightHandWeight.field_78808_h = this.rotationStandard + val;
/* 179 */     this.LeftHandWeight.field_78808_h = this.rotationStandard + val;
/* 180 */     this.WeightnMachine.field_78808_h = this.rotationStandard + val;
/* 181 */     this.PoleLights.field_78808_h = this.rotationStandard + val;
/* 182 */     this.LeftHandle.field_78808_h = this.mirrorRotationStandard + val;
/* 183 */     this.Pole2.field_78808_h = this.rotationStandard + val;
/* 184 */     this.PoleConnector.field_78808_h = this.rotationStandard + val;
/* 185 */     this.RightHandle.field_78808_h = this.mirrorRotationStandard + val;
/* 186 */     this.PoleLights2.field_78808_h = this.rotationStandard + val; } public void render(float f5) { this.Connector.func_78785_a(f5); this.ConnectorPole.func_78785_a(f5); this.Pole.func_78785_a(f5); this.RightHandWeight.func_78785_a(f5); this.LeftHandWeight.func_78785_a(f5); this.WeightnMachine.func_78785_a(f5); this.PoleLights.func_78785_a(f5); this.LeftHandle.func_78785_a(f5);
/*     */     this.Pole2.func_78785_a(f5);
/*     */     this.PoleConnector.func_78785_a(f5);
/*     */     this.RightHandle.func_78785_a(f5);
/*     */     this.PoleLights2.func_78785_a(f5); }
/* 191 */   private void setRotation(ModelRenderer model, float x, float y, float z) { model.field_78795_f = x;
/* 192 */     model.field_78796_g = y;
/* 193 */     model.field_78808_h = z; }
/*     */ 
/*     */ 
/*     */   
/*     */   public void func_78087_a(float f, float f1, float f2, float f3, float f4, float f5, Entity entity) {
/* 198 */     super.func_78087_a(f, f1, f2, f3, f4, f5, entity);
/*     */   }
/*     */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\RRArmL.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */