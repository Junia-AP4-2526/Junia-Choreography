package com.jad.choreography;

public class Choreographer implements IChoreographer{

    private final String firstName;
    private final String lastName;

    public Choreographer(final String firstName, final String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }


    @Override
    public String getFirstName() {
        return this.firstName;
    }

    @Override
    public String getLastName() {
        return this.lastName;
    }
}
