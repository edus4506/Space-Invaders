package com.t04g06.spaceinvaders.view.inbetween;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.utils.ImageCreator;
import com.t04g06.spaceinvaders.view.ScreenView;

public class InBetweenTwoThreeScreen implements ScreenView {
    @Override
    public void draw(TextGraphics graphics, int width, int height){
        new ImageCreator("/default_pack/overlay/in_between_two_three.png", "centro", graphics, width, height);

        graphics.setBackgroundColor(new TextColor.RGB(188, 205, 186));
        graphics.setForegroundColor(new TextColor.RGB(12, 10, 10));

        String[] s1 = {
                " press 1",
                " to slow",
                "enemies down"
        };
        for (int i = 0; i < s1.length; i++) {
            int x = (70 - s1[i].length()) / 2 -1;
            int y = height / 2 - 3;
            graphics.putString(x, y+i, s1[i]);
        }

        String[] s2 = {
                "press 2",
                "to get",
                "double shot"
        };
        for (int i = 0; i < s2.length; i++) {
            int x = (189 - s2[i].length()) / 2;
            int y = height / 2 - 3;
            graphics.putString(x, y+i, s2[i]);
        }

        String[] options = {
                "",
                "Press Q to leave",
                "",
                "Press M to return",
                "to Main Menu",
        };



        for (int i = 0; i < options.length; i++) {
            int x = (width - options[i].length()) / 2;
            int y = height / 2 + 10;
            graphics.putString(x, y+i, options[i]);
        }
    }
}
