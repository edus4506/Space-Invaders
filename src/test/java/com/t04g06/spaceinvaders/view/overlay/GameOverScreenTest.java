package com.t04g06.spaceinvaders.view.overlay;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.Mockito.*;

class GameOverScreenTest {

    @Test
    void draw_executesWithoutThrowing() {
        TextGraphics graphics = mock(TextGraphics.class);
        GameOverScreen screen = new GameOverScreen();

        assertDoesNotThrow(() ->
                screen.draw(graphics, 200, 100)
        );
    }

    @Test
    void draw_setsColorsAndWritesText() {
        TextGraphics graphics = mock(TextGraphics.class);
        GameOverScreen screen = new GameOverScreen();

        screen.draw(graphics, 200, 100);

        verify(graphics, atLeastOnce()).setForegroundColor(any(TextColor.class));
        verify(graphics, atLeastOnce()).setBackgroundColor(any(TextColor.class));
        verify(graphics, atLeastOnce()).putString(anyInt(), anyInt(), anyString());
    }

    @Test
    void draw_multipleCalls_doNotThrow() {
        TextGraphics graphics = mock(TextGraphics.class);
        GameOverScreen screen = new GameOverScreen();

        assertDoesNotThrow(() -> {
            screen.draw(graphics, 200, 100);
            screen.draw(graphics, 200, 100);
        });
    }
}
