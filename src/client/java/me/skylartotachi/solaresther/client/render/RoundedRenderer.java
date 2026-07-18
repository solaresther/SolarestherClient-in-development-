package me.skylartotachi.solaresther.render;

import net.minecraft.client.gui.DrawContext;

public final class RoundedRenderer {

    private RoundedRenderer() {
    }

    /**
     * Temporary rounded rectangle.
     *
     * Right now this simply draws a normal rectangle so the project
     * continues to compile while we build the rest of the GUI.
     *
     * Later we'll replace this with a real rounded renderer.
     */
    public static void drawRoundedRect(
            DrawContext context,
            int x,
            int y,
            int width,
            int height,
            int radius,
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

    /**
     * Temporary shadow.
     */
    public static void drawShadow(
            DrawContext context,
            int x,
            int y,
            int width,
            int height
    ) {
        // We'll implement shadows later.
    }

    /**
     * Temporary glow.
     */
    public static void drawGlow(
            DrawContext context,
            int x,
            int y,
            int width,
            int height,
            int color
    ) {
        // Strawberry lemonade glow will go here later.
    }
}