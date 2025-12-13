package com.t04g06.spaceinvaders.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.view.overlay.GameOverScreen;
import com.t04g06.spaceinvaders.view.level.LevelOneScreen;
import com.t04g06.spaceinvaders.view.overlay.PauseScreen;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class GameplayTest {

    private LevelOneScreen gameplayScreen;
    private PauseScreen pauseScreen;
    private GameOverScreen gameOverScreen;
    private ShipController shipController;
    private GameOverController gameOverController;
    private EnemyLineController enemyController;
    private ScreenSwitcher screenSwitcher;
    private GameplayController controller;

    @BeforeEach
    public void setUp() {
        gameplayScreen = mock(LevelOneScreen.class);
        pauseScreen = mock(PauseScreen.class);
        shipController = mock(ShipController.class);
        gameOverController = mock(GameOverController.class);
        enemyController = mock(EnemyLineController.class);
        screenSwitcher = mock(ScreenSwitcher.class);

        controller = new GameplayController(
                gameplayScreen,
                pauseScreen,
                gameOverScreen,
                shipController,
                enemyController,
                screenSwitcher
        );
    }

    @Test
    public void testEscapeHandle() {
        KeyStroke key = new KeyStroke(KeyType.Escape);
        controller.handleInput(key);
        verify(screenSwitcher, times(1)).switchTo(pauseScreen);
    }

    @Test
    public void testArrowHandler() {
        KeyStroke key = new KeyStroke(KeyType.ArrowUp);
        controller.handleInput(key);
        verify(shipController, times(1)).handleInput(key);
    }

    @Test
    public void testUpdateEnemyMovementCallsEnemyController() {
        controller.updateEnemyMovement();
        verify(enemyController, times(1)).update();
    }

    @Test
    public void testNullKeyDoesNothing() {
        controller.handleInput(null);
        verifyNoInteractions(shipController);
        verifyNoInteractions(screenSwitcher);
    }
}