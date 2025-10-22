package com.jad.choreography;

public class Gesture implements IGesture {

    private final String name;
    private final String description;
    private final Dynamic dynamic;

    public Gesture(final String name, final String description, final Dynamic dynamic) {
        this.name = name;
        this.description = description;
        this.dynamic = dynamic;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getDescription() {
        return this.description;
    }

    @Override
    public Dynamic getDynamic() {
        return this.dynamic;
    }
}
