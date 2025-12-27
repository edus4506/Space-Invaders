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
import com.t04g06.spaceinvaders.model.levels.LevelThreeSpace;
import com.t04g06.spaceinvaders.model.powerups.PowerUpManager;
import com.t04g06.spaceinvaders.model.observer.EnemySlowDownObserver;
import com.t04g06.spaceinvaders.model.observer.ShipDeathObserver;
import com.t04g06.spaceinvaders.model.observer.ShipPowerUpObserver;
import com.t04g06.spaceinvaders.model.state.GameState;
import com.t04g06.spaceinvaders.model.state.LevelState;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.view.ScreenViewLevel;

public class LevelThreeState implements GameState, LevelState {

    private final Game game;

    private final LevelThreeSpace levelThreeSpace;
    private final ScreenViewLevel<LevelThreeSpace> gameplayScreen;

    private final EnemyLineController enemyController;
    private final BulletController bulletController;
    private final PowerUpManager powerUpManager;
    private ScoreManager scoreManager;

    private ShipDeathObserver shipDeathObserver;
    private ShipPowerUpObserver powerUpObserver;

    private final InputHandler input;

    private int wave = 0;
    private boolean movingLeft = true;
    private int currentY = 10;
    private boolean newLine = true;

    public LevelThreeState(Game game, ScreenViewLevel<LevelThreeSpace> gameplayScreen, PowerUpManager powerUpManager, ScoreManager scoreManager) {
        this.game = game;

        this.levelThreeSpace = new LevelThreeSpace(game.getTerminalWidth(), game.getTerminalHeight());

        this.gameplayScreen = gameplayScreen;
        this.powerUpManager = powerUpManager;
        this.enemyController = new EnemyLineController(new ClassicLineMovement());
        this.bulletController = new BulletController(scoreManager);
        this.scoreManager = scoreManager;

        this.shipDeathObserver = new ShipDeathObserver(game);
        levelThreeSpace.getShip().addObserver(shipDeathObserver);

        powerUpObserver = new ShipPowerUpObserver(levelThreeSpace.getShip(), levelThreeSpace);
        powerUpManager.addObserver(powerUpObserver);

        EnemySlowDownObserver enemySlowDownObserver = new EnemySlowDownObserver(levelThreeSpace);
        powerUpManager.addObserver(enemySlowDownObserver);

        this.input = new InputHandler();
        input.bind(KeyType.ArrowLeft, CommandFactory.moveLeft(levelThreeSpace));
        input.bind(KeyType.ArrowRight, CommandFactory.moveRight(levelThreeSpace));
        input.bind('a', CommandFactory.moveLeft(levelThreeSpace));
        input.bind('d', CommandFactory.moveRight(levelThreeSpace));
        input.bind('A', CommandFactory.moveLeft(levelThreeSpace));
        input.bind('D', CommandFactory.moveRight(levelThreeSpace));
        input.bind(' ', CommandFactory.shoot(levelThreeSpace));
        input.bind(KeyType.Escape, CommandFactory.pausegame(game));
    }

    public LevelThreeSpace getLevelThreeSpace() {
        return levelThreeSpace;
    }

    @Override
    public void restartLevel() {
        levelThreeSpace.getShip().reset();
        powerUpManager.replayUnlockedPowerUps();
        levelThreeSpace.getBullets().clear();
        levelThreeSpace.getEnemies().clear();
        wave = 0;
        movingLeft = true;
        currentY = 10;
        newLine = true;
        levelThreeSpace.setLastShotTime(0);
        levelThreeSpace.setCooldownPercent(0.0);
    }

    @Override
    public StateType getStateType() {
        return StateType.LEVELTHREE;
    }

    @Override
    public void update(TextGraphics graphics) {
        long now = System.currentTimeMillis();
        long elapsed = now - levelThreeSpace.getLastShotTime();
        levelThreeSpace.setCooldownPercent(Math.min(1.0, (double) elapsed / levelThreeSpace.getShip().getShotCooldown()));

        updateEnemies(game);
        bulletController.update(levelThreeSpace);

        gameplayScreen.draw(graphics, game.getTerminalWidth(), game.getTerminalHeight(), scoreManager, levelThreeSpace);
    }

    @Override
    public void handleInput(KeyStroke key) {

        Command command = input.handle(key);
        if (command != null) {
            command.execute();
        }
    }

    private void updateEnemies(Game game) {
        if (levelThreeSpace.getEnemies().isEmpty()) {
            if (wave < levelThreeSpace.getEnemyLineCount()) {
                if (wave!=0) movingLeft = !movingLeft;
                levelThreeSpace.createEnemyLine(wave);
                wave++;
                newLine = false;
            } else {
                CommandFactory.inbetweenthreeboss(game).execute();
                return;
            }
        }

        else if (wave < levelThreeSpace.getEnemyLineCount() && newLine) {
            levelThreeSpace.createEnemyLine(wave);
            wave++;
            newLine = false;
        }

        enemyController.update(levelThreeSpace, movingLeft);


        if (!levelThreeSpace.getEnemies().isEmpty()) {
            int y = levelThreeSpace.getEnemies().getFirst().getPosition().y();
            if (y > currentY) {
                movingLeft = !movingLeft;
                currentY = y;
                newLine = true;
            }
            else if(y < currentY){
                currentY--;
            }

            for (Enemy e : levelThreeSpace.getEnemies()) {
                if (e.getPosition().y() + 5 >= levelThreeSpace.getShip().getPosition().y()) {
                    CommandFactory.gameover(game).execute();
                    return;
                }
            }
        }
    }
}
