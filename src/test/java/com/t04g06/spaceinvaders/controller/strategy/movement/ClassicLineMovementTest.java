package com.t04g06.spaceinvaders.controller.strategy.movement;

import com.t04g06.spaceinvaders.controller.EnemyController;
import com.t04g06.spaceinvaders.model.EnemyLevelSpace;
import com.t04g06.spaceinvaders.model.enemytypes.BasicEnemy;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.mockito.Mockito.*;

class ClassicLineMovementTest {

    @Test
    void move_whenEnemiesEmpty_doesNothing() {
        EnemyLevelSpace space = mock(EnemyLevelSpace.class);
        when(space.getEnemies()).thenReturn(List.of());

        EnemyController controller = mock(EnemyController.class);

        new ClassicLineMovement().move(space, controller, true);

        verifyNoInteractions(controller);
    }

    @Test
    void move_whenDelayNotPassed_doesNothing() {
        EnemyLevelSpace space = mock(EnemyLevelSpace.class);
        EnemyController controller = mock(EnemyController.class);

        BasicEnemy e = new BasicEnemy(50, 10);
        long now = System.currentTimeMillis();
        e.setLastMove(now);

        when(space.getEnemies()).thenReturn(List.of(e));
        when(space.getEnemyMoveDelayModifier()).thenReturn(0L);

        new ClassicLineMovement().move(space, controller, true);

        verifyNoInteractions(controller);
    }

    @Test
    void move_movingLeft_andNotNearMin_movesAllLeft_andUpdatesLastMove() {
        EnemyLevelSpace space = mock(EnemyLevelSpace.class);
        EnemyController controller = mock(EnemyController.class);

        BasicEnemy e1 = new BasicEnemy(50, 10);
        BasicEnemy e2 = new BasicEnemy(70, 10);
        e1.setLastMove(0);

        when(space.getEnemies()).thenReturn(List.of(e1, e2));
        when(space.getEnemyMoveDelayModifier()).thenReturn(0L);
        when(space.getMinX()).thenReturn(0);

        new ClassicLineMovement().move(space, controller, true);

        verify(controller).moveLeft(e1);
        verify(controller).moveLeft(e2);
        verify(controller, never()).moveDown(any());
        verify(controller, never()).moveRight(any());

        verify(space).getEnemyMoveDelayModifier();
        verify(space).getMinX();
    }

    @Test
    void move_movingLeft_andNearMin_movesAllDown() {
        EnemyLevelSpace space = mock(EnemyLevelSpace.class);
        EnemyController controller = mock(EnemyController.class);

        BasicEnemy e1 = new BasicEnemy(5, 10);
        BasicEnemy e2 = new BasicEnemy(10, 10);
        e1.setLastMove(0);

        when(space.getEnemies()).thenReturn(List.of(e1, e2));
        when(space.getEnemyMoveDelayModifier()).thenReturn(0L);
        when(space.getMinX()).thenReturn(0);

        new ClassicLineMovement().move(space, controller, true);

        verify(controller).moveDown(e1);
        verify(controller).moveDown(e2);
        verify(controller, never()).moveLeft(any());
        verify(controller, never()).moveRight(any());
    }

    @Test
    void move_movingRight_andNotNearMax_movesAllRight() {
        EnemyLevelSpace space = mock(EnemyLevelSpace.class);
        EnemyController controller = mock(EnemyController.class);

        BasicEnemy e1 = new BasicEnemy(50, 10);
        BasicEnemy e2 = new BasicEnemy(70, 10);
        e1.setLastMove(0);

        when(space.getEnemies()).thenReturn(List.of(e1, e2));
        when(space.getEnemyMoveDelayModifier()).thenReturn(0L);
        when(space.getMaxX()).thenReturn(200);

        new ClassicLineMovement().move(space, controller, false);

        verify(controller).moveRight(e1);
        verify(controller).moveRight(e2);
        verify(controller, never()).moveDown(any());
        verify(controller, never()).moveLeft(any());
    }

    @Test
    void move_movingRight_andNearMax_movesAllDown() {
        EnemyLevelSpace space = mock(EnemyLevelSpace.class);
        EnemyController controller = mock(EnemyController.class);

        BasicEnemy e1 = new BasicEnemy(95, 10);
        BasicEnemy e2 = new BasicEnemy(90, 10);
        e1.setLastMove(0);

        when(space.getEnemies()).thenReturn(List.of(e1, e2));
        when(space.getEnemyMoveDelayModifier()).thenReturn(0L);
        when(space.getMaxX()).thenReturn(100);

        new ClassicLineMovement().move(space, controller, false);

        verify(controller).moveDown(e1);
        verify(controller).moveDown(e2);
        verify(controller, never()).moveRight(any());
        verify(controller, never()).moveLeft(any());
    }
}
