package me.skylartotachi.solaresther.client;

import me.skylartotachi.solaresther.gui.SolarestherScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

public class SolarestherClient implements ClientModInitializer {

    private boolean wasPressed = false;

    @Override
    public void onInitializeClient() {

        ClientTickEvents.END_CLIENT_TICK.register(client -> {

            if (client.player == null || client.getWindow() == null) {
                return;
            }

            long window = client.getWindow().getHandle();

            boolean pressed = GLFW.glfwGetKey(window, GLFW.GLFW_KEY_RIGHT_SHIFT)
                    == GLFW.GLFW_PRESS;

            if (pressed && !wasPressed) {
                MinecraftClient.getInstance().setScreen(new SolarestherScreen());
            }

            wasPressed = pressed;
        });
    }
}