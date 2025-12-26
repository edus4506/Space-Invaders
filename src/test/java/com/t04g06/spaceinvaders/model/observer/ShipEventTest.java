package com.t04g06.spaceinvaders.model.observer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShipEventTest {

    @Test
    void constructor_andGetters_work() {
        ShipEvent e = new ShipEvent(ShipEventType.HEALTH_CHANGED, 7);
        assertEquals(ShipEventType.HEALTH_CHANGED, e.getType());
        assertEquals(7, e.getValue());
    }
}
