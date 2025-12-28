package com.t04g06.spaceinvaders.controller.command.enemy;

import com.t04g06.spaceinvaders.controller.ShipController;
import com.t04g06.spaceinvaders.model.LevelSpace;
import com.t04g06.spaceinvaders.model.Ship;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class ShootCommandTest {

    @Test
    void execute_shootsAndUpdatesLastShotTimeWhenCooldownPassed() {
        ShipController controller = mock(ShipController.class);
        LevelSpace space = mock(LevelSpace.class);
        Ship ship = mock(Ship.class);

        when(space.getShip()).thenReturn(ship);
        when(ship.getShotCooldown()).thenReturn(100);
        when(space.getLastShotTime()).thenReturn(0L);

        ShootCommand command = new ShootCommand(controller, space);

        command.execute();

        verify(controller).shoot(space);
        verify(space).setLastShotTime(anyLong());
    }

    @Test
    void execute_doesNotShootWhenCooldownNotPassed() {
        ShipController controller = mock(ShipController.class);
        LevelSpace space = mock(LevelSpace.class);
        Ship ship = mock(Ship.class);

        when(space.getShip()).thenReturn(ship);
        when(ship.getShotCooldown()).thenReturn(Integer.MAX_VALUE);
        when(space.getLastShotTime()).thenReturn(System.currentTimeMillis());

        ShootCommand command = new ShootCommand(controller, space);

        command.execute();

        verify(controller, never()).shoot(any());
        verify(space, never()).setLastShotTime(anyLong());
    }
}
