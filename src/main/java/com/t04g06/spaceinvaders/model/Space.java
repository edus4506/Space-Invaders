package com.t04g06.spaceinvaders.model;

import com.googlecode.lanterna.*;
import com.googlecode.lanterna.graphics.TextGraphics;

public class Space {

    private final int height;
    private final int width;
    private final Ship ship;
    private final Enemy enemy;

    public Space(int width, int height){
        this.height = height;
        this.width = width;
        this.ship = new Ship(width/2, height-5);
        this.enemy = new Enemy(width/2, 10);

    }

    public Ship getShip() { return ship; }
    public Enemy getEnemy() { return  enemy; }

    public int getMinX() {return 0;}
    public int getMinY() {return height - 10;}
    public int getMaxX() {return width - 5;}
    public int getMaxY() {return height - 4;}

    public void draw(TextGraphics screen, int fullWidth, int fullHeight) {
        screen.setBackgroundColor(TextColor.Factory.fromString("#336699"));
        screen.fillRectangle(new TerminalPosition(0, 0),
                new TerminalSize(fullWidth, fullHeight), ' ');
        ship.draw(screen);
        enemy.draw(screen);
    }
}