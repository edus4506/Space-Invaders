package com.t04g06.spaceinvaders.model.state.inbetween;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.powerups.PowerUpType;
import com.t04g06.spaceinvaders.model.state.AbstractInBetweenState;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.view.ScreenView;

public class InBetweenThreeBossState extends AbstractInBetweenState {

    public InBetweenThreeBossState(Game game, ScreenView screen) {
        super(game, screen);
    }

    @Override
    protected StateType getNextState() {
        return StateType.LEVELBOSS;
    }

    @Override
    protected PowerUpType getPowerUpChoice(int option) {
        return switch (option) {
            case 1 -> PowerUpType.SUPER_FIRE;
            case 2 -> PowerUpType.TRIPLE_SHOT;
            default -> throw new IllegalArgumentException("Opção inválida: " + option);
        };
    }
}
