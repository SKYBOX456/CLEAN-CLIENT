package cleanclient;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.common.MinecraftForge;

@Mod(
    modid = CleanClient.MODID,
    name = CleanClient.NAME,
    version = CleanClient.VERSION,
    acceptedMinecraftVersions = "[1.7.2]"
)
public class CleanClient {
    public static final String MODID = "cleanclient";
    public static final String NAME = "CLEAN CLIENT";
    public static final String VERSION = "0.3.0";

    public static SprintToggle SPRINT;

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(new ClientHud());

        SPRINT = new SprintToggle();
        SPRINT.register();
    }
}
