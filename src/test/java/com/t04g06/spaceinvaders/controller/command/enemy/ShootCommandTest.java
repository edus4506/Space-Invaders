package com.t04g06.spaceinvaders.controller.command.enemy;

import com.t04g06.spaceinvaders.controller.ShipController;
import com.t04g06.spaceinvaders.model.LevelSpace;
import com.t04g06.spaceinvaders.model.Ship;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class ShootCommandTest {

    private ShipController controller;
    private LevelSpace space;
    private Ship ship;
    private ShootCommand shootCommand;

    @BeforeEach
    void setUp() {
        controller = mock(ShipController.class);
        space = mock(LevelSpace.class);
        ship = mock(Ship.class);

        when(space.getShip()).thenReturn(ship);

        shootCommand = new ShootCommand(controller, space);
    }

    @Test
    void shootsWhenCooldownHasPassed() {
        long now = System.currentTimeMillis();
        when(space.getLastShotTime()).thenReturn(now - 1000);
        when(ship.getShotCooldown()).thenReturn(500);

        shootCommand.execute();

        verify(controller, times(1)).shoot(space);
        verify(space, times(1)).setLastShotTime(anyLong());
    }

    @Test
    void doesNotShootWhenCooldownHasNotPassed() {
        long now = System.currentTimeMillis();
        when(space.getLastShotTime()).thenReturn(now - 100);
        when(ship.getShotCooldown()).thenReturn(500);

        shootCommand.execute();

        verify(controller, never()).shoot(any());
        verify(space, never()).setLastShotTime(anyLong());
    }
}
