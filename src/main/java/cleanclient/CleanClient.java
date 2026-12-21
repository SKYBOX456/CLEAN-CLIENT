package cleanclient;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.FMLCommonHandler;

@Mod(
    modid = CleanClient.MODID,
    name = CleanClient.NAME,
    version = CleanClient.VERSION,
    acceptedMinecraftVersions = "[1.7.2]"
)
public class CleanClient {
    public static final String MODID = "cleanclient";
    public static final String NAME = "CLEAN CLIENT";
    public static final String VERSION = "0.1.0";

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        if (FMLCommonHandler.instance().getSide().isClient()) {
            FMLCommonHandler.instance().bus().register(new ClientHud());
        }
    }
}
