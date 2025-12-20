package com.t04g06.spaceinvaders.view.shell;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.utils.FrameAnimator;
import com.t04g06.spaceinvaders.utils.ImageCreator;
import com.t04g06.spaceinvaders.view.ScreenView;

public class InstructionsScreen implements ScreenView {

    private final FrameAnimator animator = new FrameAnimator(
            100,
            "/default_pack/background/instructions/instructions_background.png",
            "/default_pack/background/instructions/instructions_background2.png",
            "/default_pack/background/instructions/instructions_background3.png"
    );

    @Override
    public void draw(TextGraphics graphics, int width, int height) {
        new ImageCreator(animator.next(), "centro", graphics, width, height);

        graphics.setForegroundColor(new TextColor.RGB(200, 200, 255));
        graphics.setBackgroundColor(new TextColor.RGB(16, 20, 42));

        String[] left = {
                "Press A or D or use",
                "Arrows to move",
                "the ship",
                "", "", "",
                "Press SPACE to shoot",
                "", "", "",
                "if the enemy line",
                "reaches the bottom",
                "you lose immediately",
                "", "", "",
                "Different enemies",
                "will have",
                "different abilities",
                "", "", "",
                "if you get shot by",
                "an enemy",
                "you lose one life"
        };

        String[] center = {
                "Press ESC to pause",
                "", "", "",
                "Press ESC to leave",
                "instructions",
                "", "", "",
                "After each level",
                "a power up option",
                "is given",
                "", "", "",
                "After every loss",
                "the game restarts",
                "", "", "",
                "There are ",
                "no checkpoints",
                "so all power ups",
                "get reset",
                ""
        };

        String[] right = {
                "Shoot all enemies",
                "to win each level",
                "", "", "",
                "Avoid enemy shots",
                "", "", "",
                "Defeat the boss",
                "to win the game",
                "", "", "",
                "Manage your lives",
                "and power ups",
                "very carefully",
                "","","",
                "Clear the edges",
                "first to slow",
                "enemy advance",
                "",""
        };

        int baseY = height / 2;

        for (int i = 0; i < center.length; i++) {
            graphics.putString((width / 6 + 2 - left[i].length()/2), baseY + i, left[i]);
            graphics.putString((width - center[i].length()) / 2, baseY + i, center[i]);
            graphics.putString((width*5 / 6 - 1 - right[i].length()/2), baseY + i, right[i]);
        }
    }
}
