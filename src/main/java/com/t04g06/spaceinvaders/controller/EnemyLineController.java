package com.t04g06.spaceinvaders.controller;

import com.t04g06.spaceinvaders.controller.strategy.EnemyMovementStrategy;
import com.t04g06.spaceinvaders.model.EnemyLevelSpace;

public class EnemyLineController {

    private final EnemyController enemyController = new EnemyController();
    private EnemyMovementStrategy movementStrategy;

    public EnemyLineController(EnemyMovementStrategy movementStrategy) {
        this.movementStrategy = movementStrategy;
    }

    public void setMovementStrategy(EnemyMovementStrategy movementStrategy) {
        this.movementStrategy = movementStrategy;
    }

    public void update(EnemyLevelSpace space, boolean movingLeft) {
        movementStrategy.move(space, enemyController);
    }
}
