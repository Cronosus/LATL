/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  cpw.mods.fml.common.network.simpleimpl.IMessageHandler
 *  cpw.mods.fml.common.network.simpleimpl.MessageContext
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.WorldClient
 *  net.minecraft.tileentity.TileEntity
 */
package wthieves.mods.latl.network;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.tileentity.TileEntity;
import wthieves.mods.latl.RRTileEntityArmL;
import wthieves.mods.latl.RRTileEntityArmM;
import wthieves.mods.latl.RRTileEntityArmS;

public class AniCodec
implements IMessage {
    private int I;
    private int J;
    private int K;
    private boolean Activation;

    public AniCodec() {
    }

    public AniCodec(int i, int j, int k, boolean activation) {
        this.I = i;
        this.J = j;
        this.K = k;
        this.Activation = activation;
    }

    public void toBytes(ByteBuf target) {
        target.writeInt(this.I);
        target.writeInt(this.J);
        target.writeInt(this.K);
        target.writeBoolean(this.Activation);
    }

    public void fromBytes(ByteBuf dat) {
        this.I = dat.readInt();
        this.J = dat.readInt();
        this.K = dat.readInt();
        this.Activation = dat.readBoolean();
    }

    public static class Handler
    implements IMessageHandler<AniCodec, IMessage> {
        public IMessage onMessage(AniCodec message, MessageContext ctx) {
            WorldClient theWorld = Minecraft.getMinecraft().theWorld;
            TileEntity tileEntity = theWorld.getTileEntity(message.I, message.J, message.K);
            if (tileEntity != null) {
                if (tileEntity instanceof RRTileEntityArmL) {
                    ((RRTileEntityArmL)tileEntity).down = message.Activation;
                }
                if (tileEntity instanceof RRTileEntityArmM) {
                    ((RRTileEntityArmM)tileEntity).down = message.Activation;
                }
                if (tileEntity instanceof RRTileEntityArmS) {
                    ((RRTileEntityArmS)tileEntity).down = message.Activation;
                }
            }
            return null;
        }
    }
}

