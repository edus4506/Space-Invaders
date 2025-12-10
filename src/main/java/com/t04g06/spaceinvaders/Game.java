package com.t04g06.spaceinvaders;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;

import com.t04g06.spaceinvaders.model.Space;
import com.t04g06.spaceinvaders.state.*;
import com.t04g06.spaceinvaders.view.*;
import com.t04g06.spaceinvaders.utils.TerminalCreator;

import java.util.HashMap;
import java.util.Map;

public class Game {

    private Screen screen;
    public final Map<StateType, GameState> states = new HashMap<>();
    private GameState currentState = null;

    private MenuScreen menuScreen;
    private PauseScreen pauseScreen;
    private GameplayScreen gameplayScreen;
    private GameOverScreen gameOverScreen;

    public enum StateType {
        MENU, GAMEPLAY, PAUSE, GAMEOVER
    }

    public Game() {
        try {
            TerminalCreator creator = new TerminalCreator(128, 96);
            screen = creator.getScreen();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        menuScreen = new MenuScreen();
        pauseScreen = new PauseScreen();
        gameOverScreen = new GameOverScreen();

        states.put(StateType.MENU, new MenuState());
        states.put(StateType.PAUSE, new PauseState());
        states.put(StateType.GAMEOVER, new GameOverState());

        currentState = states.get(StateType.MENU);
        run();
    }

    public void createNewGame() {
        int width = screen.getTerminalSize().getColumns();
        int height = screen.getTerminalSize().getRows();

        Space space = new Space(width, height);
        gameplayScreen = new GameplayScreen(space);

        states.put(StateType.GAMEPLAY, new GameplayState(space, gameplayScreen));
    }

    public void run() {
        try {
            while (true) {
                screen.clear();
                TextGraphics graphics = screen.newTextGraphics();
                currentState.update(this, graphics);
                screen.refresh();

                KeyStroke key = screen.pollInput();
                if (key != null) currentState.handleInput(this, key);

                Thread.sleep(10);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void changeState(StateType newState) {
        if (currentState != null) currentState.exit(this);
        currentState = states.get(newState);
        if (currentState != null) currentState.enter(this);
    }

    public Screen getScreen() {
        return screen;
    }

    public MenuScreen getMenuScreen() {
        return menuScreen;
    }

    public PauseScreen getPauseScreen() {
        return pauseScreen;
    }

    public GameplayScreen getGameplayScreen() {
        return gameplayScreen;
    }

    public GameOverScreen getGameOverScreen() {
        return gameOverScreen;
    }
}
