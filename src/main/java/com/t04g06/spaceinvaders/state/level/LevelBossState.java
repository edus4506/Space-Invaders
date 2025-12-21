package com.t04g06.spaceinvaders.state.level;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.BulletController;
import com.t04g06.spaceinvaders.controller.EnemyLineController;
import com.t04g06.spaceinvaders.controller.strategy.movement.ClassicLineMovement;
import com.t04g06.spaceinvaders.factory.CommandFactory;
import com.t04g06.spaceinvaders.factory.PowerUpFactory;
import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.model.Levels.LevelBossSpace;
import com.t04g06.spaceinvaders.model.powerups.PowerUpManager;
import com.t04g06.spaceinvaders.observer.EnemySlowDownObserver;
import com.t04g06.spaceinvaders.observer.ShipDeathObserver;
import com.t04g06.spaceinvaders.observer.ShipPowerUpObserver;
import com.t04g06.spaceinvaders.state.GameState;
import com.t04g06.spaceinvaders.state.LevelState;
import com.t04g06.spaceinvaders.state.StateType;
import com.t04g06.spaceinvaders.view.ScreenViewLevel;
import com.t04g06.spaceinvaders.command.*;
import com.t04g06.spaceinvaders.view.hud.HudObserver;

public class LevelBossState implements GameState, LevelState {

    private final Game game;

    private final LevelBossSpace levelBossSpace;
    private final ScreenViewLevel<LevelBossSpace> gameplayScreen;

    private final EnemyLineController enemyController;
    private final BulletController bulletController;
    private final PowerUpManager powerUpManager;

    private HudObserver hudObserver;
    private ShipDeathObserver shipDeathObserver;
    private ShipPowerUpObserver powerUpObserver;

    private final InputHandler input;

    private int wave = 0;
    private boolean movingLeft = false;
    private int currentY = 22;
    private boolean newLine = true;

    public LevelBossState(Game game, ScreenViewLevel<LevelBossSpace> gameplayScreen, PowerUpManager powerUpManager) {
        this.game = game;

        this.levelBossSpace = new LevelBossSpace(game.getTerminalWidth(), game.getTerminalHeight());

        this.gameplayScreen = gameplayScreen;
        this.powerUpManager = powerUpManager;
        this.enemyController = new EnemyLineController(new ClassicLineMovement());
        this.bulletController = new BulletController(game);

        this.hudObserver = new HudObserver();
        levelBossSpace.getShip().addObserver(hudObserver);

        this.shipDeathObserver = new ShipDeathObserver(game);
        levelBossSpace.getShip().addObserver(shipDeathObserver);

        powerUpObserver = new ShipPowerUpObserver(levelBossSpace.getShip(), levelBossSpace);
        powerUpManager.addObserver(powerUpObserver);

        EnemySlowDownObserver enemySlowDownObserver = new EnemySlowDownObserver(levelBossSpace);
        powerUpManager.addObserver(enemySlowDownObserver);

        this.input = new InputHandler();
        input.bind(KeyType.ArrowLeft, CommandFactory.moveLeft(levelBossSpace));
        input.bind(KeyType.ArrowRight, CommandFactory.moveRight(levelBossSpace));
        input.bind('a', CommandFactory.moveLeft(levelBossSpace));
        input.bind('d', CommandFactory.moveRight(levelBossSpace));
        input.bind('A', CommandFactory.moveLeft(levelBossSpace));
        input.bind('D', CommandFactory.moveRight(levelBossSpace));
        input.bind(' ', CommandFactory.shoot(levelBossSpace));
        input.bind(KeyType.Escape, CommandFactory.pausegame(game));
    }

    @Override
    public void restartLevel() {
        levelBossSpace.getShip().reset();
        powerUpManager.replayUnlockedPowerUps();
        levelBossSpace.getBullets().clear();
        levelBossSpace.getEnemies().clear();
        wave = 0;
        movingLeft = false;
        currentY = 22;
        newLine = true;
        levelBossSpace.setLastShotTime(0);
        levelBossSpace.setCooldownPercent(0.0);
    }

    @Override
    public StateType getStateType() {
        return StateType.LEVELBOSS;
    }

    @Override
    public void update(TextGraphics graphics) {
        long now = System.currentTimeMillis();
        long elapsed = now - levelBossSpace.getLastShotTime();
        levelBossSpace.setCooldownPercent(Math.min(1.0, (double) elapsed / levelBossSpace.getShip().getShotCooldown()));

        updateEnemies(game);
        bulletController.update(levelBossSpace);

        gameplayScreen.draw(graphics, game.getTerminalWidth(), game.getTerminalHeight(), game, levelBossSpace);
    }

    @Override
    public void handleInput(KeyStroke key) {

        Command command = input.handle(key);
        if (command != null) {
            command.execute();
        }
    }

    private void updateEnemies(Game game) {
        if (levelBossSpace.getEnemies().isEmpty()) {
            if (wave < levelBossSpace.getEnemyLineCount()) {
                movingLeft = !movingLeft;
                levelBossSpace.createEnemyLine(wave);
                wave++;
                newLine = false;
            } else {
                CommandFactory.gamewin(game).execute();
                return;
            }
        }

        else if (wave < levelBossSpace.getEnemyLineCount() && newLine) {
            levelBossSpace.createEnemyLine(wave);
            wave++;
            newLine = false;
        }

        enemyController.update(levelBossSpace, movingLeft);

        if (!levelBossSpace.getEnemies().isEmpty()) {
            int y = levelBossSpace.getEnemies().getFirst().getPosition().y();
            if (y > currentY) {
                movingLeft = !movingLeft;
                currentY = y;
                newLine = true;
            }
            else if(y < currentY){
                currentY--;
            }

            for (Enemy e : levelBossSpace.getEnemies()) {
                if (e.getPosition().y() + 5 >= levelBossSpace.getShip().getPosition().y()) {
                    CommandFactory.gameover(game).execute();
                    return;
                }
            }
        }
    }
}

