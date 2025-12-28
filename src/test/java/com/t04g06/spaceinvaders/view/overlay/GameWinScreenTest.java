package com.t04g06.spaceinvaders.view.overlay;

import com.googlecode.lanterna.graphics.TextGraphics;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.Mockito.mock;

class GameWinScreenTest {

    @Test
    void draw_executesWithoutThrowing() {
        TextGraphics graphics = mock(TextGraphics.class);
        GameWinScreen screen = new GameWinScreen();

        assertDoesNotThrow(() ->
                screen.draw(graphics, 200, 100)
        );
    }

    @Test
    void draw_multipleCalls_cycleFramesWithoutThrowing() {
        TextGraphics graphics = mock(TextGraphics.class);
        GameWinScreen screen = new GameWinScreen();

        assertDoesNotThrow(() -> {
            for (int i = 0; i < 30; i++) {
                screen.draw(graphics, 200, 100);
            }
        });
    }

    @Test
    void draw_withDifferentSizes_doesNotThrow() {
        TextGraphics graphics = mock(TextGraphics.class);
        GameWinScreen screen = new GameWinScreen();

        assertDoesNotThrow(() -> {
            screen.draw(graphics, 80, 24);
            screen.draw(graphics, 300, 150);
        });
    }
}
