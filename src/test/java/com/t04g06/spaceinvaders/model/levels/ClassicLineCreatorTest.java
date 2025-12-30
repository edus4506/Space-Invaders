package com.t04g06.spaceinvaders.model.levels;

import com.t04g06.spaceinvaders.model.EnemyLevelSpace;
import com.t04g06.spaceinvaders.model.levels.line.ClassicLineCreator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class ClassicLineCreatorTest {

    private ClassicLineCreator creator;

    @BeforeEach
    void setUp() {
        creator = new ClassicLineCreator();
    }

    @Test
    void testCreateLineWithNormalLevelSpace() {
        EnemyLevelSpace space = mock(EnemyLevelSpace.class);

        creator.createLine(space, 0);

        verify(space, times(1)).createEnemyLine(0);
    }
}
