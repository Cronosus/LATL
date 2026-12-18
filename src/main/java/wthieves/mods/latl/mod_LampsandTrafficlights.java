/*     */ package wthieves.mods.latl;
/*     */ 
/*     */ import cpw.mods.fml.common.Mod;
/*     */ import cpw.mods.fml.common.Mod.EventHandler;
/*     */ import cpw.mods.fml.common.Mod.Instance;
/*     */ import cpw.mods.fml.common.ModMetadata;
/*     */ import cpw.mods.fml.common.SidedProxy;
/*     */ import cpw.mods.fml.common.event.FMLPostInitializationEvent;
/*     */ import cpw.mods.fml.common.event.FMLPreInitializationEvent;
/*     */ import cpw.mods.fml.common.network.NetworkRegistry;
/*     */ import cpw.mods.fml.common.network.simpleimpl.SimpleNetworkWrapper;
/*     */ import cpw.mods.fml.common.registry.GameRegistry;
/*     */ import cpw.mods.fml.relauncher.Side;
/*     */ import cpw.mods.fml.relauncher.SideOnly;
/*     */ import java.util.Arrays;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.creativetab.CreativeTabs;
/*     */ import net.minecraft.init.Blocks;
/*     */ import net.minecraft.init.Items;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import wthieves.mods.latl.proxy.CommonProxy;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Mod(modid = "mod_LATL", name = "Lamps and Traffic lights", version = "1.2 Beta")
/*     */ public class mod_LampsandTrafficlights
/*     */ {
/*     */   public static final String modid = "mod_LATL";
/*     */   @SidedProxy(clientSide = "wthieves.mods.latl.proxy.ClientProxy", serverSide = "wthieves.mods.latl.proxy.CommonProxy")
/*     */   public static CommonProxy proxy;
/*     */   @Instance("mod_LampsandTrafficlights")
/*     */   public static mod_LampsandTrafficlights instance;
/*     */   public static SimpleNetworkWrapper networkWrapper;
/*     */   public static int blockLamppostID;
/*     */   public static int itemLamppostID;
/*     */   public static int blockDoubleLamppostID;
/*     */   public static int itemDoubleLamppostID;
/*     */   public static int blockSimpleLamppostID;
/*     */   public static int itemSimpleLamppostID;
/*     */   public static int blockTrafficLightID;
/*     */   public static int blockTrafficLightHangID;
/*     */   public static int blockTrafficLightOnwallID;
/*     */   public static int itemTrafficLightID;
/*     */   public static int blockPoleHorID;
/*     */   public static int itemPoleHorID;
/*     */   public static int blockPoleVerID;
/*     */   public static int itemPoleVerID;
/*     */   public static int blockPoleKnickID;
/*     */   public static int itemPoleKnickID;
/*     */   public static int blockRRArmLID;
/*     */   public static int itemRRArmLID;
/*     */   public static int blockRRArmMID;
/*     */   public static int itemRRArmMID;
/*     */   public static int blockRRArmSID;
/*     */   public static int itemRRArmSID;
/*     */   public static int blockRRCrossLampsID;
/*     */   public static int itemRRCrossLampsID;
/*     */   public static int blockRRCrossSignID;
/*     */   public static int itemRRCrossSignID;
/*     */   public static int blockRRCrossSignWPoleID;
/*     */   public static int itemRRCrossSignWPoleID;
/*     */   public static int blockRRPoleStubID;
/*     */   public static int itemRRPoleStubID;
/*     */   public static int blockRRPoleStubPowID;
/*     */   public static Block blockLamppost;
/*     */   public static Item itemLamppost;
/*     */   public static Block blockDoubleLamppost;
/*     */   public static Item itemDoubleLamppost;
/*     */   public static Block blockSimpleLamppost;
/*     */   public static Item itemSimpleLamppost;
/*     */   public static Block blockTrafficLight;
/*     */   public static Block blockTrafficLightHang;
/*     */   public static Block blockTrafficLightOnwall;
/*     */   public static Item itemTrafficLight;
/*     */   public static Block blockPoleHor;
/*     */   public static Item itemPoleHor;
/*     */   public static Block blockPoleVer;
/*     */   public static Item itemPoleVer;
/*     */   public static Block blockPoleKnick;
/*     */   public static Item itemPoleKnick;
/*     */   public static Block blockRRArmL;
/*     */   public static Item itemRRArmL;
/*     */   public static Block blockRRArmM;
/*     */   public static Item itemRRArmM;
/*     */   public static Block blockRRArmS;
/*     */   public static Item itemRRArmS;
/*     */   public static Block blockRRCrossLamps;
/*     */   public static Item itemRRCrossLamps;
/*     */   public static Block blockRRCrossSign;
/*     */   public static Item itemRRCrossSign;
/*     */   public static Block blockRRCrossSignWPole;
/*     */   public static Item itemRRCrossSignWPole;
/*     */   public static Block blockRRPoleStub;
/*     */   public static Item itemRRPoleStub;
/*     */   
/*     */   public String getVersion() {
/* 140 */     return "1.2 Beta";
/*     */   }
/*     */   
/*     */   @EventHandler
/*     */   public void preInit(FMLPreInitializationEvent event) {
/* 145 */     networkWrapper = NetworkRegistry.INSTANCE.newSimpleChannel("WMobility");
/*     */     
/* 147 */     ModMetadata data = event.getModMetadata();
/* 148 */     data.name = "Lamps and Traffic Lights";
/* 149 */     data.version = "1.2 Beta";
/* 150 */     data.url = "http://wtmods.createaforum.com/general-10/latl-main-download/";
/* 151 */     data.authorList = Arrays.asList(new String[] { "WThieves" });
/* 152 */     data.description = "Adding some infrastructure related objects to the game!";
/* 153 */     data.logoFile = "";
/* 154 */     data.credits = "";
/* 155 */     data.autogenerated = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 201 */     blockLamppost = (new LATLBlockLamppost(blockLamppostID, LATLTileEntityLamppost.class)).func_149663_c("blockLamppost").func_149715_a(1.0F);
/* 202 */     this; itemLamppost = (new LATLItemLamppost(itemLamppostID, blockLamppost)).func_77655_b("itemLamppost").func_77637_a(tabLATL);
/* 203 */     blockDoubleLamppost = (new LATLBlockDoubleLamppost(blockDoubleLamppostID, LATLTileEntityDoubleLamppost.class)).func_149663_c("blockDoubleLamppost").func_149715_a(1.0F);
/* 204 */     this; itemDoubleLamppost = (new LATLItemDoubleLamppost(itemDoubleLamppostID, blockDoubleLamppost)).func_77655_b("itemDoubleLamppost").func_77637_a(tabLATL);
/* 205 */     blockSimpleLamppost = (new LATLBlockSimpleLamppost(blockSimpleLamppostID, LATLTileEntitySimpleLamppost.class)).func_149663_c("blockSimpleLamppost").func_149715_a(1.0F);
/* 206 */     this; itemSimpleLamppost = (new LATLItemSimpleLamppost(itemSimpleLamppostID, blockSimpleLamppost)).func_77655_b("itemSimpleLamppost").func_77637_a(tabLATL);
/* 207 */     blockTrafficLight = (new LATLBlockTrafficLight(blockTrafficLightID, LATLTileEntityTrafficLight.class)).func_149663_c("blockTrafficLight").func_149715_a(1.0F);
/* 208 */     blockTrafficLightHang = (new LATLBlockTrafficLightHang(blockTrafficLightHangID, LATLTileEntityTrafficLightHang.class)).func_149663_c("blockTrafficLightHang").func_149715_a(1.0F);
/* 209 */     blockTrafficLightOnwall = (new LATLBlockTrafficLightOnwall(blockTrafficLightOnwallID, LATLTileEntityTrafficLightOnwall.class)).func_149663_c("blockTrafficLightOnwall").func_149715_a(1.0F);
/* 210 */     this; itemTrafficLight = (new LATLItemTrafficLight(itemTrafficLightID, blockTrafficLight)).func_77655_b("itemTrafficLight").func_77637_a(tabLATL);
/* 211 */     blockPoleHor = (new LATLBlockPoleHor(blockPoleHorID, LATLTileEntityPoleHor.class)).func_149663_c("blockPoleHor").func_149715_a(0.0F);
/* 212 */     this; itemPoleHor = (new LATLItemPoleHor(itemPoleHorID, blockPoleHor)).func_77655_b("itemPoleHor").func_77637_a(tabLATL);
/* 213 */     blockPoleVer = (new LATLBlockPoleVer(blockPoleVerID, LATLTileEntityPoleVer.class)).func_149663_c("blockPoleVer").func_149715_a(0.0F);
/* 214 */     this; itemPoleVer = (new LATLItemPoleVer(itemPoleVerID, blockPoleVer)).func_77655_b("itemPoleVer").func_77637_a(tabLATL);
/* 215 */     blockPoleKnick = (new LATLBlockPoleKnick(blockPoleKnickID, LATLTileEntityPoleKnick.class)).func_149663_c("blockPoleKnick").func_149715_a(0.0F);
/* 216 */     this; itemPoleKnick = (new LATLItemPoleKnick(itemPoleKnickID, blockPoleKnick)).func_77655_b("itemPoleKnick").func_77637_a(tabLATL);
/* 217 */     blockRRArmL = (new RRBlockArmL(blockRRArmLID, RRTileEntityArmL.class)).func_149663_c("rrArmLong");
/* 218 */     this; itemRRArmL = (new RRItemArmL(itemRRArmLID, blockRRArmL)).func_77655_b("itemRRArmL").func_77637_a(tabLATL);
/* 219 */     blockRRArmM = (new RRBlockArmM(blockRRArmMID, RRTileEntityArmM.class)).func_149663_c("rrArmMedium");
/* 220 */     this; itemRRArmM = (new RRItemArmM(itemRRArmMID, blockRRArmM)).func_77655_b("itemRRArmM").func_77637_a(tabLATL);
/* 221 */     blockRRArmS = (new RRBlockArmS(blockRRArmSID, RRTileEntityArmS.class)).func_149663_c("rrArmShort");
/* 222 */     this; itemRRArmS = (new RRItemArmS(itemRRArmSID, blockRRArmS)).func_77655_b("itemRRArmS").func_77637_a(tabLATL);
/* 223 */     blockRRCrossLamps = (new RRBlockCrossLamps(blockRRCrossLampsID, RRTileEntityCrossLamps.class)).func_149663_c("rrCrossLamps");
/* 224 */     this; itemRRCrossLamps = (new RRItemCrossLamps(itemRRCrossLampsID, blockRRCrossLamps)).func_77655_b("itemRRCrossLamps").func_77637_a(tabLATL);
/* 225 */     blockRRCrossSign = (new RRBlockCrossSign(blockRRCrossSignID, RRTileEntityCrossSign.class)).func_149663_c("rrCrossSign");
/* 226 */     this; itemRRCrossSign = (new RRItemCrossSign(itemRRCrossSignID, blockRRCrossSign)).func_77655_b("itemRRCrossSign").func_77637_a(tabLATL);
/* 227 */     blockRRCrossSignWPole = (new RRBlockCrossSignPole(blockRRCrossSignWPoleID, RRTileEntityCrossSignPole.class)).func_149663_c("rrCrossSignPole");
/* 228 */     this; itemRRCrossSignWPole = (new RRItemCrossSignPole(itemRRCrossSignWPoleID, blockRRCrossSignWPole)).func_77655_b("itemRRCrossSignWPole").func_77637_a(tabLATL);
/* 229 */     blockRRPoleStub = (new RRBlockPoleStub(blockRRPoleStubID, RRTileEntityPoleStub.class)).func_149663_c("rrPoleStub");
/* 230 */     this; itemRRPoleStub = (new RRItemPoleStub(itemRRPoleStubID, blockRRPoleStub)).func_77655_b("itemRRPoleStub").func_77637_a(tabLATL);
/*     */     
/* 232 */     GameRegistry.registerItem(itemLamppost, "itemLamppost");
/* 233 */     GameRegistry.registerItem(itemDoubleLamppost, "itemDoubleLamppost");
/* 234 */     GameRegistry.registerItem(itemSimpleLamppost, "itemSimpleLamppost");
/* 235 */     GameRegistry.registerItem(itemTrafficLight, "itemTrafficLight");
/* 236 */     GameRegistry.registerItem(itemPoleHor, "itemPoleHor");
/* 237 */     GameRegistry.registerItem(itemPoleVer, "itemPoleVer");
/* 238 */     GameRegistry.registerItem(itemPoleKnick, "itemPoleKnick");
/* 239 */     GameRegistry.registerItem(itemRRArmL, "itemRRArmL");
/* 240 */     GameRegistry.registerItem(itemRRArmM, "itemRRArmM");
/* 241 */     GameRegistry.registerItem(itemRRArmS, "itemRRArmS");
/* 242 */     GameRegistry.registerItem(itemRRCrossLamps, "itemRRCrossLamps");
/* 243 */     GameRegistry.registerItem(itemRRCrossSign, "itemRRCrossSign");
/* 244 */     GameRegistry.registerItem(itemRRCrossSignWPole, "itemRRCrossSignWPole");
/* 245 */     GameRegistry.registerItem(itemRRPoleStub, "itemRRPoleStub");
/* 246 */     GameRegistry.registerBlock(blockLamppost, "blockLamppost");
/* 247 */     GameRegistry.registerBlock(blockDoubleLamppost, "blockDoubleLamppost");
/* 248 */     GameRegistry.registerBlock(blockSimpleLamppost, "blockSimpleLamppost");
/* 249 */     GameRegistry.registerBlock(blockTrafficLight, "blockTrafficLight");
/* 250 */     GameRegistry.registerBlock(blockTrafficLightHang, "blockTrafficLightHang");
/* 251 */     GameRegistry.registerBlock(blockTrafficLightOnwall, "blockTrafficLightOnwall");
/* 252 */     GameRegistry.registerBlock(blockPoleHor, "blockPoleHor");
/* 253 */     GameRegistry.registerBlock(blockPoleVer, "blockPoleVer");
/* 254 */     GameRegistry.registerBlock(blockPoleKnick, "blockPoleKnick");
/* 255 */     GameRegistry.registerBlock(blockRRArmL, "rrArmLong");
/* 256 */     GameRegistry.registerBlock(blockRRArmM, "rrArmMedium");
/* 257 */     GameRegistry.registerBlock(blockRRArmS, "rrArmShort");
/* 258 */     GameRegistry.registerBlock(blockRRCrossLamps, "rrCrossLamps");
/* 259 */     GameRegistry.registerBlock(blockRRCrossSign, "rrCrossSign");
/* 260 */     GameRegistry.registerBlock(blockRRCrossSignWPole, "rrCrossSignPole");
/* 261 */     GameRegistry.registerBlock(blockRRPoleStub, "rrPoleStub");
/* 262 */     GameRegistry.addRecipe(new ItemStack(itemLamppost, 1), new Object[] { "XXX", "X Y", "X  ", 
/* 263 */           Character.valueOf('X'), new ItemStack(Items.field_151042_j, 1, 0), Character.valueOf('Y'), new ItemStack(Items.field_151114_aO, 1, 0) });
/*     */     
/* 265 */     GameRegistry.addRecipe(new ItemStack(itemDoubleLamppost, 1), new Object[] { "XXX", "YXY", " X ", 
/* 266 */           Character.valueOf('X'), new ItemStack(Items.field_151042_j, 1, 0), Character.valueOf('Y'), new ItemStack(Items.field_151114_aO, 1, 0) });
/*     */     
/* 268 */     GameRegistry.addRecipe(new ItemStack(itemSimpleLamppost, 1), new Object[] { "ZYZ", "BXB", " X ", 
/* 269 */           Character.valueOf('X'), new ItemStack(Items.field_151042_j, 1, 0), Character.valueOf('Y'), new ItemStack(Blocks.field_150478_aa, 1, 0), Character.valueOf('Z'), new ItemStack(Blocks.field_150410_aZ, 1, 0), Character.valueOf('B'), new ItemStack(Items.field_151044_h, 1, 0) });
/*     */     
/* 271 */     GameRegistry.addRecipe(new ItemStack(itemTrafficLight, 1), new Object[] { "XZX", "XYX", "XZX", 
/* 272 */           Character.valueOf('X'), new ItemStack(Items.field_151042_j, 1, 0), Character.valueOf('Y'), new ItemStack(Blocks.field_150478_aa, 1, 0), Character.valueOf('Z'), new ItemStack(Blocks.field_150410_aZ, 1, 0) });
/*     */     
/* 274 */     GameRegistry.addRecipe(new ItemStack(itemPoleHor, 4), new Object[] { "XXX", 
/* 275 */           Character.valueOf('X'), new ItemStack(Items.field_151042_j, 1, 0) });
/*     */     
/* 277 */     GameRegistry.addRecipe(new ItemStack(itemPoleVer, 4), new Object[] { "X", "X", "X", 
/* 278 */           Character.valueOf('X'), new ItemStack(Items.field_151042_j, 1, 0) });
/*     */     
/* 280 */     GameRegistry.addRecipe(new ItemStack(itemPoleKnick, 4), new Object[] { "XXX", " XX", "  X", 
/* 281 */           Character.valueOf('X'), new ItemStack(Items.field_151042_j, 1, 0) });
/*     */     
/* 283 */     GameRegistry.addRecipe(new ItemStack(itemRRArmS, 1), new Object[] { "XYX", "ZZA", "BCZ", 
/* 284 */           Character.valueOf('X'), new ItemStack(Items.field_151100_aR, 1, 1), Character.valueOf('Y'), new ItemStack(Items.field_151100_aR, 1, 15), Character.valueOf('Z'), new ItemStack(Items.field_151042_j, 1, 0), 
/* 285 */           Character.valueOf('B'), new ItemStack(Items.field_151114_aO, 1, 0), Character.valueOf('C'), new ItemStack(Items.field_151137_ax, 1, 0), Character.valueOf('A'), new ItemStack(itemPoleVer, 1, 0) });
/*     */     
/* 287 */     GameRegistry.addRecipe(new ItemStack(itemRRArmM, 1), new Object[] { "XY ", "ZZA", "XY ", 
/* 288 */           Character.valueOf('Z'), new ItemStack(Items.field_151042_j, 1, 0), Character.valueOf('X'), new ItemStack(Items.field_151100_aR, 1, 1), Character.valueOf('Y'), new ItemStack(Items.field_151100_aR, 1, 15), 
/* 289 */           Character.valueOf('A'), new ItemStack(itemRRArmS, 1, 0) });
/*     */     
/* 291 */     GameRegistry.addRecipe(new ItemStack(itemRRArmL, 1), new Object[] { "XY ", "ZZA", "XY ", 
/* 292 */           Character.valueOf('Z'), new ItemStack(Items.field_151042_j, 1, 0), Character.valueOf('X'), new ItemStack(Items.field_151100_aR, 1, 1), Character.valueOf('Y'), new ItemStack(Items.field_151100_aR, 1, 15), 
/* 293 */           Character.valueOf('A'), new ItemStack(itemRRArmM, 1, 0) });
/*     */     
/* 295 */     GameRegistry.addRecipe(new ItemStack(itemRRCrossLamps, 1), new Object[] { "Z Z", "CAC", "B B", 
/* 296 */           Character.valueOf('Z'), new ItemStack(Items.field_151042_j, 1, 0), Character.valueOf('B'), new ItemStack(Items.field_151114_aO, 1, 0), Character.valueOf('C'), new ItemStack(Items.field_151137_ax, 1, 0), 
/* 297 */           Character.valueOf('A'), new ItemStack(itemPoleVer, 1, 0) });
/*     */     
/* 299 */     GameRegistry.addShapelessRecipe(new ItemStack(itemRRCrossSign, 1), new Object[] { Blocks.field_150344_f, new ItemStack(Items.field_151100_aR, 1, 0), new ItemStack(Items.field_151100_aR, 1, 15) });
/* 300 */     GameRegistry.addShapelessRecipe(new ItemStack(itemRRCrossSignWPole, 1), new Object[] { itemRRCrossSign, itemPoleVer });
/* 301 */     GameRegistry.addRecipe(new ItemStack(itemRRPoleStub, 1), new Object[] { " Z ", " Z ", "ZZZ", 
/* 302 */           Character.valueOf('Z'), new ItemStack(Items.field_151042_j, 1, 0) });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 311 */     GameRegistry.registerTileEntity(LATLTileEntityLamppost.class, "TileELamppost");
/* 312 */     GameRegistry.registerTileEntity(LATLTileEntityDoubleLamppost.class, "TileEDLamppost");
/* 313 */     GameRegistry.registerTileEntity(LATLTileEntitySimpleLamppost.class, "TileESLamppost");
/* 314 */     GameRegistry.registerTileEntity(LATLTileEntityTrafficLight.class, "TileETrafficLight");
/* 315 */     GameRegistry.registerTileEntity(LATLTileEntityPoleHor.class, "TileEPoleHor");
/* 316 */     GameRegistry.registerTileEntity(LATLTileEntityPoleVer.class, "TileEPoleVer");
/* 317 */     GameRegistry.registerTileEntity(LATLTileEntityPoleKnick.class, "TileEPoleKnick");
/* 318 */     GameRegistry.registerTileEntity(LATLTileEntityTrafficLightHang.class, "TileETrafficLightHang");
/* 319 */     GameRegistry.registerTileEntity(LATLTileEntityTrafficLightOnwall.class, "TileETrafficLightOnwall");
/* 320 */     GameRegistry.registerTileEntity(RRTileEntityArmL.class, "TileERRArmL");
/* 321 */     GameRegistry.registerTileEntity(RRTileEntityArmM.class, "TileERRArmM");
/* 322 */     GameRegistry.registerTileEntity(RRTileEntityArmS.class, "TileERRArmS");
/* 323 */     GameRegistry.registerTileEntity(RRTileEntityCrossLamps.class, "TileERRCrossLamps");
/* 324 */     GameRegistry.registerTileEntity(RRTileEntityCrossSign.class, "TileERRSign");
/* 325 */     GameRegistry.registerTileEntity(RRTileEntityCrossSignPole.class, "TileERRSignPole");
/* 326 */     GameRegistry.registerTileEntity(RRTileEntityPoleStub.class, "TileERRStub");
/* 327 */     proxy.registerRenderInformation();
/*     */   }
/*     */ 
/*     */   
/*     */   @EventHandler
/*     */   public void postInitialise(FMLPostInitializationEvent evt) {}
/*     */ 
/*     */   
/* 335 */   public static CreativeTabs tabLATL = new CreativeTabs("tabLATL")
/*     */     {
/*     */       @SideOnly(Side.CLIENT)
/*     */       public Item func_78016_d() {
/* 339 */         return mod_LampsandTrafficlights.itemTrafficLight;
/*     */       }
/*     */     };
/*     */ }


/* Location:              P:\H\Downloads\jd-gui-windows-1.6.6\LampsAndTrafficlights-1.2-Minecraft_1.7.10.jar!\wthieves\mods\latl\mod_LampsandTrafficlights.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */