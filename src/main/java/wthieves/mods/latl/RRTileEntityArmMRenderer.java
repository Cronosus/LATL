/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package wthieves.mods.latl;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;
import wthieves.mods.latl.RRArmM;
import wthieves.mods.latl.RRTileEntityArmM;

public class RRTileEntityArmMRenderer
extends TileEntitySpecialRenderer {
    static int j;
    private ResourceLocation Texture = new ResourceLocation("latl:textures/models/RRArm.png");
    private ResourceLocation Texture2 = new ResourceLocation("latl:textures/models/RRArmOn1.png");
    private ResourceLocation Texture3 = new ResourceLocation("latl:textures/models/RRArmOn2.png");
    private boolean onoff = false;
    private int counter = 0;
    private RRArmM aModel = new RRArmM();

    public void renderAModelAt(RRTileEntityArmM tileentity, double d, double d1, double d2, float f) {
        int i;
        ++this.counter;
        if (tileentity.getWorldObj() == null) {
            i = 0;
        } else {
            Block block = tileentity.getBlockType();
            i = tileentity.getBlockMetadata();
            if (block != null && i == 0) {
                i = tileentity.getBlockMetadata();
            }
        }
        GL11.glPushMatrix();
        GL11.glTranslatef((float)((float)d + 0.5f), (float)((float)d1 - 1.5f), (float)((float)d2 + 0.5f));
        int j = 0;
        if (i == 2) {
            j = -90;
        }
        if (i == 3) {
            j = 180;
        }
        if (i == 0) {
            j = 90;
        }
        if (i == 1) {
            j = 0;
        }
        GL11.glRotatef((float)j, (float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glRotatef((float)180.0f, (float)0.0f, (float)0.0f, (float)1.0f);
        GL11.glTranslatef((float)0.0f, (float)-3.0f, (float)0.014f);
        if (this.counter >= 30) {
            this.counter = 0;
            boolean bl = this.onoff = !this.onoff;
        }
        if (tileentity.down && tileentity.rotatio <= 335) {
            ++tileentity.rotatio;
            this.aModel.setArm(-0.004f * (float)tileentity.rotatio);
            this.bindTexture(this.onoff ? this.Texture2 : this.Texture3);
            tileentity.getWorldObj().playSoundEffect((double)tileentity.xCoord, (double)tileentity.yCoord, (double)tileentity.zCoord, "latl:rrding", 1.0f, 1.0f);
        } else if (!tileentity.down && tileentity.rotatio >= 0) {
            --tileentity.rotatio;
            this.aModel.setArm(-1.34f + 0.004f * (float)(335 - tileentity.rotatio));
            this.bindTexture(this.onoff ? this.Texture2 : this.Texture3);
            tileentity.getWorldObj().playSoundEffect((double)tileentity.xCoord, (double)tileentity.yCoord, (double)tileentity.zCoord, "latl:rrding", 1.0f, 1.0f);
        } else if (tileentity.down) {
            this.aModel.setArm(-1.34f);
            this.bindTexture(this.onoff ? this.Texture2 : this.Texture3);
            tileentity.getWorldObj().playSoundEffect((double)tileentity.xCoord, (double)tileentity.yCoord, (double)tileentity.zCoord, "latl:rrding", 1.0f, 1.0f);
        } else {
            this.aModel.setArm(0.0f);
            this.bindTexture(this.Texture);
        }
        GL11.glPushMatrix();
        this.aModel.render(0.0625f);
        GL11.glPopMatrix();
        GL11.glPopMatrix();
    }

    public void renderTileEntityAt(TileEntity tileentity, double d, double d1, double d2, float f) {
        this.renderAModelAt((RRTileEntityArmM)tileentity, d, d1, d2, f);
    }
}

