package com.t04g06.spaceinvaders;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;

import com.t04g06.spaceinvaders.state.*;
import com.t04g06.spaceinvaders.state.level.LevelOneState;
import com.t04g06.spaceinvaders.state.level.LevelTwoState;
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
    private GameState anteriorState = null;

    public Game() {

        states = new HashMap<>();

        states.put(StateType.MENU, GameStateFactory.create(StateType.MENU, this));
        states.put(StateType.SETTINGS, GameStateFactory.create(StateType.SETTINGS, this));

        states.put(StateType.LEVELONE, GameStateFactory.create(StateType.LEVELONE, this));
        states.put(StateType.LEVELTWO, GameStateFactory.create(StateType.LEVELTWO, this));

        states.put(StateType.PAUSE, GameStateFactory.create(StateType.PAUSE, this));
        states.put(StateType.GAMEWIN, GameStateFactory.create(StateType.GAMEWIN, this));
        states.put(StateType.GAMEOVER, GameStateFactory.create(StateType.GAMEOVER, this));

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
        if (newState == StateType.LEVELONE) {
            anteriorState = states.get(newState);
        } else if (newState == StateType.LEVELTWO) {
            anteriorState = states.get(newState);
        }

        if (!(currentState instanceof LevelOneState || currentState instanceof LevelTwoState)) screen.clear();

        if (restart) states.put(StateType.LEVELONE, GameStateFactory.create(StateType.LEVELONE, this));

        currentState = states.get(newState);
    }

    public int getTerminalWidth() {
        return terminalWidth;
    }

    public int getTerminalHeight() {
        return terminalHeight;
    }

    public GameState getAnteriorState() {
        return anteriorState;
    }
}
