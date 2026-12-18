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

public class LATLModelBlockPoleKnick
extends ModelBase {
    ModelRenderer Shape1;
    ModelRenderer PoleExtension;
    ModelRenderer PoleExtension2;

    public LATLModelBlockPoleKnick() {
        this.textureWidth = 64;
        this.textureHeight = 32;
        this.Shape1 = new ModelRenderer((ModelBase)this, 0, 0);
        this.Shape1.addBox(-1.0f, 0.0f, -1.0f, 2, 16, 2);
        this.Shape1.setRotationPoint(0.0f, 24.0f, 0.0f);
        this.Shape1.setTextureSize(64, 32);
        this.Shape1.mirror = true;
        this.setRotation(this.Shape1, 0.0f, 0.0f, 0.0f);
        this.PoleExtension = new ModelRenderer((ModelBase)this, 0, 0);
        this.PoleExtension.addBox(-1.0f, 0.0f, -1.0f, 23, 2, 2);
        this.PoleExtension.setRotationPoint(-23.0f, 38.0f, 0.0f);
        this.PoleExtension.setTextureSize(64, 32);
        this.PoleExtension.mirror = true;
        this.setRotation(this.PoleExtension, 0.0f, 0.0f, 0.0f);
        this.PoleExtension2 = new ModelRenderer((ModelBase)this, 0, 0);
        this.PoleExtension2.addBox(-1.0f, 0.0f, -1.0f, 27, 2, 2);
        this.PoleExtension2.setRotationPoint(-23.0f, 37.5f, 0.0f);
        this.PoleExtension2.setTextureSize(64, 32);
        this.PoleExtension2.mirror = true;
        this.setRotation(this.PoleExtension2, 0.0f, 0.0f, -0.5235988f);
    }

    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        super.render(entity, f, f1, f2, f3, f4, f5);
        this.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
        this.Shape1.render(f5);
        this.PoleExtension.render(f5);
        this.PoleExtension2.render(f5);
    }

    public void renderModel(float f1) {
        this.Shape1.render(f1);
        this.PoleExtension.render(f1);
        this.PoleExtension2.render(f1);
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

