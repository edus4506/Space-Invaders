package com.t04g06.spaceinvaders.model.levels;

import java.util.ArrayList;
import java.util.List;
import com.t04g06.spaceinvaders.factory.EnemyFactory;
import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.model.enemytypes.EnemyType;

public class LevelTwoSpace extends AbstractLevelSpace {

    private final EnemyType[] lineTypes = {
            EnemyType.TANK,
            EnemyType.BASIC,
            EnemyType.BASIC,
            EnemyType.SHOOTER
    };

    private final int enemyCount = 7;

    public LevelTwoSpace(int width, int height){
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
            enemies.add(EnemyFactory.createEnemy(type, startX + i * 12, 10, 85));
        }
    }
}
