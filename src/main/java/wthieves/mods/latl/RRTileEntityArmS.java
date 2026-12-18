/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.NetworkManager
 *  net.minecraft.network.Packet
 *  net.minecraft.network.play.server.S35PacketUpdateTileEntity
 *  net.minecraft.tileentity.TileEntity
 */
package wthieves.mods.latl;

import java.util.Random;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import wthieves.mods.latl.RRBlockArmS;

public class RRTileEntityArmS
extends TileEntity {
    private int dingCount = 0;
    private Random randomGen = new Random();
    public boolean down = false;
    public int rotatio = 0;

    public void updateEntity() {
        ++this.dingCount;
        if (this.dingCount >= 6) {
            this.dingCount = 0;
        }
        if (!this.worldObj.isRemote && this.worldObj.getBlock(this.xCoord, this.yCoord, this.zCoord) instanceof RRBlockArmS && this.down && this.dingCount == 5) {
            this.worldObj.playSoundEffect((double)this.xCoord, (double)this.yCoord, (double)this.zCoord, "latl:rrding" + (this.randomGen.nextInt(3) + 1), 1.0f, 1.0f);
        }
    }

    public void readFromNBT(NBTTagCompound compound) {
        super.readFromNBT(compound);
        this.down = compound.getBoolean("Down");
        this.rotatio = compound.getInteger("Rotatio");
    }

    public void writeToNBT(NBTTagCompound compound) {
        super.writeToNBT(compound);
        compound.setBoolean("Down", this.down);
        compound.setInteger("Rotatio", this.rotatio);
    }

    public Packet getDescriptionPacket() {
        NBTTagCompound nbtTag = new NBTTagCompound();
        this.writeToNBT(nbtTag);
        return new S35PacketUpdateTileEntity(this.xCoord, this.yCoord, this.zCoord, 1, nbtTag);
    }

    public void onDataPacket(NetworkManager net, S35PacketUpdateTileEntity packet) {
        this.readFromNBT(packet.getNbtCompound());
    }
}

