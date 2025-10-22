package com.jad.choreography.handler;

import com.jad.choreography.IChoreography;

public class AtLeastOneGestureHandler extends AbstractChoreographyHandler {

    @Override
    protected boolean realHandle(final IChoreography choreography) {
        return !choreography.getGestures().isEmpty();
    }

    @Override
    protected boolean matches(final IChoreography choreography) {
        return true;
    }
}
