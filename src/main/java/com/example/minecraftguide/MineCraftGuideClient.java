package com.example.minecraftguide;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public class MineCraftGuideClient implements ClientModInitializer {
    private static KeyMapping openGuideKey;

    @Override
    public void onInitializeClient() {
        openGuideKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.minecraftguide.open",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_G,
                KeyMapping.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuideKey.consumeClick()) {
                if (client.player != null) {
                    client.setScreen(new GuideScreen());
                }
            }
        });
    }
}
