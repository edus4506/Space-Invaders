package com.t04g06.spaceinvaders.controller;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;

import com.t04g06.spaceinvaders.view.Level1Screen;
import com.t04g06.spaceinvaders.view.MenuScreen;
import com.t04g06.spaceinvaders.view.ScreenView;

import java.io.IOException;

public class Game {

    private Screen screen;
    private ScreenView current;

    public Game() {
        try {
            TerminalSize size = new TerminalSize(150, 50);
            DefaultTerminalFactory factory = new DefaultTerminalFactory()
                    .setInitialTerminalSize(size);

            Terminal terminal = factory.createTerminal();
            screen = new TerminalScreen(terminal);

            screen.setCursorPosition(null);
            screen.startScreen();
            screen.doResizeIfNecessary();

            current = new MenuScreen(
                    () -> current = new Level1Screen(),
                    this::exitGame
            );

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void exitGame() {
        try {
            screen.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void run() {
        try {
            while (true) {
                screen.clear();

                TextGraphics g = screen.newTextGraphics();
                TerminalSize size = screen.getTerminalSize();

                current.draw(g, size);
                screen.refresh();

                KeyStroke key = screen.readInput();

                if (key.getKeyType() == KeyType.Character && key.getCharacter() == 'q') {
                    exitGame();
                    return;
                }

                current.handleInput(key);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

