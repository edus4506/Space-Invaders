package com.t04g06.spaceinvaders.model.state.overlay;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.view.ScreenView;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class GameWinStateTest {

    @Test
    void update_drawsScreen() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        TextGraphics graphics = mock(TextGraphics.class);

        when(game.getTerminalWidth()).thenReturn(80);
        when(game.getTerminalHeight()).thenReturn(24);

        GameWinState state = new GameWinState(game, screen);

        state.update(graphics);

        verify(screen).draw(graphics, 80, 24);
    }

    @Test
    void handleInput_menuKey_changesToMenu() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);

        GameWinState state = new GameWinState(game, screen);

        state.handleInput(new KeyStroke('m', false, false));

        verify(game).changeState(StateType.MENU, true);
    }

    @Test
    void handleInput_uppercaseMenuKey_changesToMenu() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);

        GameWinState state = new GameWinState(game, screen);

        state.handleInput(new KeyStroke('M', false, false));

        verify(game).changeState(StateType.MENU, true);
    }

    @Test
    void handleInput_enterKey_changesToMenu() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        KeyStroke enter = mock(KeyStroke.class);

        when(enter.getKeyType()).thenReturn(KeyType.Enter);

        GameWinState state = new GameWinState(game, screen);

        state.handleInput(enter);

        verify(game).changeState(StateType.MENU, true);
    }

    @Test
    void handleInput_unmappedKey_doesNothing() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);

        GameWinState state = new GameWinState(game, screen);

        state.handleInput(new KeyStroke('x', false, false));
    }
}
