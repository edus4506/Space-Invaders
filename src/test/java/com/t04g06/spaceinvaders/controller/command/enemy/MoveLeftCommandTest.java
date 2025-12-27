package com.t04g06.spaceinvaders.controller.command.enemy;

import com.t04g06.spaceinvaders.controller.ShipController;
import com.t04g06.spaceinvaders.model.LevelSpace;
import com.t04g06.spaceinvaders.model.Ship;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class MoveLeftCommandTest {

    private ShipController controller;
    private LevelSpace space;
    private Ship ship;
    private MoveLeftCommand command;

    @BeforeEach
    void setUp() {
        controller = mock(ShipController.class);
        space = mock(LevelSpace.class);
        ship = mock(Ship.class);

        when(space.getShip()).thenReturn(ship);
        when(space.getMaxX()).thenReturn(0);

        command = new MoveLeftCommand(controller, space);
    }

    @Test
    void executeMovesShipRight() {
        command.execute();

        verify(controller, times(1)).moveLeft(ship, 0);
        verifyNoMoreInteractions(controller);
    }
}
