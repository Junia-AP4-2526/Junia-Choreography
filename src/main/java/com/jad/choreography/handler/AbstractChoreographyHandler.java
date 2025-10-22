package com.jad.choreography.handler;

import com.jad.choreography.IChoreography;

public abstract class AbstractChoreographyHandler implements ChoreographyHandler {

    protected ChoreographyHandler nextHandler;

    @Override
    public boolean handle(final IChoreography choreography) {
        if (choreography == null) return false;
        if (this.matches(choreography)) {
            return this.realHandle(choreography) && (this.nextHandler == null || this.nextHandler.handle(choreography));
        } else if (this.nextHandler != null) {
            return this.nextHandler.handle(choreography);
        }
        return false;
    }

    @Override
    public void setNextHandler(ChoreographyHandler nextHandler) {
        if (this.nextHandler != null) {
            this.nextHandler.setNextHandler(nextHandler);
        } else {
            this.nextHandler = nextHandler;
        }

    }

    protected abstract boolean matches(IChoreography choreography);

    protected abstract boolean realHandle(IChoreography choreography);

}
