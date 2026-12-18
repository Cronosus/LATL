/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.client.registry.ClientRegistry
 *  cpw.mods.fml.relauncher.Side
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 */
package wthieves.mods.latl.proxy;

import cpw.mods.fml.client.registry.ClientRegistry;
import cpw.mods.fml.common.Loader;
import cpw.mods.fml.relauncher.Side;
import java.lang.reflect.Method;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.item.ItemStack;
import wthieves.mods.latl.LATLTileEntityDoubleLamppost;
import wthieves.mods.latl.LATLTileEntityDoubleLamppostRenderer;
import wthieves.mods.latl.LATLTileEntityLamppost;
import wthieves.mods.latl.LATLTileEntityLamppostRenderer;
import wthieves.mods.latl.LATLTileEntityPoleHor;
import wthieves.mods.latl.LATLTileEntityPoleHorRenderer;
import wthieves.mods.latl.LATLTileEntityPoleKnick;
import wthieves.mods.latl.LATLTileEntityPoleKnickRenderer;
import wthieves.mods.latl.LATLTileEntityPoleVer;
import wthieves.mods.latl.LATLTileEntityPoleVerRenderer;
import wthieves.mods.latl.LATLTileEntitySimpleLamppost;
import wthieves.mods.latl.LATLTileEntitySimpleLamppostRenderer;
import wthieves.mods.latl.LATLTileEntityTrafficLight;
import wthieves.mods.latl.LATLTileEntityTrafficLightHang;
import wthieves.mods.latl.LATLTileEntityTrafficLightOnwall;
import wthieves.mods.latl.LATLTileEntityTrafficLightRenderer;
import wthieves.mods.latl.LATLTileEntityTrafficLightRendererHang;
import wthieves.mods.latl.LATLTileEntityTrafficLightRendererOnwall;
import wthieves.mods.latl.RRTileEntityArmL;
import wthieves.mods.latl.RRTileEntityArmLRenderer;
import wthieves.mods.latl.RRTileEntityArmM;
import wthieves.mods.latl.RRTileEntityArmMRenderer;
import wthieves.mods.latl.RRTileEntityArmS;
import wthieves.mods.latl.RRTileEntityArmSRenderer;
import wthieves.mods.latl.RRTileEntityCrossLamps;
import wthieves.mods.latl.RRTileEntityCrossLampsRenderer;
import wthieves.mods.latl.RRTileEntityCrossSign;
import wthieves.mods.latl.RRTileEntityCrossSignPole;
import wthieves.mods.latl.RRTileEntityCrossSignPoleRenderer;
import wthieves.mods.latl.RRTileEntityCrossSignRenderer;
import wthieves.mods.latl.RRTileEntityPoleStub;
import wthieves.mods.latl.RRTileEntityPoleStubRenderer;
import wthieves.mods.latl.mod_LampsandTrafficlights;
import wthieves.mods.latl.network.AniCodec;
import wthieves.mods.latl.proxy.CommonProxy;

public class ClientProxy
extends CommonProxy {
    @Override
    public void registerRenderInformation() {
        mod_LampsandTrafficlights.networkWrapper.registerMessage(AniCodec.Handler.class, AniCodec.class, 0, Side.CLIENT);
        this.Events();
        ClientRegistry.bindTileEntitySpecialRenderer(LATLTileEntityLamppost.class, (TileEntitySpecialRenderer)new LATLTileEntityLamppostRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer(LATLTileEntityDoubleLamppost.class, (TileEntitySpecialRenderer)new LATLTileEntityDoubleLamppostRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer(LATLTileEntitySimpleLamppost.class, (TileEntitySpecialRenderer)new LATLTileEntitySimpleLamppostRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer(LATLTileEntityTrafficLight.class, (TileEntitySpecialRenderer)new LATLTileEntityTrafficLightRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer(LATLTileEntityPoleHor.class, (TileEntitySpecialRenderer)new LATLTileEntityPoleHorRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer(LATLTileEntityPoleVer.class, (TileEntitySpecialRenderer)new LATLTileEntityPoleVerRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer(LATLTileEntityPoleKnick.class, (TileEntitySpecialRenderer)new LATLTileEntityPoleKnickRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer(LATLTileEntityTrafficLightHang.class, (TileEntitySpecialRenderer)new LATLTileEntityTrafficLightRendererHang());
        ClientRegistry.bindTileEntitySpecialRenderer(LATLTileEntityTrafficLightOnwall.class, (TileEntitySpecialRenderer)new LATLTileEntityTrafficLightRendererOnwall());
        ClientRegistry.bindTileEntitySpecialRenderer(RRTileEntityArmL.class, (TileEntitySpecialRenderer)new RRTileEntityArmLRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer(RRTileEntityArmM.class, (TileEntitySpecialRenderer)new RRTileEntityArmMRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer(RRTileEntityArmS.class, (TileEntitySpecialRenderer)new RRTileEntityArmSRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer(RRTileEntityCrossLamps.class, (TileEntitySpecialRenderer)new RRTileEntityCrossLampsRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer(RRTileEntityCrossSign.class, (TileEntitySpecialRenderer)new RRTileEntityCrossSignRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer(RRTileEntityCrossSignPole.class, (TileEntitySpecialRenderer)new RRTileEntityCrossSignPoleRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer(RRTileEntityPoleStub.class, (TileEntitySpecialRenderer)new RRTileEntityPoleStubRenderer());
    }

    public void Events() {
    }

    @Override
    public void hideTechnicalBlocksInNei() {
        if (!Loader.isModLoaded("NotEnoughItems")) {
            return;
        }

        try {
            Method hideItem = Class.forName("codechicken.nei.api.API").getMethod("hideItem", ItemStack.class);
            Block[] blocks = {
                mod_LampsandTrafficlights.blockLamppost,
                mod_LampsandTrafficlights.blockDoubleLamppost,
                mod_LampsandTrafficlights.blockSimpleLamppost,
                mod_LampsandTrafficlights.blockTrafficLight,
                mod_LampsandTrafficlights.blockTrafficLightHang,
                mod_LampsandTrafficlights.blockTrafficLightOnwall,
                mod_LampsandTrafficlights.blockPoleHor,
                mod_LampsandTrafficlights.blockPoleVer,
                mod_LampsandTrafficlights.blockPoleKnick,
                mod_LampsandTrafficlights.blockRRArmL,
                mod_LampsandTrafficlights.blockRRArmM,
                mod_LampsandTrafficlights.blockRRArmS,
                mod_LampsandTrafficlights.blockRRCrossLamps,
                mod_LampsandTrafficlights.blockRRCrossSign,
                mod_LampsandTrafficlights.blockRRCrossSignWPole,
                mod_LampsandTrafficlights.blockRRPoleStub
            };
            for (Block block : blocks) {
                hideItem.invoke(null, new ItemStack(block, 1, Short.MAX_VALUE));
            }
        } catch (ReflectiveOperationException e) {
            System.err.println("LATL: Could not hide technical blocks in NEI.");
            e.printStackTrace();
        }
    }
}

