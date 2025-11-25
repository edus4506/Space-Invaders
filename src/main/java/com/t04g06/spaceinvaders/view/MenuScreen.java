package com.t04g06.spaceinvaders.view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

public class MenuScreen implements ScreenView {

    private Runnable onStart;
    private Runnable onExit;
    private BufferedImage menuImage;

    public MenuScreen(Runnable onStart, Runnable onExit) {
        this.onStart = onStart;
        this.onExit = onExit;

        try {
            menuImage = ImageIO.read(
                    getClass().getResourceAsStream("/menu.png")
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void center(TextGraphics g, int y, String text, int width) {
        int x = (width - text.length()) / 2;
        g.putString(x, y, text);
    }

    @Override
    public void draw(TextGraphics g, TerminalSize size) {

        if (menuImage != null) {
            int posX = (size.getColumns() - menuImage.getWidth()) / 2;
            int posY = (size.getRows() - menuImage.getHeight()) / 2;
            drawImage(g, menuImage, posX, posY);
        }

        int w = size.getColumns();
        int h = size.getRows();

        center(g, h - 6, "=== SPACE INVADERS ===", w);
        center(g, h - 4, "Press ENTER to start", w);
        center(g, h - 2, "Press q to exit", w);
    }

    @Override
    public void handleInput(KeyStroke key) {
        if (key.getKeyType() == KeyType.Enter) onStart.run();
        if (key.getKeyType() == KeyType.Character && key.getCharacter() == 'q') onExit.run();
    }

    private void drawImage(TextGraphics g, BufferedImage img, int posX, int posY) {
        for (int y = 0; y < img.getHeight(); y++) {
            for (int x = 0; x < img.getWidth(); x++) {

                int argb = img.getRGB(x, y);
                int alpha = (argb >> 24) & 0xff;
                if (alpha == 0) continue;

                int r = (argb >> 16) & 0xff;
                int gg = (argb >> 8) & 0xff;
                int b = argb & 0xff;

                TextColor.RGB c = new TextColor.RGB(r, gg, b);
                TextCharacter pixel = new TextCharacter(' ', c, c);

                g.setCharacter(posX + x, posY + y, pixel);
            }
        }
    }
}
