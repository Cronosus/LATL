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

public class LATLModelBlockLamppost
extends ModelBase {
    ModelRenderer PoleP1;
    ModelRenderer PoleP2;
    ModelRenderer PoleP3;
    ModelRenderer PoleP4;
    ModelRenderer PoleP6;
    ModelRenderer PoleP7;
    ModelRenderer PoleP8;
    ModelRenderer PoleP9;
    ModelRenderer Lamp;
    ModelRenderer PoleP5;
    ModelRenderer PoleP101;
    ModelRenderer PoleP102;
    ModelRenderer PoleP103;
    ModelRenderer PoleP104;
    ModelRenderer PoleP105;

    public LATLModelBlockLamppost() {
        this.textureWidth = 64;
        this.textureHeight = 64;
        this.PoleP1 = new ModelRenderer((ModelBase)this, 0, 0);
        this.PoleP1.addBox(-2.0f, 0.0f, -1.0f, 3, 28, 3);
        this.PoleP1.setRotationPoint(0.5f, 24.0f, -0.5f);
        this.PoleP1.setTextureSize(256, 256);
        this.PoleP1.mirror = true;
        this.setRotation(this.PoleP1, 0.0f, 0.0f, 0.0f);
        this.PoleP2 = new ModelRenderer((ModelBase)this, 12, 0);
        this.PoleP2.addBox(-1.0f, 0.0f, -1.0f, 2, 18, 2);
        this.PoleP2.setRotationPoint(0.0f, 52.0f, 0.0f);
        this.PoleP2.setTextureSize(256, 256);
        this.PoleP2.mirror = true;
        this.setRotation(this.PoleP2, 0.0f, 0.0f, 0.0f);
        this.PoleP3 = new ModelRenderer((ModelBase)this, 20, 0);
        this.PoleP3.addBox(-1.0f, -4.0f, -1.0f, 2, 4, 2);
        this.PoleP3.setRotationPoint(0.0f, 69.7f, 0.0f);
        this.PoleP3.setTextureSize(256, 256);
        this.PoleP3.mirror = true;
        this.setRotation(this.PoleP3, 0.0f, 0.0f, 2.879793f);
        this.PoleP4 = new ModelRenderer((ModelBase)this, 20, 0);
        this.PoleP4.addBox(-1.0f, -4.0f, -1.0f, 2, 4, 2);
        this.PoleP4.setRotationPoint(1.0f, 73.2f, 0.0f);
        this.PoleP4.setTextureSize(256, 256);
        this.PoleP4.mirror = true;
        this.setRotation(this.PoleP4, 0.0f, 0.0f, 2.617994f);
        this.PoleP6 = new ModelRenderer((ModelBase)this, 20, 0);
        this.PoleP6.addBox(-1.0f, -4.0f, -1.0f, 2, 4, 2);
        this.PoleP6.setRotationPoint(5.5f, 79.0f, 0.0f);
        this.PoleP6.setTextureSize(256, 256);
        this.PoleP6.mirror = true;
        this.setRotation(this.PoleP6, 0.0f, 0.0f, 2.094395f);
        this.PoleP7 = new ModelRenderer((ModelBase)this, 20, 0);
        this.PoleP7.addBox(-1.0f, -4.0f, -1.0f, 2, 4, 2);
        this.PoleP7.setRotationPoint(8.7f, 80.9f, 0.0f);
        this.PoleP7.setTextureSize(256, 256);
        this.PoleP7.mirror = true;
        this.setRotation(this.PoleP7, 0.0f, 0.0f, 1.832596f);
        this.PoleP8 = new ModelRenderer((ModelBase)this, 20, 6);
        this.PoleP8.addBox(-1.0f, -4.0f, -1.0f, 2, 7, 2);
        this.PoleP8.setRotationPoint(15.3f, 81.9f, 0.0f);
        this.PoleP8.setTextureSize(256, 256);
        this.PoleP8.mirror = true;
        this.setRotation(this.PoleP8, 0.0f, 0.0f, 1.570796f);
        this.PoleP9 = new ModelRenderer((ModelBase)this, 12, 20);
        this.PoleP9.addBox(-1.0f, -4.0f, -1.0f, 1, 6, 4);
        this.PoleP9.setRotationPoint(21.3f, 82.9f, -1.0f);
        this.PoleP9.setTextureSize(256, 256);
        this.PoleP9.mirror = true;
        this.setRotation(this.PoleP9, 0.0f, 0.0f, 1.570796f);
        this.Lamp = new ModelRenderer((ModelBase)this, 20, 15);
        this.Lamp.addBox(-1.0f, -4.0f, -1.0f, 1, 4, 1);
        this.Lamp.setRotationPoint(20.3f, 81.4f, 0.5f);
        this.Lamp.setTextureSize(256, 256);
        this.Lamp.mirror = true;
        this.setRotation(this.Lamp, 0.0f, 0.0f, 1.570796f);
        this.PoleP5 = new ModelRenderer((ModelBase)this, 20, 0);
        this.PoleP5.addBox(-1.0f, -4.0f, -1.0f, 2, 4, 2);
        this.PoleP5.setRotationPoint(2.9f, 76.4f, 0.0f);
        this.PoleP5.setTextureSize(256, 256);
        this.PoleP5.mirror = true;
        this.setRotation(this.PoleP5, 0.0f, 0.0f, 2.356194f);
        this.PoleP101 = new ModelRenderer((ModelBase)this, 22, 20);
        this.PoleP101.addBox(-1.0f, -4.0f, -1.0f, 1, 2, 4);
        this.PoleP101.setRotationPoint(20.3f, 83.9f, -1.0f);
        this.PoleP101.setTextureSize(256, 256);
        this.PoleP101.mirror = true;
        this.setRotation(this.PoleP101, 0.0f, 0.0f, 0.0f);
        this.PoleP102 = new ModelRenderer((ModelBase)this, 22, 20);
        this.PoleP102.addBox(-1.0f, -4.0f, -1.0f, 1, 2, 4);
        this.PoleP102.setRotationPoint(25.3f, 83.9f, -1.0f);
        this.PoleP102.setTextureSize(256, 256);
        this.PoleP102.mirror = true;
        this.setRotation(this.PoleP102, 0.0f, 0.0f, 0.0f);
        this.PoleP103 = new ModelRenderer((ModelBase)this, 0, 20);
        this.PoleP103.addBox(-1.0f, -4.0f, -1.0f, 4, 2, 1);
        this.PoleP103.setRotationPoint(21.3f, 83.9f, 2.0f);
        this.PoleP103.setTextureSize(256, 256);
        this.PoleP103.mirror = true;
        this.setRotation(this.PoleP103, 0.0f, 0.0f, 0.0f);
        this.PoleP104 = new ModelRenderer((ModelBase)this, 0, 20);
        this.PoleP104.addBox(-1.0f, -4.0f, -1.0f, 4, 2, 1);
        this.PoleP104.setRotationPoint(21.3f, 83.9f, -1.0f);
        this.PoleP104.setTextureSize(256, 256);
        this.PoleP104.mirror = true;
        this.setRotation(this.PoleP104, 0.0f, 0.0f, 0.0f);
        this.PoleP105 = new ModelRenderer((ModelBase)this, 10, 30);
        this.PoleP105.addBox(-1.0f, -4.0f, -1.0f, 4, 0, 2);
        this.PoleP105.setRotationPoint(21.3f, 83.9f, 0.0f);
        this.PoleP105.setTextureSize(256, 256);
        this.PoleP105.mirror = true;
        this.setRotation(this.PoleP105, 0.0f, 0.0f, 0.0f);
    }

    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        super.render(entity, f, f1, f2, f3, f4, f5);
        this.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
        this.PoleP1.render(f5);
        this.PoleP2.render(f5);
        this.PoleP3.render(f5);
        this.PoleP4.render(f5);
        this.PoleP6.render(f5);
        this.PoleP7.render(f5);
        this.PoleP8.render(f5);
        this.PoleP9.render(f5);
        this.Lamp.render(f5);
        this.PoleP5.render(f5);
        this.PoleP101.render(f5);
        this.PoleP102.render(f5);
        this.PoleP103.render(f5);
        this.PoleP104.render(f5);
        this.PoleP105.render(f5);
    }

    public void renderModel(float f1) {
        this.PoleP1.render(f1);
        this.PoleP2.render(f1);
        this.PoleP3.render(f1);
        this.PoleP4.render(f1);
        this.PoleP5.render(f1);
        this.PoleP6.render(f1);
        this.PoleP7.render(f1);
        this.PoleP8.render(f1);
        this.PoleP9.render(f1);
        this.PoleP101.render(f1);
        this.PoleP102.render(f1);
        this.PoleP103.render(f1);
        this.PoleP104.render(f1);
        this.Lamp.render(f1);
        this.PoleP105.render(f1);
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

