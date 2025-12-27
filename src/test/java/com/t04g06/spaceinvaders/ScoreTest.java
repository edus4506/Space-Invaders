package com.t04g06.spaceinvaders;

import com.t04g06.spaceinvaders.model.state.StateType;
import net.bytebuddy.utility.visitor.StackAwareMethodVisitor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

public class ScoreTest {

    private ScoreManager scoreManager;
    private Game game;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        scoreManager = new ScoreManager();
    }

    @Test
    void initialScoreIsZero() {
        assertEquals(0, scoreManager.getScore());
    }

    @Test
    void scoreAddition() {
        scoreManager.addScore(150);
        assertEquals(150, scoreManager.getScore());
    }

    @Test
    void scoreResetsOnRestart() {
        scoreManager.addScore(150);
        scoreManager.resetScore();

        assertEquals(0, scoreManager.getScore());
    }

    @Test
    void scorePersistsBetweenLevels() {
        game.changeState(StateType.LEVELONE, true);

        assertEquals(0, scoreManager.getScore());
        scoreManager.addScore(300);
        assertEquals(300, scoreManager.getScore());

        game.changeState(StateType.LEVELTWO, true);
        assertEquals(300, scoreManager.getScore());
        scoreManager.addScore(300);
        assertEquals(600, scoreManager.getScore());

        game.changeState(StateType.LEVELTHREE, true);
        assertEquals(600, scoreManager.getScore());
        scoreManager.addScore(300);
        assertEquals(900, scoreManager.getScore());

        game.changeState(StateType.LEVELBOSS, true);
        assertEquals(900, scoreManager.getScore());
        scoreManager.addScore(100);
        assertEquals(1000, scoreManager.getScore());
    }
}
