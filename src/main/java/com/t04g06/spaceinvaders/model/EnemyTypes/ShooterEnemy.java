package com.t04g06.spaceinvaders.model.EnemyTypes;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.model.Enemy;

public class ShooterEnemy extends Enemy {
    public ShooterEnemy(int x, int y){super(x,y, 1);}

    public void draw(TextGraphics graphics){
        int x = getPosition().x();
        int y = getPosition().y();

        graphics.putString(x + 2, y, "███");
        graphics.putString(x, y + 1, "█ █ █ █");
        graphics.putString(x, y + 2, "███ ███");
        graphics.putString(x, y + 3, "█ █ █ █");
    }
}
