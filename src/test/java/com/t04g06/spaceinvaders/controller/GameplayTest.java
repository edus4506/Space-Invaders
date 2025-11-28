package com.t04g06.spaceinvaders.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.view.GameplayScreen;
import com.t04g06.spaceinvaders.view.PauseScreen;
import com.t04g06.spaceinvaders.view.ScreenView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class GameplayTest {

    private GameplayScreen gameplayScreen;
    private PauseScreen pauseScreen;
    private ShipController shipController;
    private ScreenView currentScreen;
    private EnemyGroupController enemyController;
    private ScreenSwitcher screenSwitcher;
    private GameplayController controller;

    @BeforeEach
    public void setUp() {
        gameplayScreen = mock(GameplayScreen.class);
        pauseScreen = mock(PauseScreen.class);
        shipController = mock(ShipController.class);
        currentScreen = mock(ScreenView.class);
        enemyController = mock(EnemyGroupController.class);
        screenSwitcher = mock(ScreenSwitcher.class);

        controller = new GameplayController(
                gameplayScreen,
                pauseScreen,
                shipController,
                currentScreen,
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