package cleanclient;

import java.io.IOException;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;

@SideOnly(Side.CLIENT)
public class CleanClientGui extends GuiScreen {
    private int page = 0;
    private static final String[] PAGES = {"HOME", "HUD", "MOVEMENT", "SETTINGS"};

    @Override
    public void initGui() {
        this.buttonList.clear();
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();

        int left = Math.max(18, this.width / 2 - 175);
        int top = Math.max(18, this.height / 2 - 105);
        int right = Math.min(this.width - 18, left + 350);
        int bottom = Math.min(this.height - 18, top + 210);

        drawRect(left, top, right, bottom, 0xF20B1018);
        drawRect(left, top, right, top + 3, 0xFF20D9E8);
        drawRect(left, top + 3, left + 104, bottom, 0xFF101923);
        drawRect(left + 104, top + 3, left + 105, bottom, 0xFF263746);

        this.fontRendererObj.drawString("CLEAN", left + 13, top + 16, 0xFFFFFFFF);
        this.fontRendererObj.drawString("CLIENT", left + 13, top + 28, 0xFF20D9E8);
        this.fontRendererObj.drawString("MINECRAFT 1.7.2", left + 13, top + 45, 0xFF8195A8);

        for (int i = 0; i < PAGES.length; i++) {
            int y = top + 68 + i * 27;
            boolean selected = page == i;
            if (selected) {
                drawRect(left + 7, y - 5, left + 97, y + 17, 0xFF183744);
                drawRect(left + 7, y - 5, left + 10, y + 17, 0xFF20D9E8);
            }
            this.fontRendererObj.drawString(PAGES[i], left + 17, y + 2,
                selected ? 0xFF20D9E8 : 0xFFB7C4D0);
        }

        this.fontRendererObj.drawString("CLEAN CLIENT", left + 120, top + 17, 0xFFFFFFFF);
        this.fontRendererObj.drawString("LIGHTWEIGHT  /  PvP UTILITY", left + 120, top + 30, 0xFF8195A8);
        drawRect(left + 120, top + 47, right - 16, top + 48, 0xFF263746);

        if (page == 0) {
            this.fontRendererObj.drawString("Welcome back.", left + 120, top + 65, 0xFFFFFFFF);
            this.fontRendererObj.drawString("Your client is ready for the game.", left + 120, top + 82, 0xFFB7C4D0);
            drawStatus(left + 120, top + 111, "HUD", CleanClient.HUD_ENABLED);
            drawStatus(left + 120, top + 137, "TOGGLE SPRINT", CleanClient.SPRINT != null && CleanClient.SPRINT.isEnabled());
        } else if (page == 1) {
            this.fontRendererObj.drawString("HUD SETTINGS", left + 120, top + 65, 0xFF20D9E8);
            this.fontRendererObj.drawString("Show the on-screen information panel.", left + 120, top + 85, 0xFFB7C4D0);
            drawOption(left + 120, top + 112, right - 16, "HUD OVERLAY", CleanClient.HUD_ENABLED);
            this.fontRendererObj.drawString("Includes CPS, keystrokes and sprint status.", left + 120, top + 143, 0xFF8195A8);
        } else if (page == 2) {
            this.fontRendererObj.drawString("MOVEMENT", left + 120, top + 65, 0xFF20D9E8);
            this.fontRendererObj.drawString("Simple sprint toggle for normal movement.", left + 120, top + 85, 0xFFB7C4D0);
            drawOption(left + 120, top + 112, right - 16, "TOGGLE SPRINT  [V]",
                CleanClient.SPRINT != null && CleanClient.SPRINT.isEnabled());
        } else {
            this.fontRendererObj.drawString("CLIENT INFORMATION", left + 120, top + 65, 0xFF20D9E8);
            this.fontRendererObj.drawString("Version: 0.4.0", left + 120, top + 88, 0xFFB7C4D0);
            this.fontRendererObj.drawString("Minecraft: Java Edition 1.7.2", left + 120, top + 105, 0xFFB7C4D0);
            this.fontRendererObj.drawString("Loader: Minecraft Forge", left + 120, top + 122, 0xFFB7C4D0);
            this.fontRendererObj.drawString("Designed to stay lightweight.", left + 120, top + 151, 0xFF8195A8);
        }

        this.fontRendererObj.drawString("RIGHT SHIFT  -  CLOSE WITH ESC", left + 120, bottom - 18, 0xFF607789);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    private void drawStatus(int x, int y, String name, boolean enabled) {
        this.fontRendererObj.drawString(name, x, y, 0xFFB7C4D0);
        this.fontRendererObj.drawString(enabled ? "ENABLED" : "DISABLED",
            x + 145, y, enabled ? 0xFF20D9E8 : 0xFF8195A8);
    }

    private void drawOption(int left, int top, int right, String label, boolean enabled) {
        drawRect(left, top, right, top + 25, 0xFF15232E);
        this.fontRendererObj.drawString(label, left + 9, top + 9, 0xFFFFFFFF);
        this.fontRendererObj.drawString(enabled ? "ON" : "OFF",
            right - 31, top + 9, enabled ? 0xFF20D9E8 : 0xFF8195A8);
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        super.mouseClicked(mouseX, mouseY, mouseButton);
        if (mouseButton != 0) return;

        int left = Math.max(18, this.width / 2 - 175);
        int top = Math.max(18, this.height / 2 - 105);

        if (mouseX >= left + 7 && mouseX <= left + 100) {
            for (int i = 0; i < PAGES.length; i++) {
                int y = top + 68 + i * 27;
                if (mouseY >= y - 5 && mouseY <= y + 17) {
                    page = i;
                    return;
                }
            }
        }

        if (page == 1 && mouseY >= top + 112 && mouseY <= top + 137
                && mouseX >= left + 120) {
            CleanClient.HUD_ENABLED = !CleanClient.HUD_ENABLED;
        } else if (page == 2 && mouseY >= top + 112 && mouseY <= top + 137
                && mouseX >= left + 120 && CleanClient.SPRINT != null) {
            CleanClient.SPRINT.setEnabled(!CleanClient.SPRINT.isEnabled());
        }
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) throws IOException {
        if (keyCode == 1) {
            this.mc.displayGuiScreen(null);
            return;
        }
        super.keyTyped(typedChar, keyCode);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
