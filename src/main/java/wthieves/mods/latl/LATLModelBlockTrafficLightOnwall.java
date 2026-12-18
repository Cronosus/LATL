/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.entity.Entity
 */
package wthieves.mods.latl;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class LATLModelBlockTrafficLightOnwall
extends ModelBase {
    ModelRenderer PoleHookRing;
    ModelRenderer BackPlate2;
    ModelRenderer Pole;
    ModelRenderer BackPlate;
    ModelRenderer BackPlate3;
    ModelRenderer Cap2pt1;
    ModelRenderer Cap2pt2;
    ModelRenderer Cap2pt3;
    ModelRenderer Cap1pt1;
    ModelRenderer Cap1pt2;
    ModelRenderer Cap1pt3;
    ModelRenderer Cap3pt2;
    ModelRenderer Cap3pt1;
    ModelRenderer Cap3pt3;

    public LATLModelBlockTrafficLightOnwall() {
        this.textureWidth = 64;
        this.textureHeight = 32;
        this.PoleHookRing = new ModelRenderer((ModelBase)this, 26, 11);
        this.PoleHookRing.addBox(-2.0f, -2.0f, -2.0f, 4, 4, 4);
        this.PoleHookRing.setRotationPoint(0.0f, 39.0f, 17.0f);
        this.PoleHookRing.setTextureSize(64, 32);
        this.PoleHookRing.mirror = true;
        this.setRotation(this.PoleHookRing, 0.0f, 0.0f, 0.0f);
        this.BackPlate2 = new ModelRenderer((ModelBase)this, 0, 0);
        this.BackPlate2.addBox(-3.0f, -1.0f, -1.0f, 4, 11, 2);
        this.BackPlate2.setRotationPoint(1.0f, 35.0f, 8.0f);
        this.BackPlate2.setTextureSize(64, 32);
        this.BackPlate2.mirror = true;
        this.setRotation(this.BackPlate2, 0.0f, 0.0f, 0.0f);
        this.Pole = new ModelRenderer((ModelBase)this, 12, 15);
        this.Pole.addBox(-1.0f, -1.0f, 0.0f, 2, 2, 5);
        this.Pole.setRotationPoint(0.0f, 39.0f, 10.0f);
        this.Pole.setTextureSize(64, 32);
        this.Pole.mirror = true;
        this.setRotation(this.Pole, 0.0f, 0.0f, 0.0f);
        this.BackPlate = new ModelRenderer((ModelBase)this, 0, 13);
        this.BackPlate.addBox(-3.0f, -1.0f, -1.0f, 4, 9, 1);
        this.BackPlate.setRotationPoint(1.0f, 36.0f, 10.0f);
        this.BackPlate.setTextureSize(64, 32);
        this.BackPlate.mirror = true;
        this.setRotation(this.BackPlate, 0.0f, 0.0f, 0.0f);
        this.BackPlate3 = new ModelRenderer((ModelBase)this, 12, 0);
        this.BackPlate3.addBox(-3.0f, -1.0f, -1.0f, 6, 9, 2);
        this.BackPlate3.setRotationPoint(0.0f, 36.0f, 8.0f);
        this.BackPlate3.setTextureSize(64, 32);
        this.BackPlate3.mirror = true;
        this.setRotation(this.BackPlate3, 0.0f, 0.0f, 0.0f);
        this.Cap2pt1 = new ModelRenderer((ModelBase)this, 12, 11);
        this.Cap2pt1.addBox(-1.0f, -1.0f, -1.0f, 2, 1, 1);
        this.Cap2pt1.setRotationPoint(0.0f, 41.0f, 7.0f);
        this.Cap2pt1.setTextureSize(64, 32);
        this.Cap2pt1.mirror = true;
        this.setRotation(this.Cap2pt1, 0.0f, 0.0f, 0.0f);
        this.Cap2pt2 = new ModelRenderer((ModelBase)this, 12, 13);
        this.Cap2pt2.addBox(-1.0f, -1.0f, -1.0f, 1, 1, 1);
        this.Cap2pt2.setRotationPoint(2.0f, 40.0f, 7.0f);
        this.Cap2pt2.setTextureSize(64, 32);
        this.Cap2pt2.mirror = true;
        this.setRotation(this.Cap2pt2, 0.0f, 0.0f, 0.0f);
        this.Cap2pt3 = new ModelRenderer((ModelBase)this, 12, 13);
        this.Cap2pt3.addBox(-1.0f, -1.0f, -1.0f, 1, 1, 1);
        this.Cap2pt3.setRotationPoint(-1.0f, 40.0f, 7.0f);
        this.Cap2pt3.setTextureSize(64, 32);
        this.Cap2pt3.mirror = true;
        this.setRotation(this.Cap2pt3, 0.0f, 0.0f, 0.0f);
        this.Cap1pt1 = new ModelRenderer((ModelBase)this, 12, 11);
        this.Cap1pt1.addBox(-1.0f, -1.0f, -1.0f, 2, 1, 1);
        this.Cap1pt1.setRotationPoint(0.0f, 38.0f, 7.0f);
        this.Cap1pt1.setTextureSize(64, 32);
        this.Cap1pt1.mirror = true;
        this.setRotation(this.Cap1pt1, 0.0f, 0.0f, 0.0f);
        this.Cap1pt2 = new ModelRenderer((ModelBase)this, 12, 13);
        this.Cap1pt2.addBox(-1.0f, -1.0f, -1.0f, 1, 1, 1);
        this.Cap1pt2.setRotationPoint(2.0f, 37.0f, 7.0f);
        this.Cap1pt2.setTextureSize(64, 32);
        this.Cap1pt2.mirror = true;
        this.setRotation(this.Cap1pt2, 0.0f, 0.0f, 0.0f);
        this.Cap1pt3 = new ModelRenderer((ModelBase)this, 12, 13);
        this.Cap1pt3.addBox(-1.0f, -1.0f, -1.0f, 1, 1, 1);
        this.Cap1pt3.setRotationPoint(-1.0f, 37.0f, 7.0f);
        this.Cap1pt3.setTextureSize(64, 32);
        this.Cap1pt3.mirror = true;
        this.setRotation(this.Cap1pt3, 0.0f, 0.0f, 0.0f);
        this.Cap3pt2 = new ModelRenderer((ModelBase)this, 12, 13);
        this.Cap3pt2.addBox(-1.0f, -1.0f, -1.0f, 1, 1, 1);
        this.Cap3pt2.setRotationPoint(2.0f, 43.0f, 7.0f);
        this.Cap3pt2.setTextureSize(64, 32);
        this.Cap3pt2.mirror = true;
        this.setRotation(this.Cap3pt2, 0.0f, 0.0f, 0.0f);
        this.Cap3pt1 = new ModelRenderer((ModelBase)this, 12, 11);
        this.Cap3pt1.addBox(-1.0f, -1.0f, -1.0f, 2, 1, 1);
        this.Cap3pt1.setRotationPoint(0.0f, 44.0f, 7.0f);
        this.Cap3pt1.setTextureSize(64, 32);
        this.Cap3pt1.mirror = true;
        this.setRotation(this.Cap3pt1, 0.0f, 0.0f, 0.0f);
        this.Cap3pt3 = new ModelRenderer((ModelBase)this, 12, 13);
        this.Cap3pt3.addBox(-1.0f, -1.0f, -1.0f, 1, 1, 1);
        this.Cap3pt3.setRotationPoint(-1.0f, 43.0f, 7.0f);
        this.Cap3pt3.setTextureSize(64, 32);
        this.Cap3pt3.mirror = true;
        this.setRotation(this.Cap3pt3, 0.0f, 0.0f, 0.0f);
    }

    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        super.render(entity, f, f1, f2, f3, f4, f5);
        this.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
        this.PoleHookRing.render(f5);
        this.BackPlate2.render(f5);
        this.Pole.render(f5);
        this.BackPlate.render(f5);
        this.BackPlate3.render(f5);
        this.Cap2pt1.render(f5);
        this.Cap2pt2.render(f5);
        this.Cap2pt3.render(f5);
        this.Cap1pt1.render(f5);
        this.Cap1pt2.render(f5);
        this.Cap1pt3.render(f5);
        this.Cap3pt2.render(f5);
        this.Cap3pt1.render(f5);
        this.Cap3pt3.render(f5);
    }

    public void renderModel(float f1) {
        this.BackPlate2.render(f1);
        this.BackPlate.render(f1);
        this.BackPlate3.render(f1);
        this.Cap2pt1.render(f1);
        this.Cap2pt2.render(f1);
        this.Cap2pt3.render(f1);
        this.Cap1pt1.render(f1);
        this.Cap1pt2.render(f1);
        this.Cap1pt3.render(f1);
        this.Cap3pt2.render(f1);
        this.Cap3pt1.render(f1);
        this.Cap3pt3.render(f1);
        this.Pole.render(f1);
        this.PoleHookRing.render(f1);
    }

    private void setRotation(ModelRenderer model, float x, float y, float z) {
        model.rotateAngleX = x;
        model.rotateAngleY = y;
        model.rotateAngleZ = z;
    }

    public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity entity) {
        super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
    }
}

