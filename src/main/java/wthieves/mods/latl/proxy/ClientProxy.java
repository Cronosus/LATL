/*    */ package wthieves.mods.latl.proxy;
/*    */ import cpw.mods.fml.client.registry.ClientRegistry;
/*    */ import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
/*    */ import wthieves.mods.latl.LATLTileEntityDoubleLamppost;
/*    */ import wthieves.mods.latl.LATLTileEntityPoleHor;
/*    */ import wthieves.mods.latl.LATLTileEntityPoleHorRenderer;
/*    */ import wthieves.mods.latl.LATLTileEntitySimpleLamppost;
/*    */ import wthieves.mods.latl.RRTileEntityArmLRenderer;
/*    */ import wthieves.mods.latl.RRTileEntityArmMRenderer;
/*    */ import wthieves.mods.latl.RRTileEntityCrossSignPoleRenderer;
/*    */ import wthieves.mods.latl.RRTileEntityPoleStub;
/*    */ import wthieves.mods.latl.mod_LampsandTrafficlights;
/*    */ import wthieves.mods.latl.network.AniCodec;
/*    */ 
/*    */ public class ClientProxy extends CommonProxy {
/*    */   public void registerRenderInformation() {
/* 17 */     mod_LampsandTrafficlights.networkWrapper.registerMessage(AniCodec.Handler.class, AniCodec.class, 0, Side.CLIENT);
/* 18 */     Events();
/* 19 */     ClientRegistry.bindTileEntitySpecialRenderer(LATLTileEntityLamppost.class, (TileEntitySpecialRenderer)new LATLTileEntityLamppostRenderer());
/* 20 */     ClientRegistry.bindTileEntitySpecialRenderer(LATLTileEntityDoubleLamppost.class, (TileEntitySpecialRenderer)new LATLTileEntityDoubleLamppostRenderer());
/* 21 */     ClientRegistry.bindTileEntitySpecialRenderer(LATLTileEntitySimpleLamppost.class, (TileEntitySpecialRenderer)new LATLTileEntitySimpleLamppostRenderer());
/* 22 */     ClientRegistry.bindTileEntitySpecialRenderer(LATLTileEntityTrafficLight.class, (TileEntitySpecialRenderer)new LATLTileEntityTrafficLightRenderer());
/* 23 */     ClientRegistry.bindTileEntitySpecialRenderer(LATLTileEntityPoleHor.class, (TileEntitySpecialRenderer)new LATLTileEntityPoleHorRenderer());
/* 24 */     ClientRegistry.bindTileEntitySpecialRenderer(LATLTileEntityPoleVer.class, (TileEntitySpecialRenderer)new LATLTileEntityPoleVerRenderer());
/* 25 */     ClientRegistry.bindTileEntitySpecialRenderer(LATLTileEntityPoleKnick.class, (TileEntitySpecialRenderer)new LATLTileEntityPoleKnickRenderer());
/* 26 */     ClientRegistry.bindTileEntitySpecialRenderer(LATLTileEntityTrafficLightHang.class, (TileEntitySpecialRenderer)new LATLTileEntityTrafficLightRendererHang());
/* 27 */     ClientRegistry.bindTileEntitySpecialRenderer(LATLTileEntityTrafficLightOnwall.class, (TileEntitySpecialRenderer)new LATLTileEntityTrafficLightRendererOnwall());
/* 28 */     ClientRegistry.bindTileEntitySpecialRenderer(RRTileEntityArmL.class, (TileEntitySpecialRenderer)new RRTileEntityArmLRenderer());
/* 29 */     ClientRegistry.bindTileEntitySpecialRenderer(RRTileEntityArmM.class, (TileEntitySpecialRenderer)new RRTileEntityArmMRenderer());
/* 30 */     ClientRegistry.bindTileEntitySpecialRenderer(RRTileEntityArmS.class, (TileEntitySpecialRenderer)new RRTileEntityArmSRenderer());
/* 31 */     ClientRegistry.bindTileEntitySpecialRenderer(RRTileEntityCrossLamps.class, (TileEntitySpecialRenderer)new RRTileEntityCrossLampsRenderer());
/* 32 */     ClientRegistry.bindTileEntitySpecialRenderer(RRTileEntityCrossSign.class, (TileEntitySpecialRenderer)new RRTileEntityCrossSignRenderer());
/* 33 */     ClientRegistry.bindTileEntitySpecialRenderer(RRTileEntityCrossSignPole.class, (TileEntitySpecialRenderer)new RRTileEntityCrossSignPoleRenderer());
/* 34 */     ClientRegistry.bindTileEntitySpecialRenderer(RRTileEntityPoleStub.class, (TileEntitySpecialRenderer)new RRTileEntityPoleStubRenderer());
/*    */   }
/*    */   
/*    */   public void Events() {}
/*    */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\proxy\ClientProxy.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */