package com.t04g06.spaceinvaders.model.observer;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class ShipDeathObserverTest {

    @Test
    void onNotify_whenShipDied_changesStateToGameOverRestartTrue() {
        Game game = mock(Game.class);
        ShipDeathObserver obs = new ShipDeathObserver(game);

        obs.onNotify(new ShipEvent(ShipEventType.SHIP_DIED, 0));

        verify(game).changeState(StateType.GAMEOVER, true);
        verifyNoMoreInteractions(game);
    }

    @Test
    void onNotify_whenNotShipDied_doesNothing() {
        Game game = mock(Game.class);
        ShipDeathObserver obs = new ShipDeathObserver(game);

        obs.onNotify(new ShipEvent(ShipEventType.HEALTH_CHANGED, 1));

        verifyNoInteractions(game);
    }
}
