package me.skylartotachi.solaresther.gui.components;

import me.skylartotachi.solaresther.render.RoundedRenderer;
import net.minecraft.client.gui.DrawContext;

public class Panel {

    private int x;
    private int y;
    private int width;
    private int height;
    private int radius;

    public Panel(int x, int y, int width, int height, int radius) {

        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.radius = radius;

    }

    public void render(DrawContext context) {

        RoundedRenderer.drawShadow(
                context,
                x,
                y,
                width,
                height
        );

        RoundedRenderer.drawRoundedRect(
                context,
                x,
                y,
                width,
                height,
                radius,
                0xFF1C1C1C
        );

    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

}