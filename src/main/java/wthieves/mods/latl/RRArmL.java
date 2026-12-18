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

public class RRArmL
extends ModelBase {
    ModelRenderer Connector;
    ModelRenderer ConnectorPole;
    ModelRenderer Pole;
    ModelRenderer RightHandWeight;
    ModelRenderer LeftHandWeight;
    ModelRenderer WeightnMachine;
    ModelRenderer PoleLights;
    ModelRenderer LeftHandle;
    ModelRenderer Pole2;
    ModelRenderer PoleConnector;
    ModelRenderer RightHandle;
    ModelRenderer PoleLights2;
    public float rotationStandard = 1.308997f;
    public float mirrorRotationStandard = 0.6457718f;

    public RRArmL() {
        this.textureWidth = 128;
        this.textureHeight = 64;
        this.Connector = new ModelRenderer((ModelBase)this, 8, 9);
        this.Connector.addBox(-1.0f, 0.0f, -1.0f, 2, 4, 2);
        this.Connector.setRotationPoint(2.0f, 14.0f, 0.0f);
        this.Connector.setTextureSize(128, 64);
        this.Connector.mirror = true;
        this.setRotation(this.Connector, 0.0f, 0.0f, 0.0f);
        this.ConnectorPole = new ModelRenderer((ModelBase)this, 8, 4);
        this.ConnectorPole.addBox(-1.0f, 0.0f, -2.0f, 1, 1, 4);
        this.ConnectorPole.setRotationPoint(2.5f, 16.0f, 0.0f);
        this.ConnectorPole.setTextureSize(128, 64);
        this.ConnectorPole.mirror = true;
        this.setRotation(this.ConnectorPole, 0.0f, 0.0f, 0.0f);
        this.Pole = new ModelRenderer((ModelBase)this, 0, 4);
        this.Pole.addBox(-1.0f, 0.0f, -1.0f, 2, 16, 2);
        this.Pole.setRotationPoint(0.0f, 8.0f, -0.2f);
        this.Pole.setTextureSize(128, 64);
        this.Pole.mirror = true;
        this.setRotation(this.Pole, 0.0f, 0.0f, 0.0f);
        this.RightHandWeight = new ModelRenderer((ModelBase)this, 8, 15);
        this.RightHandWeight.addBox(-2.0f, -1.5f, 0.0f, 6, 3, 1);
        this.RightHandWeight.setRotationPoint(2.0f, 16.5f, 2.0f);
        this.RightHandWeight.setTextureSize(128, 64);
        this.RightHandWeight.mirror = true;
        this.setRotation(this.RightHandWeight, 0.0f, 0.0f, 1.308997f);
        this.RightHandWeight.mirror = false;
        this.LeftHandWeight = new ModelRenderer((ModelBase)this, 8, 15);
        this.LeftHandWeight.addBox(-2.0f, -1.5f, -1.0f, 6, 3, 1);
        this.LeftHandWeight.setRotationPoint(2.0f, 16.5f, -2.0f);
        this.LeftHandWeight.setTextureSize(128, 64);
        this.LeftHandWeight.mirror = true;
        this.setRotation(this.LeftHandWeight, 0.0f, 0.0f, 1.308997f);
        this.LeftHandWeight.mirror = false;
        this.WeightnMachine = new ModelRenderer((ModelBase)this, 0, 22);
        this.WeightnMachine.addBox(2.0f, -1.966667f, -2.0f, 2, 3, 4);
        this.WeightnMachine.setRotationPoint(2.0f, 16.5f, 0.0f);
        this.WeightnMachine.setTextureSize(128, 64);
        this.WeightnMachine.mirror = true;
        this.setRotation(this.WeightnMachine, 0.0f, 0.0f, 1.308997f);
        this.WeightnMachine.mirror = false;
        this.PoleLights = new ModelRenderer((ModelBase)this, 0, 3);
        this.PoleLights.addBox(-50.0f, 1.0f, 0.0f, 20, 1, 0);
        this.PoleLights.setRotationPoint(2.0f, 16.5f, 0.0f);
        this.PoleLights.setTextureSize(128, 64);
        this.PoleLights.mirror = true;
        this.setRotation(this.PoleLights, 0.0f, 0.0f, 1.308997f);
        this.PoleLights.mirror = false;
        this.LeftHandle = new ModelRenderer((ModelBase)this, 8, 19);
        this.LeftHandle.addBox(-6.0f, -1.9f, 1.9f, 5, 2, 1);
        this.LeftHandle.setRotationPoint(2.0f, 16.5f, 0.0f);
        this.LeftHandle.setTextureSize(128, 64);
        this.LeftHandle.mirror = true;
        this.setRotation(this.LeftHandle, 0.0f, 0.0f, 0.6457718f);
        this.LeftHandle.mirror = false;
        this.Pole2 = new ModelRenderer((ModelBase)this, 0, 0);
        this.Pole2.addBox(-50.0f, 2.0f, -0.5f, 44, 2, 1);
        this.Pole2.setRotationPoint(2.0f, 16.5f, 0.0f);
        this.Pole2.setTextureSize(128, 64);
        this.Pole2.mirror = true;
        this.setRotation(this.Pole2, 0.0f, 0.0f, 1.308997f);
        this.PoleConnector = new ModelRenderer((ModelBase)this, 12, 22);
        this.PoleConnector.addBox(-6.0f, 2.1f, -3.0f, 2, 2, 6);
        this.PoleConnector.setRotationPoint(2.0f, 16.5f, 0.0f);
        this.PoleConnector.setTextureSize(128, 64);
        this.PoleConnector.mirror = true;
        this.setRotation(this.PoleConnector, 0.0f, 0.0f, 1.308997f);
        this.PoleConnector.mirror = false;
        this.RightHandle = new ModelRenderer((ModelBase)this, 8, 19);
        this.RightHandle.addBox(-6.0f, -1.9f, -2.933333f, 5, 2, 1);
        this.RightHandle.setRotationPoint(2.0f, 16.5f, 0.0f);
        this.RightHandle.setTextureSize(128, 64);
        this.RightHandle.mirror = true;
        this.setRotation(this.RightHandle, 0.0f, 0.0f, 0.6457718f);
        this.RightHandle.mirror = false;
        this.PoleLights2 = new ModelRenderer((ModelBase)this, 18, 4);
        this.PoleLights2.addBox(-28.0f, 1.0f, 0.0f, 20, 1, 0);
        this.PoleLights2.setRotationPoint(2.0f, 16.5f, 0.0f);
        this.PoleLights2.setTextureSize(128, 64);
        this.PoleLights2.mirror = true;
        this.setRotation(this.PoleLights2, 0.0f, 0.0f, 1.308997f);
        this.PoleLights2.mirror = false;
    }

    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        super.render(entity, f, f1, f2, f3, f4, f5);
        this.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
        this.Connector.render(f5);
        this.ConnectorPole.render(f5);
        this.Pole.render(f5);
        this.RightHandWeight.render(f5);
        this.LeftHandWeight.render(f5);
        this.WeightnMachine.render(f5);
        this.PoleLights.render(f5);
        this.LeftHandle.render(f5);
        this.Pole2.render(f5);
        this.PoleConnector.render(f5);
        this.RightHandle.render(f5);
        this.PoleLights2.render(f5);
    }

    public void render(float f5) {
        this.Connector.render(f5);
        this.ConnectorPole.render(f5);
        this.Pole.render(f5);
        this.RightHandWeight.render(f5);
        this.LeftHandWeight.render(f5);
        this.WeightnMachine.render(f5);
        this.PoleLights.render(f5);
        this.LeftHandle.render(f5);
        this.Pole2.render(f5);
        this.PoleConnector.render(f5);
        this.RightHandle.render(f5);
        this.PoleLights2.render(f5);
    }

    public void setArm(float val) {
        this.ConnectorPole.rotateAngleZ = this.rotationStandard + val;
        this.RightHandWeight.rotateAngleZ = this.rotationStandard + val;
        this.LeftHandWeight.rotateAngleZ = this.rotationStandard + val;
        this.WeightnMachine.rotateAngleZ = this.rotationStandard + val;
        this.PoleLights.rotateAngleZ = this.rotationStandard + val;
        this.LeftHandle.rotateAngleZ = this.mirrorRotationStandard + val;
        this.Pole2.rotateAngleZ = this.rotationStandard + val;
        this.PoleConnector.rotateAngleZ = this.rotationStandard + val;
        this.RightHandle.rotateAngleZ = this.mirrorRotationStandard + val;
        this.PoleLights2.rotateAngleZ = this.rotationStandard + val;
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

