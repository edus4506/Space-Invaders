package com.t04g06.spaceinvaders.controller;

import com.t04g06.spaceinvaders.controller.strategy.movement.EnemyMovementStrategy;
import com.t04g06.spaceinvaders.controller.strategy.enemyshooting.EnemyShootingStrategy;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.EnemyLevelSpace;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.mockito.Mockito.*;

class EnemyLineControllerTest {

    private EnemyMovementStrategy movementStrategy;
    private EnemyLineController controller;
    private EnemyLevelSpace space;

    private Enemy enemy1;
    private Enemy enemy2;
    private EnemyShootingStrategy shootingStrategy1;
    private EnemyShootingStrategy shootingStrategy2;

    @BeforeEach
    void setUp() {
        movementStrategy = mock(EnemyMovementStrategy.class);
        controller = new EnemyLineController(movementStrategy);

        space = mock(EnemyLevelSpace.class);

        enemy1 = mock(Enemy.class);
        enemy2 = mock(Enemy.class);

        shootingStrategy1 = mock(EnemyShootingStrategy.class);
        shootingStrategy2 = mock(EnemyShootingStrategy.class);

        when(enemy1.getShootingStrategy()).thenReturn(shootingStrategy1);
        when(enemy2.getShootingStrategy()).thenReturn(shootingStrategy2);

        when(space.getEnemies()).thenReturn(List.of(enemy1, enemy2));
    }

    @Test
    void update_shouldCallMovementStrategy() {
        controller.update(space, true);

        verify(movementStrategy)
                .move(eq(space), any(EnemyController.class), eq(true));
    }

    @Test
    void update_shouldCallTryShootForEachEnemy() {
        controller.update(space, false);

        verify(shootingStrategy1)
                .tryShoot(eq(enemy1), eq(space), anyLong());

        verify(shootingStrategy2)
                .tryShoot(eq(enemy2), eq(space), anyLong());
    }

    @Test
    void update_shouldCallTryShootExactlyOncePerEnemy() {
        controller.update(space, true);

        verify(shootingStrategy1, times(1))
                .tryShoot(any(), any(), anyLong());

        verify(shootingStrategy2, times(1))
                .tryShoot(any(), any(), anyLong());
    }
}
