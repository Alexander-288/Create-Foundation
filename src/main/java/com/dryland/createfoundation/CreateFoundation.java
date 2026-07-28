package com.dryland.createfoundation;

import com.dryland.createfoundation.registry.CFBlocks;
import com.dryland.createfoundation.registry.CFItems;
import com.dryland.createfoundation.util.IntegrationManager;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.slf4j.Logger;

@Mod(CreateFoundation.MOD_ID)
public class CreateFoundation {

    public static final String MOD_ID = "createfoundation";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CreateFoundation(IEventBus modEventBus) {
        // Register our blocks and items with NeoForge's deferred register system.
        // This queues them up so they're added to the game at the right time during startup.
        CFBlocks.BLOCKS.register(modEventBus);
        CFItems.ITEMS.register(modEventBus);

        // Listen for the common setup event, which runs after all mods have registered
        // their content — safe place to check which addons are present.
        modEventBus.addListener(this::commonSetup);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        IntegrationManager.init();
    }
}
