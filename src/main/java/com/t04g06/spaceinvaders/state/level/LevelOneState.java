package com.t04g06.spaceinvaders.state.level;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.BulletController;
import com.t04g06.spaceinvaders.controller.EnemyLineController;
import com.t04g06.spaceinvaders.controller.ShipController;
import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.state.GameState;
import com.t04g06.spaceinvaders.state.StateType;
import com.t04g06.spaceinvaders.view.ScreenViewWithModel;

public class LevelOneState implements GameState {

    private final Game game;

    private final LevelOneSpace levelOneSpace;
    private final ScreenViewWithModel<LevelOneSpace> gameplayScreen;

    private final ShipController shipController;
    private final EnemyLineController enemyController;
    private final BulletController bulletController;

    private int wave = 0;
    private boolean direction = true;
    private int currentY = 10;
    private boolean newLine = true;

    public LevelOneState(Game game, ScreenViewWithModel<LevelOneSpace> gameplayScreen) {
        this.game = game;

        this.levelOneSpace = new LevelOneSpace(game.getTerminalWidth(), game.getTerminalHeight());

        this.gameplayScreen = gameplayScreen;

        this.shipController = new ShipController();
        this.enemyController = new EnemyLineController();
        this.bulletController = new BulletController();
    }

    @Override
    public void update(TextGraphics graphics) {
        long now = System.currentTimeMillis();
        long elapsed = now - levelOneSpace.getLastShotTime();
        levelOneSpace.setCooldownPercent(Math.min(1.0, (double) elapsed / levelOneSpace.getShip().getShot_cooldown()));

        updateEnemies(game);
        bulletController.update(levelOneSpace);

        gameplayScreen.draw(graphics, game.getTerminalWidth(), game.getTerminalHeight(), levelOneSpace);
    }

    @Override
    public void handleInput(KeyStroke key) {
        if (key.getKeyType() == KeyType.Escape) {
            game.changeState(StateType.PAUSE);
            return;
        }

        int x = levelOneSpace.getShip().getPosition().x();
        Ship ship = levelOneSpace.getShip();

        if (key.getKeyType() == KeyType.ArrowLeft && x > 0) {
            shipController.moveLeft(ship);
        }

        else if (key.getKeyType() == KeyType.ArrowRight && x < game.getTerminalWidth() - 7) {
            shipController.moveRight(ship);
        }

        else if (key.getKeyType() == KeyType.Character) {
            char c = key.getCharacter();
            if ((c == 'a' || c == 'A') && x > 0) {
                shipController.moveLeft(ship);
            }

            if ((c == 'd' || c == 'D') && x < game.getTerminalWidth() - 7) {
                shipController.moveRight(ship);
            }

            if (key.getCharacter() == ' ') {
                long now = System.currentTimeMillis();
                if (now - levelOneSpace.getLastShotTime() >= levelOneSpace.getShip().getShot_cooldown()) {
                    shipController.shoot(levelOneSpace);
                    levelOneSpace.setLastShotTime(now);
                }
            }
        }
    }

    private void updateEnemies(Game game) {
        if (levelOneSpace.getEnemies().isEmpty()) {
            if (wave < levelOneSpace.getEnemyLineCount()) {
                if (wave!=0) direction = !direction;
                levelOneSpace.createEnemyLine(wave);
                wave++;
                newLine = false;
            } else {
                game.changeState(StateType.GAMEWIN);
                return;
            }
        }

        else if (wave < levelOneSpace.getEnemyLineCount() && newLine) {
            levelOneSpace.createEnemyLine(wave);
            wave++;
            newLine = false;
        }

        enemyController.update(levelOneSpace, direction);

        if (!levelOneSpace.getEnemies().isEmpty()) {
            int y = levelOneSpace.getEnemies().getFirst().getPosition().y();
            if (y > currentY) {
                direction = !direction;
                currentY = y;
                newLine = true;
            }
            else if(y < currentY){
                currentY--;
            }

            for (Enemy e : levelOneSpace.getEnemies()) {
                if (e.getPosition().y() + 5 >= levelOneSpace.getShip().getPosition().y()) {
                    game.changeState(StateType.GAMEOVER);
                    return;
                }
            }
        }
    }
}
