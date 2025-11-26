package com.t04g06.spaceinvaders.utils;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFontConfiguration;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFrame;

import java.awt.Font;
import java.io.InputStream;

public class TerminalCreator {

    private final Screen screen;

    public TerminalCreator(int width, int height) throws Exception {
        this.screen = create(width, height);
    }

    private Screen create(int width, int height) throws Exception {
        TerminalSize size = new TerminalSize(width, height);

        DefaultTerminalFactory factory = new DefaultTerminalFactory()
                .setInitialTerminalSize(size)
                .setForceAWTOverSwing(true)
                .setTerminalEmulatorFontConfiguration(loadFont());

        Terminal terminal = factory.createTerminal();

        if (terminal instanceof AWTTerminalFrame frame) {
            frame.setResizable(false);
        }

        Screen screen = new TerminalScreen(terminal);
        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();
        return screen;
    }

    private AWTTerminalFontConfiguration loadFont() throws Exception {
        InputStream is = TerminalCreator.class.getResourceAsStream("/fonts/square.ttf");
        if (is == null) throw new RuntimeException("square.ttf não encontrado em /fonts/");

        Font base = Font.createFont(Font.TRUETYPE_FONT, is);
        Font font = base.deriveFont(Font.PLAIN, 1f);

        return AWTTerminalFontConfiguration.newInstance(font, font);
    }

    public Screen getScreen() {
        return screen;
    }

    public TextGraphics getGraphics() {
        return screen.newTextGraphics();
    }

    public void close() {
        try {
            screen.close();
        } catch (Exception ignored) {}
    }
}
