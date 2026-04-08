package com.orca.grapplinghook;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GrapplingHookMod implements ModInitializer {
    public static final String MOD_ID = "grapplinghook";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModItems.register();
        ModEntities.register();
        LOGGER.info("Grappling Hook mod initialized!");
    }
}
