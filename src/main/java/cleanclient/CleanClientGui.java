package cleanclient;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

@SideOnly(Side.CLIENT)
public class CleanClientGui extends GuiScreen {

    @Override
    public void initGui() {
        this.buttonList.clear();
        int center = this.width / 2;
        int top = this.height / 2 - 35;

        this.buttonList.add(new GuiButton(
            0, center - 100, top, 200, 20,
            "Toggle Sprint: " + (CleanClient.SPRINT.isEnabled() ? "ON" : "OFF")
        ));
        this.buttonList.add(new GuiButton(
            1, center - 100, top + 25, 200, 20,
            "HUD: " + (CleanClient.HUD_ENABLED ? "ON" : "OFF")
        ));
        this.buttonList.add(new GuiButton(
            2, center - 100, top + 55, 200, 20, "Fechar"
        ));
    }

    @Override
    protected void actionPerformed(GuiButton button) {
        if (button.id == 0) {
            CleanClient.SPRINT.setEnabled(!CleanClient.SPRINT.isEnabled());
            this.initGui();
        } else if (button.id == 1) {
            CleanClient.HUD_ENABLED = !CleanClient.HUD_ENABLED;
            this.initGui();
        } else if (button.id == 2) {
            this.mc.displayGuiScreen(null);
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRendererObj, "CLEAN CLIENT", this.width / 2,
            this.height / 2 - 65, 0xFFFFFF);
        this.drawCenteredString(this.fontRendererObj, "Configuracoes", this.width / 2,
            this.height / 2 - 53, 0xAAAAAA);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
