package com.t04g06.spaceinvaders.model.powerups;

import com.t04g06.spaceinvaders.model.EnemyLevelSpace;
import com.t04g06.spaceinvaders.model.Ship;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.configuration.IMockitoConfiguration;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EnemySlowDownPowerUpTest {

    private EnemySlowDownPowerUp powerUp;
    private Ship ship;
    private EnemyLevelSpace space;

    @BeforeEach
    void setUp() {
        powerUp = new EnemySlowDownPowerUp(200);
        ship = mock(Ship.class);
        space = mock(EnemyLevelSpace.class);
    }

    @Test
    void getSlowDown_returnsConstructorValue() {
        assertEquals(200, powerUp.getSlowDown());
    }

    @Test
    void testApplyIncreasesEnemyMoveDelayModifier() {
        when(space.getEnemyMoveDelayModifier()).thenReturn(1000L);

        powerUp.apply(ship, space);

        verify(space).setEnemyMoveDelayModifier(1200L);
    }
}
