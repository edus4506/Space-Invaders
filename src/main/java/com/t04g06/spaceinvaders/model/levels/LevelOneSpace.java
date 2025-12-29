package com.t04g06.spaceinvaders.model.levels;

import com.t04g06.spaceinvaders.model.enemytypes.EnemyType;
import com.t04g06.spaceinvaders.factory.EnemyFactory;

public class LevelOneSpace extends AbstractLevelSpace {

    private final EnemyType[] lineTypes = {
            EnemyType.BASIC,
            EnemyType.BASIC,
            EnemyType.BASIC
    };

    private final int enemyCount = 7;

    public LevelOneSpace(int width, int height){
        super(width, height, width / 2, height - 7, 3);
        ship.setDefaultShotCooldown(1000);
        ship.setShotCooldown(1000);
    }

    @Override
    public EnemyType[] getLineTypes() { return lineTypes; }

    @Override
    public int getEnemyCount(int lineIndex) { return enemyCount; }

    @Override
    public void createEnemyLine(int linesAdded){
        int startX = (linesAdded % 2 == 0)
                ? width - 10 - ((enemyCount - 1) * 12)
                : 5;

        EnemyType type = lineTypes[linesAdded];

        for (int i = 0; i < enemyCount; i++) {
            enemies.add(EnemyFactory.createEnemy(type, startX + i * 12, 10, 100));
        }
    }

    @Override
    protected void resetExtra() {
        ship.setDefaultShotCooldown(1000);
        ship.setShotCooldown(1000);
    }
}
