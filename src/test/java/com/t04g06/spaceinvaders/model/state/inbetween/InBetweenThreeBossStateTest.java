package com.t04g06.spaceinvaders.model.state.inbetween;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.factory.GameStateFactory;
import com.t04g06.spaceinvaders.model.powerups.PowerUp;
import com.t04g06.spaceinvaders.model.powerups.PowerUpManager;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.view.ScreenView;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import static org.mockito.Mockito.*;

class InBetweenThreeBossStateTest {

    @Test
    void update_drawsScreenWithExactDimensions() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        TextGraphics graphics = mock(TextGraphics.class);

        when(game.getTerminalWidth()).thenReturn(80);
        when(game.getTerminalHeight()).thenReturn(24);

        InBetweenThreeBossState state = new InBetweenThreeBossState(game, screen);
        state.update(graphics);

        verify(screen).draw(graphics, 80, 24);
        verifyNoMoreInteractions(screen);
    }

    @Test
    void pressing1_setsPowerUp_commits_andGoesToBossLevel() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        PowerUpManager manager = mock(PowerUpManager.class);

        try (MockedStatic<GameStateFactory> mocked = mockStatic(GameStateFactory.class)) {
            mocked.when(GameStateFactory::getPowerUpManager).thenReturn(manager);

            InBetweenThreeBossState state = new InBetweenThreeBossState(game, screen);
            state.handleInput(new KeyStroke('1', false, false));

            verify(manager).setPendingChoice(any(PowerUp.class));
            verify(manager).commitPendingChoice();
            verify(game).changeState(StateType.LEVELBOSS, true);
        }
    }

    @Test
    void pressing2_setsPowerUp_commits_andGoesToBossLevel() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        PowerUpManager manager = mock(PowerUpManager.class);

        try (MockedStatic<GameStateFactory> mocked = mockStatic(GameStateFactory.class)) {
            mocked.when(GameStateFactory::getPowerUpManager).thenReturn(manager);

            InBetweenThreeBossState state = new InBetweenThreeBossState(game, screen);
            state.handleInput(new KeyStroke('2', false, false));

            verify(manager).setPendingChoice(any(PowerUp.class));
            verify(manager).commitPendingChoice();
            verify(game).changeState(StateType.LEVELBOSS, true);
        }
    }

    @Test
    void menuKey_lowercase_executesMenuCommand() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);

        InBetweenThreeBossState state = new InBetweenThreeBossState(game, screen);
        state.handleInput(new KeyStroke('m', false, false));

        verify(game).changeState(StateType.MENU, true);
    }

    @Test
    void menuKey_uppercase_executesMenuCommand() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);

        InBetweenThreeBossState state = new InBetweenThreeBossState(game, screen);
        state.handleInput(new KeyStroke('M', false, false));

        verify(game).changeState(StateType.MENU, true);
    }

    @Test
    void quitKey_executesExitCommand() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);

        InBetweenThreeBossState state = new InBetweenThreeBossState(game, screen);
        state.handleInput(new KeyStroke('q', false, false));

        verify(game).exit(0);
    }

    @Test
    void keyWithNullCharacter_doesNothing() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);

        InBetweenThreeBossState state = new InBetweenThreeBossState(game, screen);
        state.handleInput(new KeyStroke(KeyType.F1));

        verifyNoInteractions(game);
    }
}
