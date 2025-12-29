package com.t04g06.spaceinvaders.model.state.overlay;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.factory.GameStateFactory;
import com.t04g06.spaceinvaders.model.powerups.PowerUpManager;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.view.ScreenView;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import static org.mockito.Mockito.*;

class PauseStateTest {

    @Test
    void update_drawsPauseScreenWithCorrectDimensions() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        ScoreManager scoreManager = mock(ScoreManager.class);
        TextGraphics graphics = mock(TextGraphics.class);

        when(game.getTerminalWidth()).thenReturn(80);
        when(game.getTerminalHeight()).thenReturn(24);

        PauseState state = new PauseState(game, screen, scoreManager);

        state.update(graphics);

        verify(screen).draw(graphics, 80, 24);
        verifyNoMoreInteractions(screen);
    }

    @Test
    void handleInput_menuKey_lowerAndUppercase_changeToMenu() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        PauseState state = new PauseState(game, screen, scoreManager);

        state.handleInput(new KeyStroke('m', false, false));
        state.handleInput(new KeyStroke('M', false, false));

        verify(game, times(2)).changeState(StateType.MENU, true);
        verifyNoInteractions(scoreManager);
    }

    @Test
    void handleInput_quitKey_lowerAndUppercase_quitsGame() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        PauseState state = new PauseState(game, screen, scoreManager);

        state.handleInput(new KeyStroke('q', false, false));
        state.handleInput(new KeyStroke('Q', false, false));

        verify(game, times(2)).exit(0);
        verifyNoInteractions(scoreManager);
    }

    @Test
    void handleInput_continueKey_space_continuesGame() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        PauseState state = new PauseState(game, screen, scoreManager);

        state.handleInput(new KeyStroke(' ', false, false));

        verify(game).getAnteriorLevelState();
        verifyNoInteractions(scoreManager);
    }

    @Test
    void handleInput_restartKey_lowerAndUppercase_clearsPowerUps_resetsScore_andStartsLevelOne() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        try (MockedStatic<GameStateFactory> mockedFactory = mockStatic(GameStateFactory.class)) {
            PowerUpManager powerUpManager = mock(PowerUpManager.class);
            mockedFactory.when(GameStateFactory::getPowerUpManager).thenReturn(powerUpManager);

            PauseState state = new PauseState(game, screen, scoreManager);

            state.handleInput(new KeyStroke('r', false, false));
            state.handleInput(new KeyStroke('R', false, false));

            verify(powerUpManager, times(2)).clear();
            verify(scoreManager, times(2)).resetScore();
            verify(game, times(2)).changeState(StateType.LEVELONE, true);
        }
    }

    @Test
    void handleInput_unmappedKey_doesAbsolutelyNothing() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        PauseState state = new PauseState(game, screen, scoreManager);

        state.handleInput(new KeyStroke('x', false, false));

        verifyNoInteractions(game, scoreManager, screen);
    }
}
