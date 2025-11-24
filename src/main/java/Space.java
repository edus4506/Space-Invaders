import com.googlecode.lanterna.*;
import com.googlecode.lanterna.graphics.TextGraphics;

public class Space {

    private int height;
    private int width;
    private Ship ship;

    public Space(int width, int height){
        this.height = height;
        this.width = width;
        ship = new Ship(width/2, height-5);

    }

    public void draw(TextGraphics screen, int fullWidth, int fullHeight) {
        screen.setBackgroundColor(TextColor.Factory.fromString("#336699"));
        screen.fillRectangle(new TerminalPosition(0, 0),
                new TerminalSize(fullWidth, fullHeight), ' ');
        ship.draw(screen);
    }


    public Position moveUp() {

        return new Position(ship.getPosition().getX(), ship.getPosition().getY() - 1);
    }

    public Position moveDown() {
        return new Position(ship.getPosition().getX(), ship.getPosition().getY() + 1);
    }

    public Position moveLeft() {
        return new Position(ship.getPosition().getX()-1, ship.getPosition().getY());
    }

    public Position moveRight() {
        return new Position(ship.getPosition().getX()+1, ship.getPosition().getY());
    }

    public void moveShip(Position pos, int screenWidth, int screenHeight){
        int lim_x = pos.getX();
        int lim_y = pos.getY();

        if(lim_x < 0) return;
        if(lim_x + ship.getShipWidth() > screenWidth) return;

        if(lim_y < screenHeight - 10) return;
        if(lim_y + ship.getShipHeight() > screenHeight) return;

        ship.setPosition(pos);
    }

}

