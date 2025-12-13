package com.t04g06.spaceinvaders;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;

import com.t04g06.spaceinvaders.model.LevelOneSpace;
import com.t04g06.spaceinvaders.state.*;
import com.t04g06.spaceinvaders.state.level.GameplayState;
import com.t04g06.spaceinvaders.state.overlay.GameOverState;
import com.t04g06.spaceinvaders.state.overlay.GameWinState;
import com.t04g06.spaceinvaders.state.overlay.PauseState;
import com.t04g06.spaceinvaders.state.shell.MenuState;
import com.t04g06.spaceinvaders.state.shell.SettingsState;
import com.t04g06.spaceinvaders.utils.TerminalCreator;
import com.t04g06.spaceinvaders.view.level.LevelOneScreen;
import com.t04g06.spaceinvaders.view.overlay.GameOverScreen;
import com.t04g06.spaceinvaders.view.overlay.GameWinScreen;
import com.t04g06.spaceinvaders.view.overlay.PauseScreen;
import com.t04g06.spaceinvaders.view.shell.SettingsScreen;
import com.t04g06.spaceinvaders.view.shell.MenuScreen;

import java.util.HashMap;
import java.util.Map;

public class Game {

    int terminalWidth = 128;
    int terminalHeight = 96;

    private final Screen screen;
    public final Map<StateType, GameState> states;
    private GameState currentState;

    private LevelOneScreen gameplayScreen;

    public enum StateType {
        MENU, SETTINGS, LEVELONE, PAUSE, GAMEWIN, GAMEOVER
    }

    public Game() {

        states = new HashMap<>();

        states.put(StateType.MENU, new MenuState(new MenuScreen()));
        states.put(StateType.SETTINGS, new SettingsState(new SettingsScreen()));
        states.put(StateType.PAUSE, new PauseState(new PauseScreen()));
        states.put(StateType.GAMEWIN, new GameWinState(new GameWinScreen()));
        states.put(StateType.GAMEOVER, new GameOverState(new GameOverScreen()));

        currentState = states.get(StateType.MENU);

        try {
            TerminalCreator creator = new TerminalCreator(terminalWidth, terminalHeight);
            screen = creator.getScreen();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        run();
    }

    public void createNewGame() {

        LevelOneSpace levelOneSpace = new LevelOneSpace(terminalWidth, terminalHeight);
        gameplayScreen = new LevelOneScreen(levelOneSpace);

        states.put(StateType.LEVELONE, new GameplayState(levelOneSpace, gameplayScreen));
    }

    public void run() {
        try {
            while (true) {
                TextGraphics graphics = screen.newTextGraphics();
                currentState.update(this, graphics);
                screen.refresh();

                KeyStroke key = screen.pollInput();
                if (key != null) currentState.handleInput(this, key);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void changeState(StateType newState) {
        currentState = states.get(newState);

        if (currentState instanceof PauseState pauseState) {
            pauseState.enter(this);
        }
    }


    public LevelOneScreen getGameplayScreen() {
        return gameplayScreen;
    }

    public int getWidth() {
        return terminalWidth;
    }

    public int getHeight() {
        return terminalHeight;
    }
}
