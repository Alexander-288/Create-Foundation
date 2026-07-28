package com.dryland.createfoundation.mixin;

import com.dryland.createfoundation.content.kinetics.ClutchMode;
import com.dryland.createfoundation.util.IClutchModeHolder;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.CenteredSideValueBoxTransform;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollOptionBehaviour;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

// addBehaviours lives in KineticBlockEntity (not overridden in ClutchBlockEntity),
// so we target this class and guard with an instanceof check.
@Mixin(KineticBlockEntity.class)
public abstract class KineticBlockEntityMixin {

    @Inject(method = "addBehaviours", at = @At("TAIL"), remap = false)
    private void cf$addClutchModeBehaviour(List<BlockEntityBehaviour> behaviours, CallbackInfo ci) {
        if (!(this instanceof IClutchModeHolder holder)) return;

        ScrollOptionBehaviour<ClutchMode> mode = new ScrollOptionBehaviour<>(
            ClutchMode.class,
            Component.translatable("createfoundation.clutch.mode"),
            (SmartBlockEntity) (Object) this,
            // Clutch uses AXIS (not FACING) — hide box on the two shaft-end faces, show on 4 sides.
            new CenteredSideValueBoxTransform(
                (state, dir) -> dir.getAxis() != state.getValue(BlockStateProperties.AXIS)
            )
        );

        // Force kinetic re-propagation whenever the mode is changed via scroll.
        mode.withCallback(i -> {
            KineticBlockEntity be = (KineticBlockEntity) (Object) this;
            if (be.getLevel() == null || be.getLevel().isClientSide) return;
            BlockPos src = be.source;
            // Only reconnect if we have an upstream source — removeSource without a
            // following setSource would permanently disconnect the clutch.
            if (src != null) {
                be.removeSource();
                // setSource re-evaluates getRotationSpeedModifier and propagates
                // the new speed downstream to all connected shafts.
                be.setSource(src);
            }
            ((SmartBlockEntity) (Object) this).sendData();
        });

        holder.createfoundation$setMode(mode);
        behaviours.add(mode);
    }
}
