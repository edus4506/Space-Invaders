package com.t04g06.spaceinvaders;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;

import com.t04g06.spaceinvaders.controller.*;
import com.t04g06.spaceinvaders.model.Space;
import com.t04g06.spaceinvaders.state.*;
import com.t04g06.spaceinvaders.view.*;
import com.t04g06.spaceinvaders.utils.TerminalCreator;

import java.util.HashMap;
import java.util.Map;

public class Game implements ScreenSwitcher {

    private Screen screen;
    private final Map<StateType, GameState> states = new HashMap<>();
    private GameState currentState = null;

    private MenuScreen menuScreen;
    private PauseScreen pauseScreen;
    private GameplayScreen gameplayScreen;
    private GameOverScreen gameOverScreen;

    private ShipController shipController;
    private EnemyGroupController enemyController;
    private MenuController menuController;
    private GameplayController gameplayController;
    private PauseController pauseController;
    private GameOverController gameOverController;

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

        int width = screen.getTerminalSize().getColumns();
        int height = screen.getTerminalSize().getRows();

        Space space = new Space(width, height);
        gameplayScreen = new GameplayScreen(space);

        shipController = new ShipController(space.getShip(), space);
        enemyController = new EnemyGroupController(space.getEnemies(), space);

        gameplayController = new GameplayController(
                gameplayScreen,
                pauseScreen,
                gameOverScreen,
                shipController,
                enemyController,
                this
        );

        pauseController = new PauseController(pauseScreen, gameplayScreen, menuScreen);
        menuController = new MenuController();
        gameOverController = new GameOverController(gameOverScreen, gameplayScreen, menuScreen);

        states.put(StateType.MENU, new MenuState(menuController));
        states.put(StateType.GAMEPLAY, new GameplayState(gameplayController));
        states.put(StateType.PAUSE, new PauseState(pauseController));
        states.put(StateType.GAMEOVER, new GameOverState(gameOverController));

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
                gameOverScreen,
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
        else if (screenView == gameOverScreen) changeState(StateType.GAMEOVER);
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

    public GameplayController getGameplayController() {
        return gameplayController;
    }
}
