package com.t04g06.spaceinvaders.controller;

import com.t04g06.spaceinvaders.model.LevelSpace;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.model.Ship;
import com.t04g06.spaceinvaders.model.levels.space.LevelOneSpace;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShipControllerTest {

    private ShipController controller;
    private Ship ship;

    @BeforeEach
    void setUp() {
        controller = new ShipController();
        ship = new Ship(10, 5, 3);
    }

    @Test
    void movesLeftWithinBounds() {
        controller.moveLeft(ship, 0);
        assertEquals(9, ship.getPosition().x());
    }

    @Test
    void doesNotMoveLeftPastMinX() {
        ship.setPosition(new Position(0, 5));
        controller.moveLeft(ship, 0);
        assertEquals(0, ship.getPosition().x());
    }

    @Test
    void movesRightWithinBounds() {
        controller.moveRight(ship, 20);
        assertEquals(11, ship.getPosition().x());
    }

    @Test
    void doesNotMoveRightPastMaxX() {
        ship.setPosition(new Position(20, 5));
        controller.moveRight(ship, 20);
        assertEquals(20, ship.getPosition().x());
    }

    @Test
    void shootDelegatesToShootingStrategy() {
        LevelSpace space = new LevelOneSpace(100, 50);

        int bulletsBefore = space.getBullets().size();

        controller.shoot(space);

        assertTrue(space.getBullets().size() > bulletsBefore);
    }
}
