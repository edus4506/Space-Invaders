package com.t04g06.spaceinvaders.controller.command.enemy;

import com.t04g06.spaceinvaders.controller.ShipController;
import com.t04g06.spaceinvaders.model.LevelSpace;
import com.t04g06.spaceinvaders.model.Ship;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class MoveLeftCommandTest {

    @Test
    void execute_shouldMoveShipLeftWithinBounds() {
        ShipController controller = mock(ShipController.class);
        LevelSpace space = mock(LevelSpace.class);
        Ship ship = mock(Ship.class);

        when(space.getShip()).thenReturn(ship);
        when(space.getMinX()).thenReturn(0);

        MoveLeftCommand command = new MoveLeftCommand(controller, space);

        command.execute();

        verify(controller).moveLeft(ship, 0);
    }
}
