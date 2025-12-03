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
    private final TextGraphics g;

    public ImageCreator(String path, Position position, TextGraphics g) {

        this.g = g;

        try {
            InputStream is = getClass().getResourceAsStream(path);

            this.image = ImageIO.read(is);
            this.position = position;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        draw();
    }

    public ImageCreator(String path, String s, TextGraphics g, TerminalSize size) {

        this.g = g;

        try (InputStream is = getClass().getResourceAsStream(path)) {
            BufferedImage img = ImageIO.read(is);

            if ("centro".equals(s)) {
                ImageCreator.Dimensions dim = ImageCreator.getDimensions(path);

                int px = (size.getColumns() - dim.width()) / 2;
                int py = (size.getRows() - dim.height()) / 2;

                this.position = new Position(px, py);

            } else {
                this.position = new Position(0, 0);
            }

            this.image = img;

            draw();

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
                g.setCharacter(position.getX() + x, position.getY() + y, pixel);
            }
        }
    }

    public record Dimensions(int width, int height) {}

    public static Dimensions getDimensions(String path) {
        try {
            InputStream is = ImageCreator.class.getResourceAsStream(path);

            BufferedImage img = ImageIO.read(is);
            return new Dimensions(img.getWidth(), img.getHeight());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
