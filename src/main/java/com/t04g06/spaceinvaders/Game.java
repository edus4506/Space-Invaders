package com.t04g06.spaceinvaders;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;

import com.t04g06.spaceinvaders.model.state.GameState;
import com.t04g06.spaceinvaders.model.state.LevelState;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.utils.TerminalCreator;
import com.t04g06.spaceinvaders.factory.GameStateFactory;

import java.util.HashMap;
import java.util.Map;

public class Game {

    final int terminalWidth = 128;
    final int terminalHeight = 96;

    private final Screen screen;
    public final Map<StateType, GameState> states;
    private GameState currentState;
    private LevelState anteriorLevelState = null;
    private int score = 0;

    public Game() {

        states = new HashMap<>();

        states.put(StateType.MENU, GameStateFactory.create(StateType.MENU, this));
        states.put(StateType.INSTRUCTIONS, GameStateFactory.create(StateType.INSTRUCTIONS, this));

        states.put(StateType.LEVELONE, GameStateFactory.create(StateType.LEVELONE, this));
        states.put(StateType.LEVELTWO, GameStateFactory.create(StateType.LEVELTWO, this));
        states.put(StateType.LEVELTHREE, GameStateFactory.create(StateType.LEVELTHREE, this));
        states.put(StateType.LEVELBOSS, GameStateFactory.create(StateType.LEVELBOSS, this));

        states.put(StateType.PAUSE, GameStateFactory.create(StateType.PAUSE, this));
        states.put(StateType.GAMEWIN, GameStateFactory.create(StateType.GAMEWIN, this));
        states.put(StateType.GAMEOVER, GameStateFactory.create(StateType.GAMEOVER, this));

        states.put(StateType.INBETWEENONETWO, GameStateFactory.create(StateType.INBETWEENONETWO, this));
        states.put(StateType.INBETWEENTWOTHREE, GameStateFactory.create(StateType.INBETWEENTWOTHREE, this));
        states.put(StateType.INBETWEENTHREEBOSS, GameStateFactory.create(StateType.INBETWEENTHREEBOSS, this));

        currentState = states.get(StateType.MENU);

        try {
            TerminalCreator creator = new TerminalCreator(terminalWidth, terminalHeight);
            screen = creator.getScreen();

            while (true) {
                TextGraphics graphics = screen.newTextGraphics();
                currentState.update(graphics);
                screen.refresh();

                KeyStroke key = screen.pollInput();
                if (key != null) currentState.handleInput(key);

            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void changeState(StateType newState, boolean restart) {
        GameState state;
        if (restart) {
            state = GameStateFactory.create(newState, this);
            states.put(newState, state);
        } else {
            state = states.get(newState);
        }

        if (state instanceof LevelState levelState) {
            if (restart) {
                levelState.restartLevel();
            }
            anteriorLevelState = levelState;
        }

        currentState = state;
    }

    public int getTerminalWidth() {
        return terminalWidth;
    }

    public int getTerminalHeight() {
        return terminalHeight;
    }

    public void addScore(int amount) {
        score += amount;
    }

    public int getScore() {
        return score;
    }

    public void resetScore() {
        score = 0;
    }

    public LevelState getAnteriorLevelState() {
        return anteriorLevelState;
    }
}
