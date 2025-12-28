package com.t04g06.spaceinvaders.utils;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.model.Position;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class ImageCreatorTest {

    @Test
    void constructorThrowsRuntimeExceptionWhenImageNotFound() {
        TextGraphics graphics = mock(TextGraphics.class);
        assertThrows(RuntimeException.class, () -> new ImageCreator("/non_existing_image.png", new Position(0, 0), graphics));
    }

    @Test
    void centeredConstructorThrowsRuntimeExceptionWhenImageNotFound() {
        TextGraphics graphics = mock(TextGraphics.class);
        assertThrows(RuntimeException.class, () -> new ImageCreator("/non_existing_image.png", "centro", graphics, 50, 50));
    }

    private static <T> T allocate(Class<T> cls) throws Exception {
        Constructor<?> objCtor = Object.class.getDeclaredConstructor();
        objCtor.setAccessible(true);
        Object o = objCtor.newInstance();
        return cls.cast(o);
    }

    private static void setField(Object target, String field, Object value) throws Exception {
        Field f = target.getClass().getDeclaredField(field);
        f.setAccessible(true);
        f.set(target, value);
    }
}
