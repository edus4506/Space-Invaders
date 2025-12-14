package com.t04g06.spaceinvaders.factory;

import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.model.EnemyTypes.*;

public class EnemyFactory {

    public static Enemy createBasicEnemy(int x, int y) {
        return new BasicEnemy(x, y);
    }

    public static Enemy createBossEnemy(int x, int y) {
        return new BossEnemy(x, y);
    }

    public static Enemy createTallEnemy(int x, int y) {
        return new TallEnemy(x, y);
    }
}
