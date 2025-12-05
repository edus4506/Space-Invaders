package com.t04g06.spaceinvaders.view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.model.Bullet;
import com.t04g06.spaceinvaders.model.Space;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.utils.ImageCreator;

public class GameplayScreen implements ScreenView {

    private final Space space;

    public GameplayScreen(Space space) {
        this.space = space;
    }

    @Override
    public void draw(TextGraphics g, TerminalSize size) {
        g.setBackgroundColor(TextColor.ANSI.BLACK);
        g.fill(' ');

        new ImageCreator("/default_pack/gameplay_background.png", "centro", g, size);

        space.getShip().draw(g);

        for (Enemy e : space.getEnemies()) {
            e.draw(g);
        }

        for (Bullet b : space.getBullets()) {
            b.draw(g);
        }
    }

    public Space getSpace() {
        return space;
    }
}
