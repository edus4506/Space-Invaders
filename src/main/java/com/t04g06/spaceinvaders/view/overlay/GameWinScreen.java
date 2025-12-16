package com.t04g06.spaceinvaders.view.overlay;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.utils.ImageCreator;
import com.t04g06.spaceinvaders.view.ScreenView;

public class GameWinScreen implements ScreenView {
    @Override
    public void draw(TextGraphics graphics, int width, int height){
        new ImageCreator("/default_pack/overlay/game_win.png", "centro", graphics, width, height);
    }
}
