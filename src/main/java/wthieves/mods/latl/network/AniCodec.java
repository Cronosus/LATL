/*    */ package wthieves.mods.latl.network;
/*    */ 
/*    */ import cpw.mods.fml.common.network.simpleimpl.IMessage;
/*    */ import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
/*    */ import cpw.mods.fml.common.network.simpleimpl.MessageContext;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.client.multiplayer.WorldClient;
/*    */ import net.minecraft.tileentity.TileEntity;
/*    */ import wthieves.mods.latl.RRTileEntityArmL;
/*    */ import wthieves.mods.latl.RRTileEntityArmM;
/*    */ import wthieves.mods.latl.RRTileEntityArmS;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AniCodec
/*    */   implements IMessage
/*    */ {
/*    */   private int I;
/*    */   private int J;
/*    */   private int K;
/*    */   private boolean Activation;
/*    */   
/*    */   public AniCodec() {}
/*    */   
/*    */   public AniCodec(int i, int j, int k, boolean activation) {
/* 27 */     this.I = i; this.J = j; this.K = k;
/* 28 */     this.Activation = activation;
/*    */   }
/*    */ 
/*    */   
/*    */   public void toBytes(ByteBuf target) {
/* 33 */     target.writeInt(this.I);
/* 34 */     target.writeInt(this.J);
/* 35 */     target.writeInt(this.K);
/* 36 */     target.writeBoolean(this.Activation);
/*    */   }
/*    */ 
/*    */   
/*    */   public void fromBytes(ByteBuf dat) {
/* 41 */     this.I = dat.readInt();
/* 42 */     this.J = dat.readInt();
/* 43 */     this.K = dat.readInt();
/* 44 */     this.Activation = dat.readBoolean();
/*    */   }
/*    */   
/*    */   public static class Handler
/*    */     implements IMessageHandler<AniCodec, IMessage>
/*    */   {
/*    */     public IMessage onMessage(AniCodec message, MessageContext ctx) {
/* 51 */       WorldClient worldClient = (Minecraft.func_71410_x()).field_71441_e;
/* 52 */       TileEntity tileEntity = worldClient.func_147438_o(message.I, message.J, message.K);
/* 53 */       if (tileEntity != null) {
/*    */         
/* 55 */         if (tileEntity instanceof RRTileEntityArmL)
/*    */         {
/* 57 */           ((RRTileEntityArmL)tileEntity).down = message.Activation;
/*    */         }
/* 59 */         if (tileEntity instanceof RRTileEntityArmM)
/*    */         {
/* 61 */           ((RRTileEntityArmM)tileEntity).down = message.Activation;
/*    */         }
/* 63 */         if (tileEntity instanceof RRTileEntityArmS)
/*    */         {
/* 65 */           ((RRTileEntityArmS)tileEntity).down = message.Activation;
/*    */         }
/*    */       } 
/* 68 */       return null;
/*    */     }
/*    */   }
/*    */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\network\AniCodec.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */