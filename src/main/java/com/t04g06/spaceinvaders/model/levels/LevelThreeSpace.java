package com.t04g06.spaceinvaders.model.levels;

import com.t04g06.spaceinvaders.factory.EnemyFactory;
import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.model.enemytypes.EnemyType;

public class LevelThreeSpace extends AbstractLevelSpace {

    private static final int ENEMY_COUNT = 7;
    private static final int SHOT_COOLDOWN = 1000;
    private static final int SHIP_LIVES = 3;
    private static final int ENEMY_Y_POSISTION = 10;
    private static final int ENEMY_SPACING = 12;
    private static final int LEFT_START_X = 5;
    private static final int RIGHT_MARGIN = 10;
    private static final int ENEMY_MOVE_DELAY = 85;

    private final EnemyType[] lineTypes = {
            EnemyType.TANK,
            EnemyType.SHOOTER,
            EnemyType.TANK,
            EnemyType.SHOOTER
    };

    private final int enemyCount = ENEMY_COUNT;

    public LevelThreeSpace(int width, int height){
        super(width, height, width / 2, height - 7, SHIP_LIVES);
        ship.setShotCooldown(SHOT_COOLDOWN);
        ship.setDefaultShotCooldown(SHOT_COOLDOWN);
    }

    @Override
    public EnemyType[] getLineTypes() { return lineTypes; }

    @Override
    public int getEnemyCount(int lineIndex) { return enemyCount; }

    @Override
    public void createEnemyLine(int linesAdded){
        int startX = (linesAdded % 2 == 0)
                ? width - RIGHT_MARGIN - ((enemyCount - 1) * ENEMY_SPACING)
                : LEFT_START_X;

        EnemyType type = lineTypes[linesAdded];

        for (int i = 0; i < enemyCount; i++) {
            enemies.add(EnemyFactory.createEnemy(type, startX + i * ENEMY_SPACING, ENEMY_Y_POSISTION, ENEMY_MOVE_DELAY));
        }
    }
}
