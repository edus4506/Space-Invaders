package com.t04g06.spaceinvaders.utils;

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

    public ImageCreator(String path, Position position) {
        try {
            InputStream is = getClass().getResourceAsStream(path);
            if (is == null) throw new RuntimeException("Imagem não encontrada: " + path);

            this.image = ImageIO.read(is);
            this.position = position;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void draw(TextGraphics g) {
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

    public static record Dimensions(int width, int height) {}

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
