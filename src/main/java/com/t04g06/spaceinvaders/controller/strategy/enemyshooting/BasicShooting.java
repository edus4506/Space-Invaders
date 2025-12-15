package com.t04g06.spaceinvaders.controller.strategy.enemyshooting;

import com.t04g06.spaceinvaders.model.Bullet;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.EnemyLevelSpace;

import java.util.Random;

public class BasicShooting implements EnemyShootingStrategy{
    private final Random rng = new Random();
    private final int chance;
    private final long cooldownMs;

    public BasicShooting(int chance, long cooldownMs) {
        this.chance = chance;
        this.cooldownMs = cooldownMs;
    }

    @Override
    public void tryShoot(Enemy enemy, EnemyLevelSpace space, long now){
        if (now - enemy.getLastShotTime() < cooldownMs) return;

        int numb =  rng.nextInt(250);
        if (numb >= chance)return;

        int x = enemy.getPosition().x() + 3;
        int y = enemy.getPosition().y() + 4;

        Bullet bullet = new Bullet(x, y, true);
        bullet.setSpeed(1);
        space.getBullets().add(bullet);
        enemy.setLastShotTime(now);
    }
}
