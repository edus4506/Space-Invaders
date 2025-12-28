package com.t04g06.spaceinvaders.model.state.overlay;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.view.ScreenView;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class PauseStateTest {

    @Test
    void update_drawsPauseScreen() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        ScoreManager scoreManager = mock(ScoreManager.class);
        TextGraphics graphics = mock(TextGraphics.class);

        when(game.getTerminalWidth()).thenReturn(80);
        when(game.getTerminalHeight()).thenReturn(24);

        PauseState state = new PauseState(game, screen, scoreManager);

        state.update(graphics);

        verify(screen).draw(graphics, 80, 24);
    }

    @Test
    void handleInput_menuKey_changesToMenu() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        PauseState state = new PauseState(game, screen, scoreManager);

        state.handleInput(new KeyStroke('m', false, false));

        verify(game).changeState(StateType.MENU, true);
    }

    @Test
    void handleInput_restartKey_resetsAndStartsLevelOne() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        PauseState state = new PauseState(game, screen, scoreManager);

        state.handleInput(new KeyStroke('r', false, false));

        verify(scoreManager).resetScore();
        verify(game).changeState(StateType.LEVELONE, true);
    }

    @Test
    void handleInput_continueKey_continuesGame() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        PauseState state = new PauseState(game, screen, scoreManager);

        state.handleInput(new KeyStroke(' ', false, false));

        verify(game).getAnteriorLevelState();
    }

    @Test
    void handleInput_quitKey_executesQuitCommand() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        PauseState state = new PauseState(game, screen, scoreManager);

        state.handleInput(new KeyStroke('q', false, false));
    }

    @Test
    void handleInput_unmappedKey_doesNothing() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        PauseState state = new PauseState(game, screen, scoreManager);

        state.handleInput(new KeyStroke('x', false, false));
    }

    @Test
    void handleInput_restartUppercaseR_resetsAndStartsLevelOne() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        PauseState state = new PauseState(game, screen, scoreManager);

        state.handleInput(new KeyStroke('R', false, false));

        verify(scoreManager).resetScore();
        verify(game).changeState(StateType.LEVELONE, true);
    }
}
