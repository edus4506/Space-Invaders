package com.t04g06.spaceinvaders.view.level;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.model.levels.space.LevelTwoSpace;
import com.t04g06.spaceinvaders.utils.ImageCreator;
import com.t04g06.spaceinvaders.view.ScreenViewAbstractLevel;

import java.util.List;

public class LevelTwoScreen extends ScreenViewAbstractLevel<LevelTwoSpace> {

    @Override
    protected void drawBackground(TextGraphics graphics, int width, int height) {
        new ImageCreator("/default_pack/background/level/level_two_background.png", "centro", graphics, width, height);
    }

    @Override
    protected Ship getShip(LevelTwoSpace model) {
        return model.getShip();
    }

    @Override
    protected List<Bullet> getBullets(LevelTwoSpace model) {
        return model.getBullets();
    }

    @Override
    protected List<Enemy> getEnemies(LevelTwoSpace model) {
        return model.getEnemies();
    }

    @Override
    protected double getCooldown(LevelTwoSpace model) {
        return model.getCooldownPercent();
    }

    @Override
    protected Position getCollision(LevelTwoSpace model) {
        return model.getCollisions();
    }

    @Override
    protected Position getShipCollision(LevelTwoSpace model) {
        return model.getShipCollision();
    }

    @Override
    protected void clearCollision(LevelTwoSpace model) {
        model.setCollision(new Position(0, 0));
        model.setShipCollision(new Position(0, 0));
    }
}
