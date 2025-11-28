package com.t04g06.spaceinvaders;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.t04g06.spaceinvaders.controller.*;
import com.t04g06.spaceinvaders.model.Space;
import com.t04g06.spaceinvaders.view.GameplayScreen;
import com.t04g06.spaceinvaders.view.MenuScreen;
import com.t04g06.spaceinvaders.view.PauseScreen;
import com.t04g06.spaceinvaders.view.ScreenView;
import com.t04g06.spaceinvaders.utils.TerminalCreator;

public class Game implements ScreenSwitcher {

    private Screen screen;
    private ScreenView currentScreen;
    private Object currentController;

    private MenuScreen menuScreen;
    private PauseScreen pauseScreen;
    private GameplayScreen gameplayScreen;

    private ShipController shipController;
    private EnemyGroupController enemyController;
    private MenuController menuController;
    private GameplayController gameplayController;
    private PauseController pauseController;

    private final long ENEMY_MOVE_INTERVAL = 100;
    private long lastEnemyMoveTime = 0;

    public Game() {
        try {
            TerminalCreator creator = new TerminalCreator(128, 96);
            screen = creator.getScreen();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        menuScreen = new MenuScreen();
        pauseScreen = new PauseScreen();

        createNewGame();

        menuController = new MenuController(menuScreen, gameplayScreen);
        pauseController = new PauseController(pauseScreen, gameplayScreen, menuScreen);

        currentScreen = menuScreen;
        currentController = menuController;
    }

    private void createNewGame() {
        int width = screen.getTerminalSize().getColumns();
        int height = screen.getTerminalSize().getRows();

        Space space = new Space(width, height);
        gameplayScreen = new GameplayScreen(space);

        shipController = new ShipController(space.getShip(), space);
        EnemyGroupController enemyController =
                new EnemyGroupController(space.getEnemies(), space);
        this.enemyController = enemyController;

        gameplayController = new GameplayController(
                gameplayScreen,
                pauseScreen,
                shipController,
                gameplayScreen,
                enemyController,
                this
        );

        if (pauseController != null)
            pauseController.setGameplayScreen(gameplayScreen);
    }

    @Override
    public void switchTo(ScreenView screenView) {
        currentScreen = screenView;
    }

    public void run() {
        try {
            while (true) {

                screen.clear();
                TextGraphics g = screen.newTextGraphics();
                TerminalSize size = screen.getTerminalSize();
                currentScreen.draw(g, size);

                if (currentController instanceof GameplayController gController) {
                    long now = System.currentTimeMillis();
                    if (now - lastEnemyMoveTime >= ENEMY_MOVE_INTERVAL) {
                        gController.updateEnemyMovement();
                        lastEnemyMoveTime = now;
                    }
                    gController.updateBullet(g);
                }

                screen.refresh();

                KeyStroke key = screen.pollInput();

                if (key != null) {
                    if (currentController instanceof MenuController mController) {
                        mController.handleInput(key);

                        if (currentScreen == menuScreen && key.getKeyType() == KeyType.Enter) {
                            createNewGame();
                            currentScreen = gameplayScreen;
                            currentController = gameplayController;
                        }
                    }

                    else if (currentController instanceof GameplayController gController) {
                        if (key.getKeyType() == KeyType.Escape) {
                            currentScreen = pauseScreen;
                            currentController = pauseController;
                        } else {
                            gController.handleInput(key);
                        }
                    }

                    else if (currentController instanceof PauseController pController) {
                        pController.handleInput(key);

                        if (key.getKeyType() == KeyType.Character &&
                                (key.getCharacter() == 'r' || key.getCharacter() == 'R')) {
                            createNewGame();
                            currentScreen = gameplayScreen;
                            currentController = gameplayController;
                            pController.resetRestartFlag();
                        }

                        else if (key.getKeyType() == KeyType.Character && key.getCharacter() == ' ') {
                            currentController = gameplayController;
                            currentScreen = gameplayScreen;
                        }

                        else if (key.getKeyType() == KeyType.Character &&
                                (key.getCharacter() == 'm' || key.getCharacter() == 'M')) {
                            currentController = menuController;
                            currentScreen = menuScreen;
                            menuController.reset();
                        }
                    }
                }

                Thread.sleep(10);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
