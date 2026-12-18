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
import wthieves.mods.latl.LATLModelBlockTrafficLightOnwall;
import wthieves.mods.latl.LATLTileEntityTrafficLightOnwall;

public class LATLTileEntityTrafficLightRendererOnwall
extends TileEntitySpecialRenderer {
    static int j;
    static int getModelState;
    private ResourceLocation Texture = new ResourceLocation("latl:textures/models/LampOne.png");
    private LATLModelBlockTrafficLightOnwall cModel = new LATLModelBlockTrafficLightOnwall();

    public void renderAModelAt(LATLTileEntityTrafficLightOnwall tileentity1, double d, double d1, double d2, float f) {
        int i;
        if (tileentity1.getWorldObj() == null) {
            i = 0;
        } else {
            Block block = tileentity1.getBlockType();
            i = tileentity1.getBlockMetadata();
            if (block != null && i == 0) {
                i = tileentity1.getBlockMetadata();
            }
        }
        GL11.glPushMatrix();
        GL11.glTranslatef((float)((float)d + 0.5f), (float)((float)d1 - 1.5f), (float)((float)d2 + 0.5f));
        int j = 0;
        if (i == 1) {
            j = -90;
        }
        if (i == 2) {
            j = 180;
        }
        if (i == 3) {
            j = 90;
        }
        if (i == 0) {
            j = 0;
        }
        GL11.glRotatef((float)j, (float)0.0f, (float)1.0f, (float)0.0f);
        this.bindTexture(this.Texture);
        GL11.glPushMatrix();
        this.cModel.renderModel(0.0625f);
        GL11.glPopMatrix();
        GL11.glPopMatrix();
    }

    public void renderTileEntityAt(TileEntity tileentity, double d, double d1, double d2, float f) {
        this.renderAModelAt((LATLTileEntityTrafficLightOnwall)tileentity, d, d1, d2, f);
    }
}

