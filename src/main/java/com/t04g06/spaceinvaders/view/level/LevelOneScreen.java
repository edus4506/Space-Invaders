package com.t04g06.spaceinvaders.view.level;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.model.Bullet;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.model.LevelOneSpace;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.utils.ImageCreator;
import com.t04g06.spaceinvaders.view.ScreenView;

public class LevelOneScreen implements ScreenView {

    private final LevelOneSpace levelOneSpace;

    public LevelOneScreen(LevelOneSpace levelOneSpace) {
        this.levelOneSpace = levelOneSpace;
    }

    @Override
    public void draw(TextGraphics graphics, int width, int height) {
        graphics.setBackgroundColor(TextColor.ANSI.BLACK);
        graphics.fill(' ');

        new ImageCreator("/default_pack/gameplay_background.png", "centro", graphics, width, height);

        drawShip(graphics);

        for (Enemy e : levelOneSpace.getEnemies()) {
            drawEnemy(e, graphics);
        }
        if(levelOneSpace.getCollisions().y() != 0){
            drawCollision(levelOneSpace.getCollisions(), graphics);
            levelOneSpace.setCollision(new Position(0,0));
        }
    }

    public void drawScore(TextGraphics g, int score) {
        String s = String.format("%02d", score);

        new ImageCreator("/default_pack/numbers/" + s.charAt(0) + ".png", new Position(29, 2), g);
        new ImageCreator("/default_pack/numbers/" + s.charAt(1) + ".png", new Position(33, 2), g);
    }

    public void drawHeart(int health, TextGraphics graphics) {
        for(int i=0; i<health; i++){
            new ImageCreator("/default_pack/heart.png", new Position(118 - i * 9, 1), graphics);
        }
    }

    public void drawShip(TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.ANSI.WHITE);
        graphics.setBackgroundColor(new TextColor.RGB(12, 10, 10));

        int x = levelOneSpace.getShip().getPosition().x();
        int y = levelOneSpace.getShip().getPosition().y();

        graphics.putString(x,     y,     " /-\\ ");
        graphics.putString(x,     y + 1, "/###\\");
        graphics.putString(x,     y + 2, "|###|");
        graphics.putString(x,     y + 3, " \\-/ ");
    }

    public void drawCollision(Position colision, TextGraphics graphics) {
        new ImageCreator("/default_pack/collision.png", colision, graphics);
    }

    public void drawEnemy(Enemy e, TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.ANSI.WHITE);

        int x = e.getPosition().x();
        int y = e.getPosition().y();

        graphics.putString(x+2, y,"███");
        graphics.putString(x,y+1,"█"); graphics.putString(x+3,y+1,"█"); graphics.putString(x+6,y+1,"█");
        graphics.putString(x,y+2,"███"); graphics.putString(x+4,y+2,"███");
        graphics.putString(x+2,y+3,"█"); graphics.putString(x+4,y+3,"█");
    }

    public void drawBullet(TextGraphics graphics, Bullet b) {
        if (b.isActive()) {
            graphics.setForegroundColor(TextColor.ANSI.RED_BRIGHT);

            int x = b.getPosition().x();
            int y = b.getPosition().y();

            graphics.putString(x, y, "^");
            graphics.putString(x - 1, y + 1, "^");
            graphics.putString(x + 1, y + 1, "^");
        }
    }

    public void drawCooldown(TextGraphics graphics, double percent) {
        int total = 9;
        int filled = (int)(total * percent);

        int x = levelOneSpace.getShip().getPosition().x() - 3;
        int y = levelOneSpace.getShip().getPosition().y() + 5;

        StringBuilder bar = new StringBuilder();
        for (int i = 0; i < filled; i++) bar.append('O');
        for (int i = filled; i < total; i++) bar.append('█');

        graphics.setForegroundColor(TextColor.ANSI.WHITE);

        if(bar.charAt(8) != 'O') graphics.putString(x, y, "[" + bar + "]");

    }

    public LevelOneSpace getSpace() {
        return levelOneSpace;
    }
}
