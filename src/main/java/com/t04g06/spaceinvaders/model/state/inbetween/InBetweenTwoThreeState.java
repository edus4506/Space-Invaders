package com.t04g06.spaceinvaders.model.state.inbetween;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.powerups.PowerUpType;
import com.t04g06.spaceinvaders.model.state.AbstractInBetweenState;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.view.ScreenView;

public class InBetweenTwoThreeState extends AbstractInBetweenState {

    public InBetweenTwoThreeState(Game game, ScreenView screen) {
        super(game, screen);
    }

    @Override
    protected StateType getNextState() {
        return StateType.LEVELTHREE;
    }

    @Override
    protected PowerUpType getPowerUpChoice(int option) {
        return switch (option) {
            case 1 -> PowerUpType.ENEMY_SLOWDOWN;
            case 2 -> PowerUpType.DOUBLE_SHOT;
            default -> throw new IllegalArgumentException("Opção inválida: " + option);
        };
    }
}
