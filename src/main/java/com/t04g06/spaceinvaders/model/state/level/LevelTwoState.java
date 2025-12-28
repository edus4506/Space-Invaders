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
import com.t04g06.spaceinvaders.model.levels.ClassicLineCreator;
import com.t04g06.spaceinvaders.model.levels.EnemyWaveManager;
import com.t04g06.spaceinvaders.model.levels.LevelTwoSpace;
import com.t04g06.spaceinvaders.model.levels.WaveCompletionHandler;
import com.t04g06.spaceinvaders.model.observer.EnemySlowDownObserver;
import com.t04g06.spaceinvaders.model.observer.ShipDeathObserver;
import com.t04g06.spaceinvaders.model.observer.ShipPowerUpObserver;
import com.t04g06.spaceinvaders.model.powerups.ExtraHealthPowerUp;
import com.t04g06.spaceinvaders.model.state.GameState;
import com.t04g06.spaceinvaders.model.state.LevelState;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.model.powerups.PowerUpManager;
import com.t04g06.spaceinvaders.view.ScreenViewLevel;

public class LevelTwoState implements GameState, LevelState {

    private final Game game;
    private final LevelTwoSpace space;
    private final ScreenViewLevel<LevelTwoSpace> view;

    private final BulletController bulletController;
    private final EnemyWaveManager waveManager;
    private final ScoreManager scoreManager;

    private final InputHandler input = new InputHandler();

    public LevelTwoState(Game game, ScreenViewLevel<LevelTwoSpace> view, PowerUpManager powerUpManager, ScoreManager scoreManager) {

        this.game = game;
        this.view = view;
        this.scoreManager = scoreManager;

        this.space = new LevelTwoSpace(game.getTerminalWidth(), game.getTerminalHeight());

        EnemyLineController enemyController = new EnemyLineController(new ClassicLineMovement());
        ClassicLineCreator lineCreator = new ClassicLineCreator();
        WaveCompletionHandler completionHandler = game1 -> CommandFactory.inbetweentwothree(game).execute();

        this.waveManager = new EnemyWaveManager(enemyController, completionHandler, lineCreator);
        this.bulletController = new BulletController(scoreManager);

        setupObservers(powerUpManager);
        setupInput();
    }

    private void setupObservers(PowerUpManager powerUpManager) {
        space.getShip().addObserver(new ShipDeathObserver(game));
        powerUpManager.addObserver(new ShipPowerUpObserver(space.getShip(), space));
        powerUpManager.addObserver(new EnemySlowDownObserver(space));
        powerUpManager.replayUnlockedPowerUps();
    }

    private void setupInput() {
        input.bind(KeyType.ArrowLeft, CommandFactory.moveLeft(space));
        input.bind(KeyType.ArrowRight, CommandFactory.moveRight(space));
        input.bind('a', CommandFactory.moveLeft(space));
        input.bind('A', CommandFactory.moveLeft(space));
        input.bind('d', CommandFactory.moveRight(space));
        input.bind('D', CommandFactory.moveRight(space));
        input.bind(' ', CommandFactory.shoot(space));
        input.bind(KeyType.Escape, CommandFactory.pausegame(game));
    }

    @Override
    public void update(TextGraphics graphics) {
        updateCooldown();
        waveManager.update(space, game);
        bulletController.update(space);
        view.draw(graphics, game.getTerminalWidth(), game.getTerminalHeight(), scoreManager, space);
    }

    private void updateCooldown() {
        long elapsed = System.currentTimeMillis() - space.getLastShotTime();
        double percent = Math.min(1.0, (double) elapsed / space.getShip().getShotCooldown());
        space.setCooldownPercent(percent);
    }

    @Override
    public void handleInput(KeyStroke key) {
        Command command = input.handle(key);
        if (command != null) command.execute();
    }

    @Override
    public void restartLevel() {
        space.getShip().reset();
        space.getBullets().clear();
        space.getEnemies().clear();
        space.setLastShotTime(0);
        space.setCooldownPercent(0.0);
        waveManager.reset();
    }

    public LevelTwoSpace getLevelTwoSpace() {
        return space;
    }

    @Override
    public StateType getStateType() {
        return StateType.LEVELTWO;
    }
}
