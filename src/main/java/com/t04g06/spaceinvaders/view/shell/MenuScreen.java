package com.t04g06.spaceinvaders.view.shell;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.utils.FrameAnimator;
import com.t04g06.spaceinvaders.utils.ImageCreator;
import com.t04g06.spaceinvaders.view.ScreenView;

public class MenuScreen implements ScreenView {

    private final FrameAnimator animator = new FrameAnimator(
            100,
            "/default_pack/background/menu/menu_background.png",
            "/default_pack/background/menu/menu_background2.png",
            "/default_pack/background/menu/menu_background3.png"
    );

    @Override
    public void draw(TextGraphics graphics, int width, int height) {
        new ImageCreator(animator.next(), "centro", graphics, width, height);
    }
}
