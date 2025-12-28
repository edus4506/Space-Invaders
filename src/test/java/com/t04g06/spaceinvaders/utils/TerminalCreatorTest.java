package com.t04g06.spaceinvaders.utils;

import com.googlecode.lanterna.screen.Screen;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

class TerminalCreatorTest {

    @Test
    void constructorCreatesScreenWithoutThrowing() {
        Screen mockScreen = Mockito.mock(Screen.class);

        assertDoesNotThrow(() -> {
            TerminalCreator creator = new TerminalCreator(10, 10, (w, h) -> mockScreen);
            assertNotNull(creator.getScreen());
        });
    }

    @Test
    void getScreenReturnsSameInstance() throws Exception {
        Screen mockScreen = Mockito.mock(Screen.class);

        TerminalCreator creator = new TerminalCreator(10, 10, (w, h) -> mockScreen);
        assertSame(mockScreen, creator.getScreen());
        assertSame(creator.getScreen(), creator.getScreen());
    }

    @Test
    void multipleCreatorsProduceIndependentScreens() throws Exception {
        Screen s1 = Mockito.mock(Screen.class);
        Screen s2 = Mockito.mock(Screen.class);

        TerminalCreator c1 = new TerminalCreator(10, 10, (w, h) -> s1);
        TerminalCreator c2 = new TerminalCreator(10, 10, (w, h) -> s2);

        assertNotSame(c1.getScreen(), c2.getScreen());
    }
}
