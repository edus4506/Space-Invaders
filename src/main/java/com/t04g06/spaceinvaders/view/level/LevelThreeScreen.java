package com.t04g06.spaceinvaders.view.level;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.model.levels.space.LevelThreeSpace;
import com.t04g06.spaceinvaders.utils.ImageCreator;
import com.t04g06.spaceinvaders.view.ScreenViewAbstractLevel;

import java.util.List;

public class LevelThreeScreen extends ScreenViewAbstractLevel<LevelThreeSpace> {

    @Override
    protected void drawBackground(TextGraphics graphics, int width, int height) {
        new ImageCreator("/default_pack/background/level/level_three_background.png", "centro", graphics, width, height);
    }

    @Override
    protected Ship getShip(LevelThreeSpace model) {
        return model.getShip();
    }

    @Override
    protected List<Bullet> getBullets(LevelThreeSpace model) {
        return model.getBullets();
    }

    @Override
    protected List<Enemy> getEnemies(LevelThreeSpace model) {
        return model.getEnemies();
    }

    @Override
    protected double getCooldown(LevelThreeSpace model) {
        return model.getCooldownPercent();
    }

    @Override
    protected Position getCollision(LevelThreeSpace model) {
        return model.getCollisions();
    }

    @Override
    protected Position getShipCollision(LevelThreeSpace model) {
        return model.getShipCollision();
    }

    @Override
    protected void clearCollision(LevelThreeSpace model) {
        model.setCollision(new Position(0, 0));
        model.setShipCollision(new Position(0, 0));
    }
}
