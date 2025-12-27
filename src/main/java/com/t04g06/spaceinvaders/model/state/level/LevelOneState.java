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
import com.t04g06.spaceinvaders.model.observer.EnemySlowDownObserver;
import com.t04g06.spaceinvaders.model.observer.ShipDeathObserver;
import com.t04g06.spaceinvaders.model.observer.ShipPowerUpObserver;
import com.t04g06.spaceinvaders.model.state.GameState;
import com.t04g06.spaceinvaders.model.state.LevelState;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.view.ScreenViewLevel;

public class LevelOneState implements GameState, LevelState {

    private final Game game;

    private final LevelOneSpace levelOneSpace;
    private final ScreenViewLevel<LevelOneSpace> gameplayScreen;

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

    public LevelOneState(Game game, ScreenViewLevel<LevelOneSpace> gameplayScreen, PowerUpManager powerUpManager, ScoreManager scoreManager) {
        this.game = game;

        this.levelOneSpace = new LevelOneSpace(game.getTerminalWidth(), game.getTerminalHeight());

        this.gameplayScreen = gameplayScreen;
        this.powerUpManager = powerUpManager;
        this.enemyController = new EnemyLineController(new ClassicLineMovement());
        this.bulletController = new BulletController(scoreManager);
        this.scoreManager = scoreManager;

        this.shipDeathObserver = new ShipDeathObserver(game);
        levelOneSpace.getShip().addObserver(shipDeathObserver);

        powerUpObserver = new ShipPowerUpObserver(levelOneSpace.getShip(), levelOneSpace);
        powerUpManager.addObserver(powerUpObserver);

        EnemySlowDownObserver enemySlowDownObserver = new EnemySlowDownObserver(levelOneSpace);
        powerUpManager.addObserver(enemySlowDownObserver);

        this.input = new InputHandler();
        input.bind(KeyType.ArrowLeft, CommandFactory.moveLeft(levelOneSpace));
        input.bind(KeyType.ArrowRight, CommandFactory.moveRight(levelOneSpace));
        input.bind('a', CommandFactory.moveLeft(levelOneSpace));
        input.bind('d', CommandFactory.moveRight(levelOneSpace));
        input.bind('A', CommandFactory.moveLeft(levelOneSpace));
        input.bind('D', CommandFactory.moveRight(levelOneSpace));
        input.bind(' ', CommandFactory.shoot(levelOneSpace));
        input.bind(KeyType.Escape, CommandFactory.pausegame(game));
    }

    public LevelOneSpace getLevelOneSpace() {
        return levelOneSpace;
    }

    @Override
    public void restartLevel() {
        levelOneSpace.getShip().reset();
        levelOneSpace.getBullets().clear();
        levelOneSpace.getEnemies().clear();
        wave = 0;
        movingLeft = true;
        currentY = 10;
        newLine = true;
        levelOneSpace.setLastShotTime(0);
        levelOneSpace.setCooldownPercent(0.0);
    }

    @Override
    public StateType getStateType() {
        return StateType.LEVELONE;
    }

    @Override
    public void update(TextGraphics graphics) {
        long now = System.currentTimeMillis();
        long elapsed = now - levelOneSpace.getLastShotTime();
        levelOneSpace.setCooldownPercent(Math.min(1.0, (double) elapsed / levelOneSpace.getShip().getShotCooldown()));

        updateEnemies(game);
        bulletController.update(levelOneSpace);

        gameplayScreen.draw(graphics, game.getTerminalWidth(), game.getTerminalHeight(), scoreManager, levelOneSpace);
    }

    @Override
    public void handleInput(KeyStroke key) {

        Command command = input.handle(key);
        if (command != null) {
            command.execute();
        }
    }

    private void updateEnemies(Game game) {
        if (levelOneSpace.getEnemies().isEmpty()) {
            if (wave < levelOneSpace.getEnemyLineCount()) {
                if (wave!=0) movingLeft = !movingLeft;
                levelOneSpace.createEnemyLine(wave);
                wave++;
                newLine = false;
            } else {
                CommandFactory.inbetweenonetwo(game).execute();
                return;
            }
        }

        else if (wave < levelOneSpace.getEnemyLineCount() && newLine) {
            levelOneSpace.createEnemyLine(wave);
            wave++;
            newLine = false;
        }

        enemyController.update(levelOneSpace, movingLeft);

        if (!levelOneSpace.getEnemies().isEmpty()) {
            int y = levelOneSpace.getEnemies().getFirst().getPosition().y();
            if (y > currentY) {
                movingLeft = !movingLeft;
                currentY = y;
                newLine = true;
            }
            else if(y < currentY){
                currentY--;
            }

            for (Enemy e : levelOneSpace.getEnemies()) {
                if (e.getPosition().y() + 5 >= levelOneSpace.getShip().getPosition().y()) {
                    CommandFactory.gameover(game).execute();
                    return;
                }
            }
        }
    }
}
