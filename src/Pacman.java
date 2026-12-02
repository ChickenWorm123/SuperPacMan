import java.awt.*;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class Pacman extends Entity {
    private int speed;
    private int score;
    private char[][] a;
    private static final int TILE_SIZE = 48;

    public Pacman(int xx, int yy, int sspeed, char[][] v) {
        super(xx, yy);
        speed = sspeed;
        a = v;
    }

    public void moveRight() {
        int nextX = getX() + speed;
        int rightEdge = nextX + TILE_SIZE - 1;
        int topEdge = getY();
        int bottomEdge = getY() + TILE_SIZE - 1;

        if (isWalkable(a, topEdge / TILE_SIZE, rightEdge / TILE_SIZE) &&
                isWalkable(a, bottomEdge / TILE_SIZE, rightEdge / TILE_SIZE)) {
            setX(nextX);
        }
    }

    public void moveLeft() {
        int nextX = getX() - speed;
        int leftEdge = nextX;
        int topEdge = getY();
        int bottomEdge = getY() + TILE_SIZE - 1;

        if (leftEdge >= 0 &&
                isWalkable(a, topEdge / TILE_SIZE, leftEdge / TILE_SIZE) &&
                isWalkable(a, bottomEdge / TILE_SIZE, leftEdge / TILE_SIZE)) {
            setX(nextX);
        }
    }

    public void moveUp() {
        int nextY = getY() - speed;
        int topEdge = nextY;
        int leftEdge = getX();
        int rightEdge = getX() + TILE_SIZE - 1;

        if (topEdge >= 0 &&
                isWalkable(a, topEdge / TILE_SIZE, leftEdge / TILE_SIZE) &&
                isWalkable(a, topEdge / TILE_SIZE, rightEdge / TILE_SIZE)) {
            setY(nextY);
        }
    }

    public void moveDown() {
        int nextY = getY() + speed;
        int bottomEdge = nextY + TILE_SIZE - 1;
        int leftEdge = getX();
        int rightEdge = getX() + TILE_SIZE - 1;

        if (isWalkable(a, bottomEdge / TILE_SIZE, leftEdge / TILE_SIZE) &&
                isWalkable(a, bottomEdge / TILE_SIZE, rightEdge / TILE_SIZE)) {
            setY(nextY);
        }
    }

    public boolean isWalkable(char[][] grid, int r, int c) {
        return r >= 0 && r < grid.length && c >= 0 && c < grid[0].length && grid[r][c] != 'H' && grid[r][c] != 'w';
    }
    public void eat()
    {
        if(a[getY()/48][getX()/48] == '.') {
            score += 10;
            a[getY()/48][getX()/48] = 's';
        }
        if(a[getY()/48][getX()/48] == '1')
            score += 10;
        if(a[getY()/48][getX()/48] == '2')
            score += 10;
        if(a[getY()/48][getX()/48] == '3')
            score += 10;
        if(a[getY()/48][getX()/48] == '4')
            score += 10;
        if(a[getY()/48][getX()/48] == '5')
            score += 10;
        if(a[getY()/48][getX()/48] == '6')
            score += 10;
        if(a[getY()/48][getX()/48] == '7')
            score += 10;
        if(a[getY()/48][getX()/48] == '8')
            score += 10;
        if(a[getY()/48][getX()/48] == '9')
            score += 10;
        if(a[getY()/48][getX()/48] == 'o')
            score += 10;
        if(a[getY()/48][getX()/48] == 'S')
            score += 10;
        if(a[getY()/48][getX()/48] == 'k') {
                    a[getY()/48][getX()/48] = 's';
                    bfs(getY()/48, getX()/48);
                }
    }
    public int getScore()
    {
        return score;
    }
    public void bfs(int r, int c)
    {
        Queue<Integer> q = new LinkedList<>();
        q.add(r);
        q.add(c);
        char[][] s = new char[a.length][];
        for (int i = 0; i < a.length; i++) {
            s[i] = Arrays.copyOf(a[i], a[i].length);
        }

        while (!q.isEmpty())
        {

             r = q.remove();
             c = q.remove();
            if(r >= 0 && r < a.length && c >= 0 && c < a[0].length && s[r][c] != 'H')
            {
                if (s[r][c] == 'w')
                {
                    a[r][c] = 's';
                    return;
                }
                s[r][c] = 'H';
                q.add(r); q.add(c-1);
                q.add(r); q.add(c+1);
                q.add(r+1); q.add(c);
                q.add(r-1); q.add(c);

            }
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