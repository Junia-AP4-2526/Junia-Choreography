package com.jad.choreography;

import java.util.Date;

public class Spectacle implements ISpectacle {

    private final String area;
    private final Date date;

    public Spectacle(final String area, final Date date) {
        this.area = area;
        this.date = date;
    }

    @Override
    public Date getDate() {
        return this.date;
    }

    @Override
    public String getArea() {
        return this.area;
    }
}
