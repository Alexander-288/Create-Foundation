package com.dryland.createfoundation.content.kinetics;

import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.INamedIconOptions;
import com.simibubi.create.foundation.gui.AllIcons;

public enum ClutchMode implements INamedIconOptions {

    // Powered = passes rotation (default Create behaviour)
    NORMAL("createfoundation.clutch.mode.normal", AllIcons.I_ACTIVE),

    // Powered = blocks rotation (opposite of normal)
    INVERTED("createfoundation.clutch.mode.inverted", AllIcons.I_PASSIVE);

    private final String translationKey;
    private final AllIcons icon;

    ClutchMode(String translationKey, AllIcons icon) {
        this.translationKey = translationKey;
        this.icon = icon;
    }

    @Override
    public AllIcons getIcon() {
        return icon;
    }

    @Override
    public String getTranslationKey() {
        return translationKey;
    }
}
