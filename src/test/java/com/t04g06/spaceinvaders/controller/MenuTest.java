package com.t04g06.spaceinvaders.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MenuTest {
    private MenuController controller;

    @BeforeEach
    void setUp() {
        controller = new MenuController();
    }

    @Test
    public void testGameStart() {
        KeyStroke key = new KeyStroke(KeyType.Enter);
        controller.handleInput(key);
        assertTrue(controller.shouldStartGame());
    }

    @Test
    public void testNullDoesNothing() {
        controller.handleInput(null);
        assertFalse(controller.shouldStartGame());
    }
}
