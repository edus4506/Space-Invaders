package com.t04g06.spaceinvaders.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.view.ScreenView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.swing.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

public class MenuTest {
    private MenuController controller;
    private ScreenView menuScreen;
    private ScreenView gameplayScreen;

    @BeforeEach
    void setUp() {
        menuScreen = mock(ScreenView.class);
        gameplayScreen = mock(ScreenView.class);
        controller = new MenuController(menuScreen, gameplayScreen);
    }

    @Test
    public void testGameStart(){
        KeyStroke key = new KeyStroke(KeyType.Enter);
        controller.handleInput(key);
        assertEquals(gameplayScreen, controller.getCurrentScreen());
    }

    @Test
    public void testNulldoesNothing(){
        controller.handleInput(null);
        assertEquals(menuScreen, controller.getCurrentScreen());
    }


}