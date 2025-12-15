package com.t04g06.spaceinvaders.model.EnemyTypes;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.model.Enemy;

public class TankEnemy extends Enemy {
    public TankEnemy(int x, int y) {
        super(x, y, 2);
    }

    @Override
    public void draw(TextGraphics graphics) {
        int x = getPosition().x();
        int y = getPosition().y();

        if(getHp() >= 2){graphics.putString(x + 1, y,     "█   █");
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
}
