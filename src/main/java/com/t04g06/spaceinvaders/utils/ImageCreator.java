package com.t04g06.spaceinvaders.utils;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.model.Position;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.InputStream;

public class ImageCreator {

    private final BufferedImage image;
    private final Position position;
    private final TextGraphics graphics;

    public ImageCreator(String path, Position position, TextGraphics graphics) {
        try {
            InputStream is = getClass().getResourceAsStream(path);

            this.image = ImageIO.read(is);
            this.position = position;
            this.graphics = graphics;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        draw();
    }

    public ImageCreator(String path, String s, TextGraphics g, TerminalSize size) {
        this(path, "centro".equals(s) ? centeredPosition(path, size) : new Position(0, 0), g);
    }

    private static Position centeredPosition(String path, TerminalSize size) {
        try (InputStream is = ImageCreator.class.getResourceAsStream(path)) {
            BufferedImage img = ImageIO.read(is);

            int px = (size.getColumns() - img.getWidth()) / 2;
            int py = (size.getRows() - img.getHeight()) / 2;

            return new Position(px, py);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void draw() {
        for (int x = 0; x < image.getWidth(); x++) {
            for (int y = 0; y < image.getHeight(); y++) {

                int argb = image.getRGB(x, y);
                int alpha = (argb >> 24) & 0xff;
                if (alpha == 0) continue;

                int r = (argb >> 16) & 0xff;
                int gr = (argb >> 8) & 0xff;
                int b = argb & 0xff;

                TextColor.RGB c = new TextColor.RGB(r, gr, b);

                TextCharacter pixel = new TextCharacter(' ', c, c);
                graphics.setCharacter(position.x() + x, position.y() + y, pixel);
            }
        }
    }
}
