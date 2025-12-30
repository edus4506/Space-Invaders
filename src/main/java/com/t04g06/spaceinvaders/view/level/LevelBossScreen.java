package com.t04g06.spaceinvaders.view.level;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.model.enemytypes.BossEnemy;
import com.t04g06.spaceinvaders.model.levels.space.LevelBossSpace;
import com.t04g06.spaceinvaders.utils.ImageCreator;
import com.t04g06.spaceinvaders.view.ScreenViewAbstractLevel;

import java.util.List;

public class LevelBossScreen extends ScreenViewAbstractLevel<LevelBossSpace> {

    @Override
    protected void drawBackground(TextGraphics graphics, int width, int height) {
        new ImageCreator("/default_pack/background/level/boss_background.png", "centro", graphics, width, height);
    }

    @Override
    protected void drawEnemies(List<Enemy> enemies, TextGraphics graphics) {
        super.drawEnemies(enemies, graphics);
        drawBossBar(enemies, graphics);
    }

    protected void drawBossBar(List<Enemy> enemies, TextGraphics graphics) {
        for (Enemy e : enemies){
            if (e instanceof BossEnemy){
                new ImageCreator("/default_pack/game/boss_bar/boss_bar_" + (e.getHp()/11+2) + ".png", new Position(43, 13), graphics);
                if(e.getHp() == 0){
                    new ImageCreator("/default_pack/game/boss_bar/boss_bar_1.png", new Position(43, 13), graphics);
                }
            }
        }
    }

    @Override
    protected Ship getShip(LevelBossSpace model) {
        return model.getShip();
    }

    @Override
    protected List<Bullet> getBullets(LevelBossSpace model) {
        return model.getBullets();
    }

    @Override
    protected List<Enemy> getEnemies(LevelBossSpace model) {
        return model.getEnemies();
    }

    @Override
    protected double getCooldown(LevelBossSpace model) {
        return model.getCooldownPercent();
    }

    @Override
    protected Position getCollision(LevelBossSpace model) {
        return model.getCollisions();
    }

    @Override
    protected Position getShipCollision(LevelBossSpace model) {
        return model.getShipCollision();
    }

    @Override
    protected void clearCollision(LevelBossSpace model) {
        model.setCollision(new Position(0, 0));
        model.setShipCollision(new Position(0, 0));
    }
}
