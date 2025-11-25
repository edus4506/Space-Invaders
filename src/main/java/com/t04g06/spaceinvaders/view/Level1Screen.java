package com.t04g06.spaceinvaders.view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.model.Space;

public class Level1Screen implements ScreenView {

    private Space space;

    public Level1Screen() {
        space = new Space(150, 50);
    }

    @Override
    public void draw(TextGraphics g, TerminalSize size) {
        space.draw(g, size.getColumns(), size.getRows());
    }

    @Override
    public void handleInput(KeyStroke key) {
        int W = 150;
        int H = 50;

        if (key.getKeyType() == KeyType.ArrowUp)    space.moveShip(space.moveUp(), W, H);
        if (key.getKeyType() == KeyType.ArrowDown)  space.moveShip(space.moveDown(), W, H);
        if (key.getKeyType() == KeyType.ArrowLeft)  space.moveShip(space.moveLeft(), W, H);
        if (key.getKeyType() == KeyType.ArrowRight) space.moveShip(space.moveRight(), W, H);
    }
}
