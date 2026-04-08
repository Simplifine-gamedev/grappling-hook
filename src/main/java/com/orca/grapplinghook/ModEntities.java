package com.orca.grapplinghook;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModEntities {
    public static final EntityType<HookEntity> HOOK_ENTITY = Registry.register(
        Registries.ENTITY_TYPE,
        Identifier.of(GrapplingHookMod.MOD_ID, "hook"),
        FabricEntityTypeBuilder.<HookEntity>create(SpawnGroup.MISC, HookEntity::new)
            .dimensions(EntityDimensions.fixed(0.25f, 0.25f))
            .trackRangeBlocks(64)
            .trackedUpdateRate(10)
            .build()
    );

    public static void register() {
        GrapplingHookMod.LOGGER.info("Registered entities for " + GrapplingHookMod.MOD_ID);
    }
}
