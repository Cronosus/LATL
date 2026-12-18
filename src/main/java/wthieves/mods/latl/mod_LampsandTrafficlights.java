/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.Mod
 *  cpw.mods.fml.common.Mod$EventHandler
 *  cpw.mods.fml.common.Mod$Instance
 *  cpw.mods.fml.common.ModMetadata
 *  cpw.mods.fml.common.SidedProxy
 *  cpw.mods.fml.common.event.FMLPostInitializationEvent
 *  cpw.mods.fml.common.event.FMLPreInitializationEvent
 *  cpw.mods.fml.common.network.NetworkRegistry
 *  cpw.mods.fml.common.network.simpleimpl.SimpleNetworkWrapper
 *  cpw.mods.fml.common.registry.GameRegistry
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 */
package wthieves.mods.latl;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.ModMetadata;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Arrays;
import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import wthieves.mods.latl.LATLBlockDoubleLamppost;
import wthieves.mods.latl.LATLBlockLamppost;
import wthieves.mods.latl.LATLBlockPoleHor;
import wthieves.mods.latl.LATLBlockPoleKnick;
import wthieves.mods.latl.LATLBlockPoleVer;
import wthieves.mods.latl.LATLBlockSimpleLamppost;
import wthieves.mods.latl.LATLBlockTrafficLight;
import wthieves.mods.latl.LATLBlockTrafficLightHang;
import wthieves.mods.latl.LATLBlockTrafficLightOnwall;
import wthieves.mods.latl.LATLItemDoubleLamppost;
import wthieves.mods.latl.LATLItemLamppost;
import wthieves.mods.latl.LATLItemPoleHor;
import wthieves.mods.latl.LATLItemPoleKnick;
import wthieves.mods.latl.LATLItemPoleVer;
import wthieves.mods.latl.LATLItemSimpleLamppost;
import wthieves.mods.latl.LATLItemTrafficLight;
import wthieves.mods.latl.LATLTileEntityDoubleLamppost;
import wthieves.mods.latl.LATLTileEntityLamppost;
import wthieves.mods.latl.LATLTileEntityPoleHor;
import wthieves.mods.latl.LATLTileEntityPoleKnick;
import wthieves.mods.latl.LATLTileEntityPoleVer;
import wthieves.mods.latl.LATLTileEntitySimpleLamppost;
import wthieves.mods.latl.LATLTileEntityTrafficLight;
import wthieves.mods.latl.LATLTileEntityTrafficLightHang;
import wthieves.mods.latl.LATLTileEntityTrafficLightOnwall;
import wthieves.mods.latl.RRBlockArmL;
import wthieves.mods.latl.RRBlockArmM;
import wthieves.mods.latl.RRBlockArmS;
import wthieves.mods.latl.RRBlockCrossLamps;
import wthieves.mods.latl.RRBlockCrossSign;
import wthieves.mods.latl.RRBlockCrossSignPole;
import wthieves.mods.latl.RRBlockPoleStub;
import wthieves.mods.latl.RRItemArmL;
import wthieves.mods.latl.RRItemArmM;
import wthieves.mods.latl.RRItemArmS;
import wthieves.mods.latl.RRItemCrossLamps;
import wthieves.mods.latl.RRItemCrossSign;
import wthieves.mods.latl.RRItemCrossSignPole;
import wthieves.mods.latl.RRItemPoleStub;
import wthieves.mods.latl.RRTileEntityArmL;
import wthieves.mods.latl.RRTileEntityArmM;
import wthieves.mods.latl.RRTileEntityArmS;
import wthieves.mods.latl.RRTileEntityCrossLamps;
import wthieves.mods.latl.RRTileEntityCrossSign;
import wthieves.mods.latl.RRTileEntityCrossSignPole;
import wthieves.mods.latl.RRTileEntityPoleStub;
import wthieves.mods.latl.proxy.CommonProxy;

