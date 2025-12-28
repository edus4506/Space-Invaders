package com.t04g06.spaceinvaders.utils;

import com.googlecode.lanterna.screen.Screen;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TerminalCreatorTest {

    @Test
    void constructorCreatesScreenWithoutThrowing() {
        assertDoesNotThrow(() -> {
            TerminalCreator creator = new TerminalCreator(10, 10);
            assertNotNull(creator.getScreen());
        });
    }

    @Test
    void getScreenReturnsSameInstance() throws Exception {
        TerminalCreator creator = new TerminalCreator(10, 10);
        Screen screen = creator.getScreen();

        assertSame(screen, creator.getScreen());
    }

    @Test
    void multipleCreatorsProduceIndependentScreens() throws Exception {
        TerminalCreator c1 = new TerminalCreator(10, 10);
        TerminalCreator c2 = new TerminalCreator(10, 10);

        assertNotSame(c1.getScreen(), c2.getScreen());
    }
}
