import java.awt.Graphics;
import java.awt.Color;
import javax.swing.*;
import java.awt.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class Animation extends JPanel implements Runnable
{
    //private char KeyEvent;
    SuperPacMan_Maze structure= new SuperPacMan_Maze();

	public Animation()
	{
		setBackground(Color.WHITE);

		new Thread(this).start();
	}

	public void paint( Graphics window )
	{
		window.setColor(Color.WHITE);

		window.fillRect(0,0,1500,1800);
        window.setColor(Color.BLUE);

        for(int i=0; i<structure.getR(); i+=1){
            for(int y=0; y<structure.getC(); y+=1){
                if(structure.getGrid()[i][y]=='H'){
                    window.fillRect((y)*48, (i)*48,48,48);
                }
                if(structure.getGrid()[i][y]=='p'){
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("PacMan.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y) * 48, (i) * 48, 40, 60, this);
                }
                if(structure.getGrid()[i][y]=='w'){
                    window.setColor(Color.PINK);
                    window.fillRect((y)*48,(i)*48,48,48);
                }
                if(structure.getGrid()[i][y]=='q'){
                    window.setColor(Color.ORANGE);
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("OrangeGhost.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y)*48 , (i)*48 , 40 , 60 , this);
                }
                if(structure.getGrid()[i][y]=='l') {
                    window.setColor(Color.PINK);
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("PinkGhost.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y) * 48, (i) * 48, 40, 60, this);
                }
                if(structure.getGrid()[i][y]=='g') {
                    window.setColor(Color.RED);
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("RedGhost.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y) * 48, (i) * 48, 40, 60, this);
                }
                if(structure.getGrid()[i][y]=='c') {
                    window.setColor(Color.BLUE);
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("BLueGhost.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y) * 48, (i) * 48, 40, 60, this);
                }
                if(structure.getGrid()[i][y]=='.'){
                    window.setColor(Color.YELLOW);
                    window.fillOval(y*48+7,i*48+7,25,25);
                }
                if(structure.getGrid()[i][y]=='k'){
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("Key.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y) * 48, (i) * 48, 40, 60, this);

                }
                if(structure.getGrid()[i][y]=='0'){
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("Apple.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y) * 48, (i) * 48, 40, 60, this);
                }
                if(structure.getGrid()[i][y]=='1'){
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("Bananna.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y) * 48, (i) * 48, 40, 60, this);
                }
                if(structure.getGrid()[i][y]=='2'){
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("Cherry.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y) * 48, (i) * 48, 40, 60, this);
                }
                if(structure.getGrid()[i][y]=='3'){
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("Orange.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y) * 48, (i) * 48, 40, 60, this);
                }
                if(structure.getGrid()[i][y]=='4'){
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("Strawberry.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y) * 48, (i) * 48, 40, 60, this);
                }
                if(structure.getGrid()[i][y]=='5'){
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("Cake.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y) * 48, (i) * 48, 40, 60, this);
                }
                if(structure.getGrid()[i][y]=='6'){
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("Pretzel.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y) * 48, (i) * 48, 40, 60, this);
                }
                if(structure.getGrid()[i][y]=='7'){
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("Diamond.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y) * 48, (i) * 48, 40, 60, this);
                }
                if(structure.getGrid()[i][y]=='8'){
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("Clover.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y) * 48, (i) * 48, 40, 60, this);
                }
                if(structure.getGrid()[i][y]=='9'){
                    Graphics2D g2 = (Graphics2D) window;
                    Image img1 = Toolkit.getDefaultToolkit().getImage("HeartGem.png"); /*the image cannot be in the SRC folder*/
                    g2.drawImage(img1, (y) * 48, (i) * 48, 40, 60, this);
                }
                window.setColor(Color.BLUE);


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


    public static class MoveWithKeyListener extends JPanel implements KeyListener {
        private int x = 1500;
        private int y = 1800;
        private final int SPEED = 10;

        public MoveWithKeyListener() {
            setFocusable(true);
            addKeyListener(this);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(Color.GREEN);
            g.fillRect(x, y, 40, 40);
        }

        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if (key == KeyEvent.VK_LEFT)  x -= SPEED;
            if (key == KeyEvent.VK_RIGHT) x += SPEED;
            if (key == KeyEvent.VK_UP)    y -= SPEED;
            if (key == KeyEvent.VK_DOWN)  y += SPEED;

            repaint(); // Redraws the panel with the updated coordinates
        }

        @Override
        public void keyReleased(KeyEvent e) {}

        @Override
        public void keyTyped(KeyEvent e) {}

        public static void main(String[] args) {
            JFrame frame = new JFrame("Move Object");
            frame.add(new MoveWithKeyListener());
            frame.setSize(1500, 1800);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        }
    }




    public class Background extends JPanel
    {


        public void paintComponent( Graphics window )
        {





        }


    }
	
	public void run()
	{

		try
		{
			while( true )
			{	
			   Thread.sleep(50);
			   repaint();
			}
		}
		catch( Exception e )
		{
			
		}

	}


}