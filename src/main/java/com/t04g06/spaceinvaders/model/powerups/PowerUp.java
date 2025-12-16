package com.t04g06.spaceinvaders.model.powerups;

import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.Ship;

import java.util.List;

public interface PowerUp {
    void apply(Ship ship, List<Enemy> enemies);
}


