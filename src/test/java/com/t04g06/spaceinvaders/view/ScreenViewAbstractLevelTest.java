package com.t04g06.spaceinvaders.view;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.model.enemytypes.BasicEnemy;
import com.t04g06.spaceinvaders.model.enemytypes.EnemyType;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.Mockito.*;

class ScreenViewAbstractLevelTest {

    static class TestView extends ScreenViewAbstractLevel<TestModel> {

        @Override
        protected void drawBackground(TextGraphics graphics, int width, int height) {}

        @Override
        protected Ship getShip(TestModel model) {
            return model.ship;
        }

        @Override
        protected List<Bullet> getBullets(TestModel model) {
            return model.bullets;
        }

        @Override
        protected List<Enemy> getEnemies(TestModel model) {
            return model.enemies;
        }

        @Override
        protected double getCooldown(TestModel model) {
            return model.cooldown;
        }

        @Override
        protected Position getCollision(TestModel model) {
            return model.collision;
        }

        @Override
        protected Position getShipCollision(TestModel model) {
            return model.shipCollision;
        }

        @Override
        protected void clearCollision(TestModel model) {
            model.collision = new Position(0, 0);
            model.shipCollision = new Position(0, 0);
        }

        @Override
        protected void drawScore(int score, TextGraphics graphics) {}

        @Override
        protected void drawHeart(int health, TextGraphics graphics) {}
    }

    static class TestModel {
        Ship ship = new Ship(10, 10, 3);
        List<Enemy> enemies = new ArrayList<>();
        List<Bullet> bullets = new ArrayList<>();
        double cooldown = 0.5;
        Position collision = new Position(0, 0);
        Position shipCollision = new Position(0, 0);
    }

    @Test
    void draw_executesAllBranchesWithoutThrowing() {
        TextGraphics graphics = mock(TextGraphics.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        TestModel model = new TestModel();

        model.enemies.add(new BasicEnemy(5, 5));
        model.bullets.add(new Bullet(10, 10));
        model.bullets.add(new Bullet(12, 12, true));

        TestView view = new TestView();

        assertDoesNotThrow(() ->
                view.draw(graphics, 120, 40, scoreManager, model)
        );

        verify(graphics, atLeastOnce()).setForegroundColor(any(TextColor.class));
        verify(graphics, atLeastOnce()).putString(anyInt(), anyInt(), anyString());
    }

    @Test
    void drawCooldown_barNotFull_branchCovered() {
        TextGraphics graphics = mock(TextGraphics.class);

        TestView view = new TestView();
        Ship ship = new Ship(10, 10, 3);

        assertDoesNotThrow(() ->
                view.drawCooldown(ship, 0.3, graphics)
        );
    }

    @Test
    void drawEnemies_allEnemyTypesCovered() {
        TextGraphics graphics = mock(TextGraphics.class);

        TestView view = new TestView();

        List<Enemy> enemies = List.of(
                new BasicEnemy(1, 1),
                new Enemy(5, 5, EnemyType.SHOOTER, 1, 7, 4) {},
                new Enemy(10, 10, EnemyType.TANK, 2, 7, 4) {},
                new Enemy(15, 15, EnemyType.BOSS, 10, 13, 8) {}
        );

        assertDoesNotThrow(() ->
                view.drawEnemies(enemies, graphics)
        );
    }
}
