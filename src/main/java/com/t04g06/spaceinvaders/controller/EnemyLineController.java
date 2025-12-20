package com.t04g06.spaceinvaders.controller;

import com.t04g06.spaceinvaders.controller.strategy.movement.EnemyMovementStrategy;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.EnemyLevelSpace;

public class EnemyLineController {

    private final EnemyController enemyController = new EnemyController();
    private final EnemyMovementStrategy movementStrategy;

    public EnemyLineController(EnemyMovementStrategy movementStrategy) {
        this.movementStrategy = movementStrategy;
    }

    public void update(EnemyLevelSpace space, boolean movingLeft) {
        long now =  System.currentTimeMillis();
        movementStrategy.move(space, enemyController, movingLeft);
        for(Enemy e : space.getEnemies()){
            e.getShootingStrategy().tryShoot(e, space, now);
        }
    }
}
