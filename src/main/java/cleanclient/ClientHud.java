package cleanclient;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.lwjgl.input.Keyboard;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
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
        mc.fontRenderer.drawStringWithShadow(
            "CLEAN CLIENT  |  1.7.2",
            5, y, 0xFFFFFF
        );

        y += 12;
        mc.fontRenderer.drawStringWithShadow(
            "CPS  L: " + leftClicks.size() + "  R: " + rightClicks.size(),
            5, y, 0x55FFFF
        );

        y += 12;
        boolean sprintOn = CleanClient.SPRINT != null && CleanClient.SPRINT.isEnabled();
        mc.fontRenderer.drawStringWithShadow(
            "TOGGLE SPRINT: " + (sprintOn ? "ON" : "OFF") + " [V]",
            5, y, sprintOn ? 0x55FF55 : 0xAAAAAA
        );

        y += 16;
        drawKey("W", Keyboard.KEY_W, 17, y, false);
        drawKey("A", Keyboard.KEY_A, 5, y + 13, false);
        drawKey("S", Keyboard.KEY_S, 17, y + 13, false);
        drawKey("D", Keyboard.KEY_D, 29, y + 13, false);
        drawKey("SPACE", Keyboard.KEY_SPACE, 5, y + 26, true);
    }

    private void drawKey(String name, int keyCode, int x, int y, boolean wide) {
        boolean pressed = Keyboard.isKeyDown(keyCode);
        int width = wide ? 38 : 11;
        int background = pressed ? 0xCC087F8C : 0xCC202830;
        int border = pressed ? 0xFF55FFFF : 0xFF59636F;
        int textColor = pressed ? 0xFFFFFFFF : 0xFFDFE7EF;

        Gui.drawRect(x, y, x + width, y + 11, border);
        Gui.drawRect(x + 1, y + 1, x + width - 1, y + 10, background);
        int textWidth = mc.fontRenderer.getStringWidth(name);
        mc.fontRenderer.drawStringWithShadow(name, x + (width - textWidth) / 2, y + 2, textColor);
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
