

import javax.swing.*;
import java.awt.*;

/**
 * Created by brian on 9/20/15.
 */
public class ShooterGame extends JPanel {

    public static int WIDTH=700,HEIGHT=300;
    public static Shooter shooter;
    public static ShooterGame shooterGame;


    public ShooterGame(){

        shooter=new Shooter();
        Thread animationThread=new Thread() {
            @Override
            public void run() {
                while (true) {
                    repaint();
                    update();
                    try {
                        Thread.sleep(20);
                    } catch (Exception e) {

                    }
                }
            }
        };
        animationThread.start();
        this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
    }

    private void update() {
        //System.out.println("Updating game");
        //shooter.moveForward();

    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);

        //paint road
        g.setColor(Color.black);
        g.fillRect(0, HEIGHT - 20, WIDTH, 20);

        shooter.paint(g);
        //move bullets and paint

        for(Bullet bullet:shooter.shotBullets){
            bullet.x+=2;
            bullet.paint(g);
        }

        for(Bullet bullet:shooter.shotBullets){
            if (bullet.x>WIDTH){
                //remove this bullet

            }
        }


    }
    public static void startGame() {

        //create shooter
        shooter=new Shooter();
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(
                new Runnable() {
            @Override
            public void run() {
            JFrame window=new JFrame("Shooter Game");
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            shooterGame=new ShooterGame();
            window.setContentPane(shooterGame);
            window.pack();
            window.setVisible(true);
            window.addKeyListener(new ShooterGKListener());
            window.setAlwaysOnTop(true);
            window.setLocationRelativeTo(null);
            shooterGame.startGame();

            }
        });
    }

}
