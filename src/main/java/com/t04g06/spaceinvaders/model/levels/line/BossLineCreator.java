package com.t04g06.spaceinvaders.model.levels.line;

import com.t04g06.spaceinvaders.model.EnemyLevelSpace;
import com.t04g06.spaceinvaders.model.levels.space.LevelBossSpace;

public class BossLineCreator implements EnemyLineCreator {

    @Override
    public void createLine(EnemyLevelSpace space, int lineIndex) {
        if (!(space instanceof LevelBossSpace bossSpace)) return;

        bossSpace.createEnemyLine(lineIndex);
    }
}
