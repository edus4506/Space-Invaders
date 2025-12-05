package com.t04g06.spaceinvaders.model;

import com.googlecode.lanterna.TerminalSize;

import java.util.ArrayList;
import java.util.List;

public class Space {

    private final int height;
    private final int width;
    private final Ship ship;
    private List<Bullet> bullets = new ArrayList<>();
    private final List<Enemy> enemies = new ArrayList<>();
    private final int enemyCount = 7;

    public Space(int width, int height){
        this.height = height;
        this.width = width;
        this.ship = new Ship(width / 2, height - 5);

        int startX = width / 2 - (enemyCount * 6);
        int y = 10;

        for (int i = 0; i < enemyCount; i++) {
            enemies.add(new Enemy(startX + i * 12, y));
            enemies.add(new Enemy(startX + i * 12, y+10));
            enemies.add(new Enemy(startX + i * 12, y+20));
        }
    }
    public TerminalSize getSize() {
        return new TerminalSize(width, height);
    }

    public Ship getShip(){
        return ship;
    }

    public List<Enemy> getEnemies(){
        return enemies;
    }

    public int getMinX(){
        return 0;
    }

    public int getMaxX(){
        return width - 5;
    }

    public int getWidth(){
        return width;
    }

    public int getHeight(){
        return height;
    }

    public List<Bullet> getBullets() { return bullets; }
}
