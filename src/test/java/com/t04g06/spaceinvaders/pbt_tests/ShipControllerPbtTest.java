package com.t04g06.spaceinvaders.pbt_tests;

import com.t04g06.spaceinvaders.controller.ShipController;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.model.Ship;
import net.jqwik.api.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ShipControllerPbtTest {

    enum Move { LEFT, RIGHT }

    @Property(tries = 200)
    void shipNeverLeavesBounds(@ForAll("maxX") int maxX,
                               @ForAll("startX") int startX,
                               @ForAll("moves") List<Move> moves) {

        int minX = 0;
        int boundedStartX = Math.min(Math.max(startX, minX), maxX);

        Ship ship = new Ship(boundedStartX, 10, 3);
        ShipController controller = new ShipController();

        for (Move m : moves) {
            if (m == Move.LEFT) controller.moveLeft(ship, minX);
            else controller.moveRight(ship, maxX);

            int x = ship.getPosition().x();
            assertTrue(x >= minX && x <= maxX);
        }
    }

    @Provide
    Arbitrary<Integer> maxX() {
        return Arbitraries.integers().between(0, 200);
    }

    @Provide
    Arbitrary<Integer> startX() {
        return Arbitraries.integers().between(-200, 400);
    }

    @Provide
    Arbitrary<List<Move>> moves() {
        return Arbitraries.of(Move.LEFT, Move.RIGHT).list().ofMaxSize(500);
    }
}
