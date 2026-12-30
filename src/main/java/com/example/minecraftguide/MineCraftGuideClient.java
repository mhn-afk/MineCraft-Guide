package com.example.minecraftguide;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

public class MineCraftGuideClient implements ClientModInitializer {
    private static final int GLFW_KEY_G = 71;
    private static KeyMapping openGuideKey;

    @Override
    public void onInitializeClient() {
        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath(MineCraftGuide.MOD_ID, "main")
        );

        openGuideKey = KeyMappingHelper.registerKeyBinding(new KeyMapping(
                "key.minecraftguide.open",
                InputConstants.Type.KEYSYM,
                GLFW_KEY_G,
                category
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
