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
import wthieves.mods.latl.RRCrossSignWPole;
import wthieves.mods.latl.RRTileEntityCrossSignPole;

public class RRTileEntityCrossSignPoleRenderer
extends TileEntitySpecialRenderer {
    static int j;
    private ResourceLocation Texture = new ResourceLocation("latl:textures/models/RRCrosSign.png");
    private RRCrossSignWPole aModel = new RRCrossSignWPole();

    public void renderAModelAt(RRTileEntityCrossSignPole tileentity, double d, double d1, double d2, float f) {
        int i;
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
        GL11.glTranslatef((float)0.0f, (float)2.25f, (float)0.0f);
        GL11.glScalef((float)0.5f, (float)0.5f, (float)0.5f);
        GL11.glRotatef((float)180.0f, (float)0.0f, (float)0.0f, (float)1.0f);
        this.bindTexture(this.Texture);
        GL11.glPushMatrix();
        this.aModel.render(0.0625f);
        GL11.glPopMatrix();
        GL11.glPopMatrix();
    }

    public void renderTileEntityAt(TileEntity tileentity, double d, double d1, double d2, float f) {
        this.renderAModelAt((RRTileEntityCrossSignPole)tileentity, d, d1, d2, f);
    }
}

