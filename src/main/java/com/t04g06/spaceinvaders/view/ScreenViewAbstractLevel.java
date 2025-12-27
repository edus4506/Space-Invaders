package com.t04g06.spaceinvaders.view;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.model.enemytypes.EnemyType;
import com.t04g06.spaceinvaders.utils.ImageCreator;

import java.util.List;

public abstract class ScreenViewAbstractLevel<T> implements ScreenViewLevel<T> {

    @Override
    public final void draw(TextGraphics graphics, int width, int height, ScoreManager scoreManager, T model) {
        drawBackground(graphics, width, height);

        Ship ship = getShip(model);

        drawShip(ship, graphics, scoreManager);
        drawEnemies(getEnemies(model), graphics);
        drawBullets(getBullets(model), graphics);
        drawCooldown(ship, getCooldown(model), graphics);
        drawCollision(getCollision(model), graphics);
        drawShipCollision(getShipCollision(model), graphics);
        clearCollision(model);
    }

    protected void drawShip(Ship ship, TextGraphics graphics, ScoreManager scoreManager) {
        graphics.setForegroundColor(TextColor.ANSI.WHITE);
        graphics.setBackgroundColor(new TextColor.RGB(12, 10, 10));

        int x = ship.getPosition().x();
        int y = ship.getPosition().y();

        graphics.putString(x, y, " /-\\ ");
        graphics.putString(x, y + 1, "/###\\");
        graphics.putString(x, y + 2, "|###|");
        graphics.putString(x, y + 3, " \\-/ ");

        drawScore(scoreManager.getScore(), graphics);
        drawHeart(ship.getHealth(), graphics);
    }

    protected void drawScore(int score, TextGraphics graphics) {
        String s = String.format("%04d", score);
        new ImageCreator("/default_pack/game/numbers/" + s.charAt(0) + ".png", new Position(29, 2), graphics);
        new ImageCreator("/default_pack/game/numbers/" + s.charAt(1) + ".png", new Position(33, 2), graphics);
        new ImageCreator("/default_pack/game/numbers/" + s.charAt(2) + ".png", new Position(37, 2), graphics);
        new ImageCreator("/default_pack/game/numbers/" + s.charAt(3) + ".png", new Position(41, 2), graphics);
    }

    protected void drawHeart(int health, TextGraphics graphics) {
        for (int i = 0; i < health; i++) new ImageCreator("/default_pack/game/heart.png", new Position(118 - i * 9, 1), graphics);
    }

    protected void drawEnemies(List<Enemy> enemies, TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.ANSI.WHITE);
        for (Enemy enemy : enemies) {
            int x = enemy.getPosition().x();
            int y = enemy.getPosition().y();

            EnemyType type = enemy.getType();

            switch (type) {
                case BASIC -> {
                    graphics.putString(x + 2, y, "███");
                    graphics.putString(x, y + 1, "█  █  █");
                    graphics.putString(x, y + 2, "███ ███");
                    graphics.putString(x + 2, y + 3, "█ █");
                }
                case SHOOTER -> {
                    graphics.putString(x + 2, y, "███");
                    graphics.putString(x, y + 1, "█ █ █ █");
                    graphics.putString(x, y + 2, "███ ███");
                    graphics.putString(x, y + 3, "█ █ █ █");
                }
                case TANK -> {
                    if(enemy.getHp() >= 2){
                        graphics.putString(x + 1, y,     "█   █");
                        graphics.putString(x + 2, y + 1,     "███");
                        graphics.putString(x, y + 2,     "██   ██");
                        graphics.putString(x + 2, y + 3, "███");
                    }
                    else{
                        graphics.putString(x + 1, y,     "   ");
                        graphics.putString(x + 2, y + 1,     "███");
                        graphics.putString(x, y + 2,     " █   █");
                        graphics.putString(x + 2, y + 3, "█ █");
                    }
                }
                case BOSS -> {
                    graphics.putString(x + 2, y,     "█████████");
                    graphics.putString(x + 1, y + 1, "███████████");
                    graphics.putString(x,     y + 2, "████ ███ ████");
                    graphics.putString(x,     y + 3, "████ ███ ████");
                    graphics.putString(x,     y + 4, "█████████████");
                    graphics.putString(x, y + 5, "█ ███   ███ █");
                    graphics.putString(x, y + 6, "█ ███   ███ █");
                    graphics.putString(x + 1, y + 7, "█  █   █  █");
                }
            }
        }
    }

    protected void drawBullets(List<Bullet> bullets, TextGraphics graphics) {
        for (Bullet bullet : bullets) {
            if (bullet.isActive()) {
                if (bullet.isFromEnemy()) {
                    graphics.setForegroundColor(TextColor.ANSI.YELLOW_BRIGHT);
                    int x = bullet.getPosition().x();
                    int y = bullet.getPosition().y();
                    graphics.putString(x, y + 1, "v");
                    graphics.putString(x - 1, y, "v");
                    graphics.putString(x + 1, y, "v");
                } else {
                    graphics.setForegroundColor(TextColor.ANSI.BLUE_BRIGHT);
                    int x = bullet.getPosition().x();
                    int y = bullet.getPosition().y();
                    graphics.putString(x, y, "^");
                    graphics.putString(x - 1, y + 1, "^");
                    graphics.putString(x + 1, y + 1, "^");
                }
            }
        }
    }

    protected void drawCooldown(Ship ship, double percent, TextGraphics graphics) {
        int total = 9;
        int filled = (int) (total * percent);
        int x = ship.getPosition().x() - 3;
        int y = ship.getPosition().y() + 5;
        StringBuilder bar = new StringBuilder();
        for (int i = 0; i < filled; i++) bar.append('O');
        for (int i = filled; i < total; i++) bar.append('█');
        graphics.setForegroundColor(TextColor.ANSI.WHITE);
        if (bar.charAt(8) != 'O') graphics.putString(x, y, "[" + bar + "]");
    }

    protected void drawCollision(Position collision, TextGraphics graphics) {
        if (collision.y() != 0) new ImageCreator("/default_pack/game/enemy_collision.png", collision, graphics);
    }

    protected void drawShipCollision(Position collision, TextGraphics graphics) {
        if (collision.y() != 0) new ImageCreator("/default_pack/game/ship_collision.png", collision, graphics);
    }

    protected abstract void drawBackground(TextGraphics graphics, int width, int height);

    protected abstract Ship getShip(T model);

    protected abstract List<Bullet> getBullets(T model);

    protected abstract List<Enemy> getEnemies(T model);

    protected abstract double getCooldown(T model);

    protected abstract Position getCollision(T model);

    protected abstract Position getShipCollision(T model);

    protected abstract void clearCollision(T model);
}
