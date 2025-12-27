package com.t04g06.spaceinvaders;

import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ScoreTest {

    static class FakeLevel {
        private final ScoreManager scoreManager;

        FakeLevel(ScoreManager scoreManager) {
            this.scoreManager = scoreManager;
        }

        void completeLevel(int pointsEarned) {
            scoreManager.addScore(pointsEarned);
        }
    }

    @Test
    void initialScoreIsZero() {
        ScoreManager scoreManager = new ScoreManager();
        assertEquals(0, scoreManager.getScore(), "Initial score should be zero");
    }

    @Test
    void scoreAddition() {
        ScoreManager scoreManager = new ScoreManager();
        scoreManager.addScore(150);
        assertEquals(150, scoreManager.getScore());
    }

    @Test
    void scoreResetsOnRestart() {
        ScoreManager scoreManager = new ScoreManager();

        scoreManager.addScore(150);
        scoreManager.resetScore();

        assertEquals(0, scoreManager.getScore());
    }

    @Test
    void scorePersistsBetweenLevels() {
        ScoreManager scoreManager = new ScoreManager();

        FakeLevel levelOne = new FakeLevel(scoreManager);
        FakeLevel levelTwo = new FakeLevel(scoreManager);
        FakeLevel levelThree = new FakeLevel(scoreManager);
        FakeLevel levelBoss = new FakeLevel(scoreManager);

        levelOne.completeLevel(150);

        levelTwo.completeLevel(200);
        assertEquals(350, scoreManager.getScore());

        levelThree.completeLevel(100);
        assertEquals(450, scoreManager.getScore());

        levelBoss.completeLevel(550);
        assertEquals(1000, scoreManager.getScore());

    }
}
