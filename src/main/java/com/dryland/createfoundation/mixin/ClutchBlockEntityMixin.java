package com.dryland.createfoundation.mixin;

import com.dryland.createfoundation.content.kinetics.ClutchMode;
import com.dryland.createfoundation.util.IClutchModeHolder;
import com.simibubi.create.content.kinetics.transmission.ClutchBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollOptionBehaviour;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Implements IClutchModeHolder so KineticBlockEntityMixin can inject the mode behaviour
// and this mixin can read it back in getRotationSpeedModifier.
@Mixin(ClutchBlockEntity.class)
public abstract class ClutchBlockEntityMixin implements IClutchModeHolder {

    @Unique
    private ScrollOptionBehaviour<ClutchMode> createfoundation$mode;

    @Override
    public ScrollOptionBehaviour<ClutchMode> createfoundation$getMode() {
        return createfoundation$mode;
    }

    @Override
    public void createfoundation$setMode(ScrollOptionBehaviour<ClutchMode> mode) {
        this.createfoundation$mode = mode;
    }

    @Inject(method = "getRotationSpeedModifier", at = @At("HEAD"), cancellable = true, remap = false)
    private void cf$invertLogic(Direction face, CallbackInfoReturnable<Float> cir) {
        if (createfoundation$mode == null || createfoundation$mode.get() != ClutchMode.INVERTED)
            return;

        ClutchBlockEntity self = (ClutchBlockEntity) (Object) this;
        boolean powered = self.getBlockState().getValue(BlockStateProperties.POWERED);

        if (self.hasSource() && face != self.getSourceFacing() && powered)
            cir.setReturnValue(1f);
        else if (self.hasSource() && face != self.getSourceFacing() && !powered)
            cir.setReturnValue(0f);
    }
}
