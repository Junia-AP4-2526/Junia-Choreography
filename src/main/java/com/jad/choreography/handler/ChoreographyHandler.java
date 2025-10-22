package com.jad.choreography.handler;

import com.jad.choreography.IChoreography;

public interface ChoreographyHandler {

    boolean handle(IChoreography choreography);

    void setNextHandler(ChoreographyHandler nextHandler);
}
