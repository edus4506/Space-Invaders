package com.t04g06.spaceinvaders.model.state;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.controller.BulletController;
import com.t04g06.spaceinvaders.controller.ShipController;
import com.t04g06.spaceinvaders.model.EnemyLevelSpace;
import com.t04g06.spaceinvaders.controller.command.Command;
import com.t04g06.spaceinvaders.controller.command.InputHandler;
import com.t04g06.spaceinvaders.factory.CommandFactory;

public abstract class AbstractLevelState<T extends EnemyLevelSpace> implements GameState, LevelState {

    protected final Game game;
    protected final T levelSpace;
    protected final ShipController shipController = new ShipController();
    protected final BulletController bulletController;
    protected final InputHandler input = new InputHandler();
    protected final ScoreManager scoreManager = new ScoreManager();

    protected int wave = 0;
    protected boolean direction = true;
    protected int currentY = 10;
    protected boolean newLine = true;

    protected AbstractLevelState(Game game, T levelSpace, ScoreManager scoreManager) {
        this.game = game;
        this.levelSpace = levelSpace;
        this.bulletController = new BulletController(game, scoreManager);

        bindCommonInputs();
    }

    private void bindCommonInputs() {
        input.bind(' ', CommandFactory.shoot(levelSpace));
        input.bind(KeyType.ArrowLeft, CommandFactory.moveLeft(levelSpace));
        input.bind(KeyType.ArrowRight, CommandFactory.moveRight(levelSpace));
        input.bind('a', CommandFactory.moveLeft(levelSpace));
        input.bind('d', CommandFactory.moveRight(levelSpace));
        input.bind('A', CommandFactory.moveLeft(levelSpace));
        input.bind('D', CommandFactory.moveRight(levelSpace));
        input.bind(KeyType.Escape, CommandFactory.pausegame(game));
    }

    @Override
    public void handleInput(KeyStroke key) {
        Command command = input.handle(key);
        if (command != null) {
            command.execute();
        }
    }

    @Override
    public void restartLevel() {
        levelSpace.getShip().reset();
        levelSpace.getBullets().clear();
        if (levelSpace instanceof EnemyLevelSpace enemySpace)
            enemySpace.getEnemies().clear();

        wave = 0;
        direction = true;
        currentY = 10;
        newLine = true;
        levelSpace.setLastShotTime(0);
        levelSpace.setCooldownPercent(0.0);
    }

    protected void updateBulletsAndEnemies() {
        bulletController.update(levelSpace);
        updateEnemies();
    }

    protected abstract void updateEnemies();
    public abstract void update(TextGraphics graphics);
}

