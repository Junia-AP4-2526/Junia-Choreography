package com.jad.choreography.handler;

import com.jad.choreography.Dynamic;
import com.jad.choreography.IChoreography;

public class NoHardGestureHandler extends AbstractChoreographyHandler {

    @Override
    protected boolean realHandle(final IChoreography choreography) {
        return choreography.getGestures().stream()
                .noneMatch(gesture -> gesture.getDynamic() == Dynamic.HARD);
    }

    @Override
    protected boolean matches(final IChoreography choreography) {
        return true;
    }

}
