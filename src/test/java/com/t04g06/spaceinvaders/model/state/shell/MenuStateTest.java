package com.t04g06.spaceinvaders.model.state.shell;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.view.ScreenView;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class MenuStateTest {

    @Test
    void update_drawsMenuScreen() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        ScoreManager scoreManager = mock(ScoreManager.class);
        TextGraphics graphics = mock(TextGraphics.class);

        when(game.getTerminalWidth()).thenReturn(80);
        when(game.getTerminalHeight()).thenReturn(24);

        MenuState state = new MenuState(game, screen, scoreManager);

        state.update(graphics);

        verify(screen).draw(graphics, 80, 24);
    }

    @Test
    void handleInput_enter_startsLevelOne() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        MenuState state = new MenuState(game, screen, scoreManager);

        KeyStroke enter = mock(KeyStroke.class);
        when(enter.getKeyType()).thenReturn(KeyType.Enter);

        state.handleInput(enter);

        verify(scoreManager).resetScore();
        verify(game).changeState(StateType.LEVELONE, true);
    }

    @Test
    void handleInput_escape_goesToInstructions() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        MenuState state = new MenuState(game, screen, scoreManager);

        KeyStroke escape = mock(KeyStroke.class);
        when(escape.getKeyType()).thenReturn(KeyType.Escape);

        state.handleInput(escape);

        verify(game).changeState(StateType.INSTRUCTIONS, false);
    }

    @Test
    void handleInput_quitLowercase_executesQuit() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        MenuState state = new MenuState(game, screen, scoreManager);

        state.handleInput(new KeyStroke('q', false, false));
    }

    @Test
    void handleInput_quitUppercase_executesQuit() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        MenuState state = new MenuState(game, screen, scoreManager);

        state.handleInput(new KeyStroke('Q', false, false));
    }

    @Test
    void handleInput_unmappedKey_doesNothing() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        MenuState state = new MenuState(game, screen, scoreManager);

        KeyStroke key = mock(KeyStroke.class);
        when(key.getKeyType()).thenReturn(KeyType.F1);

        state.handleInput(key);
    }
}
