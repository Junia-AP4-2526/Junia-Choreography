package com.jad.choreography.handler;

import com.jad.choreography.IChoreography;
import com.jad.choreography.ISpectacle;

public class DateSpectacleHandler extends AbstractChoreographyHandler {

    @Override
    protected boolean realHandle(final IChoreography choreography) {

        for (ISpectacle spectacle : choreography.getSpectacles()) {
            if (spectacle.getDate().before(choreography.getCreationDate())) {
                return false;
            }
        }

        return true;
    }

    @Override
    protected boolean matches(final IChoreography choreography) {
        return !choreography.getSpectacles().isEmpty();
    }
}
