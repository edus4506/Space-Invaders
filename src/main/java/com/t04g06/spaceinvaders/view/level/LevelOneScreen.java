package com.t04g06.spaceinvaders.view.level;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.model.Levels.LevelOneSpace;
import com.t04g06.spaceinvaders.utils.ImageCreator;
import com.t04g06.spaceinvaders.view.ScreenViewAbstractLevel;

import java.util.List;

public class LevelOneScreen extends ScreenViewAbstractLevel<LevelOneSpace> {

    @Override
    protected void drawBackground(TextGraphics graphics, int width, int height) {
        new ImageCreator("/default_pack/level_one_background.png", "centro", graphics, width, height);
    }

    @Override
    protected Ship getShip(LevelOneSpace model) {
        return model.getShip();
    }

    @Override
    protected List<Bullet> getBullets(LevelOneSpace model) {
        return model.getBullets();
    }

    @Override
    protected List<Enemy> getEnemies(LevelOneSpace model) {
        return model.getEnemies();
    }

    @Override
    protected double getCooldown(LevelOneSpace model) {
        return model.getCooldownPercent();
    }

    @Override
    protected Position getCollision(LevelOneSpace model) {
        return model.getCollisions();
    }

    @Override
    protected Position getShipCollision(LevelOneSpace model) {
        return model.getShipCollision();
    }

    @Override
    protected void clearCollision(LevelOneSpace model) {
        model.setCollision(new Position(0, 0));
        model.setShipCollision(new Position(0, 0));
    }
}
