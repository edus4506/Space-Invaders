package com.t04g06.spaceinvaders.model;

import com.googlecode.lanterna.*;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.util.ArrayList;
import java.util.List;

public class Space {

    private final int height;
    private final int width;
    private final Ship ship;
    private final List<Enemy> enemies = new ArrayList<>();
    private final int enemyCount = 7;

    public Space(int width, int height){
        this.height = height;
        this.width = width;
        this.ship = new Ship(width/2, height-5);

        int startX = width / 2 - (enemyCount * 6);

        int y = 10;

        for (int i = 0; i < enemyCount; i++) {
            enemies.add(new Enemy(startX + i * 12, y));
        }
    }

    public Ship getShip() { return ship; }
    public List<Enemy> getEnemies() { return enemies; }

    public int getMinX() { return 0; }
    public int getMaxX() { return width - 5; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }

    public void draw(TextGraphics screen, int w, int h) {
        screen.setBackgroundColor(TextColor.ANSI.BLACK);
        screen.fillRectangle(new TerminalPosition(0, 0),
                new TerminalSize(w, h), ' ');

        ship.draw(screen);

        for (Enemy e : enemies)
            e.draw(screen);
    }
}
