import java.awt.Graphics;
import java.awt.Color;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;


public class Animation extends JPanel implements Runnable, KeyListener
{
    SuperPacMan_Maze structure = new SuperPacMan_Maze();


    private static final int GHOST_DELAY = 2;   // ghosts move every Nth frame; bigger = slower


    private int tick = 0;
    private boolean[] keys;
    private Pacman a;
    private Ghost g;   // red
    private Ghost q;   // orange
    private Ghost l;   // pink
    private Ghost c;   // blue
    private Ghost[] ghosts;   // order: red, orange, pink, blue
    private java.util.ArrayList<Fruit> fruits = new java.util.ArrayList<>();


    private Image pacImg, redImg, orangeImg, blueImg, pinkImg, keyImg;


    private boolean sd;     // game started
    private int lives;
    private boolean sg;     // game running


    private int dir = 0;    // current direction: 0 none, 1 left, 2 right, 3 up, 4 down
    private int want = 0;   // direction the player last asked for
    private int facing = 2; // direction the sprite faces (starts facing right)


    public Animation()
    {
        setBackground(Color.WHITE);
        keys = new boolean[5];


        a = new Pacman(15*48, 19*48, 2, structure.getGrid());
        g = new Ghost(14*48, 14*48, 3);
        q = new Ghost(17*48, 14*48, 3);
        l = new Ghost(16*48, 14*48, 3);
        c = new Ghost(13*48, 14*48, 3);
        ghosts = new Ghost[] { g, q, l, c };


        pacImg    = Toolkit.getDefaultToolkit().getImage("PacMan.png");
        redImg    = Toolkit.getDefaultToolkit().getImage("RedGhost.png");
        orangeImg = Toolkit.getDefaultToolkit().getImage("OrangeGhost.png");
        blueImg   = Toolkit.getDefaultToolkit().getImage("BLueGhost.png");
        pinkImg   = Toolkit.getDefaultToolkit().getImage("PinkGhost.png");
        keyImg    = Toolkit.getDefaultToolkit().getImage("Key.png");


        findFruits();


        sd = false;
        sg = true;
        lives = 3;
        addKeyListener(this);
        setFocusable(true);
        new Thread(this).start();
    }


    private void findFruits() {
        for (int row = 0; row < structure.getR(); row++) {
            for (int col = 0; col < structure.getC(); col++) {
                char tile = structure.getGrid()[row][col];
                if (Fruit.isFruit(tile)) {
                    fruits.add(new Fruit(row, col, tile));
                    structure.getGrid()[row][col] = ' ';
                }
            }
        }
    }


    private boolean tryDir(int d) {
        if (d == 1) return a.moveLeft();
        if (d == 2) return a.moveRight();
        if (d == 3) return a.moveUp();
        if (d == 4) return a.moveDown();
        return false;
    }


    // returns {x, y} in pixels of the tile this ghost should head for
    private int[] targetFor(int i) {
        char[][] grid = structure.getGrid();
        int rows = structure.getR(), cols = structure.getC();


        int pr = (a.getY() + 24) / 48;   // Pac-Man's tile
        int pc = (a.getX() + 24) / 48;


        int dr = 0, dc = 0;              // the way Pac-Man is heading
        if (dir == 1) dc = -1;
        if (dir == 2) dc = 1;
        if (dir == 3) dr = -1;
        if (dir == 4) dr = 1;


        int tr = pr, tc = pc;


        if (i == 1) {                    // orange
            int or = (q.getY() + 24) / 48, oc = (q.getX() + 24) / 48;
            int dist = Math.abs(or - pr) + Math.abs(oc - pc);
            if (dist <= 8) {             // too close: run to the bottom-left corner
                tr = rows - 2;
                tc = 1;
            }
        }
        else if (i == 2) {               // pink: 4 tiles ahead of Pac-Man
            tr = pr + 4 * dr;
            tc = pc + 4 * dc;
        }
        else if (i == 3) {               // blue: mirror red around a point 2 tiles ahead
            int rr = (g.getY() + 24) / 48, rc = (g.getX() + 24) / 48;
            tr = 2 * (pr + 2 * dr) - rr;
            tc = 2 * (pc + 2 * dc) - rc;
        }


        // keep the target on the map
        tr = Math.max(1, Math.min(rows - 2, tr));
        tc = Math.max(1, Math.min(cols - 2, tc));


        // if it's a wall, slide the target toward Pac-Man until it's open
        int sr = tr, sc = tc;
        for (int k = 1; k <= 10 && grid[tr][tc] == 'H'; k++) {
            tr = sr + (pr - sr) * k / 10;
            tc = sc + (pc - sc) * k / 10;
        }
        if (grid[tr][tc] == 'H') {       // last resort: just chase
            tr = pr;
            tc = pc;
        }


        return new int[] { tc * 48, tr * 48 };
    }


    // moves one ghost toward its own target, undoing the move if it would merge into an earlier ghost
    private void moveGhost(int i) {
        Ghost me = ghosts[i];
        int ox = me.getX(), oy = me.getY();


        int[] t = targetFor(i);
        me.move(structure.getGrid(), t[0], t[1]);


        for (int j = 0; j < i; j++) {
            Ghost o = ghosts[j];
            int oldDist = Math.max(Math.abs(ox - o.getX()), Math.abs(oy - o.getY()));
            int newDist = Math.max(Math.abs(me.getX() - o.getX()), Math.abs(me.getY() - o.getY()));


            if (newDist < 44 && newDist < oldDist) {
                me.setX(ox);
                me.setY(oy);
                return;
            }
        }
    }


