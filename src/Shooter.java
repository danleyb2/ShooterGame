

import java.awt.*;
import java.util.ArrayList;

/**
 * Created by brian on 9/20/15.
 */
public class Shooter extends Rectangle{

    ArrayList<Bullet> shotBullets;//=new ArrayList<Bullet>();

    //public int acc;

    public Shooter(){
        this.width=20;
        this.height=70;

        this.x=0;



        this.y=(ShooterGame.HEIGHT-20)-this.height;

        shotBullets=new ArrayList<Bullet>();

    }

    public void shoot(){
        shotBullets.add(new Bullet(this));

    }
    public void moveForward(){
        if (this.x<ShooterGame.WIDTH-width){

            this.x+=1;//(acc++);//
            if (this.x>ShooterGame.WIDTH-width)this.x=ShooterGame.WIDTH-width;//
        }
    }
    public void moveBackward(){

        if (this.x>=0){
            //int y=0;
            this.x--;
        }
    }

    public void jumpUp(){
        this.y-=3;
        this.y-=3;
        this.y-=3;

    }
    public void lieDown(){

    }

    public  void paint(Graphics graphics){
        graphics.setColor(Color.cyan);
        graphics.fillRect(this.x,this.y,this.width,this.height);

    }


}
