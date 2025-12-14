package com.t04g06.spaceinvaders.model;

import java.util.List;

public interface LevelSpace {
    Ship getShip();
    List<Bullet> getBullets();
    int getMinX();
    int getMaxX();
    long getLastShotTime();
    void setLastShotTime(long time);

    double getCooldownPercent();
    void setCooldownPercent(double cooldownPercent);
}