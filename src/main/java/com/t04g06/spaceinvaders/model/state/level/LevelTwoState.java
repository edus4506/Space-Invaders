package com.t04g06.spaceinvaders.model.state.level;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.controller.BulletController;
import com.t04g06.spaceinvaders.controller.EnemyLineController;
import com.t04g06.spaceinvaders.controller.command.Command;
import com.t04g06.spaceinvaders.controller.command.InputHandler;
import com.t04g06.spaceinvaders.controller.strategy.movement.ClassicLineMovement;
import com.t04g06.spaceinvaders.factory.CommandFactory;
import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.model.levels.LevelOneSpace;
import com.t04g06.spaceinvaders.model.powerups.PowerUpManager;
import com.t04g06.spaceinvaders.model.levels.LevelTwoSpace;
import com.t04g06.spaceinvaders.model.observer.EnemySlowDownObserver;
import com.t04g06.spaceinvaders.model.observer.ShipDeathObserver;
import com.t04g06.spaceinvaders.model.observer.ShipPowerUpObserver;
import com.t04g06.spaceinvaders.model.state.GameState;
import com.t04g06.spaceinvaders.model.state.LevelState;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.view.ScreenViewLevel;

public class LevelTwoState implements GameState, LevelState {

    private final Game game;

    private final LevelTwoSpace levelTwoSpace;
    private final ScreenViewLevel<LevelTwoSpace> gameplayScreen;

    private final EnemyLineController enemyController;
    private final BulletController bulletController;

    private ShipDeathObserver shipDeathObserver;
    private ShipPowerUpObserver powerUpObserver;

    private final InputHandler input;
    private final PowerUpManager powerUpManager;
    private ScoreManager scoreManager;

    private int wave = 0;
    private boolean movingLeft = true;
    private int currentY = 10;
    private boolean newLine = true;

    public LevelTwoState(Game game, ScreenViewLevel<LevelTwoSpace> gameplayScreen, PowerUpManager powerUpManager, ScoreManager scoreManager) {
        this.game = game;

        this.levelTwoSpace = new LevelTwoSpace(game.getTerminalWidth(), game.getTerminalHeight());

        this.gameplayScreen = gameplayScreen;
        this.powerUpManager = powerUpManager;
        this.scoreManager = scoreManager;

        this.enemyController = new EnemyLineController(new ClassicLineMovement());
        this.bulletController = new BulletController(scoreManager);

        this.shipDeathObserver = new ShipDeathObserver(game);
        levelTwoSpace.getShip().addObserver(shipDeathObserver);

        powerUpObserver = new ShipPowerUpObserver(levelTwoSpace.getShip(), levelTwoSpace);
        powerUpManager.addObserver(powerUpObserver);

        EnemySlowDownObserver enemySlowDownObserver = new EnemySlowDownObserver(levelTwoSpace);
        powerUpManager.addObserver(enemySlowDownObserver);

        this.input = new InputHandler();
        input.bind(KeyType.ArrowLeft, CommandFactory.moveLeft(levelTwoSpace));
        input.bind(KeyType.ArrowRight, CommandFactory.moveRight(levelTwoSpace));
        input.bind('a', CommandFactory.moveLeft(levelTwoSpace));
        input.bind('d', CommandFactory.moveRight(levelTwoSpace));
        input.bind('A', CommandFactory.moveLeft(levelTwoSpace));
        input.bind('D', CommandFactory.moveRight(levelTwoSpace));
        input.bind(' ', CommandFactory.shoot(levelTwoSpace));
        input.bind(KeyType.Escape, CommandFactory.pausegame(game));
    }

    public LevelTwoSpace getLevelTwoSpace() {
        return levelTwoSpace;
    }

    @Override
    public StateType getStateType() {
        return StateType.LEVELTWO;
    }

    @Override
    public void restartLevel() {
        levelTwoSpace.getShip().reset();
        powerUpManager.replayUnlockedPowerUps();
        levelTwoSpace.getBullets().clear();
        levelTwoSpace.getEnemies().clear();
        wave = 0;
        movingLeft = true;
        currentY = 10;
        newLine = true;
        levelTwoSpace.setLastShotTime(0);
        levelTwoSpace.setCooldownPercent(0.0);
    }

    @Override
    public void update(TextGraphics graphics) {
        long now = System.currentTimeMillis();
        long elapsed = now - levelTwoSpace.getLastShotTime();
        levelTwoSpace.setCooldownPercent(Math.min(1.0, (double) elapsed / levelTwoSpace.getShip().getShotCooldown()));

        updateEnemies(game);
        bulletController.update(levelTwoSpace);

        gameplayScreen.draw(graphics, game.getTerminalWidth(), game.getTerminalHeight(), scoreManager, levelTwoSpace);
    }

    @Override
    public void handleInput(KeyStroke key) {

        Command command = input.handle(key);
        if (command != null) {
            command.execute();
        }
    }

    private void updateEnemies(Game game) {
        if (levelTwoSpace.getEnemies().isEmpty()) {
            if (wave < levelTwoSpace.getEnemyLineCount()) {
                if (wave!=0) movingLeft = !movingLeft;
                levelTwoSpace.createEnemyLine(wave);
                wave++;
                newLine = false;
            } else {
                CommandFactory.inbetweentwothree(game).execute();
                return;
            }
        }


        else if (wave < levelTwoSpace.getEnemyLineCount() && newLine) {
            levelTwoSpace.createEnemyLine(wave);
            wave++;
            newLine = false;
        }

        enemyController.update(levelTwoSpace, movingLeft);

        if (!levelTwoSpace.getEnemies().isEmpty()) {
            int y = levelTwoSpace.getEnemies().getFirst().getPosition().y();
            if (y > currentY) {
                movingLeft = !movingLeft;
                currentY = y;
                newLine = true;
            }
            else if(y < currentY){
                currentY--;
            }

            for (Enemy e : levelTwoSpace.getEnemies()) {
                if (e.getPosition().y() + 5 >= levelTwoSpace.getShip().getPosition().y()) {
                    CommandFactory.gameover(game).execute();
                    return;
                }
            }
        }
    }

}
