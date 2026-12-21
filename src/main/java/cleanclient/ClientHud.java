package cleanclient;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.lwjgl.input.Keyboard;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.client.event.MouseEvent;

@SideOnly(Side.CLIENT)
public class ClientHud {
    private final Minecraft mc = Minecraft.getMinecraft();
    private final List<Long> leftClicks = new ArrayList<Long>();
    private final List<Long> rightClicks = new ArrayList<Long>();

    @SubscribeEvent
    public void onMouseInput(MouseEvent event) {
        if (!event.buttonstate) {
            return;
        }

        long now = System.currentTimeMillis();
        if (event.button == 0) {
            leftClicks.add(Long.valueOf(now));
        } else if (event.button == 1) {
            rightClicks.add(Long.valueOf(now));
        }
    }

    @SubscribeEvent
    public void onRenderOverlay(RenderGameOverlayEvent.Post event) {
        if (!CleanClient.HUD_ENABLED || event.type != RenderGameOverlayEvent.ElementType.ALL || mc.thePlayer == null) {
            return;
        }

        long now = System.currentTimeMillis();
        removeOldClicks(leftClicks, now);
        removeOldClicks(rightClicks, now);

        int y = 5;
        mc.fontRendererObj.drawStringWithShadow(
            "CLEAN CLIENT  |  FPS: " + Minecraft.getDebugFPS(),
            5, y, 0xFFFFFF
        );

        y += 12;
        mc.fontRendererObj.drawStringWithShadow(
            "CPS  L: " + leftClicks.size() + "  R: " + rightClicks.size(),
            5, y, 0x55FFFF
        );

        y += 12;
        boolean sprintOn = CleanClient.SPRINT != null && CleanClient.SPRINT.isEnabled();
        mc.fontRendererObj.drawStringWithShadow(
            "TOGGLE SPRINT: " + (sprintOn ? "ON" : "OFF") + " [V]",
            5, y, sprintOn ? 0x55FF55 : 0xAAAAAA
        );

        y += 14;
        drawKey("W", Keyboard.KEY_W, 17, y);
        drawKey("A", Keyboard.KEY_A, 5, y + 12);
        drawKey("S", Keyboard.KEY_S, 17, y + 12);
        drawKey("D", Keyboard.KEY_D, 29, y + 12);
        drawKey("SPACE", Keyboard.KEY_SPACE, 5, y + 24);
    }

    private void drawKey(String name, int keyCode, int x, int y) {
        boolean pressed = Keyboard.isKeyDown(keyCode);
        int color = pressed ? 0x55FF55 : 0xFFFFFF;
        mc.fontRendererObj.drawStringWithShadow("[" + name + "]", x, y, color);
    }

    private void removeOldClicks(List<Long> clicks, long now) {
        Iterator<Long> iterator = clicks.iterator();
        while (iterator.hasNext()) {
            if (now - iterator.next().longValue() > 1000L) {
                iterator.remove();
            }
        }
    }
}
