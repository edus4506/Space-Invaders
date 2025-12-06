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

        if (key.getKeyType() == KeyType.ArrowLeft && x > 0) moveLeft();

        else if (key.getKeyType() == KeyType.ArrowRight && x < space.getWidth() - 7) moveRight();

        else if (key.getKeyType() == KeyType.Character) {
            char c = key.getCharacter();
            if ((c == 'a' || c == 'A') && x > 0) moveLeft();
            if ((c == 'd' || c == 'D') && x < space.getWidth() - 7) moveRight();
        }
    }

    public void moveLeft(){
        ship.moveLeft();
    }

    public void moveRight(){
        ship.moveRight();
    }

    public Ship getShip() {
        return ship;
    }
}