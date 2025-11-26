package com.t04g06.spaceinvaders.controller;

import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.Space;

public class EnemyController {
    private final Enemy enemy;
    private final Space space;
    private boolean control = false;


    public EnemyController(Enemy enemy, Space space) {
        this.enemy = enemy;
        this.space = space;
    }

    public void update() {
        int x = enemy.getPosition().getX();

        if (!control) {
            if (x > space.getMinX() + 5) {
                enemy.moveLeft();
            } else {
                control = true;
                enemy.moveDown();
            }
        }
        else {
            if (x < space.getMaxX() - 5) {
                enemy.moveRight();
            } else {
                control = false;
                enemy.moveDown();
            }
        }
    }
}