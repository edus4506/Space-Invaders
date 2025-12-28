package com.t04g06.spaceinvaders.model.state;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.controller.command.Command;
import com.t04g06.spaceinvaders.model.EnemyLevelSpace;
import com.t04g06.spaceinvaders.model.Ship;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.mockito.Mockito.*;

class AbstractLevelStateTest {

    static class TestLevelState extends AbstractLevelState<EnemyLevelSpace> {

        TestLevelState(Game game, EnemyLevelSpace levelSpace, ScoreManager scoreManager) {
            super(game, levelSpace, scoreManager);
        }

        @Override
        protected void updateEnemies() {
        }

        @Override
        public void update(TextGraphics graphics) {
        }

        @Override
        public StateType getStateType() {
            return StateType.LEVELONE;
        }
    }

    @Test
    void handleInput_executesBoundCommand() {
        Game game = mock(Game.class);
        EnemyLevelSpace space = mock(EnemyLevelSpace.class);

        TestLevelState state = new TestLevelState(game, space, mock(ScoreManager.class));

        Command cmd = mock(Command.class);
        state.input.bind(KeyType.F1, cmd);

        state.handleInput(new KeyStroke(KeyType.F1));

        verify(cmd).execute();
    }

    @Test
    void handleInput_doesNothingWhenNoCommandIsBound() {
        Game game = mock(Game.class);
        EnemyLevelSpace space = mock(EnemyLevelSpace.class);

        TestLevelState state = new TestLevelState(game, space, mock(ScoreManager.class));

        state.handleInput(new KeyStroke(KeyType.F2));
    }

    @Test
    void restartLevel_resetsShipClearsCollectionsAndResetsFlags() {
        Game game = mock(Game.class);
        EnemyLevelSpace space = mock(EnemyLevelSpace.class);
        Ship ship = mock(Ship.class);

        ArrayList<Object> bullets = new ArrayList<>();
        bullets.add(new Object());

        ArrayList<Object> enemies = new ArrayList<>();
        enemies.add(new Object());

        when(space.getShip()).thenReturn(ship);
        when(space.getBullets()).thenReturn((ArrayList) bullets);
        when(space.getEnemies()).thenReturn((ArrayList) enemies);

        TestLevelState state = new TestLevelState(game, space, mock(ScoreManager.class));

        state.wave = 5;
        state.direction = false;
        state.currentY = 99;
        state.newLine = false;

        state.restartLevel();

        verify(ship).reset();
        verify(space).setLastShotTime(0);
        verify(space).setCooldownPercent(0.0);

        assert(bullets.isEmpty());
        assert(enemies.isEmpty());
        assert(state.wave == 0);
        assert(state.direction);
        assert(state.currentY == 10);
        assert(state.newLine);
    }

    @Test
    void updateBulletsAndEnemies_callsUpdateEnemies() {
        Game game = mock(Game.class);
        EnemyLevelSpace space = mock(EnemyLevelSpace.class);

        TestLevelState state = spy(new TestLevelState(game, space, mock(ScoreManager.class)));

        state.updateBulletsAndEnemies();

        verify(state).updateEnemies();
    }
}
