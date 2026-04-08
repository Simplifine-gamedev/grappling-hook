package com.orca.grapplinghook;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item GRAPPLING_HOOK = new GrapplingHookItem(new Item.Settings().maxCount(1));

    public static void register() {
        Registry.register(Registries.ITEM, Identifier.of(GrapplingHookMod.MOD_ID, "grappling_hook"), GRAPPLING_HOOK);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.add(GRAPPLING_HOOK);
        });

        GrapplingHookMod.LOGGER.info("Registered items for " + GrapplingHookMod.MOD_ID);
    }
}
