package com.jad;

import com.jad.choreography.*;
import com.jad.choreography.handler.*;

import java.util.Date;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Gesture> gestures = List.of(
                new Gesture("Spin", "Spin around quickly", Dynamic.FAST),
                //new Gesture("Jump", "Jump high into the air", Dynamic.HARD),
                new Gesture("Slide", "Slide smoothly across the floor", Dynamic.SOFT),
                new Gesture("Stretch", "Stretch out long", Dynamic.LONG),
                new Gesture("Crouch", "Crouch down low", Dynamic.SHORT),
                new Gesture("Walk", "Walk at a slow pace", Dynamic.SLOW),
                new Gesture("Twist", "Twist your body", Dynamic.FAST),
                new Gesture("Turn", "Turn around", Dynamic.SLOW)
                                        );

        IChoreographer choreographer = new Choreographer("Alice", "Smith");

        List<ISpectacle> spectacles = List.of(
                new Spectacle("Main Theater", new Date(2024 - 1900, 9, 1)),
                new Spectacle("Open Air Stage", new Date(2024 - 1900, 10, 15)),
                new Spectacle("Downtown Arena", new Date(2024 - 1900, 11, 20)),
                new Spectacle("City Park", new Date(2024 - 1900, 12, 5))
                                             );

        IChoreography choreography = new Choreography(choreographer, "Autumn Performance",
                                                      new Date(2024 - 1900, 8, 20));
        choreography.addGesture(gestures.get(0));
        choreography.addGesture(gestures.get(1));
        choreography.addGesture(gestures.get(2));

        choreography.addSpectacle(spectacles.get(0));
        choreography.addSpectacle(spectacles.get(3));

        ChoreographyHandler handler = new AtLeastOneGestureHandler();
        handler.setNextHandler(new NoHardGestureHandler());
        handler.setNextHandler(new DateSpectacleHandler());
        handler.setNextHandler(new TrueHandler());
        System.out.println(handler.handle(choreography) ? "Choreography accepted." : "Choreography rejected.");

    }
}