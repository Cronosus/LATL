/*    */ package wthieves.mods.latl;
/*    */ 
/*    */ import net.minecraft.nbt.NBTTagCompound;
/*    */ import net.minecraft.network.NetworkManager;
/*    */ import net.minecraft.network.Packet;
/*    */ import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
/*    */ import net.minecraft.tileentity.TileEntity;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RRTileEntityPoleStub
/*    */   extends TileEntity
/*    */ {
/*    */   public boolean powered = false;
/*    */   
/*    */   public void func_145839_a(NBTTagCompound compound) {
/* 18 */     super.func_145839_a(compound);
/*    */     
/* 20 */     this.powered = compound.func_74767_n("Powered");
/*    */   }
/*    */ 
/*    */   
/*    */   public void func_145841_b(NBTTagCompound compound) {
/* 25 */     super.func_145841_b(compound);
/*    */     
/* 27 */     compound.func_74757_a("Powered", this.powered);
/*    */   }
/*    */   
/*    */   public Packet func_145844_m() {
/* 31 */     NBTTagCompound nbtTag = new NBTTagCompound();
/* 32 */     func_145841_b(nbtTag);
/* 33 */     return (Packet)new S35PacketUpdateTileEntity(this.field_145851_c, this.field_145848_d, this.field_145849_e, 1, nbtTag);
/*    */   }
/*    */   
/*    */   public void onDataPacket(NetworkManager net, S35PacketUpdateTileEntity packet) {
/* 37 */     func_145839_a(packet.func_148857_g());
/*    */   }
/*    */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\RRTileEntityPoleStub.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */