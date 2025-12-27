package com.t04g06.spaceinvaders;

import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ScoreTest {

    @Test
    void scoreResetsOnRestart() {
        ScoreManager scoreManager = new ScoreManager();

        scoreManager.addScore(150);
        scoreManager.resetScore();

        assertEquals(0, scoreManager.getScore());
    }


}
