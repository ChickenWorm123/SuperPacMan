import java.awt.*;
import java.awt.image.ImageObserver;
import java.util.HashMap;
import java.util.Map;


public class Fruit extends Entity {


    private static final int TILE = 48;


    // one shared image per fruit, loaded once
    private static final Map<Character, Image> images = new HashMap<>();
    private static final Map<Character, Integer> points = new HashMap<>();


    static {
        register('0', "Apple.png",      100);
        register('1', "Bananna.png",    200);
        register('2', "Cherry.png",     300);
        register('3', "Orange.png",     400);
        register('4', "Strawberry.png", 500);
        register('5', "Cake.png",       600);
        register('6', "Pretzel.png",    700);
        register('7', "Diamond.png",   1000);
        register('8', "Clover.png",    1500);
        register('9', "HeartGem.png",  2000);
    }


    private static void register(char type, String file, int pts) {
        images.put(type, Toolkit.getDefaultToolkit().getImage(file));
        points.put(type, pts);
    }


    // ---------- instance part ----------
    private char type;
    private boolean eaten = false;


    // row/col are grid positions, not pixels
    public Fruit(int row, int col, char type) {
        super(col * TILE, row * TILE);
        this.type = type;
    }


    public char getType()      { return type; }
    public int getPoints()     { return points.get(type); }
    public boolean isEaten()   { return eaten; }
    public void eat()          { eaten = true; }


    public void draw(Graphics g, ImageObserver obs) {
        if (!eaten)
            g.drawImage(images.get(type), getX(), getY(), 40, 60, obs);
    }


    // ---------- static helpers (no Fruit object needed) ----------
    public static boolean isFruit(char c) {
        return images.containsKey(c);
    }


    public static Image getImage(char c) {
        return images.get(c);
    }


    public static int getPoints(char c) {
        return points.getOrDefault(c, 0);
    }
}