    private void drawPacman(Graphics2D g2) {
        if (dir != 0) facing = dir;      // remember last direction so he keeps facing it when stopped


        int cx = a.getX() + 20;          // center of the 40x40 sprite
        int cy = a.getY() + 20;


        java.awt.geom.AffineTransform old = g2.getTransform();
        g2.translate(cx, cy);


        if (facing == 1)      g2.scale(-1, 1);              // left: mirror
        else if (facing == 3) g2.rotate(-Math.PI / 2);      // up
        else if (facing == 4) g2.rotate(Math.PI / 2);       // down
        // facing == 2 (right): no change


        g2.drawImage(pacImg, -20, -20, 40, 40, this);
        g2.setTransform(old);
    }


    private void resetRound() {
        g.setX(14 * 48);  g.setY(14 * 48);
        c.setX(13 * 48);  c.setY(14 * 48);
        l.setX(16 * 48);  l.setY(14 * 48);
        q.setX(17 * 48);  q.setY(14 * 48);
        a.setX(15 * 48);  a.setY(19 * 48);
        sd = false;
        keys[0] = false;
        dir = 0;
        want = 0;
    }


    public void paint(Graphics window)
    {
        window.setColor(Color.WHITE);
        window.fillRect(0, 0, 1500, 1800);
        window.setColor(Color.BLUE);


        // ---------- draw the maze ----------
        for (int i = 0; i < structure.getR(); i++) {
            for (int y = 0; y < structure.getC(); y++) {
                char tile = structure.getGrid()[i][y];


                if (tile == 'H') {
                    window.setColor(Color.BLUE);
                    window.fillRect(y * 48, i * 48, 48, 48);
                }
                else if (tile == 'w') {
                    window.setColor(Color.PINK);
                    window.fillRect(y * 48, i * 48, 48, 48);
                }
                else if (tile == '.') {
                    window.setColor(Color.YELLOW);
                    window.fillOval(y * 48 + 7, i * 48 + 7, 25, 25);
                }
                else if (tile == 'o') {
                    window.setColor(Color.YELLOW);
                    window.fillOval(y * 48 + 4, i * 48 + 4, 32, 32);
                }
                else if (tile == 'k') {
                    window.drawImage(keyImg, y * 48, i * 48, 40, 60, this);
                }
            }
        }


        for (Fruit f : fruits) {
            f.draw(window, this);
        }


        // ---------- game logic ----------
        if (keys[0]) {
            sd = true;
        }


        if (sd) {
            // movement: take the requested turn if it's open, otherwise keep going
            if (want != 0 && tryDir(want)) {
                dir = want;
            } else if (dir != 0) {
                tryDir(dir);
            }


            a.eat();


            java.util.Iterator<Fruit> it = fruits.iterator();
            while (it.hasNext()) {
                Fruit f = it.next();
                if (Math.abs(f.getX() - a.getX()) < 30 && Math.abs(f.getY() - a.getY()) < 30) {
                    a.addScore(f.getPoints());
                    it.remove();
                }
            }


            // each ghost moves once per ghost tick toward its own target
            tick++;
            if (tick % GHOST_DELAY == 0) {
                for (int i = 0; i < ghosts.length; i++) {
                    moveGhost(i);
                }
            }


            // ghost collision
            if (a.intersects(g) || a.intersects(q) || a.intersects(l) || a.intersects(c)) {
                lives--;
                if (lives > 0) {
                    resetRound();
                } else {
                    sd = false;
                    keys[0] = false;
                    dir = 0;
                    want = 0;
                    sg = false;
                }
            }
        }


        // ---------- draw characters ----------
        drawPacman((Graphics2D) window);
        window.drawImage(redImg,    g.getX(), g.getY(), 40, 60, this);
        window.drawImage(orangeImg, q.getX(), q.getY(), 40, 60, this);
        window.drawImage(blueImg,   c.getX(), c.getY(), 40, 60, this);
        window.drawImage(pinkImg,   l.getX(), l.getY(), 40, 60, this);


        // ---------- HUD ----------
        if (lives <= 0) {
            window.setColor(Color.BLACK);
            window.setFont(new Font("Times New Roman", Font.BOLD, 100));
            window.drawString("GAME OVER!", 450, 672);
        }


        window.setColor(Color.WHITE);
        window.setFont(new Font("Times New Roman", Font.BOLD, 28));
        window.drawString("Lives: " + Math.max(lives, 0), 30, 24);
        window.drawString("SCORE: " + a.getScore(), 650, 24);
    }


    // ---------- input ----------
    public void keyPressed(KeyEvent e)
    {
        int k = e.getKeyCode();
        if (k == KeyEvent.VK_SPACE) keys[0] = true;
        if (k == KeyEvent.VK_LEFT)  want = 1;
        if (k == KeyEvent.VK_RIGHT) want = 2;
        if (k == KeyEvent.VK_UP)    want = 3;
        if (k == KeyEvent.VK_DOWN)  want = 4;
    }


    public void keyTyped(KeyEvent e) { }


    public void keyReleased(KeyEvent e) { }


    public void run()
    {
        try
        {
            while (sg)
            {
                Thread.sleep(10);
                repaint();
            }
        }
        catch (Exception e)
        {
        }
    }
}

