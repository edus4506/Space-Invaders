package com.t04g06.spaceinvaders.model;

import com.googlecode.lanterna.TerminalSize;

import java.util.ArrayList;
import java.util.List;

public class Space {

    private final int height;
    private final int width;

    private final Ship ship;
    private final List<Bullet> bullets;
    private final List<Enemy> enemies;
    private Position collisions;

    private final int enemyLineCount = 3;
    private final int enemyCount = 7;

    public Space(int width, int height){
        this.height = height;
        this.width = width;
        this.ship = new Ship(width / 2, height - 7, 5);
        this.bullets = new ArrayList<>();
        this.enemies = new ArrayList<>();
        this.collisions = new Position(0,0);
    }

    public void createEnemyLine(int linesAdded){
        if(linesAdded%2==0){
            for (int i = 0; i < enemyCount; i++) {
                int startX = width - 10 - ((enemyCount - 1) * 12);
                enemies.add(new Enemy(startX + i * 12, 10));
            }
        }
        else{
            for (int i = 0; i < enemyCount; i++) {
                enemies.add(new Enemy(5 + i * 12, 10));
            }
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

    public List<Bullet> getBullets() {
        return bullets;
    }

    public int getEnemyLineCount() {
        return enemyLineCount;
    }

    public Position getCollisions() {
        return collisions;
    }

    public void setCollision(Position collision) {
        collisions = collision;
    }
}
