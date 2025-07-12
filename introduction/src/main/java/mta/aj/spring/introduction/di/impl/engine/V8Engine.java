package mta.aj.spring.introduction.di.impl.engine;

import mta.aj.spring.introduction.di.api.Engine;

public class V8Engine implements Engine {
    private int volume;
    private int cylinder;

    public V8Engine(int volume) {
        this.volume = volume;
    }

    public int getVolume() {
        return volume;
    }

    public int getCylinder() {
        return 8;
    }

    @Override
    public String toString() {
        return "V8Engine{" +
                "volume=" + volume +
                ", cylinder=" + cylinder +
                '}';
    }
}
