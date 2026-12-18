/*    */ package wthieves.mods.latl;
/*    */ 
/*    */ import java.util.Random;
/*    */ import net.minecraft.nbt.NBTTagCompound;
/*    */ import net.minecraft.network.NetworkManager;
/*    */ import net.minecraft.network.Packet;
/*    */ import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
/*    */ import net.minecraft.tileentity.TileEntity;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RRTileEntityArmM
/*    */   extends TileEntity
/*    */ {
/* 16 */   private int dingCount = 0;
/* 17 */   private Random randomGen = new Random();
/*    */   
/*    */   public void func_145845_h() {
/* 20 */     this.dingCount++;
/* 21 */     if (this.dingCount >= 6) this.dingCount = 0; 
/* 22 */     if (!this.field_145850_b.field_72995_K)
/*    */     {
/* 24 */       if (this.field_145850_b.func_147439_a(this.field_145851_c, this.field_145848_d, this.field_145849_e) instanceof RRBlockArmM)
/*    */       {
/* 26 */         if (this.down)
/*    */         {
/* 28 */           if (this.dingCount == 5) {
/* 29 */             this.field_145850_b.func_72908_a(this.field_145851_c, this.field_145848_d, this.field_145849_e, "latl:rrding" + (this.randomGen.nextInt(3) + 1), 1.0F, 1.0F);
/*    */           }
/*    */         }
/*    */       }
/*    */     }
/*    */   }
/*    */   
/*    */   public boolean down = false;
/* 37 */   public int rotatio = 0;
/*    */ 
/*    */   
/*    */   public void func_145839_a(NBTTagCompound compound) {
/* 41 */     super.func_145839_a(compound);
/*    */     
/* 43 */     this.down = compound.func_74767_n("Down");
/* 44 */     this.rotatio = compound.func_74762_e("Rotatio");
/*    */   }
/*    */ 
/*    */   
/*    */   public void func_145841_b(NBTTagCompound compound) {
/* 49 */     super.func_145841_b(compound);
/*    */     
/* 51 */     compound.func_74757_a("Down", this.down);
/* 52 */     compound.func_74768_a("Rotatio", this.rotatio);
/*    */   }
/*    */   
/*    */   public Packet func_145844_m() {
/* 56 */     NBTTagCompound nbtTag = new NBTTagCompound();
/* 57 */     func_145841_b(nbtTag);
/* 58 */     return (Packet)new S35PacketUpdateTileEntity(this.field_145851_c, this.field_145848_d, this.field_145849_e, 1, nbtTag);
/*    */   }
/*    */   
/*    */   public void onDataPacket(NetworkManager net, S35PacketUpdateTileEntity packet) {
/* 62 */     func_145839_a(packet.func_148857_g());
/*    */   }
/*    */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\RRTileEntityArmM.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */