package com.t04g06.spaceinvaders.view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.model.Bullet;
import com.t04g06.spaceinvaders.model.Position;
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

    public void drawScore(TextGraphics g, int score) {
        String s = String.format("%02d", score);

        new ImageCreator("/default_pack/numbers/" + s.charAt(0) + ".png", new Position(29, 3), g);
        new ImageCreator("/default_pack/numbers/" + s.charAt(1) + ".png", new Position(33, 3), g);
    }

    public void drawHeart(TextGraphics g) {
        new ImageCreator("/default_pack/heart.png", new Position(118, 2), g);
        new ImageCreator("/default_pack/heart.png", new Position(109, 2), g);
        new ImageCreator("/default_pack/heart.png", new Position(100, 2), g);
    }

    public void drawColision(Position colision, TextGraphics g) {
        new ImageCreator("/default_pack/colision.png", colision, g);
    }

    public Space getSpace() {
        return space;
    }
}
