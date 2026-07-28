package com.dryland.createfoundation.util;

import com.dryland.createfoundation.CreateFoundation;
import com.dryland.createfoundation.integrations.aeronautics.AeronauticsIntegration;
import com.dryland.createfoundation.integrations.cctweaked.CCTweakedIntegration;
import com.dryland.createfoundation.integrations.numismatics.NumismaticsIntegration;
import com.dryland.createfoundation.integrations.ratatouille.RatatouilleIntegration;
import net.neoforged.fml.ModList;

/**
 * Checks which optional addon mods are loaded and activates the matching
 * integration. Each integration class is only touched if its mod is present —
 * this prevents crashes from missing classes on addon-free installs.
 */
public class IntegrationManager {

    public static void init() {
        if (ModList.get().isLoaded("create_ratatouille")) {
            CreateFoundation.LOGGER.info("[CreateFoundation] Ratatouille detected — loading integration.");
            RatatouilleIntegration.init();
        }

        if (ModList.get().isLoaded("aeronautics")) {
            CreateFoundation.LOGGER.info("[CreateFoundation] Aeronautics detected — loading integration.");
            AeronauticsIntegration.init();
        }

        if (ModList.get().isLoaded("computercraft")) {
            CreateFoundation.LOGGER.info("[CreateFoundation] CC:Tweaked detected — loading integration.");
            CCTweakedIntegration.init();
        }

        if (ModList.get().isLoaded("numismatics")) {
            CreateFoundation.LOGGER.info("[CreateFoundation] Numismatics detected — loading integration.");
            NumismaticsIntegration.init();
        }
    }
}
