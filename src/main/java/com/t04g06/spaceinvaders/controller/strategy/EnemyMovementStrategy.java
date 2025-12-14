package com.t04g06.spaceinvaders.controller.strategy;

import com.t04g06.spaceinvaders.controller.EnemyController;
import com.t04g06.spaceinvaders.model.EnemyLevelSpace;

public interface EnemyMovementStrategy {
    void move(EnemyLevelSpace space, EnemyController controller);
}
