package me.skylartotachi.solaresther.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class RenderUtil {

    /**
     * TEMPORARY
     *
     * Minecraft 1.21.11 changed texture rendering.
     * We'll implement proper image rendering next.
     *
     * For now this draws a pink placeholder so the GUI still builds.
     */
    public static void drawImage(
            DrawContext context,
            Object texture,
            int x,
            int y,
            int width,
            int height
    ) {
        context.fill(
                x,
                y,
                x + width,
                y + height,
                0xFFFF69B4
        );
    }

    public static void drawRect(
            DrawContext context,
            int x,
            int y,
            int width,
            int height,
            int color
    ) {
        context.fill(
                x,
                y,
                x + width,
                y + height,
                color
        );
    }

    public static void drawCenteredText(
            DrawContext context,
            String text,
            int centerX,
            int y,
            int color
    ) {

        MinecraftClient client = MinecraftClient.getInstance();

        int textWidth = client.textRenderer.getWidth(text);

        context.drawText(
                client.textRenderer,
                text,
                centerX - textWidth / 2,
                y,
                color,
                false
        );

    }

}