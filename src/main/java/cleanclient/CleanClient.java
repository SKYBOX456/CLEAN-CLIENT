package cleanclient;

import cpw.mods.fml.client.registry.ClientRegistry;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.common.MinecraftForge;
import org.lwjgl.input.Keyboard;

@Mod(
    modid = CleanClient.MODID,
    name = CleanClient.NAME,
    version = CleanClient.VERSION,
    acceptedMinecraftVersions = "[1.7.2]"
)
public class CleanClient {
    public static final String MODID = "cleanclient";
    public static final String NAME = "CLEAN CLIENT";
    public static final String VERSION = "0.4.0";

    public static SprintToggle SPRINT;
    public static boolean HUD_ENABLED = true;
    public static KeyBinding MENU_KEY;

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(new ClientHud());

        SPRINT = new SprintToggle();
        SPRINT.register();

        MENU_KEY = new KeyBinding(
            "key.cleanclient.openMenu",
            Keyboard.KEY_RSHIFT,
            "key.categories.cleanclient"
        );
        ClientRegistry.registerKeyBinding(MENU_KEY);

        ClientController controller = new ClientController();
        cpw.mods.fml.common.FMLCommonHandler.instance().bus().register(controller);
    }
}
