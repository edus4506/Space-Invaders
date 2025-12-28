package com.t04g06.spaceinvaders.view.shell;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.Mockito.*;

class InstructionsScreenTest {

    @Test
    void draw_executesWithoutThrowing() {
        TextGraphics graphics = mock(TextGraphics.class);
        InstructionsScreen screen = new InstructionsScreen();

        assertDoesNotThrow(() ->
                screen.draw(graphics, 240, 120)
        );
    }

    @Test
    void draw_setsColorsAndWritesText() {
        TextGraphics graphics = mock(TextGraphics.class);
        InstructionsScreen screen = new InstructionsScreen();

        screen.draw(graphics, 240, 120);

        verify(graphics, atLeastOnce()).setForegroundColor(any(TextColor.class));
        verify(graphics, atLeastOnce()).setBackgroundColor(any(TextColor.class));
        verify(graphics, atLeastOnce()).putString(anyInt(), anyInt(), anyString());
    }

    @Test
    void draw_multipleCalls_advanceAnimatorWithoutThrowing() {
        TextGraphics graphics = mock(TextGraphics.class);
        InstructionsScreen screen = new InstructionsScreen();

        assertDoesNotThrow(() -> {
            for (int i = 0; i < 10; i++) {
                screen.draw(graphics, 240, 120);
            }
        });
    }
}
