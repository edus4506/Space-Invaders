package com.t04g06.spaceinvaders.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.view.ScreenView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class PauseTest {

    private PauseController controller;
    private ScreenView currentScreen;
    private ScreenView gameplayScreen;
    private ScreenView menuScreen;

    @BeforeEach
    public void setUp() {
        currentScreen = mock(ScreenView.class);
        gameplayScreen = mock(ScreenView.class);
        menuScreen = mock(ScreenView.class);
        controller = new PauseController(currentScreen, gameplayScreen, menuScreen);
    }

    @Test
    public void testSpaceResumesGame() {
        KeyStroke spaceKey = mock(KeyStroke.class);
        when(spaceKey.getKeyType()).thenReturn(KeyType.Character);
        when(spaceKey.getCharacter()).thenReturn(' ');

        controller.handleInput(spaceKey);

        assertEquals(gameplayScreen, controller.getCurrentScreen());
    }

    @Test
    public void testRRequestsRestart() {
        KeyStroke rKey = mock(KeyStroke.class);
        when(rKey.getKeyType()).thenReturn(KeyType.Character);
        when(rKey.getCharacter()).thenReturn('r');

        controller.handleInput(rKey);

        assertTrue(controller.isRestartRequested());
        controller.resetRestartFlag();
        assertFalse(controller.isRestartRequested());
    }

    @Test
    public void testMReturnsToMenu() {
        KeyStroke mKey = mock(KeyStroke.class);
        when(mKey.getKeyType()).thenReturn(KeyType.Character);
        when(mKey.getCharacter()).thenReturn('m');

        controller.handleInput(mKey);

        assertEquals(menuScreen, controller.getCurrentScreen());
    }

    @Test
    public void testNullKeyDoesNothing() {
        controller.handleInput(null);

        assertEquals(currentScreen, controller.getCurrentScreen());
        assertFalse(controller.isRestartRequested());
    }



}