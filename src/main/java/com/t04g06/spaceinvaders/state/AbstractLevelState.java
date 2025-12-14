package com.t04g06.spaceinvaders.state;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.BulletController;
import com.t04g06.spaceinvaders.controller.EnemyLineController;
import com.t04g06.spaceinvaders.controller.ShipController;
import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.state.GameState;
import com.t04g06.spaceinvaders.command.Command;
import com.t04g06.spaceinvaders.command.InputHandler;
import com.t04g06.spaceinvaders.factory.CommandFactory;

public abstract class AbstractLevelState<T extends EnemyLevelSpace> implements GameState, LevelState {

    protected final Game game;
    protected final T levelSpace;
    protected final ShipController shipController = new ShipController();
    protected final EnemyLineController enemyController = new EnemyLineController();
    protected final BulletController bulletController = new BulletController();
    protected final InputHandler input = new InputHandler();

    protected int wave = 0;
    protected boolean direction = true;
    protected int currentY = 10;
    protected boolean newLine = true;

    protected AbstractLevelState(Game game, T levelSpace) {
        this.game = game;
        this.levelSpace = levelSpace;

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

