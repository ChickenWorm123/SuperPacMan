import java.awt.*;
public class Entity extends Canvas {


    private int x,y,speed;


    public Entity(int xx, int yy, int sspeed){
        x=xx;
        y=yy;
        speed = sspeed;


    }
    public Entity()
    {
        x = 48;
        y = 48;
        speed = 1;
    }
    public Entity(int xx, int yy)
    {
        x = xx;
        y = yy;
        speed = 1;
    }


    public int getX(){
        return x;
    }
    public int getY(){
        return y;
    }
    public int getSpeed(){
        return speed;
    }
    public void setSpeed(int newspeed){
        speed=newspeed;
    }
    public void setY(int newy){
        y=newy;
    }
    public void setX(int newx){
        x=newx;
    }


    public Rectangle getBounds() {
        return new Rectangle(this.getX(), this.getY(), 40, 40);
    }


    public boolean intersects(Entity other) {
        Rectangle a = this.getBounds();
        Rectangle b = other.getBounds();
        return b.intersects(a);
    }




















































}

