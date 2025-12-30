package com.t04g06.spaceinvaders.model.levels;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.EnemyLineController;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.EnemyLevelSpace;
import com.t04g06.spaceinvaders.model.levels.line.EnemyLineCreator;
import com.t04g06.spaceinvaders.model.levels.wave.EnemyWaveManager;
import com.t04g06.spaceinvaders.model.levels.wave.WaveCompletionHandler;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;

class EnemyWaveManagerTest {

    private EnemyWaveManager manager;
    private EnemyLineController controller;
    private EnemyLineCreator lineCreator;
    private WaveCompletionHandler completionHandler;
    private EnemyLevelSpace space;
    private Game game;

    @BeforeEach
    void setUp() {
        controller = mock(EnemyLineController.class);
        lineCreator = mock(EnemyLineCreator.class);
        completionHandler = mock(WaveCompletionHandler.class);
        manager = new EnemyWaveManager(controller, completionHandler, lineCreator);

        space = mock(EnemyLevelSpace.class);
        game = mock(Game.class);

        when(space.getEnemies()).thenReturn(new ArrayList<>());
        when(space.getEnemyLineCount()).thenReturn(3);
        when(space.getShip()).thenReturn(mock(com.t04g06.spaceinvaders.model.Ship.class));
    }

    @Test
    void testReset() {
        manager.reset();
    }

    @Test
    void testUpdateCreatesLineWhenEnemiesEmpty() {
        List<Enemy> emptyEnemies = new ArrayList<>();
        when(space.getEnemies()).thenReturn(emptyEnemies);

        manager.update(space, game);

        verify(lineCreator).createLine(space, 0);
        verify(controller).update(space, true);
    }

    @Test
    void testUpdateCallsCompletionHandlerWhenAllWavesCleared() {

        when(space.getEnemies()).thenReturn(new ArrayList<>());
        when(space.getEnemyLineCount()).thenReturn(0);

        manager.update(space, game);

        verify(completionHandler).onAllWavesCleared(game);
        verifyNoMoreInteractions(controller, lineCreator);
    }

    @Test
    void testUpdateMovesEnemiesAndFlipsDirectionOnYChange() {
        com.t04g06.spaceinvaders.model.Ship ship = mock(com.t04g06.spaceinvaders.model.Ship.class);
        when(ship.getPosition()).thenReturn(new com.t04g06.spaceinvaders.model.Position(0, 22));
        when(space.getShip()).thenReturn(ship);

        com.t04g06.spaceinvaders.model.Position enemyPos = mock(com.t04g06.spaceinvaders.model.Position.class);
        when(enemyPos.y()).thenReturn(23);
        Enemy enemy = mock(Enemy.class);
        when(enemy.getPosition()).thenReturn(enemyPos);

        List<Enemy> enemies = new ArrayList<>();
        enemies.add(enemy);
        when(space.getEnemies()).thenReturn(enemies);

        manager.update(space, game);

        verify(controller).update(eq(space), anyBoolean());
    }


    @Test
    void testUpdateTriggersGameOverWhenEnemyReachesShip() {
        com.t04g06.spaceinvaders.model.Ship ship = mock(com.t04g06.spaceinvaders.model.Ship.class);
        when(ship.getPosition()).thenReturn(new com.t04g06.spaceinvaders.model.Position(0, 20));
        when(space.getShip()).thenReturn(ship);

        com.t04g06.spaceinvaders.model.Position enemyPos = mock(com.t04g06.spaceinvaders.model.Position.class);
        when(enemyPos.y()).thenReturn(16);
        Enemy enemy = mock(Enemy.class);
        when(enemy.getPosition()).thenReturn(enemyPos);

        List<Enemy> enemies = new ArrayList<>();
        enemies.add(enemy);
        when(space.getEnemies()).thenReturn(enemies);

        manager.update(space, game);

        verify(controller).update(eq(space), anyBoolean());
    }

}
