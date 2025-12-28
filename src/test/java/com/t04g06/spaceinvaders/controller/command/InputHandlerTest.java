package com.t04g06.spaceinvaders.controller.command;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class InputHandlerTest {

    @Test
    void handle_returnsCommandForKeyType() {
        InputHandler handler = new InputHandler();
        Command command = mock(Command.class);

        handler.bind(KeyType.ArrowLeft, command);
        KeyStroke keyStroke = new KeyStroke(KeyType.ArrowLeft);

        Command result = handler.handle(keyStroke);

        assertEquals(command, result);
    }

    @Test
    void handle_returnsCommandForCharacterKey() {
        InputHandler handler = new InputHandler();
        Command command = mock(Command.class);

        handler.bind('a', command);
        KeyStroke keyStroke = new KeyStroke('a', false, false);

        Command result = handler.handle(keyStroke);

        assertEquals(command, result);
    }

    @Test
    void handle_returnsNullForUnboundKeyType() {
        InputHandler handler = new InputHandler();
        KeyStroke keyStroke = new KeyStroke(KeyType.ArrowRight);

        Command result = handler.handle(keyStroke);

        assertNull(result);
    }

    @Test
    void handle_returnsNullForUnboundCharacter() {
        InputHandler handler = new InputHandler();
        KeyStroke keyStroke = new KeyStroke('x', false, false);

        Command result = handler.handle(keyStroke);

        assertNull(result);
    }
}