@Mod(modid="mod_LATL", name="Lamps and Traffic lights", version="1.2 Beta")
public class mod_LampsandTrafficlights {
    public static final String modid = "mod_LATL";
    @SidedProxy(clientSide="wthieves.mods.latl.proxy.ClientProxy", serverSide="wthieves.mods.latl.proxy.CommonProxy")
    public static CommonProxy proxy;
    @Mod.Instance(value="mod_LampsandTrafficlights")
    public static mod_LampsandTrafficlights instance;
    public static SimpleNetworkWrapper networkWrapper;
    public static int blockLamppostID;
    public static int itemLamppostID;
    public static int blockDoubleLamppostID;
    public static int itemDoubleLamppostID;
    public static int blockSimpleLamppostID;
    public static int itemSimpleLamppostID;
    public static int blockTrafficLightID;
    public static int blockTrafficLightHangID;
    public static int blockTrafficLightOnwallID;
    public static int itemTrafficLightID;
    public static int blockPoleHorID;
    public static int itemPoleHorID;
    public static int blockPoleVerID;
    public static int itemPoleVerID;
    public static int blockPoleKnickID;
    public static int itemPoleKnickID;
    public static int blockRRArmLID;
    public static int itemRRArmLID;
    public static int blockRRArmMID;
    public static int itemRRArmMID;
    public static int blockRRArmSID;
    public static int itemRRArmSID;
    public static int blockRRCrossLampsID;
    public static int itemRRCrossLampsID;
    public static int blockRRCrossSignID;
    public static int itemRRCrossSignID;
    public static int blockRRCrossSignWPoleID;
    public static int itemRRCrossSignWPoleID;
    public static int blockRRPoleStubID;
    public static int itemRRPoleStubID;
    public static int blockRRPoleStubPowID;
    public static Block blockLamppost;
    public static Item itemLamppost;
    public static Block blockDoubleLamppost;
    public static Item itemDoubleLamppost;
    public static Block blockSimpleLamppost;
    public static Item itemSimpleLamppost;
    public static Block blockTrafficLight;
    public static Block blockTrafficLightHang;
    public static Block blockTrafficLightOnwall;
    public static Item itemTrafficLight;
    public static Block blockPoleHor;
    public static Item itemPoleHor;
    public static Block blockPoleVer;
    public static Item itemPoleVer;
    public static Block blockPoleKnick;
    public static Item itemPoleKnick;
    public static Block blockRRArmL;
    public static Item itemRRArmL;
    public static Block blockRRArmM;
    public static Item itemRRArmM;
    public static Block blockRRArmS;
    public static Item itemRRArmS;
    public static Block blockRRCrossLamps;
    public static Item itemRRCrossLamps;
    public static Block blockRRCrossSign;
    public static Item itemRRCrossSign;
    public static Block blockRRCrossSignWPole;
    public static Item itemRRCrossSignWPole;
    public static Block blockRRPoleStub;
    public static Item itemRRPoleStub;
    public static CreativeTabs tabLATL;

