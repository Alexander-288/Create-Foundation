package com.dryland.createfoundation.registry;

import com.dryland.createfoundation.CreateFoundation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * All blocks added by Create: Foundation are registered here.
 *
 * DeferredRegister queues entries and hands them to NeoForge at the correct
 * moment during startup. We never call Registry.register() directly.
 */
public class CFBlocks {

    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(BuiltInRegistries.BLOCK, CreateFoundation.MOD_ID);

    // Blocks will be added here in future steps, e.g.:
    // public static final DeferredHolder<Block, CrankCogBlock> SMALL_CRANK_COG =
    //     BLOCKS.register("small_crank_cog", CrankCogBlock::new);
}
