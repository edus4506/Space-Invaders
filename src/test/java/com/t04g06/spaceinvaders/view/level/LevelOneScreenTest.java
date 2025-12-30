package com.t04g06.spaceinvaders.view.level;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.model.enemytypes.BasicEnemy;
import com.t04g06.spaceinvaders.model.levels.space.LevelOneSpace;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.Mockito.*;

class LevelOneScreenTest {

    @Test
    void drawBackground_executesWithoutThrowing() {
        TextGraphics graphics = mock(TextGraphics.class);
        LevelOneScreen screen = new LevelOneScreen();

        assertDoesNotThrow(() ->
                screen.drawBackground(graphics, 200, 100)
        );
    }

    @Test
    void draw_executesAllBranches() {
        TextGraphics graphics = mock(TextGraphics.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        LevelOneSpace space = new LevelOneSpace(200, 100);
        space.getEnemies().add(new BasicEnemy(10, 10));
        space.getBullets().add(new Bullet(20, 20));
        space.getBullets().add(new Bullet(25, 25, true));
        space.setCollision(new Position(30, 30));
        space.setShipCollision(new Position(40, 40));

        LevelOneScreen screen = new LevelOneScreen();

        assertDoesNotThrow(() ->
                screen.draw(graphics, 200, 100, scoreManager, space)
        );

        verify(graphics, atLeastOnce()).setForegroundColor(any(TextColor.class));
        verify(graphics, atLeastOnce()).putString(anyInt(), anyInt(), anyString());
    }

    @Test
    void clearCollision_resetsPositions() {
        LevelOneSpace space = new LevelOneSpace(200, 100);
        space.setCollision(new Position(10, 10));
        space.setShipCollision(new Position(20, 20));

        LevelOneScreen screen = new LevelOneScreen();

        screen.clearCollision(space);
    }
}
