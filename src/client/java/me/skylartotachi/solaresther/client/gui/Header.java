package me.skylartotachi.solaresther.gui;

import me.skylartotachi.solaresther.render.RoundedRenderer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class Header {

    private final int x;
    private final int y;
    private final int width;
    private final int height;

    public Header(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void render(DrawContext context) {

        RoundedRenderer.drawRoundedRect(
                context,
                x,
                y,
                width,
                height,
                8,
                0xFF2B2B2B
        );

        // Temporary pink logo
        context.fill(
                x + 8,
                y + 4,
                x + 24,
                y + 20,
                0xFFFF69B4
        );

        context.drawText(
                MinecraftClient.getInstance().textRenderer,
                "Solaresther",
                x + 30,
                y + 8,
                0xFFFFFFFF,
                false
        );

        context.drawText(
                MinecraftClient.getInstance().textRenderer,
                "v0.1 Alpha",
                x + width - 70,
                y + 8,
                0xFFAAAAAA,
                false
        );
    }
}