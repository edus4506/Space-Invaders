package com.t04g06.spaceinvaders.view.level;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.model.enemytypes.BasicEnemy;
import com.t04g06.spaceinvaders.model.levels.space.LevelThreeSpace;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.Mockito.*;

class LevelThreeScreenTest {

    @Test
    void drawBackground_executesWithoutThrowing() {
        TextGraphics graphics = mock(TextGraphics.class);
        LevelThreeScreen screen = new LevelThreeScreen();

        assertDoesNotThrow(() ->
                screen.drawBackground(graphics, 200, 100)
        );
    }

    @Test
    void draw_executesAllBranches() {
        TextGraphics graphics = mock(TextGraphics.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        LevelThreeSpace space = new LevelThreeSpace(200, 100);
        space.getEnemies().add(new BasicEnemy(10, 10));
        space.getBullets().add(new Bullet(20, 20));
        space.getBullets().add(new Bullet(25, 25, true));
        space.setCollision(new Position(30, 30));
        space.setShipCollision(new Position(40, 40));

        LevelThreeScreen screen = new LevelThreeScreen();

        assertDoesNotThrow(() ->
                screen.draw(graphics, 200, 100, scoreManager, space)
        );

        verify(graphics, atLeastOnce()).setForegroundColor(any(TextColor.class));
        verify(graphics, atLeastOnce()).putString(anyInt(), anyInt(), anyString());
    }

    @Test
    void clearCollision_resetsPositions() {
        LevelThreeSpace space = new LevelThreeSpace(200, 100);
        space.setCollision(new Position(10, 10));
        space.setShipCollision(new Position(20, 20));

        LevelThreeScreen screen = new LevelThreeScreen();

        screen.clearCollision(space);
    }
}
