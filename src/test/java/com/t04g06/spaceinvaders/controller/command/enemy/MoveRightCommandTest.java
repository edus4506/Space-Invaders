package com.t04g06.spaceinvaders.controller.command.enemy;

import com.t04g06.spaceinvaders.controller.ShipController;
import com.t04g06.spaceinvaders.model.LevelSpace;
import com.t04g06.spaceinvaders.model.Ship;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class MoveRightCommandTest {

    private ShipController controller;
    private LevelSpace space;
    private Ship ship;
    private MoveRightCommand command;

    @BeforeEach
    void setUp() {
        controller = mock(ShipController.class);
        space = mock(LevelSpace.class);
        ship = mock(Ship.class);

        when(space.getShip()).thenReturn(ship);
        when(space.getMaxX()).thenReturn(100);

        command = new MoveRightCommand(controller, space);
    }

    @Test
    void executeMovesShipRight() {
        command.execute();

        verify(controller, times(1)).moveRight(ship, 100);
        verifyNoMoreInteractions(controller);
    }
}
