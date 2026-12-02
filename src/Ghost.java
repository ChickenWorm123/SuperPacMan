import java.awt.*;


import java.awt.*;


/*
 *  Complete the Paddle class.
 */


public class Ghost extends Entity
{
    private int speed; // a paddle has to have a speed to make it move
    public GhostTracker.Dir a;
    public Ghost(int xx, int yy, int sspeed)
    {
        //write the code for the Paddle constructor
        //must have a super constructor call
        //super call must be first
        super(xx, yy);
        speed = sspeed;
        a = GhostTracker.Dir.LEFT;


    }


    public void move(char[][] v, int pR, int pC)
    {
        if(getX() % 48 == 0 && getY() % 48 == 0) {
            GhostTracker.Dir nextDir = GhostTracker.chooseNextDirBfs(v, getY() / 48, getX() / 48, a, pC/ 48, pR / 48);
            if (nextDir != null) {
                a = nextDir;
            }
        }
        if (a != null)
        {


            setX(getX() + a.dc * speed);
            setY(getY() + a.dr * speed);
        }


    }




    //overidde paint to draw your Paddle
    public void paint( Graphics window )
    {
        window.drawString("Paddle Class ", 50, 150 );


        //Draw the Paddle with graphics methods
        //or use an Image




        //PICK ONE -  YOU CANNOT DO BOTH!!!!


      /*
      window.setColor(Color.RED);
      window.fillRect(getX(), getY(), getW(), getH());
      window.setColor(Color.BLACK);
      window.drawRect(getX(), getY(), getW(), getH());
      */


        //Find an Image for your Paddle.
      /*
      Graphics2D g2 = (Graphics2D) window;
       Image img1 = Toolkit.getDefaultToolkit().getImage("paddle.png"); //use .gif or .png, you can choose the image
       g2.drawImage(img1, getX(), getY(), getW(), getH(), this);
       */
    }
}


