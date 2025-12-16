package com.t04g06.spaceinvaders.view.shell;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.utils.ImageCreator;
import com.t04g06.spaceinvaders.view.ScreenView;

public class MenuScreen implements ScreenView {
    private int c = 0;

    @Override
    public void draw(TextGraphics graphics, int width, int height) {
        if ((c / 100) % 3 == 0) new ImageCreator("/default_pack/background/menu/menu_background.png", "centro", graphics, width, height);

        else if ((c / 100) % 3 == 1) new ImageCreator("/default_pack/background/menu/menu_background2.png", "centro", graphics, width, height);

        else new ImageCreator("/default_pack/background/menu/menu_background3.png", "centro", graphics, width, height);

        c++;
        if (c >= 300) c = 0;
    }
}
