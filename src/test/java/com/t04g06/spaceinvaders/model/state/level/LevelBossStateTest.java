package com.t04g06.spaceinvaders.model.state.level;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.controller.BulletController;
import com.t04g06.spaceinvaders.controller.EnemyLineController;
import com.t04g06.spaceinvaders.controller.command.Command;
import com.t04g06.spaceinvaders.controller.command.InputHandler;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.model.Ship;
import com.t04g06.spaceinvaders.model.levels.LevelBossSpace;
import com.t04g06.spaceinvaders.model.powerups.PowerUpManager;
import com.t04g06.spaceinvaders.view.ScreenViewLevel;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.ArrayList;
import java.util.LinkedList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class LevelBossStateTest {

    @Test
    void constructor_registersObservers_and_bindsKeys() throws Exception {
        Game game = mock(Game.class);
        ScoreManager score = mock(ScoreManager.class);
        PowerUpManager pum = mock(PowerUpManager.class);
        ScreenViewLevel<LevelBossSpace> screen = mock(ScreenViewLevel.class);
        EnemyLineController enemyController = mock(EnemyLineController.class);
        BulletController bulletController = mock(BulletController.class);
        InputHandler input = mock(InputHandler.class);

        LevelBossSpace space = mock(LevelBossSpace.class);
        Ship ship = mock(Ship.class);
        when(space.getShip()).thenReturn(ship);

        new LevelBossState(game, screen, pum, score, space, enemyController, bulletController, input, () -> 1000L);

        verify(ship, times(1)).addObserver(any());
        verify(pum, times(2)).addObserver(any());

        verify(input).bind(eq(KeyType.ArrowLeft), any());
        verify(input).bind(eq(KeyType.ArrowRight), any());
        verify(input).bind(eq('a'), any());
        verify(input).bind(eq('d'), any());
        verify(input).bind(eq('A'), any());
        verify(input).bind(eq('D'), any());
        verify(input).bind(eq(' '), any());
        verify(input).bind(eq(KeyType.Escape), any());
    }

    @Test
    void restartLevel_callsReplayUnlockedPowerUps_and_resetsCooldown() throws Exception {
        Game game = mock(Game.class);
        ScoreManager score = mock(ScoreManager.class);
        PowerUpManager pum = mock(PowerUpManager.class);
        ScreenViewLevel<LevelBossSpace> screen = mock(ScreenViewLevel.class);
        EnemyLineController enemyController = mock(EnemyLineController.class);
        BulletController bulletController = mock(BulletController.class);
        InputHandler input = mock(InputHandler.class);

        LevelBossSpace space = mock(LevelBossSpace.class);
        Ship ship = mock(Ship.class);
        when(space.getShip()).thenReturn(ship);
        when(space.getBullets()).thenReturn(new ArrayList<>());
        when(space.getEnemies()).thenReturn(new LinkedList<>());

        LevelBossState state = new LevelBossState(game, screen, pum, score, space, enemyController, bulletController, input, () -> 1000L);

        state.restartLevel();

        verify(pum).replayUnlockedPowerUps();
        verify(space).setLastShotTime(0);
        verify(space).setCooldownPercent(0.0);
        verify(ship).reset();
    }

    @Test
    void update_setsCooldownPercent_and_callsBulletUpdate_and_draw() throws Exception {
        Game game = mock(Game.class);
        when(game.getTerminalWidth()).thenReturn(80);
        when(game.getTerminalHeight()).thenReturn(24);

        ScoreManager score = mock(ScoreManager.class);
        PowerUpManager pum = mock(PowerUpManager.class);
        ScreenViewLevel<LevelBossSpace> screen = mock(ScreenViewLevel.class);
        EnemyLineController enemyController = mock(EnemyLineController.class);
        BulletController bulletController = mock(BulletController.class);
        InputHandler input = mock(InputHandler.class);

        LevelBossSpace space = mock(LevelBossSpace.class);

        Ship ship = mock(Ship.class);
        when(ship.getShotCooldown()).thenReturn(2000);
        when(ship.getPosition()).thenReturn(new Position(0, 100));
        when(space.getShip()).thenReturn(ship);

        when(space.getLastShotTime()).thenReturn(1000L);
        when(space.getEnemyLineCount()).thenReturn(0);

        Enemy enemy = mock(Enemy.class);
        when(enemy.getPosition()).thenReturn(new Position(0, 0));
        LinkedList<Enemy> enemies = new LinkedList<>();
        enemies.add(enemy);
        when(space.getEnemies()).thenReturn(enemies);

        LevelBossState state = new LevelBossState(game, screen, pum, score, space, enemyController, bulletController, input, () -> 1000L);

        TextGraphics graphics = mock(TextGraphics.class);
        state.update(graphics);

        ArgumentCaptor<Double> cap = ArgumentCaptor.forClass(Double.class);
        verify(space, atLeastOnce()).setCooldownPercent(cap.capture());
        assertTrue(cap.getAllValues().stream().anyMatch(v -> v == 0.0));

        verify(bulletController).update(space);
        verify(screen).draw(eq(graphics), eq(80), eq(24), eq(score), eq(space));
    }

    @Test
    void handleInput_executesCommandWhenNotNull() throws Exception {
        Game game = mock(Game.class);
        ScoreManager score = mock(ScoreManager.class);
        PowerUpManager pum = mock(PowerUpManager.class);
        ScreenViewLevel<LevelBossSpace> screen = mock(ScreenViewLevel.class);
        EnemyLineController enemyController = mock(EnemyLineController.class);
        BulletController bulletController = mock(BulletController.class);

        LevelBossSpace space = mock(LevelBossSpace.class);
        Ship ship = mock(Ship.class);
        when(space.getShip()).thenReturn(ship);

        InputHandler input = mock(InputHandler.class);
        Command cmd = mock(Command.class);
        when(input.handle(any())).thenReturn(cmd);

        LevelBossState state = new LevelBossState(game, screen, pum, score, space, enemyController, bulletController, input, () -> 1000L);

        state.handleInput(new KeyStroke(KeyType.ArrowLeft));

        verify(cmd).execute();
    }

    @Test
    void updateEnemies_whenNewLineTrue_andEnemiesNotEmpty_createsEnemyLine_and_callsEnemyControllerUpdate() throws Exception {
        Game game = mock(Game.class);
        when(game.getTerminalWidth()).thenReturn(80);
        when(game.getTerminalHeight()).thenReturn(24);

        ScoreManager score = mock(ScoreManager.class);
        PowerUpManager pum = mock(PowerUpManager.class);
        ScreenViewLevel<LevelBossSpace> screen = mock(ScreenViewLevel.class);
        EnemyLineController enemyController = mock(EnemyLineController.class);
        BulletController bulletController = mock(BulletController.class);
        InputHandler input = mock(InputHandler.class);

        LevelBossSpace space = mock(LevelBossSpace.class);

        Ship ship = mock(Ship.class);
        when(ship.getShotCooldown()).thenReturn(2000);
        when(ship.getPosition()).thenReturn(new Position(0, 100));
        when(space.getShip()).thenReturn(ship);

        when(space.getLastShotTime()).thenReturn(1000L);
        when(space.getEnemyLineCount()).thenReturn(3);

        Enemy enemy = mock(Enemy.class);
        when(enemy.getPosition()).thenReturn(new Position(0, 0));
        LinkedList<Enemy> enemies = new LinkedList<>();
        enemies.add(enemy);
        when(space.getEnemies()).thenReturn(enemies);

        LevelBossState state = new LevelBossState(game, screen, pum, score, space, enemyController, bulletController, input, () -> 1000L);

        state.update(mock(TextGraphics.class));

        verify(space).createEnemyLine(0);
        verify(enemyController).update(eq(space), anyBoolean());
    }
}
