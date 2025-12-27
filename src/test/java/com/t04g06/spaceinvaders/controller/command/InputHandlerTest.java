package com.t04g06.spaceinvaders.controller.command;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class InputHandlerTest {

    private InputHandler inputHandler;
    private Command command;

    @BeforeEach
    void setUp() {
        inputHandler = new InputHandler();
        command = mock(Command.class);
    }

    @Test
    void returnsCommandForBoundKeyType() {
        inputHandler.bind(KeyType.ArrowLeft, command);
        KeyStroke keyStroke = mock(KeyStroke.class);
        when(keyStroke.getKeyType()).thenReturn(KeyType.ArrowLeft);

        Command result = inputHandler.handle(keyStroke);

        assertEquals(command, result);
    }

    @Test
    void returnsCommandForBoundCharacterKey() {
        inputHandler.bind('a', command);
        KeyStroke keyStroke = mock(KeyStroke.class);
        when(keyStroke.getKeyType()).thenReturn(KeyType.Character);
        when(keyStroke.getCharacter()).thenReturn('a');

        Command result = inputHandler.handle(keyStroke);

        assertEquals(command, result);
    }
}

