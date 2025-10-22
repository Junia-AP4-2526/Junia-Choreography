package com.jad.choreography.handler;

import com.jad.choreography.IChoreography;

public class TrueHandler extends AbstractChoreographyHandler {

    @Override
    protected boolean realHandle(final IChoreography choreography) {
        return true;
    }

    @Override
    protected boolean matches(final IChoreography choreography) {
        return true;
    }
}
