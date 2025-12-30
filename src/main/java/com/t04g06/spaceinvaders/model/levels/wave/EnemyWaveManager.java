package com.t04g06.spaceinvaders.model.levels.wave;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.EnemyLineController;
import com.t04g06.spaceinvaders.factory.CommandFactory;
import com.t04g06.spaceinvaders.model.EnemyLevelSpace;
import com.t04g06.spaceinvaders.model.levels.line.EnemyLineCreator;

public class EnemyWaveManager {

    private int wave = 0;
    private boolean movingLeft = false;
    private int currentY = 22;
    private boolean newLine = true;

    private final EnemyLineController enemyController;
    private final EnemyLineCreator lineCreator;
    private final WaveCompletionHandler completionHandler;

    public EnemyWaveManager(EnemyLineController enemyController,WaveCompletionHandler completionHandler, EnemyLineCreator lineCreator) {
        this.enemyController = enemyController;
        this.completionHandler = completionHandler;
        this.lineCreator = lineCreator;
    }

    public void reset() {
        wave = 0;
        movingLeft = false;
        currentY = 22;
        newLine = true;
    }

    public void update(EnemyLevelSpace space, Game game) {
        if (space.getEnemies().isEmpty()) {
            if (wave < space.getEnemyLineCount()) {
                movingLeft = !movingLeft;
                lineCreator.createLine(space, wave++);
                newLine = false;
            } else {
                completionHandler.onAllWavesCleared(game);
                return;
            }
        } else if (wave < space.getEnemyLineCount() && newLine) {
            lineCreator.createLine(space, wave++);
            newLine = false;
        }

        enemyController.update(space, movingLeft);

        if (!space.getEnemies().isEmpty()) {
            int y = space.getEnemies().get(0).getPosition().y();
            if (y > currentY) {
                movingLeft = !movingLeft;
                currentY = y;
                newLine = true;
            } else if (y < currentY) {
                currentY--;
            }

            for (var e : space.getEnemies()) {
                if (e.getPosition().y() + 5 >= space.getShip().getPosition().y()) {
                    CommandFactory.gameover(game).execute();
                    return;
                }
            }
        }
    }
}
