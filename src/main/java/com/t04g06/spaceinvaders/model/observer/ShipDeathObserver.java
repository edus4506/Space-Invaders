package com.t04g06.spaceinvaders.model.observer;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.state.StateType;

public class ShipDeathObserver implements Observer<ShipEvent> {

    private final Game game;

    public ShipDeathObserver(Game game) {
        this.game = game;
    }

    @Override
    public void onNotify(ShipEvent event) {
        if (event.getType() == ShipEventType.SHIP_DIED) {
            game.changeState(StateType.GAMEOVER, true);
        }
    }
}
