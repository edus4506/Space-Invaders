package com.t04g06.spaceinvaders.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.model.Ship;
import com.t04g06.spaceinvaders.model.Space;

public class ShipController {
    private final Ship ship;
    private final Space space;

    public ShipController(Ship ship, Space space) {
        this.ship = ship;
        this.space = space;
    }

    public void handleInput(KeyStroke key) {
        int x = ship.getPosition().getX();
        int y = ship.getPosition().getY();

        if (key.getKeyType() == KeyType.ArrowLeft) {
            if (x > 0)
                ship.moveLeft();
        }

        if (key.getKeyType() == KeyType.ArrowRight) {
            if (x < space.getWidth() - 7)
                ship.moveRight();
        }

        if (key.getKeyType() == KeyType.ArrowUp) {
            if (y > 0)
                ship.moveUp();
        }

        if (key.getKeyType() == KeyType.ArrowDown) {
            if (y < space.getHeight() - 5)
                ship.moveDown();
        }
    }

    public Ship getShip() {
        return ship;
    }
}