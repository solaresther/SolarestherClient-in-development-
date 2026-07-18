package me.skylartotachi.solaresther.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class SolarestherScreen extends Screen {

    private Panel panel;
    private Header header;
    private Sidebar sidebar;
    private HomePanel homePanel;
    private ActiveModsPanel activeModsPanel;

    public SolarestherScreen() {
        super(Text.literal("Solaresther"));
    }

    @Override
    protected void init() {
        super.init();

        int windowWidth = 360;
        int windowHeight = 220;

        int x = (this.width - windowWidth) / 2;
        int y = (this.height - windowHeight) / 2;

        panel = new Panel(
                x,
                y,
                windowWidth,
                windowHeight,
                8
        );

        header = new Header(
                x,
                y,
                windowWidth,
                24
        );

        sidebar = new Sidebar(
                x,
                y + 24,
                105,
                windowHeight - 48
        );

        homePanel = new HomePanel(
                x + 105,
                y + 24,
                windowWidth - 105,
                windowHeight - 48
        );

        activeModsPanel = new ActiveModsPanel(
                x,
                y + windowHeight - 24,
                windowWidth,
                24
        );
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {

        this.renderBackground(context, mouseX, mouseY, delta);

        panel.render(context);

        header.render(context);

        sidebar.render(context);

        homePanel.render(context);

        activeModsPanel.render(context);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}