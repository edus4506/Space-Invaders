package com.t04g06.spaceinvaders.view.overlay;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.utils.FrameAnimator;
import com.t04g06.spaceinvaders.utils.ImageCreator;
import com.t04g06.spaceinvaders.view.ScreenView;

public class GameWinScreen implements ScreenView {

    private FrameAnimator animator = new FrameAnimator(
            20,
            "/default_pack/overlay/game_win/game_win1.png",
            "/default_pack/overlay/game_win/game_win2.png",
            "/default_pack/overlay/game_win/game_win3.png",
            "/default_pack/overlay/game_win/game_win4.png",
            "/default_pack/overlay/game_win/game_win5.png",
            "/default_pack/overlay/game_win/game_win6.png",
            "/default_pack/overlay/game_win/game_win7.png",
            "/default_pack/overlay/game_win/game_win8.png",
            "/default_pack/overlay/game_win/game_win9.png",
            "/default_pack/overlay/game_win/game_win10.png",
            "/default_pack/overlay/game_win/game_win11.png",
            "/default_pack/overlay/game_win/game_win12.png",
            "/default_pack/overlay/game_win/game_win13.png"
    );

    @Override
    public void draw(TextGraphics graphics, int width, int height){
        new ImageCreator(animator.next(), new Position(0, 16), graphics);
    }
}
