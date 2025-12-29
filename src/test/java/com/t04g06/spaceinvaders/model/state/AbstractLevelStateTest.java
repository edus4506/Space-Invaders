package com.t04g06.spaceinvaders.model.state;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.controller.BulletController;
import com.t04g06.spaceinvaders.controller.command.Command;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.EnemyLevelSpace;
import com.t04g06.spaceinvaders.model.Ship;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AbstractLevelStateTest {

    static class TestLevelState extends AbstractLevelState<EnemyLevelSpace> {

        boolean enemiesUpdated = false;

        TestLevelState(Game game, EnemyLevelSpace levelSpace, ScoreManager scoreManager) {
            super(game, levelSpace, scoreManager);
        }

        @Override
        protected void updateEnemies() {
            enemiesUpdated = true;
        }

        @Override
        public void update(TextGraphics graphics) {
            updateBulletsAndEnemies();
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
    void handleInput_unboundKeyDoesNothing() {
        Game game = mock(Game.class);
        EnemyLevelSpace space = mock(EnemyLevelSpace.class);

        TestLevelState state = new TestLevelState(game, space, mock(ScoreManager.class));

        state.handleInput(new KeyStroke(KeyType.F2));

        verifyNoInteractions(game);
    }

    @Test
    void restartLevel_resetsAllFieldsExactly() {
        Game game = mock(Game.class);
        EnemyLevelSpace space = mock(EnemyLevelSpace.class);
        Ship ship = mock(Ship.class);

        List bullets = new ArrayList();
        bullets.add(new Object());

        List<Enemy> enemies = new ArrayList<>();
        enemies.add(mock(Enemy.class));

        when(space.getShip()).thenReturn(ship);
        when(space.getBullets()).thenReturn(bullets);
        when(space.getEnemies()).thenReturn(enemies);

        TestLevelState state = new TestLevelState(game, space, mock(ScoreManager.class));

        state.wave = 99;
        state.direction = false;
        state.currentY = 99;
        state.newLine = false;

        state.restartLevel();

        verify(ship).reset();
        verify(space).setLastShotTime(0);
        verify(space).setCooldownPercent(0.0);

        assertAll(
                () -> assertEquals(0, state.wave),
                () -> assertTrue(state.direction),
                () -> assertEquals(10, state.currentY),
                () -> assertTrue(state.newLine),
                () -> assertTrue(bullets.isEmpty()),
                () -> assertTrue(enemies.isEmpty())
        );
    }

    @Test
    void updateBulletsAndEnemies_callsBothOperations() throws Exception {
        Game game = mock(Game.class);
        EnemyLevelSpace space = mock(EnemyLevelSpace.class);

        ScoreManager score = mock(ScoreManager.class);
        TestLevelState state = new TestLevelState(game, space, score);

        BulletController bulletController = mock(BulletController.class);

        Field field = AbstractLevelState.class.getDeclaredField("bulletController");
        field.setAccessible(true);
        field.set(state, bulletController);

        state.updateBulletsAndEnemies();

        verify(bulletController).update(space);
        assertTrue(state.enemiesUpdated);
    }

    @Test
    void update_callsUpdateBulletsAndEnemies() {
        Game game = mock(Game.class);
        EnemyLevelSpace space = mock(EnemyLevelSpace.class);

        TestLevelState state = spy(new TestLevelState(game, space, mock(ScoreManager.class)));

        state.update(mock(TextGraphics.class));

        assertTrue(state.enemiesUpdated);
    }
}
