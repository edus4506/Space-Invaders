package com.t04g06.spaceinvaders.view.level;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.utils.ImageCreator;

import java.util.List;

public class LevelOneScreen {

    public void draw(TextGraphics graphics, int width, int height, LevelOneSpace levelOneSpace) {
        graphics.setBackgroundColor(TextColor.ANSI.BLACK);
        graphics.fill(' ');

        new ImageCreator("/default_pack/gameplay_background.png", "centro", graphics, width, height);

        drawShip(levelOneSpace.getShip(), graphics);

        drawEnemies(levelOneSpace.getEnemies(), graphics);

        drawBullets(levelOneSpace.getBullets(), graphics);

        drawCooldown(levelOneSpace.getShip(), levelOneSpace.getCooldownPercent(), graphics);

        if(levelOneSpace.getCollisions().y() != 0){
            drawCollision(levelOneSpace.getCollisions(), graphics);
            levelOneSpace.setCollision(new Position(0,0));
        }
    }

    public void drawShip(Ship ship, TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.ANSI.WHITE);
        graphics.setBackgroundColor(new TextColor.RGB(12, 10, 10));

        int x = ship.getPosition().x();
        int y = ship.getPosition().y();

        graphics.putString(x,     y,     " /-\\ ");
        graphics.putString(x,     y + 1, "/###\\");
        graphics.putString(x,     y + 2, "|###|");
        graphics.putString(x,     y + 3, " \\-/ ");

        drawScore(ship.getScore(), graphics);
        drawHeart(ship.getHealth(), graphics);
    }

    public void drawScore(int score, TextGraphics graphics) {
        String s = String.format("%02d", score);

        new ImageCreator("/default_pack/numbers/" + s.charAt(0) + ".png", new Position(29, 2), graphics);
        new ImageCreator("/default_pack/numbers/" + s.charAt(1) + ".png", new Position(33, 2), graphics);
    }

    public void drawHeart(int health, TextGraphics graphics) {
        for(int i=0; i<health; i++){
            new ImageCreator("/default_pack/heart.png", new Position(118 - i * 9, 1), graphics);
        }
    }

    public void drawEnemies(List<Enemy> enemies, TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.ANSI.WHITE);
        for (Enemy enemy : enemies) {
            int x = enemy.getPosition().x();
            int y = enemy.getPosition().y();

            graphics.putString(x+2, y,"███");
            graphics.putString(x,y+1,"█"); graphics.putString(x+3,y+1,"█"); graphics.putString(x+6,y+1,"█");
            graphics.putString(x,y+2,"███"); graphics.putString(x+4,y+2,"███");
            graphics.putString(x+2,y+3,"█"); graphics.putString(x+4,y+3,"█");
        }
    }

    public void drawCollision(Position colision, TextGraphics graphics) {
        new ImageCreator("/default_pack/collision.png", colision, graphics);
    }

    public void drawBullets(List<Bullet> bullets, TextGraphics graphics) {
        for (Bullet bullet : bullets){
            if (bullet.isActive()) {
                graphics.setForegroundColor(TextColor.ANSI.RED_BRIGHT);

                int x = bullet.getPosition().x();
                int y = bullet.getPosition().y();

                graphics.putString(x, y, "^");
                graphics.putString(x - 1, y + 1, "^");
                graphics.putString(x + 1, y + 1, "^");
            }
        }
    }

    public void drawCooldown(Ship ship, double percent, TextGraphics graphics) {
        int total = 9;
        int filled = (int)(total * percent);

        int x = ship.getPosition().x() - 3;
        int y = ship.getPosition().y() + 5;

        StringBuilder bar = new StringBuilder();
        for (int i = 0; i < filled; i++) bar.append('O');
        for (int i = filled; i < total; i++) bar.append('█');

        graphics.setForegroundColor(TextColor.ANSI.WHITE);

        if(bar.charAt(8) != 'O') graphics.putString(x, y, "[" + bar + "]");

    }
}
