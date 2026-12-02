import java.awt.*;

/*
 *	Complete the Paddle class.
 */
 
public class Pacman extends Entity
{
	private int speed; // a paddle has to have a speed to make it move
	SuperPacMan_Maze a;
	public Pacman(int xx, int yy, int sspeed)
	{
		//write the code for the Paddle constructor
		//must have a super constructor call
		//super call must be first
        super(xx, yy);
        speed = sspeed;

	}
	
	public void moveLeft()
	{
	  //use the Brick set and get methods
	  if(getX() - speed >= 0)
	    setX( getX() - speed );
	  
	  // add the code to keep the paddle from going off the screen to the left.
	  
	}

	public void moveRight()
	{
	  //use the Brick set and get methods

	  //add code to move to the right
     if(getX() + speed <= 1500)
        setX( getX() + speed );
	  // keep the paddle from going off the screen to the right.
	}
    public void moveUp()
    {
        //use the Brick set and get methods

        //add code to move to the right
        if(getY() - speed >= 0)
            setY( getY() - speed );
        // keep the paddle from going off the screen to the right.
    }
    public void moveDOwn()
    {
        //use the Brick set and get methods

        //add code to move to the right
        if(getY() + speed <= 1900)
            setY( getY() + speed );
        // keep the paddle from going off the screen to the right.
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