package cleanclient;

import cpw.mods.fml.client.registry.ClientRegistry;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.input.Keyboard;

@SideOnly(Side.CLIENT)
public class SprintToggle {
    private final Minecraft mc = Minecraft.getMinecraft();
    private final KeyBinding toggleKey = new KeyBinding(
        "key.cleanclient.toggleSprint",
        Keyboard.KEY_V,
        "key.categories.cleanclient"
    );

    private boolean enabled = false;

    public void register() {
        ClientRegistry.registerKeyBinding(toggleKey);
        FMLCommonHandler.instance().bus().register(this);
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        if (mc.thePlayer == null) {
            enabled = false;
            return;
        }

        if (toggleKey.isPressed()) {
            setEnabled(!enabled);
        }

        mc.thePlayer.setSprinting(enabled);
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean value) {
        enabled = value;
        if (!enabled && mc.thePlayer != null) {
            mc.thePlayer.setSprinting(false);
        }
    }
}
