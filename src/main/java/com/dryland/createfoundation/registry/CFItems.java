package com.dryland.createfoundation.registry;

import com.dryland.createfoundation.CreateFoundation;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;

/**
 * All items added by Create: Foundation are registered here.
 * Block items (the item form of a placed block) are also registered here.
 */
public class CFItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(BuiltInRegistries.ITEM, CreateFoundation.MOD_ID);

    // Items will be added here in future steps.
}
