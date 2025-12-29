package com.t04g06.spaceinvaders.model.levels;

import com.t04g06.spaceinvaders.factory.EnemyFactory;
import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.model.enemytypes.BossEnemy;
import com.t04g06.spaceinvaders.model.enemytypes.EnemyType;

public class LevelBossSpace extends AbstractLevelSpace {

    private static final int[] ENEMY_COUNT = {3, 1, 5};
    private static final int SHOT_COOLDOWN = 1000;
    private static final int SHIP_LIVES = 3;
    private static final int ENEMY_SPACING = 12;
    private static final int LEFT_START_X = 5;
    private static final int RIGHT_MARGIN = 10;
    private static final int ENEMY_MOVE_DELAY = 60;

    private static final int TANK_LINE_Y = 22;
    private static final int BOSS_LINE_Y = 20;
    private static final int SHOOTER_LINE_Y = 20;


    private static final int TANK_X_OFFSET = 12;
    private static final int BOSS_X_OFFSET_PER_EXISTING_ENEMY = 6;
    private static final int SHOOTER_X_OFFSET_FROM_BOSS = 21;

    private final EnemyType[] lineTypes = {
            EnemyType.TANK,
            EnemyType.BOSS,
            EnemyType.SHOOTER
    };

    private final int[] enemyCount = ENEMY_COUNT;

    public LevelBossSpace(int width, int height){
        super(width, height, width / 2, height - 7, SHIP_LIVES);
        ship.setShotCooldown(SHOT_COOLDOWN);
        ship.setDefaultShotCooldown(SHOT_COOLDOWN);
    }

    @Override
    public EnemyType[] getLineTypes() { return lineTypes; }

    @Override
    public int getEnemyCount(int lineIndex) { return enemyCount[lineIndex]; }

    @Override
    public void createEnemyLine(int linesAdded){
        int startX = (linesAdded % 2 == 0)
                ? width - RIGHT_MARGIN - ((getEnemyCount(linesAdded) - 1) * ENEMY_SPACING)
                : LEFT_START_X;

        EnemyType type = lineTypes[linesAdded];

        for (int i = 0; i < enemyCount[linesAdded]; i++) {
            if (linesAdded == 0) enemies.add(EnemyFactory.createEnemy(type, startX + i * ENEMY_SPACING + TANK_X_OFFSET, TANK_LINE_Y, ENEMY_MOVE_DELAY));

            else if (linesAdded == 1) enemies.add(EnemyFactory.createEnemy(type, startX + i * ENEMY_SPACING + (enemies.size()-1) * BOSS_X_OFFSET_PER_EXISTING_ENEMY, BOSS_LINE_Y, ENEMY_MOVE_DELAY));

            else enemies.add(EnemyFactory.createEnemy(type,
                        enemies.stream().filter(e -> e instanceof BossEnemy).findFirst().get().getPosition().x() - SHOOTER_X_OFFSET_FROM_BOSS + i * ENEMY_SPACING,
                        SHOOTER_LINE_Y,
                        ENEMY_MOVE_DELAY));
        }
    }

}
