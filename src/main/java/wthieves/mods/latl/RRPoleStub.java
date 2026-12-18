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

public class RRPoleStub
extends ModelBase {
    ModelRenderer Foot1;
    ModelRenderer Foot2;
    ModelRenderer Foot3;
    ModelRenderer Foot4;
    ModelRenderer Foot5;

    public RRPoleStub() {
        this.textureWidth = 64;
        this.textureHeight = 64;
        this.Foot1 = new ModelRenderer((ModelBase)this, 26, 1);
        this.Foot1.addBox(-5.0f, 0.0f, -4.0f, 10, 1, 8);
        this.Foot1.setRotationPoint(0.0f, 23.0f, 0.0f);
        this.Foot1.setTextureSize(64, 64);
        this.Foot1.mirror = true;
        this.setRotation(this.Foot1, 0.0f, 0.0f, 0.0f);
        this.Foot2 = new ModelRenderer((ModelBase)this, 0, 0);
        this.Foot2.addBox(-4.0f, 0.0f, -5.0f, 8, 1, 10);
        this.Foot2.setRotationPoint(0.0f, 23.0f, 0.0f);
        this.Foot2.setTextureSize(64, 64);
        this.Foot2.mirror = true;
        this.setRotation(this.Foot2, 0.0f, 0.0f, 0.0f);
        this.Foot3 = new ModelRenderer((ModelBase)this, 0, 21);
        this.Foot3.addBox(-3.5f, 0.0f, -3.5f, 7, 4, 7);
        this.Foot3.setRotationPoint(0.0f, 19.0f, 0.0f);
        this.Foot3.setTextureSize(64, 64);
        this.Foot3.mirror = true;
        this.setRotation(this.Foot3, 0.0f, 0.0f, 0.0f);
        this.Foot4 = new ModelRenderer((ModelBase)this, 0, 11);
        this.Foot4.addBox(-2.5f, 0.0f, -2.5f, 5, 5, 5);
        this.Foot4.setRotationPoint(0.0f, 14.0f, 0.0f);
        this.Foot4.setTextureSize(64, 64);
        this.Foot4.mirror = true;
        this.setRotation(this.Foot4, 0.0f, 0.0f, 0.0f);
        this.Foot5 = new ModelRenderer((ModelBase)this, 20, 11);
        this.Foot5.addBox(-1.0f, -6.0f, -1.0f, 2, 6, 2);
        this.Foot5.setRotationPoint(0.0f, 14.0f, 0.0f);
        this.Foot5.setTextureSize(64, 64);
        this.Foot5.mirror = true;
        this.setRotation(this.Foot5, 0.0f, 0.0f, 0.0f);
    }

    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        super.render(entity, f, f1, f2, f3, f4, f5);
        this.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
        this.Foot1.render(f5);
        this.Foot2.render(f5);
        this.Foot3.render(f5);
        this.Foot4.render(f5);
        this.Foot5.render(f5);
    }

    public void render(float f5) {
        this.Foot1.render(f5);
        this.Foot2.render(f5);
        this.Foot3.render(f5);
        this.Foot4.render(f5);
        this.Foot5.render(f5);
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

