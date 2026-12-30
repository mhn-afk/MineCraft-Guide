package com.example.minecraftguide;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MineCraftGuide implements ModInitializer {
    public static final String MOD_ID = "minecraftguide";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("MineCraft Guide initialized!");
    }
}
