import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.graphics.TextGraphics;

import javax.swing.*;
import java.io.IOException;

public class Game {

    private Screen screen;
    private Space space;

    public Game(){
        try {
            TerminalSize terminalSize = new TerminalSize(150, 50);
            DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory().setInitialTerminalSize(terminalSize);
            Terminal terminal = terminalFactory.createTerminal();
            screen = new TerminalScreen(terminal);

            screen.setCursorPosition(null);
            screen.startScreen();
            screen.doResizeIfNecessary();

            space = new Space(terminalSize.getColumns(), terminalSize.getRows());

        } catch (IOException e){
            e.printStackTrace();
        }
    }

    private void draw() throws IOException{
        screen.clear();

        TextGraphics graphics = screen.newTextGraphics();
        TerminalSize size = screen.getTerminalSize();
        space.draw(graphics, size.getColumns(), size.getRows());

        screen.refresh();
    }

    private void processKey(com.googlecode.lanterna.input.KeyStroke key){
        System.out.println(key);
        TerminalSize size = screen.getTerminalSize();
        switch (key.getKeyType()) {
            case ArrowUp:
                space.moveShip(space.moveUp(), size.getColumns(), size.getRows());
                break;

            case ArrowDown:
                space.moveShip(space.moveDown(), size.getColumns(), size.getRows());
                break;

            case ArrowLeft:
                space.moveShip(space.moveLeft(), size.getColumns(), size.getRows());
                break;

            case ArrowRight:
                space.moveShip(space.moveRight(), size.getColumns(), size.getRows());
                break;
        }
    }

    public void run() {
        try {
            while(true) {
                draw();
                com.googlecode.lanterna.input.KeyStroke key = screen.readInput();
                processKey(key);


                if (key.getKeyType() == KeyType.Character && key.getCharacter() == ('q'))
                    screen.close();
                if (key.getKeyType() == KeyType.EOF)
                    break;

            }
        } catch (IOException e){
            e.printStackTrace();
        }

    }

}
