package com.dryland.createfoundation.util;

import com.dryland.createfoundation.content.kinetics.ClutchMode;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollOptionBehaviour;

public interface IClutchModeHolder {
    ScrollOptionBehaviour<ClutchMode> createfoundation$getMode();
    void createfoundation$setMode(ScrollOptionBehaviour<ClutchMode> mode);
}
