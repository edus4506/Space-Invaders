package com.t04g06.spaceinvaders;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;

import com.t04g06.spaceinvaders.controller.*;
import com.t04g06.spaceinvaders.model.Space;
import com.t04g06.spaceinvaders.state.GameState;
import com.t04g06.spaceinvaders.state.GameplayState;
import com.t04g06.spaceinvaders.state.MenuState;
import com.t04g06.spaceinvaders.state.PauseState;
import com.t04g06.spaceinvaders.view.GameplayScreen;
import com.t04g06.spaceinvaders.view.MenuScreen;
import com.t04g06.spaceinvaders.view.PauseScreen;
import com.t04g06.spaceinvaders.utils.TerminalCreator;
import com.t04g06.spaceinvaders.view.ScreenView;

import java.util.HashMap;
import java.util.Map;

public class Game implements ScreenSwitcher {

    private Screen screen;
    private final Map<StateType, GameState> states = new HashMap<>();
    private GameState currentState = null;

    private MenuScreen menuScreen;
    private PauseScreen pauseScreen;
    private GameplayScreen gameplayScreen;

    private ShipController shipController;
    private EnemyGroupController enemyController;
    private MenuController menuController;
    private GameplayController gameplayController;
    private PauseController pauseController;

    public enum StateType {
        MENU, GAMEPLAY, PAUSE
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

        int width = screen.getTerminalSize().getColumns();
        int height = screen.getTerminalSize().getRows();

        Space space = new Space(width, height);
        gameplayScreen = new GameplayScreen(space);

        shipController = new ShipController(space.getShip(), space);
        enemyController = new EnemyGroupController(space.getEnemies(), space);

        gameplayController = new GameplayController(
                gameplayScreen,
                pauseScreen,
                shipController,
                enemyController,
                this
        );

        pauseController = new PauseController(pauseScreen, gameplayScreen, menuScreen);
        menuController = new MenuController();

        states.put(StateType.MENU, new MenuState(menuController));
        states.put(StateType.GAMEPLAY, new GameplayState(gameplayController));
        states.put(StateType.PAUSE, new PauseState(pauseController));

        currentState = states.get(StateType.MENU);
    }

    public void createNewGame() {
        int width = screen.getTerminalSize().getColumns();
        int height = screen.getTerminalSize().getRows();

        Space space = new Space(width, height);

        gameplayScreen = new GameplayScreen(space);

        shipController = new ShipController(space.getShip(), space);
        enemyController = new EnemyGroupController(space.getEnemies(), space);

        gameplayController = new GameplayController(
                gameplayScreen,
                pauseScreen,
                shipController,
                enemyController,
                this
        );

        states.put(StateType.GAMEPLAY, new GameplayState(gameplayController));

        if (pauseController != null) {
            pauseController.setGameplayScreen(gameplayScreen);
        }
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

    @Override
    public void switchTo(ScreenView screenView) {
        if (screenView == pauseScreen) changeState(StateType.PAUSE);
        else if (screenView == gameplayScreen) changeState(StateType.GAMEPLAY);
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

    public GameplayController getGameplayController(){
        return gameplayController;
    }
}
