package com.t04g06.spaceinvaders.controller;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.model.EnemyLevelSpace;
import com.t04g06.spaceinvaders.model.enemytypes.BossEnemy;

public class BulletController {

    private Game game;
    private ScoreManager scoreManager;

    public BulletController(Game game, ScoreManager scoreManager) {
        this.game = game;
        this.scoreManager = scoreManager;
    }

    public void update(EnemyLevelSpace space) {
        for (int i = 0; i < space.getBullets().size(); i++) {
            Bullet b = space.getBullets().get(i);

            move(b);

            if (b.getPosition().y() < space.getMinY() || b.getPosition().y() > space.getMaxY()) {
                space.getBullets().remove(i);
                i--;
                continue;
            }

            if (b.isFromEnemy()) {
                if (hitShip(b, space.getShip())) {
                    space.getShip().takeDamage(1);
                    space.getBullets().remove(i);
                    space.setShipCollision(space.getShip().getPosition());
                    i--;
                }
                continue;
            }

            for (int j = 0; j < space.getEnemies().size(); j++) {
                Enemy e = space.getEnemies().get(j);

                if (hitEnemy(b, e)) {
                    e.takeDamage(1);
                    space.getBullets().remove(i);
                    if(e.isDead()){
                        space.getEnemies().remove(j);

                        scoreManager.addScore(e.getType().getScore());
                        space.setCollision(new Position(e.getPosition().x(), e.getPosition().y()));
                    }
                    i--;
                    break;
                }
            }
        }
    }

    private void move(Bullet bullet) {
        if (!bullet.isActive()) return;

        int dy = bullet.isFromEnemy() ? +bullet.getBullet_speed() : -bullet.getBullet_speed();
        Position p = new Position(bullet.getPosition().x(), bullet.getPosition().y() + dy);
        bullet.setPosition(p);
    }

    private boolean hitEnemy(Bullet b, Enemy e) {

        if (e instanceof BossEnemy) {
            int x = e.getPosition().x() - 3;
            int y = e.getPosition().y();

            return b.getPosition().x() >= x + 2 &&
                    b.getPosition().x() <= x + 16 &&
                    b.getPosition().y() >= y &&
                    b.getPosition().y() <= y + 7;
        }

        return b.getPosition().x() >= e.getPosition().x() &&
                b.getPosition().x() <= e.getPosition().x() + 6 &&
                b.getPosition().y() >= e.getPosition().y() &&
                b.getPosition().y() <= e.getPosition().y() + 3;
    }

    private boolean hitShip(Bullet b, Ship s) {
        return b.getPosition().x() >= s.getPosition().x() &&
                b.getPosition().x() <= s.getPosition().x() + 6 &&
                b.getPosition().y() >= s.getPosition().y() &&
                b.getPosition().y() <= s.getPosition().y() + 3;
    }
}
