package com.example.minecraftguide;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

import java.lang.reflect.Method;

public class MineCraftGuideClient implements ClientModInitializer {
    private static final int SDL_KEY_G = 71;
    private static KeyMapping openGuideKey;

    @Override
    public void onInitializeClient() {
        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath(MineCraftGuide.MOD_ID, "main")
        );

        KeyMapping mapping = new KeyMapping(
                "key.minecraftguide.open",
                InputConstants.Type.KEYBOARD,
                SDL_KEY_G,
                category
        );

        openGuideKey = registerMapping(mapping);

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuideKey.consumeClick()) {
                if (client.player != null) {
                    openGuideScreen(client);
                }
            }
        });
    }

    private static KeyMapping registerMapping(KeyMapping mapping) {
        for (String name : new String[]{"registerKeyMapping", "register", "registerKeyBinding"}) {
            try {
                Method m = KeyMappingHelper.class.getMethod(name, KeyMapping.class);
                Object result = m.invoke(null, mapping);
                return result instanceof KeyMapping km ? km : mapping;
            } catch (ReflectiveOperationException ignored) {
            }
        }
        MineCraftGuide.LOGGER.warn("Could not find KeyMappingHelper register method; keybind may not appear in Controls.");
        return mapping;
    }

    private static void openGuideScreen(Object client) {
        GuideScreen screen = new GuideScreen();
        for (String fieldName : new String[]{"gui", "screenManager"}) {
            try {
                var field = client.getClass().getField(fieldName);
                Object manager = field.get(client);
                if (manager != null) {
                    Method setScreen = manager.getClass().getMethod("setScreen", net.minecraft.client.gui.screens.Screen.class);
                    setScreen.invoke(manager, screen);
                    return;
                }
            } catch (ReflectiveOperationException ignored) {
            }
        }
        for (String methodName : new String[]{"setScreen", "openScreen"}) {
            try {
                Method m = client.getClass().getMethod(methodName, net.minecraft.client.gui.screens.Screen.class);
                m.invoke(client, screen);
                return;
            } catch (ReflectiveOperationException ignored) {
            }
        }
        MineCraftGuide.LOGGER.warn("Could not find a screen setter on Minecraft client.");
    }
}
