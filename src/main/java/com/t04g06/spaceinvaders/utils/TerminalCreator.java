package com.t04g06.spaceinvaders.utils;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFontConfiguration;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFrame;

import java.awt.Font;
import java.io.InputStream;

public class TerminalCreator {

    @FunctionalInterface
    public interface ScreenFactory {
        Screen create(int width, int height) throws Exception;
    }

    private final Screen screen;

    public TerminalCreator(int width, int height) throws Exception {
        this(width, height, null);
    }

    TerminalCreator(int width, int height, ScreenFactory factory) throws Exception {
        this.screen = (factory != null) ? factory.create(width, height) : createReal(width, height);
    }

    private Screen createReal(int width, int height) throws Exception {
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
        if (is == null) throw new IllegalStateException("Font resource not found: /fonts/square.ttf");

        Font base = Font.createFont(Font.TRUETYPE_FONT, is);
        Font font = base.deriveFont(Font.PLAIN, 8f);

        return AWTTerminalFontConfiguration.newInstance(font, font);
    }

    public Screen getScreen() {
        return screen;
    }
}
