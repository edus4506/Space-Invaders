package com.t04g06.spaceinvaders.view.inbetween;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.Mockito.*;

class InBetweenThreeBossScreenTest {

    @Test
    void draw_executesTextDrawingBranches() {
        TextGraphics graphics = mock(TextGraphics.class);
        InBetweenThreeBossScreen screen = new InBetweenThreeBossScreen();

        assertDoesNotThrow(() ->
                screen.draw(graphics, 200, 100)
        );

        verify(graphics, atLeastOnce()).setBackgroundColor(any(TextColor.class));
        verify(graphics, atLeastOnce()).setForegroundColor(any(TextColor.class));
        verify(graphics, atLeastOnce()).putString(anyInt(), anyInt(), anyString());
    }

    @Test
    void draw_withDifferentDimensions_stillExecutes() {
        TextGraphics graphics = mock(TextGraphics.class);
        InBetweenThreeBossScreen screen = new InBetweenThreeBossScreen();

        assertDoesNotThrow(() ->
                screen.draw(graphics, 120, 40)
        );

        verify(graphics, atLeastOnce()).putString(anyInt(), anyInt(), anyString());
    }

    @Test
    void draw_multipleCalls_doNotThrow() {
        TextGraphics graphics = mock(TextGraphics.class);
        InBetweenThreeBossScreen screen = new InBetweenThreeBossScreen();

        assertDoesNotThrow(() -> {
            screen.draw(graphics, 160, 60);
            screen.draw(graphics, 160, 60);
        });
    }
}
