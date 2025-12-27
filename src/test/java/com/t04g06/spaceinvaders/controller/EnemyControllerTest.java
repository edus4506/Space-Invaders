package com.t04g06.spaceinvaders.controller;

import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class EnemyControllerTest {

    private EnemyController controller;
    private Enemy enemy;

    @BeforeEach
    void setUp() {
        controller = new EnemyController();
        enemy = mock(Enemy.class);

        when(enemy.getPosition()).thenReturn(new Position(10, 20));
    }

    @Test
    void moveLeft_shouldDecreaseXByOne() {
        controller.moveLeft(enemy);

        ArgumentCaptor<Position> captor = ArgumentCaptor.forClass(Position.class);
        verify(enemy).setPosition(captor.capture());

        Position newPos = captor.getValue();
        assertEquals(9, newPos.x());
        assertEquals(20, newPos.y());
    }

    @Test
    void moveRight_shouldIncreaseXByOne() {
        controller.moveRight(enemy);

        ArgumentCaptor<Position> captor = ArgumentCaptor.forClass(Position.class);
        verify(enemy).setPosition(captor.capture());

        Position newPos = captor.getValue();
        assertEquals(11, newPos.x());
        assertEquals(20, newPos.y());
    }

    @Test
    void moveDown_shouldIncreaseYByTen() {
        controller.moveDown(enemy);

        ArgumentCaptor<Position> captor = ArgumentCaptor.forClass(Position.class);
        verify(enemy).setPosition(captor.capture());

        Position newPos = captor.getValue();
        assertEquals(10, newPos.x());
        assertEquals(30, newPos.y());
    }
}
