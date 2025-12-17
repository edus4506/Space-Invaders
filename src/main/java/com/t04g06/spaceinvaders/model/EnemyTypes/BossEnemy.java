package com.t04g06.spaceinvaders.model.EnemyTypes;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.model.Enemy;

public class BossEnemy extends Enemy {
    public BossEnemy(int x, int y) {
        super(x, y, 200);
    }

    @Override
    public void draw(TextGraphics graphics) {
        int x = getPosition().x() - 3;
        int y = getPosition().y();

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
