package com.t04g06.spaceinvaders.controller.strategy.enemyshooting;

import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.EnemyLevelSpace;

public class NoShooting implements EnemyShootingStrategy{
    @Override
    public void tryShoot(Enemy enemy, EnemyLevelSpace space, long now){}
}