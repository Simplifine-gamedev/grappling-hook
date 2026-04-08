package com.orca.grapplinghook;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class GrapplingHookModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.HOOK_ENTITY, HookEntityRenderer::new);
        GrapplingHookMod.LOGGER.info("Grappling Hook client initialized!");
    }
}
