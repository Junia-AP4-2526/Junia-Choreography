package com.jad.choreography;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Choreography implements IChoreography {

    private final IChoreographer choreographer;
    private final List<ISpectacle> spectacles;
    private final List<IGesture> gestures;
    private final String name;
    private final Date creationDate;

    public Choreography(final IChoreographer choreographer, final String name, final Date creationDate) {
        this.choreographer = choreographer;
        this.name = name;
        this.creationDate = creationDate;
        this.spectacles = new ArrayList<>();
        this.gestures = new ArrayList<>();
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public IChoreographer getChoreographer() {
        return this.choreographer;
    }

    @Override
    public Date getCreationDate() {
        return this.creationDate;
    }

    @Override
    public List<IGesture> getGestures() {
        return new ArrayList<>(this.gestures);
    }

    @Override
    public List<ISpectacle> getSpectacles() {
        return new ArrayList<>(this.spectacles);
    }

    @Override
    public void addGesture(final IGesture gesture) {
        this.gestures.add(gesture);
    }

    @Override
    public void addSpectacle(final ISpectacle spectacle) {
        this.spectacles.add(spectacle);
    }
}
