package com.t04g06.spaceinvaders.model.state;

public interface LevelState extends GameState {
    void restartLevel();
    StateType getStateType();
}