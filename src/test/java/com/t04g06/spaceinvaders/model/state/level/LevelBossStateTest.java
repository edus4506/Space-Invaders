package com.t04g06.spaceinvaders.model.state.level;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.model.Bullet;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.model.levels.LevelBossSpace;
import com.t04g06.spaceinvaders.model.powerups.PowerUpManager;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.view.ScreenViewLevel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class LevelBossStateTest {

    private Game game;
    private ScreenViewLevel<LevelBossSpace> screenView;
    private PowerUpManager powerUpManager;
    private ScoreManager scoreManager;
    private LevelBossState levelBossState;
    private TextGraphics graphics;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        screenView = mock(ScreenViewLevel.class);
        powerUpManager = mock(PowerUpManager.class);
        scoreManager = mock(ScoreManager.class);
        graphics = mock(TextGraphics.class);

        levelBossState = new LevelBossState(game, screenView, powerUpManager, scoreManager);
    }

    @Test
    void getStateTypeReturnsLevelBoss() {
        assertEquals(StateType.LEVELBOSS, levelBossState.getStateType());
    }

    @Test
    void restartLevelBoss() {
        LevelBossSpace space = levelBossState.getLevelBossSpace();

        // Simulate some state
        space.getBullets().add(new Bullet(10, 10));
        space.getShip().takeDamage(1);

        levelBossState.restartLevel();

        assertEquals(3, space.getShip().getHealth());
        assertEquals(0, space.getBullets().size());
        assertTrue(space.getCooldownPercent() <= 1.0);
    }

    @Test
    void handleInputExecutesCommandWhenBound() {
        KeyStroke leftArrow = mock(KeyStroke.class);
        when(leftArrow.getKeyType()).thenReturn(KeyType.ArrowLeft);

        assertDoesNotThrow(() -> levelBossState.handleInput(leftArrow));
    }

    @Test
    void handleInputDoesNothingWhenUnbound() {
        KeyStroke unboundKey = mock(KeyStroke.class);
        when(unboundKey.getKeyType()).thenReturn(KeyType.F1);

        assertDoesNotThrow(() -> levelBossState.handleInput(unboundKey));
    }

    @Test
    void updateCallsViewAndControllersWithoutException() {
        assertDoesNotThrow(() -> levelBossState.update(graphics));
    }

    @Test
    void shipCooldownUpdatesAfterUpdate() {
        LevelBossSpace space = levelBossState.getLevelBossSpace();
        double cooldownBefore = space.getShip().getCooldownPercent();

        levelBossState.update(graphics);

        assertTrue(space.getShip().getCooldownPercent() >= cooldownBefore);
    }
}
