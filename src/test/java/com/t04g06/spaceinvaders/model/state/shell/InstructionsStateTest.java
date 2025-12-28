package com.t04g06.spaceinvaders.model.state.shell;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.view.ScreenView;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class InstructionsStateTest {

    @Test
    void update_drawsInstructionsScreen() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        TextGraphics graphics = mock(TextGraphics.class);

        when(game.getTerminalWidth()).thenReturn(80);
        when(game.getTerminalHeight()).thenReturn(24);

        InstructionsState state = new InstructionsState(game, screen);

        state.update(graphics);

        verify(screen).draw(graphics, 80, 24);
    }

    @Test
    void handleInput_escapeKey_goesToMenu() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);

        InstructionsState state = new InstructionsState(game, screen);

        KeyStroke escape = mock(KeyStroke.class);
        when(escape.getKeyType()).thenReturn(KeyType.Escape);

        state.handleInput(escape);

        verify(game).changeState(StateType.MENU, true);
    }

    @Test
    void handleInput_unmappedKey_doesNothing() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);

        InstructionsState state = new InstructionsState(game, screen);

        KeyStroke key = mock(KeyStroke.class);
        when(key.getKeyType()).thenReturn(KeyType.F1);

        state.handleInput(key);
    }
}
