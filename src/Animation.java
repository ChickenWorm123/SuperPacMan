import java.awt.Graphics;
import java.awt.Color;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;


public class Animation extends JPanel implements Runnable, KeyListener
{
    SuperPacMan_Maze structure= new SuperPacMan_Maze();
    private boolean[] keys;
    private Pacman a;
    private Ghost g;
    private Ghost q;
    private Ghost l;
    private Ghost c;
    private boolean sd;
    private int lives;
    private boolean sg;
    public Animation()
	{
		setBackground(Color.WHITE);
        keys = new boolean[5];
        a = new Pacman(15*48,19*48,12, structure.getGrid());
        g = new Ghost(14*48, 14*48, 2);
        q = new Ghost(17*48, 14* 48, 1);
        l = new Ghost(16*48, 14* 48, 2);
        c = new Ghost(13*48, 14* 48, 2);
        sd = false;
        sg = true;
        lives = 3;
        addKeyListener( this );
        setFocusable( true );
        new Thread(this).start();
	}

	public void paint( Graphics window ) {
        window.setColor(Color.WHITE);

        window.fillRect(0, 0, 1500, 1800);
        window.setColor(Color.BLUE);

        for (int i = 0; i < structure.getR(); i += 1) {
            for (int y = 0; y < structure.getC(); y += 1) {
                if (structure.getGrid()[i][y] == 'H') {
                    window.fillRect((y) * 48, (i) * 48, 48, 48);
                }
                if (structure.getGrid()[i][y] == 'w') {
                    window.setColor(Color.PINK);
                    window.fillRect((y) * 48, (i) * 48, 48, 48);
                }
                if (structure.getGrid()[i][y] == '.') {
                    window.setColor(Color.YELLOW);
                    window.fillOval(y * 48 + 7, i * 48 + 7, 25, 25);
                }
                if (structure.getGrid()[i][y] == 'k') {
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("Key.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y) * 48, (i) * 48, 40, 60, this);

                }
                if (structure.getGrid()[i][y] == '0') {
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("Apple.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y) * 48, (i) * 48, 40, 60, this);
                }
                if (structure.getGrid()[i][y] == '1') {
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("Bananna.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y) * 48, (i) * 48, 40, 60, this);
                }
                if (structure.getGrid()[i][y] == '2') {
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("Cherry.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y) * 48, (i) * 48, 40, 60, this);
                }
                if (structure.getGrid()[i][y] == '3') {
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("Orange.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y) * 48, (i) * 48, 40, 60, this);
                }
                if (structure.getGrid()[i][y] == '4') {
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("Strawberry.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y) * 48, (i) * 48, 40, 60, this);
                }
                if (structure.getGrid()[i][y] == '5') {
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("Cake.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y) * 48, (i) * 48, 40, 60, this);
                }
                if (structure.getGrid()[i][y] == '6') {
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("Pretzel.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y) * 48, (i) * 48, 40, 60, this);
                }
                if (structure.getGrid()[i][y] == '7') {
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("Diamond.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y) * 48, (i) * 48, 40, 60, this);
                }
                if (structure.getGrid()[i][y] == '8') {
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("Clover.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y) * 48, (i) * 48, 40, 60, this);
                }
                if (structure.getGrid()[i][y] == '9') {
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("HeartGem.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y) * 48, (i) * 48, 40, 60, this);
                }
                window.setColor(Color.BLUE);


            }


        }

        if (keys[0]) {
            //what do you do here?
            sd = true;
        }
        // left arrow is pressed
        if (sd) {
        if (keys[1]) {
            //move the paddle left
            a.moveLeft();
            keys[1] = false;
        }
        // right arrow is pressed
        if (keys[2]) {
            a.moveRight();
            //move the paddle right
            keys[2] = false;
        }
        if (keys[3]) {
            a.moveUp();
            keys[3] = false;
        }
        if (keys[4]) {
            a.moveDown();
            keys[4] = false;
        }
            a.eat();
            g.move(structure.getGrid(), a.getX(), a.getY());
            l.move(structure.getGrid(), a.getX(), a.getY());
            q.move(structure.getGrid(), a.getX(), a.getY());
            c.move(structure.getGrid(), a.getX(), a.getY());
            //step 1 - draw a Paddle


            Graphics2D g2 = (Graphics2D) window;
            Image img1 = Toolkit.getDefaultToolkit().getImage("PacMan.png"); /*the image cannot be in the SRC folder*/
            g2.drawImage(img1, a.getX(), a.getY(), 40, 40, this);
            window.setColor(Color.RED);
            Graphics2D g3 = (Graphics2D) window;
            Image img2 = Toolkit.getDefaultToolkit().getImage("RedGhost.png"); /*the image cannot be in the SRC folder*/
            g2.drawImage(img2, (g.getX()), g.getY(), 40, 60, this);
            window.setColor(Color.ORANGE);
            Graphics2D g4 = (Graphics2D) window;
            Image img3 = Toolkit.getDefaultToolkit().getImage("OrangeGhost.png"); /*the image cannot be in the SRC folder*/
            g2.drawImage(img3, q.getX(), q.getY(), 40, 60, this);
            Graphics2D g5 = (Graphics2D) window;
            Image img4 = Toolkit.getDefaultToolkit().getImage("BLueGhost.png"); /*the image cannot be in the SRC folder*/
            g2.drawImage(img4, c.getX(), c.getY(), 40, 60, this);
            Graphics2D g6 = (Graphics2D) window;
            Image img5 = Toolkit.getDefaultToolkit().getImage("PinkGhost.png"); /*the image cannot be in the SRC folder*/
            g2.drawImage(img5, l.getX(), l.getY(), 40, 60, this);


            //step 2 - draw a Ball


            //step 3 -draw the bricks


            //step 4 - GAME LOGIC
            //add logic to see if the ball hits the paddle
            //add logic to see if the ball hits the bricks
            if (a.intersects(g) || a.intersects(q) || a.intersects(l) || a.intersects(c)) {
                if (lives > 1) {
                    g.setX(14 * 48);
                    g.setY(14 * 48);
                    c.setX(13 * 48);
                    c.setY(14 * 48);
                    l.setX(16 * 48);
                    l.setY(14 * 48);
                    q.setX(17 * 48);
                    q.setY(14 * 48);
                    a.setX(15 * 48);
                    a.setY(19 * 48);
                    sd = false;
                    keys[0] = false;
                    lives--;
                }
                else {
                    sd = false;
                    keys[0] = false;
                    lives--;
                    sg = false;
                }
            }
        }
        if (lives <= 0)
        {
            window.setColor(Color.BLACK);
            window.setFont(new Font("Roman Times", Font.BOLD, 100));
            window.drawString("GAME OVER!",450,672);

        }


        window.setColor(Color.WHITE);
        window.setFont(new Font("Roman Times", Font.BOLD, 28));
        window.drawString("Lives: " + lives,30,24);
        window.drawString("SCORE: " + a.getScore(),650,24);
    }

    // only edit if you would like to add more key functions
    public void keyPressed(KeyEvent e)
    {

        if( e.getKeyCode()  == KeyEvent.VK_SPACE )
        {
            keys[0]=true;

        }

        if( e.getKeyCode()  == KeyEvent.VK_LEFT )
        {
            keys[1]=true;
        }

        if( e.getKeyCode()  == KeyEvent.VK_RIGHT )
        {
            keys[2]=true;
        }
        if(e.getKeyCode() == KeyEvent.VK_UP)
        {
            keys[3] = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_DOWN)
        {
            keys[4] = true;
        }
    }

    // do not edit anything from this point on!!!
    public void keyTyped(KeyEvent e)
    {
        keyPressed( e );
    }

    public void keyReleased(KeyEvent e)	{ 	}

    public void run()
    {
        try
        {
            while( sg )
            {
                Thread.sleep( 10 );
                repaint();
            }
        }
        catch( Exception e )
        {
        }
    }








/*
        window.setColor(Color.RED);
        Graphics2D h2 = (Graphics2D) window;
        Image img2 = Toolkit.getDefaultToolkit().getImage("RedGhost.png"); /*the image cannot be in the SRC folder*/
        /*h2.drawImage(img2, 50 , 0 , 40 , 60 , this);

        window.setColor(Color.PINK);
        Graphics2D j2 = (Graphics2D) window;
        Image img3 = Toolkit.getDefaultToolkit().getImage("PinkGhost.png"); /*the image cannot be in the SRC folder*/
        /*j2.drawImage(img3, 100, 0 , 40 , 60 , this);

        window.setColor(Color.BLUE);
        Graphics2D k2 = (Graphics2D) window;
        Image img4 = Toolkit.getDefaultToolkit().getImage("BlueGhost.png"); /*the image cannot be in the SRC folder*/
        //k2.drawImage(img4, 150 , 0 , 40 , 60 , this);

		//x = x + 10;
		//y = y + 10;

		//if( x > 2600)
			//x = 0;
		//if( y > 800)
			//y = 0;




	}