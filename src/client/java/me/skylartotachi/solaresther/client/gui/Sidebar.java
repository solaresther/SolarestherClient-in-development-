package me.skylartotachi.solaresther.gui;

import me.skylartotachi.solaresther.render.RoundedRenderer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class Sidebar {

    private final int x;
    private final int y;
    private final int width;
    private final int height;

    private final String[] categories = {
            "Combat",
            "Movement",
            "Render",
            "Player",
            "World",
            "Misc",
            "HUD"
    };

    private int selected = 0;

    public Sidebar(int x, int y, int width, int height) {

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
                0xFF252525
        );

        // Search Bar
        RoundedRenderer.drawRoundedRect(
                context,
                x + 8,
                y + 8,
                width - 16,
                18,
                6,
                0xFF303030
        );

        context.drawText(
                MinecraftClient.getInstance().textRenderer,
                "Search...",
                x + 14,
                y + 13,
                0xFF888888,
                false
        );

        int categoryY = y + 42;

        for (int i = 0; i < categories.length; i++) {

            if (i == selected) {

                RoundedRenderer.drawRoundedRect(
                        context,
                        x + 6,
                        categoryY - 3,
                        width - 12,
                        18,
                        6,
                        0xFFEF7AAE
                );

            }

            context.drawText(
                    MinecraftClient.getInstance().textRenderer,
                    categories[i],
                    x + 14,
                    categoryY,
                    0xFFFFFFFF,
                    false
            );

            categoryY += 22;

        }

    }

}