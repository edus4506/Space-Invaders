package com.t04g06.spaceinvaders.model.levels;

import java.util.ArrayList;
import java.util.List;
import com.t04g06.spaceinvaders.factory.EnemyFactory;
import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.model.enemytypes.BossEnemy;
import com.t04g06.spaceinvaders.model.enemytypes.EnemyType;

public class LevelBossSpace extends AbstractLevelSpace {

    private final EnemyType[] lineTypes = {
            EnemyType.TANK,
            EnemyType.BOSS,
            EnemyType.SHOOTER
    };

    private final int enemyCount[] = {3, 1, 5};

    public LevelBossSpace(int width, int height){
        super(width, height, width / 2, height - 7, 3);
        ship.setDefaultShotCooldown(1000);
        ship.setShotCooldown(1000);
    }

    @Override
    public EnemyType[] getLineTypes() { return lineTypes; }

    @Override
    public int getEnemyCount(int lineIndex) { return enemyCount[lineIndex]; }

    @Override
    public void createEnemyLine(int linesAdded){
        int startX = (linesAdded % 2 == 0)
                ? width - 10 - ((getEnemyCount(linesAdded) - 1) * 12)
                : 5;

        EnemyType type = lineTypes[linesAdded];

        for (int i = 0; i < enemyCount[linesAdded]; i++) {
            if (linesAdded == 0) enemies.add(EnemyFactory.createEnemy(type, startX + i * 12 + 12, 22, 60));

            else if (linesAdded == 1) enemies.add(EnemyFactory.createEnemy(type, startX + i * 12 + (enemies.size()-1)*6, 20, 60));

            else enemies.add(EnemyFactory.createEnemy(type,
                        enemies.stream().filter(e -> e instanceof BossEnemy).findFirst().get().getPosition().x() - 21 + i * 12,
                        20,
                        60));
        }
    }

}
