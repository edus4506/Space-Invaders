package com.t04g06.spaceinvaders.model.observer;

public class ShipEvent {

    private final ShipEventType type;
    private final int value;

    public ShipEvent(ShipEventType type, int value) {
        this.type = type;
        this.value = value;
    }

    public ShipEventType getType() {
        return type;
    }

    public int getValue() {
        return value;
    }
}
