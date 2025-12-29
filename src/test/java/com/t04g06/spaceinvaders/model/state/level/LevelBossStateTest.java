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
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.view.ScreenViewLevel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.LinkedList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LevelBossStateTest {

    private Game game;
    private ScoreManager scoreManager;
    private PowerUpManager powerUpManager;
    private ScreenViewLevel<LevelBossSpace> screen;
    private EnemyLineController enemyController;
    private BulletController bulletController;
    private InputHandler input;
    private LevelBossSpace space;
    private Ship ship;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        scoreManager = new ScoreManager();
        powerUpManager = mock(PowerUpManager.class);
        screen = mock(ScreenViewLevel.class);
        enemyController = mock(EnemyLineController.class);
        bulletController = mock(BulletController.class);
        input = mock(InputHandler.class);

        when(game.getTerminalWidth()).thenReturn(128);
        when(game.getTerminalHeight()).thenReturn(96);

        space = mock(LevelBossSpace.class);
        ship = mock(Ship.class);

        when(ship.getShotCooldown()).thenReturn(1000);
        when(ship.getPosition()).thenReturn(new Position(0, 100));
        when(space.getShip()).thenReturn(ship);
        when(space.getBullets()).thenReturn(new LinkedList<>());
        when(space.getEnemies()).thenReturn(new LinkedList<>());
        when(space.getEnemyLineCount()).thenReturn(1);
    }

    @Test
    void getStateType_isLevelBoss() {
        LevelBossState state = new LevelBossState(
                game, screen, powerUpManager, scoreManager,
                space, enemyController, bulletController, input, () -> 0L
        );

        assertEquals(StateType.LEVELBOSS, state.getStateType());
    }

    @Test
    void restartLevel_resetsState_and_replaysPowerUps() {
        LevelBossState state = new LevelBossState(
                game, screen, powerUpManager, scoreManager,
                space, enemyController, bulletController, input, () -> 0L
        );

        state.restartLevel();

        verify(ship).reset();
        verify(powerUpManager).replayUnlockedPowerUps();
        verify(space).setLastShotTime(0);
        verify(space).setCooldownPercent(0.0);
        assertTrue(space.getEnemies().isEmpty());
        assertTrue(space.getBullets().isEmpty());
    }

    @Test
    void update_setsCooldown_and_drawsScreen() {
        when(space.getLastShotTime()).thenReturn(0L);

        Enemy enemy = mock(Enemy.class);
        when(enemy.getPosition()).thenReturn(new Position(0, 0));
        space.getEnemies().add(enemy);

        LevelBossState state = new LevelBossState(
                game, screen, powerUpManager, scoreManager,
                space, enemyController, bulletController, input, () -> 500L
        );

        TextGraphics graphics = mock(TextGraphics.class);
        state.update(graphics);

        ArgumentCaptor<Double> cap = ArgumentCaptor.forClass(Double.class);
        verify(space, atLeastOnce()).setCooldownPercent(cap.capture());

        double value = cap.getValue();
        assertTrue(value >= 0.0 && value <= 1.0);

        verify(enemyController).update(eq(space), anyBoolean());
        verify(bulletController).update(space);
        verify(screen).draw(eq(graphics), eq(128), eq(96), eq(scoreManager), eq(space));
    }

    @Test
    void update_whenEnemyReachesShip_triggersGameOver() {
        Enemy enemy = mock(Enemy.class);
        when(enemy.getPosition()).thenReturn(new Position(0, 95));

        space.getEnemies().add(enemy);

        LevelBossState state = new LevelBossState(
                game, screen, powerUpManager, scoreManager,
                space, enemyController, bulletController, input, () -> 0L
        );

        state.update(mock(TextGraphics.class));

        verify(game).changeState(StateType.GAMEOVER, false);
    }

    @Test
    void update_whenNoMoreWaves_triggersGameWin() {
        when(space.getEnemyLineCount()).thenReturn(0);

        LevelBossState state = new LevelBossState(
                game, screen, powerUpManager, scoreManager,
                space, enemyController, bulletController, input, () -> 0L
        );

        state.update(mock(TextGraphics.class));

        verify(game).changeState(StateType.GAMEWIN, false);
    }

    @Test
    void handleInput_executesCommand() {
        Command command = mock(Command.class);
        when(input.handle(any())).thenReturn(command);

        LevelBossState state = new LevelBossState(
                game, screen, powerUpManager, scoreManager,
                space, enemyController, bulletController, input, () -> 0L
        );

        state.handleInput(new KeyStroke(KeyType.ArrowLeft));

        verify(command).execute();
    }
}
