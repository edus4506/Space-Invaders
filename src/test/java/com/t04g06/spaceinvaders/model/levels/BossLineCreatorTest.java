package com.t04g06.spaceinvaders.model.levels;

import com.t04g06.spaceinvaders.model.EnemyLevelSpace;
import com.t04g06.spaceinvaders.model.levels.line.BossLineCreator;
import com.t04g06.spaceinvaders.model.levels.space.LevelBossSpace;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class BossLineCreatorTest {

    private BossLineCreator creator;

    @BeforeEach
    void setUp() {
        creator = new BossLineCreator();
    }

    @Test
    void testCreateLineWithLevelBossSpace() {
        LevelBossSpace bossSpace = mock(LevelBossSpace.class);

        creator.createLine(bossSpace, 0);

        verify(bossSpace, times(1)).createEnemyLine(0);
    }

    @Test
    void testCreateLineWithNonBossSpaceDoesNothing() {
        EnemyLevelSpace normalSpace = mock(EnemyLevelSpace.class);

        assertDoesNotThrow(() -> creator.createLine(normalSpace, 0));

        verifyNoInteractions(normalSpace);
    }
}
