package cleanclient;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;

@SideOnly(Side.CLIENT)
public class ClientController {
    private final Minecraft mc = Minecraft.getMinecraft();

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END || mc.thePlayer == null) {
            return;
        }

        if (CleanClient.MENU_KEY != null && CleanClient.MENU_KEY.isPressed()
                && mc.currentScreen == null) {
            mc.displayGuiScreen(new CleanClientGui());
        }
    }
}
