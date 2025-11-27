package com.t04g06.spaceinvaders.view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.utils.ImageCreator;

public class MenuScreen implements ScreenView {

    private ImageCreator background;

    @Override
    public void draw(TextGraphics g, TerminalSize size) {

        if (background == null) {
            ImageCreator.Dimensions dim = ImageCreator.getDimensions("/menu_background.png");

            int px = (size.getColumns() - dim.width()) / 2;
            int py = (size.getRows() - dim.height()) / 2;

            background = new ImageCreator("/menu_background.png", new Position(px, py));
        }

        background.draw(g);
    }

}
