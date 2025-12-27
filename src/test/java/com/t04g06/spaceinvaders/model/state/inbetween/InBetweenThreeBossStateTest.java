package com.t04g06.spaceinvaders.model.state.inbetween;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.factory.GameStateFactory;
import com.t04g06.spaceinvaders.model.powerups.PowerUpManager;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.view.ScreenView;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class InBetweenThreeBossStateTest {

    @Test
    void update_drawsScreen() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        TextGraphics graphics = mock(TextGraphics.class);

        when(game.getTerminalWidth()).thenReturn(80);
        when(game.getTerminalHeight()).thenReturn(24);

        InBetweenThreeBossState state = new InBetweenThreeBossState(game, screen);

        state.update(graphics);

        verify(screen).draw(graphics, 80, 24);
    }

    @Test
    void handleInput_selectsFirstPowerUpAndGoesNext() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);
        PowerUpManager manager = spy(GameStateFactory.getPowerUpManager());

        InBetweenThreeBossState state = new InBetweenThreeBossState(game, screen);

        state.handleInput(new KeyStroke('1', false, false));

        verify(game).changeState(StateType.LEVELBOSS, true);
    }

    @Test
    void handleInput_selectsSecondPowerUpAndGoesNext() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);

        InBetweenThreeBossState state = new InBetweenThreeBossState(game, screen);

        state.handleInput(new KeyStroke('2', false, false));

        verify(game).changeState(StateType.LEVELBOSS, true);
    }

    @Test
    void handleInput_menuKey_executesMenuCommand() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);

        InBetweenThreeBossState state = new InBetweenThreeBossState(game, screen);

        state.handleInput(new KeyStroke('m', false, false));

        verify(game).changeState(StateType.MENU, true);
    }

    @Test
    void handleInput_unrelatedKey_doesNothing() {
        Game game = mock(Game.class);
        ScreenView screen = mock(ScreenView.class);

        InBetweenThreeBossState state = new InBetweenThreeBossState(game, screen);

        state.handleInput(new KeyStroke(KeyType.F1));
    }
}