    public String getVersion() {
        return "1.2 Beta";
    }

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        networkWrapper = NetworkRegistry.INSTANCE.newSimpleChannel("WMobility");
        ModMetadata data = event.getModMetadata();
        data.name = "Lamps and Traffic Lights";
        data.version = "1.2 Beta";
        data.url = "http://wtmods.createaforum.com/general-10/latl-main-download/";
        data.authorList = Arrays.asList("WThieves");
        data.description = "Adding some infrastructure related objects to the game!";
        data.logoFile = "";
        data.credits = "";
        data.autogenerated = false;
        blockLamppost = new LATLBlockLamppost(blockLamppostID, LATLTileEntityLamppost.class).setUnlocalizedName("blockLamppost").setLightLevel(1.0f);
        itemLamppost = new LATLItemLamppost(itemLamppostID, blockLamppost).setUnlocalizedName("itemLamppost").setCreativeTab(tabLATL);
        blockDoubleLamppost = new LATLBlockDoubleLamppost(blockDoubleLamppostID, LATLTileEntityDoubleLamppost.class).setUnlocalizedName("blockDoubleLamppost").setLightLevel(1.0f);
        itemDoubleLamppost = new LATLItemDoubleLamppost(itemDoubleLamppostID, blockDoubleLamppost).setUnlocalizedName("itemDoubleLamppost").setCreativeTab(tabLATL);
        blockSimpleLamppost = new LATLBlockSimpleLamppost(blockSimpleLamppostID, LATLTileEntitySimpleLamppost.class).setUnlocalizedName("blockSimpleLamppost").setLightLevel(1.0f);
        itemSimpleLamppost = new LATLItemSimpleLamppost(itemSimpleLamppostID, blockSimpleLamppost).setUnlocalizedName("itemSimpleLamppost").setCreativeTab(tabLATL);
        blockTrafficLight = new LATLBlockTrafficLight(blockTrafficLightID, LATLTileEntityTrafficLight.class).setUnlocalizedName("blockTrafficLight").setLightLevel(1.0f);
        blockTrafficLightHang = new LATLBlockTrafficLightHang(blockTrafficLightHangID, LATLTileEntityTrafficLightHang.class).setUnlocalizedName("blockTrafficLightHang").setLightLevel(1.0f);
        blockTrafficLightOnwall = new LATLBlockTrafficLightOnwall(blockTrafficLightOnwallID, LATLTileEntityTrafficLightOnwall.class).setUnlocalizedName("blockTrafficLightOnwall").setLightLevel(1.0f);
        itemTrafficLight = new LATLItemTrafficLight(itemTrafficLightID, blockTrafficLight).setUnlocalizedName("itemTrafficLight").setCreativeTab(tabLATL);
        blockPoleHor = new LATLBlockPoleHor(blockPoleHorID, LATLTileEntityPoleHor.class).setUnlocalizedName("blockPoleHor").setLightLevel(0.0f);
        itemPoleHor = new LATLItemPoleHor(itemPoleHorID, blockPoleHor).setUnlocalizedName("itemPoleHor").setCreativeTab(tabLATL);
        blockPoleVer = new LATLBlockPoleVer(blockPoleVerID, LATLTileEntityPoleVer.class).setUnlocalizedName("blockPoleVer").setLightLevel(0.0f);
        itemPoleVer = new LATLItemPoleVer(itemPoleVerID, blockPoleVer).setUnlocalizedName("itemPoleVer").setCreativeTab(tabLATL);
        blockPoleKnick = new LATLBlockPoleKnick(blockPoleKnickID, LATLTileEntityPoleKnick.class).setUnlocalizedName("blockPoleKnick").setLightLevel(0.0f);
        itemPoleKnick = new LATLItemPoleKnick(itemPoleKnickID, blockPoleKnick).setUnlocalizedName("itemPoleKnick").setCreativeTab(tabLATL);
        blockRRArmL = new RRBlockArmL(blockRRArmLID, RRTileEntityArmL.class).setUnlocalizedName("rrArmLong");
        itemRRArmL = new RRItemArmL(itemRRArmLID, blockRRArmL).setUnlocalizedName("itemRRArmL").setCreativeTab(tabLATL);
        blockRRArmM = new RRBlockArmM(blockRRArmMID, RRTileEntityArmM.class).setUnlocalizedName("rrArmMedium");
        itemRRArmM = new RRItemArmM(itemRRArmMID, blockRRArmM).setUnlocalizedName("itemRRArmM").setCreativeTab(tabLATL);
        blockRRArmS = new RRBlockArmS(blockRRArmSID, RRTileEntityArmS.class).setUnlocalizedName("rrArmShort");
        itemRRArmS = new RRItemArmS(itemRRArmSID, blockRRArmS).setUnlocalizedName("itemRRArmS").setCreativeTab(tabLATL);
        blockRRCrossLamps = new RRBlockCrossLamps(blockRRCrossLampsID, RRTileEntityCrossLamps.class).setUnlocalizedName("rrCrossLamps");
        itemRRCrossLamps = new RRItemCrossLamps(itemRRCrossLampsID, blockRRCrossLamps).setUnlocalizedName("itemRRCrossLamps").setCreativeTab(tabLATL);
        blockRRCrossSign = new RRBlockCrossSign(blockRRCrossSignID, RRTileEntityCrossSign.class).setUnlocalizedName("rrCrossSign");
        itemRRCrossSign = new RRItemCrossSign(itemRRCrossSignID, blockRRCrossSign).setUnlocalizedName("itemRRCrossSign").setCreativeTab(tabLATL);
        blockRRCrossSignWPole = new RRBlockCrossSignPole(blockRRCrossSignWPoleID, RRTileEntityCrossSignPole.class).setUnlocalizedName("rrCrossSignPole");
        itemRRCrossSignWPole = new RRItemCrossSignPole(itemRRCrossSignWPoleID, blockRRCrossSignWPole).setUnlocalizedName("itemRRCrossSignWPole").setCreativeTab(tabLATL);
        blockRRPoleStub = new RRBlockPoleStub(blockRRPoleStubID, RRTileEntityPoleStub.class).setUnlocalizedName("rrPoleStub");
        itemRRPoleStub = new RRItemPoleStub(itemRRPoleStubID, blockRRPoleStub).setUnlocalizedName("itemRRPoleStub").setCreativeTab(tabLATL);
        GameRegistry.registerItem((Item)itemLamppost, (String)"itemLamppost");
        GameRegistry.registerItem((Item)itemDoubleLamppost, (String)"itemDoubleLamppost");
        GameRegistry.registerItem((Item)itemSimpleLamppost, (String)"itemSimpleLamppost");
        GameRegistry.registerItem((Item)itemTrafficLight, (String)"itemTrafficLight");
        GameRegistry.registerItem((Item)itemPoleHor, (String)"itemPoleHor");
        GameRegistry.registerItem((Item)itemPoleVer, (String)"itemPoleVer");
        GameRegistry.registerItem((Item)itemPoleKnick, (String)"itemPoleKnick");
        GameRegistry.registerItem((Item)itemRRArmL, (String)"itemRRArmL");
        GameRegistry.registerItem((Item)itemRRArmM, (String)"itemRRArmM");
        GameRegistry.registerItem((Item)itemRRArmS, (String)"itemRRArmS");
        GameRegistry.registerItem((Item)itemRRCrossLamps, (String)"itemRRCrossLamps");
        GameRegistry.registerItem((Item)itemRRCrossSign, (String)"itemRRCrossSign");
        GameRegistry.registerItem((Item)itemRRCrossSignWPole, (String)"itemRRCrossSignWPole");
        GameRegistry.registerItem((Item)itemRRPoleStub, (String)"itemRRPoleStub");
        GameRegistry.registerBlock((Block)blockLamppost, (String)"blockLamppost");
        GameRegistry.registerBlock((Block)blockDoubleLamppost, (String)"blockDoubleLamppost");
        GameRegistry.registerBlock((Block)blockSimpleLamppost, (String)"blockSimpleLamppost");
        GameRegistry.registerBlock((Block)blockTrafficLight, (String)"blockTrafficLight");
        GameRegistry.registerBlock((Block)blockTrafficLightHang, (String)"blockTrafficLightHang");
        GameRegistry.registerBlock((Block)blockTrafficLightOnwall, (String)"blockTrafficLightOnwall");
        GameRegistry.registerBlock((Block)blockPoleHor, (String)"blockPoleHor");
        GameRegistry.registerBlock((Block)blockPoleVer, (String)"blockPoleVer");
        GameRegistry.registerBlock((Block)blockPoleKnick, (String)"blockPoleKnick");
        GameRegistry.registerBlock((Block)blockRRArmL, (String)"rrArmLong");
        GameRegistry.registerBlock((Block)blockRRArmM, (String)"rrArmMedium");
        GameRegistry.registerBlock((Block)blockRRArmS, (String)"rrArmShort");
        GameRegistry.registerBlock((Block)blockRRCrossLamps, (String)"rrCrossLamps");
        GameRegistry.registerBlock((Block)blockRRCrossSign, (String)"rrCrossSign");
        GameRegistry.registerBlock((Block)blockRRCrossSignWPole, (String)"rrCrossSignPole");
        GameRegistry.registerBlock((Block)blockRRPoleStub, (String)"rrPoleStub");
        GameRegistry.addRecipe((ItemStack)new ItemStack(itemLamppost, 1), (Object[])new Object[]{"XXX", "X Y", "X  ", Character.valueOf('X'), new ItemStack(Items.iron_ingot, 1, 0), Character.valueOf('Y'), new ItemStack(Items.glowstone_dust, 1, 0)});
        GameRegistry.addRecipe((ItemStack)new ItemStack(itemDoubleLamppost, 1), (Object[])new Object[]{"XXX", "YXY", " X ", Character.valueOf('X'), new ItemStack(Items.iron_ingot, 1, 0), Character.valueOf('Y'), new ItemStack(Items.glowstone_dust, 1, 0)});
        GameRegistry.addRecipe((ItemStack)new ItemStack(itemSimpleLamppost, 1), (Object[])new Object[]{"ZYZ", "BXB", " X ", Character.valueOf('X'), new ItemStack(Items.iron_ingot, 1, 0), Character.valueOf('Y'), new ItemStack(Blocks.torch, 1, 0), Character.valueOf('Z'), new ItemStack(Blocks.glass_pane, 1, 0), Character.valueOf('B'), new ItemStack(Items.coal, 1, 0)});
        GameRegistry.addRecipe((ItemStack)new ItemStack(itemTrafficLight, 1), (Object[])new Object[]{"XZX", "XYX", "XZX", Character.valueOf('X'), new ItemStack(Items.iron_ingot, 1, 0), Character.valueOf('Y'), new ItemStack(Blocks.torch, 1, 0), Character.valueOf('Z'), new ItemStack(Blocks.glass_pane, 1, 0)});
        GameRegistry.addRecipe((ItemStack)new ItemStack(itemPoleHor, 4), (Object[])new Object[]{"XXX", Character.valueOf('X'), new ItemStack(Items.iron_ingot, 1, 0)});
        GameRegistry.addRecipe((ItemStack)new ItemStack(itemPoleVer, 4), (Object[])new Object[]{"X", "X", "X", Character.valueOf('X'), new ItemStack(Items.iron_ingot, 1, 0)});
        GameRegistry.addRecipe((ItemStack)new ItemStack(itemPoleKnick, 4), (Object[])new Object[]{"XXX", " XX", "  X", Character.valueOf('X'), new ItemStack(Items.iron_ingot, 1, 0)});
        GameRegistry.addRecipe((ItemStack)new ItemStack(itemRRArmS, 1), (Object[])new Object[]{"XYX", "ZZA", "BCZ", Character.valueOf('X'), new ItemStack(Items.dye, 1, 1), Character.valueOf('Y'), new ItemStack(Items.dye, 1, 15), Character.valueOf('Z'), new ItemStack(Items.iron_ingot, 1, 0), Character.valueOf('B'), new ItemStack(Items.glowstone_dust, 1, 0), Character.valueOf('C'), new ItemStack(Items.redstone, 1, 0), Character.valueOf('A'), new ItemStack(itemPoleVer, 1, 0)});
        GameRegistry.addRecipe((ItemStack)new ItemStack(itemRRArmM, 1), (Object[])new Object[]{"XY ", "ZZA", "XY ", Character.valueOf('Z'), new ItemStack(Items.iron_ingot, 1, 0), Character.valueOf('X'), new ItemStack(Items.dye, 1, 1), Character.valueOf('Y'), new ItemStack(Items.dye, 1, 15), Character.valueOf('A'), new ItemStack(itemRRArmS, 1, 0)});
        GameRegistry.addRecipe((ItemStack)new ItemStack(itemRRArmL, 1), (Object[])new Object[]{"XY ", "ZZA", "XY ", Character.valueOf('Z'), new ItemStack(Items.iron_ingot, 1, 0), Character.valueOf('X'), new ItemStack(Items.dye, 1, 1), Character.valueOf('Y'), new ItemStack(Items.dye, 1, 15), Character.valueOf('A'), new ItemStack(itemRRArmM, 1, 0)});
        GameRegistry.addRecipe((ItemStack)new ItemStack(itemRRCrossLamps, 1), (Object[])new Object[]{"Z Z", "CAC", "B B", Character.valueOf('Z'), new ItemStack(Items.iron_ingot, 1, 0), Character.valueOf('B'), new ItemStack(Items.glowstone_dust, 1, 0), Character.valueOf('C'), new ItemStack(Items.redstone, 1, 0), Character.valueOf('A'), new ItemStack(itemPoleVer, 1, 0)});
        GameRegistry.addShapelessRecipe((ItemStack)new ItemStack(itemRRCrossSign, 1), (Object[])new Object[]{Blocks.planks, new ItemStack(Items.dye, 1, 0), new ItemStack(Items.dye, 1, 15)});
        GameRegistry.addShapelessRecipe((ItemStack)new ItemStack(itemRRCrossSignWPole, 1), (Object[])new Object[]{itemRRCrossSign, itemPoleVer});
        GameRegistry.addRecipe((ItemStack)new ItemStack(itemRRPoleStub, 1), (Object[])new Object[]{" Z ", " Z ", "ZZZ", Character.valueOf('Z'), new ItemStack(Items.iron_ingot, 1, 0)});
        GameRegistry.registerTileEntity(LATLTileEntityLamppost.class, (String)"TileELamppost");
        GameRegistry.registerTileEntity(LATLTileEntityDoubleLamppost.class, (String)"TileEDLamppost");
        GameRegistry.registerTileEntity(LATLTileEntitySimpleLamppost.class, (String)"TileESLamppost");
        GameRegistry.registerTileEntity(LATLTileEntityTrafficLight.class, (String)"TileETrafficLight");
        GameRegistry.registerTileEntity(LATLTileEntityPoleHor.class, (String)"TileEPoleHor");
        GameRegistry.registerTileEntity(LATLTileEntityPoleVer.class, (String)"TileEPoleVer");
        GameRegistry.registerTileEntity(LATLTileEntityPoleKnick.class, (String)"TileEPoleKnick");
        GameRegistry.registerTileEntity(LATLTileEntityTrafficLightHang.class, (String)"TileETrafficLightHang");
        GameRegistry.registerTileEntity(LATLTileEntityTrafficLightOnwall.class, (String)"TileETrafficLightOnwall");
        GameRegistry.registerTileEntity(RRTileEntityArmL.class, (String)"TileERRArmL");
        GameRegistry.registerTileEntity(RRTileEntityArmM.class, (String)"TileERRArmM");
        GameRegistry.registerTileEntity(RRTileEntityArmS.class, (String)"TileERRArmS");
        GameRegistry.registerTileEntity(RRTileEntityCrossLamps.class, (String)"TileERRCrossLamps");
        GameRegistry.registerTileEntity(RRTileEntityCrossSign.class, (String)"TileERRSign");
        GameRegistry.registerTileEntity(RRTileEntityCrossSignPole.class, (String)"TileERRSignPole");
        GameRegistry.registerTileEntity(RRTileEntityPoleStub.class, (String)"TileERRStub");
        proxy.registerRenderInformation();
    }

    @Mod.EventHandler
    public void postInitialise(FMLPostInitializationEvent evt) {
    }

    static {
        tabLATL = new CreativeTabs("tabLATL"){

            @SideOnly(value=Side.CLIENT)
            public Item getTabIconItem() {
                return itemTrafficLight;
            }
        };
    }
}

