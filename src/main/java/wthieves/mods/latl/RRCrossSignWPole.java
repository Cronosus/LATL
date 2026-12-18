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

public class RRCrossSignWPole
extends ModelBase {
    ModelRenderer Railroad;
    ModelRenderer Crossing;
    ModelRenderer Pole;

    public RRCrossSignWPole() {
        this.textureWidth = 128;
        this.textureHeight = 64;
        this.Railroad = new ModelRenderer((ModelBase)this, 0, 0);
        this.Railroad.addBox(-19.5f, -3.5f, 0.0f, 39, 7, 1);
        this.Railroad.setRotationPoint(0.0f, 9.0f, -4.0f);
        this.Railroad.setTextureSize(128, 64);
        this.Railroad.mirror = true;
        this.setRotation(this.Railroad, 0.0f, 0.0f, -0.6981317f);
        this.Crossing = new ModelRenderer((ModelBase)this, 0, 8);
        this.Crossing.addBox(-19.5f, -3.5f, 0.0f, 39, 7, 1);
        this.Crossing.setRotationPoint(0.0f, 9.0f, -3.0f);
        this.Crossing.setTextureSize(128, 64);
        this.Crossing.mirror = true;
        this.setRotation(this.Crossing, 0.0f, 0.0f, 0.6981317f);
        this.Pole = new ModelRenderer((ModelBase)this, 2, 17);
        this.Pole.addBox(0.0f, 0.0f, 0.0f, 4, 32, 4);
        this.Pole.setRotationPoint(-2.0f, -8.0f, -2.0f);
        this.Pole.setTextureSize(128, 64);
        this.Pole.mirror = true;
        this.setRotation(this.Pole, 0.0f, 0.0f, 0.0f);
    }

    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        super.render(entity, f, f1, f2, f3, f4, f5);
        this.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
        this.Railroad.render(f5);
        this.Crossing.render(f5);
        this.Pole.render(f5);
    }

    public void render(float f5) {
        this.Railroad.render(f5);
        this.Crossing.render(f5);
        this.Pole.render(f5);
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

