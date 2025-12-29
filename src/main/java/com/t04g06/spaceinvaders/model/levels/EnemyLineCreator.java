package com.t04g06.spaceinvaders.model.levels;

import com.t04g06.spaceinvaders.model.EnemyLevelSpace;

public interface EnemyLineCreator {
    void createLine(EnemyLevelSpace space, int lineIndex);
}
