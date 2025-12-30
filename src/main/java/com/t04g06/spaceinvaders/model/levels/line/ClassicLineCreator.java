package com.t04g06.spaceinvaders.model.levels.line;

import com.t04g06.spaceinvaders.model.EnemyLevelSpace;

public class ClassicLineCreator implements EnemyLineCreator {

    @Override
    public void createLine(EnemyLevelSpace space, int lineIndex) {
        space.createEnemyLine(lineIndex);
    }
}
