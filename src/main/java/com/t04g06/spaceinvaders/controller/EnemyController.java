package com.t04g06.spaceinvaders.controller;

import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.Position;

public class EnemyController {

    public void moveLeft(Enemy enemy) {
        Position newPos = new Position(enemy.getPosition().x() - 1, enemy.getPosition().y());
        enemy.setPosition(newPos);
    }

    public void moveRight(Enemy enemy) {
        Position newPos = new Position(enemy.getPosition().x() + 1, enemy.getPosition().y());
        enemy.setPosition(newPos);
    }

    public void moveDown(Enemy enemy) {
        Position newPos = new Position(enemy.getPosition().x(), enemy.getPosition().y() + 10);
        enemy.setPosition(newPos);
    }
}
