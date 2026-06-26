import java.awt.*;

/**
 * Created by brian on 9/20/15.
 */
public class Bullet extends Rectangle{
    public Bullet(Shooter shooter) {
        this.x=shooter.x+shooter.width;
        this.y=shooter.y+shooter.height/2;
        this.width=10;
        this.height=5;
    }

    public void paint(Graphics graphics){

            graphics.setColor(Color.red);
            graphics.fillRect(this.x,this.y,this.width,this.height);


    }

    public boolean hit(Rectangle rectangle){
        return this.intersects(rectangle);
    }

}
