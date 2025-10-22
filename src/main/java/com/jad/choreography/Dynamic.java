package com.jad.choreography;

public enum Dynamic {
    FAST("Rapide"),
    SLOW("Lent"),
    HARD("Brusque"),
    SOFT("Doux"),
    LONG("Long"),
    SHORT("Court");

    private String name;

    Dynamic(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

}