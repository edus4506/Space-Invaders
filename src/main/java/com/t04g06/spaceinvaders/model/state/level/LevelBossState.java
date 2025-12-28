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
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.observer.EnemySlowDownObserver;
import com.t04g06.spaceinvaders.model.observer.ShipDeathObserver;
import com.t04g06.spaceinvaders.model.observer.ShipPowerUpObserver;
import com.t04g06.spaceinvaders.model.levels.LevelBossSpace;
import com.t04g06.spaceinvaders.model.powerups.PowerUpManager;
import com.t04g06.spaceinvaders.model.state.GameState;
import com.t04g06.spaceinvaders.model.state.LevelState;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.view.ScreenViewLevel;

import java.util.function.LongSupplier;

public class LevelBossState implements GameState, LevelState {

    private final Game game;
    private final LevelBossSpace levelBossSpace;
    private final ScreenViewLevel<LevelBossSpace> gameplayScreen;
    private final EnemyLineController enemyController;
    private final BulletController bulletController;
    private final PowerUpManager powerUpManager;
    private final InputHandler input;
    private final LongSupplier clock;

    private ShipDeathObserver shipDeathObserver;
    private ShipPowerUpObserver powerUpObserver;
    private ScoreManager scoreManager;

    private int wave = 0;
    private boolean movingLeft = false;
    private int currentY = 22;
    private boolean newLine = true;

    public LevelBossState(Game game, ScreenViewLevel<LevelBossSpace> gameplayScreen, PowerUpManager powerUpManager, ScoreManager scoreManager) {
        this(
                game,
                gameplayScreen,
                powerUpManager,
                scoreManager,
                new LevelBossSpace(game.getTerminalWidth(), game.getTerminalHeight()),
                new EnemyLineController(new ClassicLineMovement()),
                new BulletController(scoreManager),
                new InputHandler(),
                System::currentTimeMillis
        );
    }

    public LevelBossState(Game game,
                          ScreenViewLevel<LevelBossSpace> gameplayScreen,
                          PowerUpManager powerUpManager,
                          ScoreManager scoreManager,
                          LevelBossSpace levelBossSpace,
                          EnemyLineController enemyController,
                          BulletController bulletController,
                          InputHandler input,
                          LongSupplier clock) {
        this.game = game;
        this.levelBossSpace = levelBossSpace;
        this.gameplayScreen = gameplayScreen;
        this.powerUpManager = powerUpManager;
        this.enemyController = enemyController;
        this.bulletController = bulletController;
        this.scoreManager = scoreManager;
        this.input = input;
        this.clock = clock;

        this.shipDeathObserver = new ShipDeathObserver(game);
        levelBossSpace.getShip().addObserver(shipDeathObserver);

        powerUpObserver = new ShipPowerUpObserver(levelBossSpace.getShip(), levelBossSpace);
        powerUpManager.addObserver(powerUpObserver);

        EnemySlowDownObserver enemySlowDownObserver = new EnemySlowDownObserver(levelBossSpace);
        powerUpManager.addObserver(enemySlowDownObserver);

        input.bind(KeyType.ArrowLeft, CommandFactory.moveLeft(levelBossSpace));
        input.bind(KeyType.ArrowRight, CommandFactory.moveRight(levelBossSpace));
        input.bind('a', CommandFactory.moveLeft(levelBossSpace));
        input.bind('d', CommandFactory.moveRight(levelBossSpace));
        input.bind('A', CommandFactory.moveLeft(levelBossSpace));
        input.bind('D', CommandFactory.moveRight(levelBossSpace));
        input.bind(' ', CommandFactory.shoot(levelBossSpace));
        input.bind(KeyType.Escape, CommandFactory.pausegame(game));
    }

    public LevelBossSpace getLevelBossSpace() {
        return levelBossSpace;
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
        long now = clock.getAsLong();
        long elapsed = now - levelBossSpace.getLastShotTime();
        levelBossSpace.setCooldownPercent(Math.min(1.0, (double) elapsed / levelBossSpace.getShip().getShotCooldown()));

        updateEnemies(game);
        bulletController.update(levelBossSpace);
        gameplayScreen.draw(graphics, game.getTerminalWidth(), game.getTerminalHeight(), scoreManager, levelBossSpace);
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
        } else if (wave < levelBossSpace.getEnemyLineCount() && newLine) {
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
            } else if (y < currentY) {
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
