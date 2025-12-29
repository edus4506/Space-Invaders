package com.t04g06.spaceinvaders.model.levels;

import com.t04g06.spaceinvaders.model.EnemyLevelSpace;

public class BossLineCreator implements EnemyLineCreator {

    @Override
    public void createLine(EnemyLevelSpace space, int lineIndex) {
        if (!(space instanceof LevelBossSpace bossSpace)) return;

        bossSpace.createEnemyLine(lineIndex);
    }
}
